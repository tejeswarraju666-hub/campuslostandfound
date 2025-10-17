const API_BASE_URL = 'http://localhost:8080';

export const api = {
  loginUser: async (email, password) => {
    const response = await fetch(`${API_BASE_URL}/auth/login`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
      body: new URLSearchParams({ email, password })
    });
    if (!response.ok) throw new Error('Login failed');
    return response.text();
  },

  registerUser: async (userData) => {
    const response = await fetch(`${API_BASE_URL}/auth/register`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(userData)
    });
    if (!response.ok) throw new Error('Registration failed');
    return response.json();
  },

  getItems: async () => {
    const response = await fetch(`${API_BASE_URL}/items`);
    if (!response.ok) throw new Error('Failed to fetch items');
    return response.json();
  },

  getItemsByLocation: async (location) => {
    const response = await fetch(`${API_BASE_URL}/items/location?location=${encodeURIComponent(location)}`);
    if (!response.ok) throw new Error('Failed to fetch items by location');
    return response.json();
  },

  createItem: async (itemData) => {
    const response = await fetch(`${API_BASE_URL}/items`, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(itemData)
    });
    if (!response.ok) throw new Error('Failed to create item');
    return response.json();
  },

  claimItem: async (itemId, note) => {
    const userId = 1; // Hardcoded for demo
    const response = await fetch(`${API_BASE_URL}/items/${itemId}/claim?userId=${userId}`, {
      method: 'PUT',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ note })
    });
    if (!response.ok) throw new Error('Failed to claim item');
    return response.json();
  },

  getCategories: async () => {
    const response = await fetch(`${API_BASE_URL}/categories`);
    if (!response.ok) throw new Error('Failed to fetch categories');
    return response.json();
  }
};