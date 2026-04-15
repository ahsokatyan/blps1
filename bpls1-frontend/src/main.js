import './style.css';

const API_BASE_URL = 'http://localhost:9913';

const elements = {
  responseOutput: document.querySelector('#responseOutput'),
  responseMeta: document.querySelector('#responseMeta'),
  createUserForm: document.querySelector('#createUserForm'),
  getUserForm: document.querySelector('#getUserForm'),
  createVideoForm: document.querySelector('#createVideoForm'),
  listVideosForm: document.querySelector('#listVideosForm'),
  getVideoForm: document.querySelector('#getVideoForm'),
  videoActionForm: document.querySelector('#videoActionForm'),
  addMetricForm: document.querySelector('#addMetricForm'),
  calculatePayoutForm: document.querySelector('#calculatePayoutForm'),
  payPayoutForm: document.querySelector('#payPayoutForm'),
};

function getApiBaseUrl() {
  return API_BASE_URL;
}

function setResponse(label, payload, status = 'OK') {
  elements.responseMeta.textContent = `${label} · ${status}`;
  elements.responseOutput.textContent =
    typeof payload === 'string' ? payload : JSON.stringify(payload, null, 2);
}

async function apiRequest(path, options = {}) {
  const url = `${getApiBaseUrl()}${path}`;
  const response = await fetch(url, {
    headers: {
      'Content-Type': 'application/json',
      ...(options.headers ?? {}),
    },
    ...options,
  });

  const text = await response.text();
  let data;

  try {
    data = text ? JSON.parse(text) : {};
  } catch {
    data = text;
  }

  setResponse(`${options.method ?? 'GET'} ${path}`, data, response.status);

  if (!response.ok) {
    throw new Error(typeof data === 'object' && data?.message ? data.message : `HTTP ${response.status}`);
  }

  return data;
}

function getFormData(form) {
  return Object.fromEntries(new FormData(form).entries());
}

function toOptionalNumber(value) {
  return value === '' ? undefined : Number(value);
}

function toBoolean(value) {
  return value === 'true';
}

function toPayload(formData, transform) {
  const payload = transform(formData);
  return Object.fromEntries(Object.entries(payload).filter(([, value]) => value !== undefined && value !== ''));
}

async function handleSubmit(form, handler) {
  form.addEventListener('submit', async (event) => {
    event.preventDefault();
    try {
      await handler(getFormData(form));
    } catch (error) {
      console.error(error);
    }
  });
}

document.querySelector('#healthCheck').addEventListener('click', async () => {
  try {
    await apiRequest('/api/videos');
  } catch (error) {
    console.error(error);
  }
});

document.querySelector('#clearResponse').addEventListener('click', () => {
  setResponse('CLEARED', { status: 'idle' }, '-');
});

handleSubmit(elements.createUserForm, async (formData) => {
  await apiRequest('/api/users', {
    method: 'POST',
    body: JSON.stringify(toPayload(formData, (data) => ({
      name: data.name,
      email: data.email,
      paymentAccount: data.paymentAccount,
    }))),
  });
});

handleSubmit(elements.getUserForm, async (formData) => {
  await apiRequest(`/api/users/${Number(formData.id)}`);
});

handleSubmit(elements.createVideoForm, async (formData) => {
  await apiRequest('/api/videos', {
    method: 'POST',
    body: JSON.stringify({
      authorId: Number(formData.authorId),
      title: formData.title,
      description: formData.description,
      visibility: formData.visibility,
      monetizationRequested: toBoolean(formData.monetizationRequested),
    }),
  });
});

handleSubmit(elements.listVideosForm, async (formData) => {
  const query = new URLSearchParams();
  if (formData.authorId) query.set('authorId', formData.authorId);
  if (formData.status) query.set('status', formData.status);
  const suffix = query.toString() ? `?${query}` : '';
  await apiRequest(`/api/videos${suffix}`);
});

handleSubmit(elements.getVideoForm, async (formData) => {
  await apiRequest(`/api/videos/${Number(formData.id)}`);
});

document.querySelectorAll('[data-action]').forEach((button) => {
  button.addEventListener('click', async () => {
    const formData = getFormData(elements.videoActionForm);
    const videoId = Number(formData.videoId);
    const action = button.dataset.action;

    try {
      if (action === 'upload') {
        await apiRequest(`/api/videos/${videoId}/upload`, {
          method: 'POST',
          body: JSON.stringify({ fileName: formData.fileName }),
        });
        return;
      }

      if (action === 'process-fail') {
        await apiRequest(`/api/videos/${videoId}/process-fail`, {
          method: 'POST',
          body: JSON.stringify({ reason: formData.reason }),
        });
        return;
      }

      if (action === 'monetization-review') {
        await apiRequest(`/api/videos/${videoId}/monetization-review`, {
          method: 'POST',
          body: JSON.stringify({ allowed: toBoolean(formData.allowed) }),
        });
        return;
      }

      await apiRequest(`/api/videos/${videoId}/${action}`, { method: 'POST' });
    } catch (error) {
      console.error(error);
    }
  });
});

handleSubmit(elements.addMetricForm, async (formData) => {
  await apiRequest(`/api/videos/${Number(formData.videoId)}/metrics`, {
    method: 'POST',
    body: JSON.stringify({
      periodStart: formData.periodStart,
      periodEnd: formData.periodEnd,
      views: Number(formData.views),
      clicks: Number(formData.clicks),
      estimatedRevenue: Number(formData.estimatedRevenue),
    }),
  });
});

document.querySelector('#getMetricsButton').addEventListener('click', async () => {
  const formData = getFormData(elements.addMetricForm);
  try {
    await apiRequest(`/api/videos/${Number(formData.videoId)}/metrics`);
  } catch (error) {
    console.error(error);
  }
});

handleSubmit(elements.calculatePayoutForm, async (formData) => {
  await apiRequest('/api/payouts/calculate', {
    method: 'POST',
    body: JSON.stringify({
      authorId: Number(formData.authorId),
      periodStart: formData.periodStart,
      periodEnd: formData.periodEnd,
    }),
  });
});

document.querySelector('#getPayoutsButton').addEventListener('click', async () => {
  const formData = getFormData(elements.calculatePayoutForm);
  try {
    await apiRequest(`/api/payouts?authorId=${Number(formData.authorId)}`);
  } catch (error) {
    console.error(error);
  }
});

handleSubmit(elements.payPayoutForm, async (formData) => {
  await apiRequest(`/api/payouts/${Number(formData.id)}/pay`, {
    method: 'POST',
  });
});

setResponse('READY', { apiBaseUrl: getApiBaseUrl() }, 'idle');
