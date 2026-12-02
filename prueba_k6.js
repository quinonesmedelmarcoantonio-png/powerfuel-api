import http from 'k6/http';
import { check, sleep } from 'k6';

export let options = {
  vus: __ENV.VUS ? parseInt(__ENV.VUS) : 1, 
  duration: '10s',
};

export default function () {
  // Endpoint 1: Simple (Listar todos)
  let res1 = http.get('http://localhost:8080/api/productos');
  check(res1, {
    'status es 200 (productos)': (r) => r.status === 200,
    'tiempo < 500ms (productos)': (r) => r.timings.duration < 500,
  });

  // Endpoint 2: Complejo (Filtro)
  let res2 = http.get('http://localhost:8080/api/productos/caros?precio=500');
  check(res2, {
    'status es 200 (caros)': (r) => r.status === 200,
  });

  sleep(1);
}