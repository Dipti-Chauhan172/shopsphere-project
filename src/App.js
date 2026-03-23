// src/App.js
import React from "react";
import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";
import { ToastContainer } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";

import { AuthProvider, useAuth } from "./context/AuthContext";
import { CartProvider }          from "./context/CartContext";
import { SocketProvider }        from "./context/SocketContext";

// Layout
import Navbar  from "./components/layout/Navbar";
import Footer  from "./components/layout/Footer";

// Pages
import HomePage       from "./pages/HomePage";
import ProductsPage   from "./pages/ProductsPage";
import ProductDetail  from "./pages/ProductDetailPage";
import CartPage       from "./pages/CartPage";
import CheckoutPage   from "./pages/CheckoutPage";
import OrdersPage     from "./pages/OrdersPage";
import OrderDetail    from "./pages/OrderDetailPage";
import WishlistPage   from "./pages/WishlistPage";
import ProfilePage    from "./pages/ProfilePage";
import LoginPage      from "./pages/LoginPage";
import RegisterPage   from "./pages/RegisterPage";
import NotFoundPage   from "./pages/NotFoundPage";

// Admin Pages
import AdminDashboard from "./pages/admin/DashboardPage";
import AdminProducts  from "./pages/admin/ProductsPage";
import AdminOrders    from "./pages/admin/OrdersPage";
import AdminUsers     from "./pages/admin/UsersPage";

// ── Route Guards ─────────────────────────────────────────────
const PrivateRoute = ({ children }) => {
  const { isAuthenticated, loading } = useAuth();
  if (loading) return <div className="flex justify-center items-center h-screen">Loading...</div>;
  return isAuthenticated ? children : <Navigate to="/login" />;
};

const AdminRoute = ({ children }) => {
  const { isAuthenticated, isAdmin, loading } = useAuth();
  if (loading) return <div className="flex justify-center items-center h-screen">Loading...</div>;
  if (!isAuthenticated) return <Navigate to="/login" />;
  if (!isAdmin) return <Navigate to="/" />;
  return children;
};

const GuestRoute = ({ children }) => {
  const { isAuthenticated } = useAuth();
  return isAuthenticated ? <Navigate to="/" /> : children;
};

// ── App Layout ───────────────────────────────────────────────
const AppLayout = ({ children }) => (
  <div className="min-h-screen flex flex-col bg-gray-50">
    <Navbar />
    <main className="flex-1">{children}</main>
    <Footer />
  </div>
);

function App() {
  return (
    <BrowserRouter>
      <AuthProvider>
        <CartProvider>
          <SocketProvider>
            <ToastContainer position="top-right" autoClose={3000} />
            <Routes>

              {/* Public Routes */}
              <Route path="/" element={<AppLayout><HomePage /></AppLayout>} />
              <Route path="/products" element={<AppLayout><ProductsPage /></AppLayout>} />
              <Route path="/products/:id" element={<AppLayout><ProductDetail /></AppLayout>} />

              {/* Guest Only */}
              <Route path="/login"    element={<GuestRoute><LoginPage /></GuestRoute>} />
              <Route path="/register" element={<GuestRoute><RegisterPage /></GuestRoute>} />

              {/* Protected User Routes */}
              <Route path="/cart"     element={<PrivateRoute><AppLayout><CartPage /></AppLayout></PrivateRoute>} />
              <Route path="/checkout" element={<PrivateRoute><AppLayout><CheckoutPage /></AppLayout></PrivateRoute>} />
              <Route path="/orders"   element={<PrivateRoute><AppLayout><OrdersPage /></AppLayout></PrivateRoute>} />
              <Route path="/orders/:id" element={<PrivateRoute><AppLayout><OrderDetail /></AppLayout></PrivateRoute>} />
              <Route path="/wishlist" element={<PrivateRoute><AppLayout><WishlistPage /></AppLayout></PrivateRoute>} />
              <Route path="/profile"  element={<PrivateRoute><AppLayout><ProfilePage /></AppLayout></PrivateRoute>} />

              {/* Admin Routes */}
              <Route path="/admin"          element={<AdminRoute><AdminDashboard /></AdminRoute>} />
              <Route path="/admin/products" element={<AdminRoute><AdminProducts /></AdminRoute>} />
              <Route path="/admin/orders"   element={<AdminRoute><AdminOrders /></AdminRoute>} />
              <Route path="/admin/users"    element={<AdminRoute><AdminUsers /></AdminRoute>} />

              {/* 404 */}
              <Route path="*" element={<NotFoundPage />} />
            </Routes>
          </SocketProvider>
        </CartProvider>
      </AuthProvider>
    </BrowserRouter>
  );
}

export default App;
