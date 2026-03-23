// routes/orderRoutes.js
// Spring Boot calls these endpoints to trigger realtime events

const express = require("express");
const router = express.Router();
const { sendOrderUpdate, notifyAdmins } = require("../socket/socketHandlers");

// POST /api/realtime/orders/status-update
// Called by Spring Boot when order status changes
router.post("/status-update", (req, res) => {
  const { orderId, userId, status, message } = req.body;
  const io = req.app.get("io");

  const statusMessages = {
    CONFIRMED:   "✅ Your order has been confirmed!",
    PROCESSING:  "🔧 Your order is being processed",
    SHIPPED:     "🚚 Your order has been shipped!",
    DELIVERED:   "🎉 Your order has been delivered!",
    CANCELLED:   "❌ Your order has been cancelled",
    REFUNDED:    "💰 Refund has been initiated",
  };

  const notifMessage = message || statusMessages[status] || `Order status: ${status}`;

  // Push realtime event
  sendOrderUpdate(io, orderId, userId, status, notifMessage);

  // Notify admins of new orders
  if (status === "CONFIRMED") {
    notifyAdmins(io, "admin:new_order", {
      orderId,
      userId,
      message: `New order received: ${orderId}`,
      timestamp: new Date().toISOString(),
    });
  }

  console.log(`📦 Order ${orderId} → ${status} (User: ${userId})`);
  res.json({ success: true, message: "Realtime notification sent" });
});

// POST /api/realtime/orders/new-order
// Called when a new order is placed
router.post("/new-order", (req, res) => {
  const { orderId, userId, totalAmount, itemCount } = req.body;
  const io = req.app.get("io");

  io.to(`user:${userId}`).emit("notification:order", {
    type: "ORDER_PLACED",
    title: "🛒 Order Placed Successfully!",
    body: `Your order #${orderId} for ₹${totalAmount} (${itemCount} items) has been placed.`,
    orderId,
    timestamp: new Date().toISOString(),
  });

  notifyAdmins(io, "admin:new_order", {
    orderId,
    userId,
    totalAmount,
    itemCount,
    timestamp: new Date().toISOString(),
  });

  res.json({ success: true });
});

// POST /api/realtime/flash-sale
// Admin can trigger flash sale notifications to all users
router.post("/flash-sale", (req, res) => {
  const { title, discount, productId, endTime } = req.body;
  const io = req.app.get("io");

  io.emit("notification:flash_sale", {
    type: "FLASH_SALE",
    title: `⚡ Flash Sale: ${title}`,
    body: `${discount}% off! Hurry, sale ends soon!`,
    productId,
    endTime,
    timestamp: new Date().toISOString(),
  });

  res.json({ success: true, message: "Flash sale notification sent to all users" });
});

module.exports = router;
