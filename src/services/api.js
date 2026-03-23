// src/services/api.js
import axios from "axios";

const API = axios.create({
  baseURL: process.env.REACT_APP_API_URL || "http://localhost:8080/api",
  timeout: 10000,
});

// ── Request Interceptor: attach JWT token ─────────────────────
API.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem("token");
    if (token) config.headers.Authorization = `Bearer ${token}`;
    return config;
  },
  (error) => Promise.reject(error)
);

// ── Response Interceptor: handle 401 auto-logout ──────────────
API.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem("token");
      localStorage.removeItem("user");
      window.location.href = "/login";
    }
    return Promise.reject(error);
  }
);

// ══════════════════════════════════════════════════════════════
// AUTH
// ══════════════════════════════════════════════════════════════
export const authAPI = {
  register: (data)             => API.post("/auth/register", data),
  login:    (data)             => API.post("/auth/login", data),
  logout:   ()                 => API.post("/auth/logout"),
  forgotPassword: (email)      => API.post("/auth/forgot-password", { email }),
  resetPassword:  (token, pwd) => API.post("/auth/reset-password", { token, newPassword: pwd }),
  getProfile: ()               => API.get("/auth/me"),
  updateProfile: (data)        => API.put("/auth/profile", data),
};

// ══════════════════════════════════════════════════════════════
// PRODUCTS
// ══════════════════════════════════════════════════════════════
export const productAPI = {
  getAll:       (params) => API.get("/products", { params }),
  getById:      (id)     => API.get(`/products/${id}`),
  getFeatured:  ()       => API.get("/products/featured"),
  search:       (keyword, params) => API.get("/products/search", { params: { keyword, ...params } }),
  getByCategory:(cat, params)     => API.get(`/products/category/${cat}`, { params }),
  getHealthBased: (condition)     => API.get(`/products/health/${condition}`),
  getRecommendations: (id)        => API.get(`/products/${id}/recommendations`),
};

// ══════════════════════════════════════════════════════════════
// CART
// ══════════════════════════════════════════════════════════════
export const cartAPI = {
  get:        ()                    => API.get("/cart"),
  add:        (productId, quantity) => API.post("/cart", { productId, quantity }),
  update:     (productId, quantity) => API.put(`/cart/${productId}`, { quantity }),
  remove:     (productId)           => API.put(`/cart/${productId}`, { quantity: 0 }),
  clear:      ()                    => API.delete("/cart"),
};

// ══════════════════════════════════════════════════════════════
// ORDERS
// ══════════════════════════════════════════════════════════════
export const orderAPI = {
  place:    (data)    => API.post("/orders", data),
  getAll:   ()        => API.get("/orders"),
  getById:  (id)      => API.get(`/orders/${id}`),
  cancel:   (id)      => API.put(`/orders/${id}/cancel`),
};

// ══════════════════════════════════════════════════════════════
// PAYMENT
// ══════════════════════════════════════════════════════════════
export const paymentAPI = {
  createStripeIntent:  (amount, currency) => API.post("/payment/stripe/create-intent", { amount, currency }),
  verifyStripe:        (data)             => API.post("/payment/stripe/verify", data),
  createRazorpayOrder: (amount, currency) => API.post("/payment/razorpay/create-order", { amount, currency }),
  verifyRazorpay:      (data)             => API.post("/payment/razorpay/verify", data),
  confirmCOD:          (orderId)          => API.post("/payment/cod/confirm", { orderId }),
};

// ══════════════════════════════════════════════════════════════
// WISHLIST
// ══════════════════════════════════════════════════════════════
export const wishlistAPI = {
  get:    ()    => API.get("/wishlist"),
  toggle: (id)  => API.post(`/wishlist/${id}`),
};

// ══════════════════════════════════════════════════════════════
// REVIEWS
// ══════════════════════════════════════════════════════════════
export const reviewAPI = {
  getByProduct: (productId)        => API.get(`/reviews/${productId}`),
  add:          (productId, data)  => API.post(`/reviews/${productId}`, data),
};

// ══════════════════════════════════════════════════════════════
// ADMIN
// ══════════════════════════════════════════════════════════════
export const adminAPI = {
  getDashboard:      ()           => API.get("/admin/dashboard"),
  createProduct:     (data)       => API.post("/admin/products", data),
  updateProduct:     (id, data)   => API.put(`/admin/products/${id}`, data),
  deleteProduct:     (id)         => API.delete(`/admin/products/${id}`),
  getAllOrders:       ()           => API.get("/admin/orders"),
  updateOrderStatus: (id, status) => API.put(`/admin/orders/${id}/status`, { status }),
  getAllUsers:        ()           => API.get("/admin/users"),
  toggleUser:        (id)         => API.put(`/admin/users/${id}/toggle`),
};

export default API;
