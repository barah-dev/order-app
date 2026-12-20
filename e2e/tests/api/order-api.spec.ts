import { test, expect } from '@playwright/test';

test('should create an order successfully', async ({ request }) => {
    const response = await request.post('/api/orders', {
        data: {
            customerId: '202210508',
            quantity: 2,
            unitPrice: 50
        }
    });

    expect(response.status()).toBe(201);

    const order = await response.json();

    expect(order.id).toBeTruthy();
    expect(order.customerId).toBe('202210508');
    expect(order.quantity).toBe(2);
    expect(order.total).toBe(100);
    expect(order.status).toBe('PAID');
});
test('should reject empty customer ID', async ({ request }) => {
    const response = await request.post('/api/orders', {
        data: {
            customerId: '',
            quantity: 2,
            unitPrice: 50
        }
    });

    expect(response.status()).toBe(400);
});
test('should reject zero quantity', async ({ request }) => {
    const response = await request.post('/api/orders', {
        data: {
            customerId: 'C1',
            quantity: 0,
            unitPrice: 50
        }
    });

    expect(response.status()).toBe(400);
});
test('should return 404 for unknown order', async ({ request }) => {
    const response = await request.get('/api/orders/unknown-order-id');

    expect(response.status()).toBe(404);
});
test('should retrieve an order after creating it', async ({ request }) => {
    const createResponse = await request.post('/api/orders', {
        data: {
            customerId: 'C1',
            quantity: 1,
            unitPrice: 50
        }
    });

    expect(createResponse.status()).toBe(201);

    const createdOrder = await createResponse.json();

    const getResponse = await request.get('http://localhost:8080/api/orders/' + createdOrder.id);
    expect(getResponse.status()).toBe(200);

    const retrievedOrder = await getResponse.json();

    expect(retrievedOrder.id).toBe(createdOrder.id);
    expect(retrievedOrder.customerId).toBe('C1');
});
