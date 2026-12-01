import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
  vus: 10,
  duration: '15s',
  thresholds: {
    http_req_failed: ['rate<0.01'],
    http_req_duration: ['p(95)<500'],
  },
};

const BASE_URL = 'http://localhost:8080/api';

export default function () {
  const loginRes = http.post(`${BASE_URL}/auth/login`, JSON.stringify({ user: 'astha' }), {
    headers: { 'Content-Type': 'application/json' },
  });
  check(loginRes, { 'login status 200': (r) => r.status === 200 });

  const token = loginRes.json('token');
  const authHeaders = { headers: { Authorization: `Bearer ${token}` } };

  const searchRes = http.get(`${BASE_URL}/products/search?q=laptop`);
  check(searchRes, { 'search status 200': (r) => r.status === 200 });

  const cartRes = http.post(`${BASE_URL}/cart/add`, null, authHeaders);
  check(cartRes, { 'cart status 200': (r) => r.status === 200 });

  const checkoutRes = http.post(`${BASE_URL}/checkout`, null, authHeaders);
  check(checkoutRes, { 'checkout status 200': (r) => r.status === 200 });

  sleep(1);
}
