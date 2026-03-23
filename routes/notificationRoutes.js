// routes/notificationRoutes.js
const express = require("express");
const router = express.Router();

// In-memory notifications store (use Redis/MongoDB in production)
const notifications = new Map(); // userId → []

// GET /api/notifications
router.get("/", (req, res) => {
  const userNotifs = notifications.get(req.userId) || [];
  res.json({ success: true, data: userNotifs.slice(-50) }); // last 50
});

// POST /api/notifications/mark-read
router.post("/mark-read", (req, res) => {
  const { notificationId } = req.body;
  const userNotifs = notifications.get(req.userId) || [];
  const notif = userNotifs.find((n) => n.id === notificationId);
  if (notif) notif.read = true;
  res.json({ success: true, message: "Notification marked as read" });
});

// POST /api/notifications/mark-all-read
router.post("/mark-all-read", (req, res) => {
  const userNotifs = notifications.get(req.userId) || [];
  userNotifs.forEach((n) => (n.read = true));
  res.json({ success: true, message: "All notifications marked as read" });
});

// Internal: Add notification (called from order routes)
router.addNotification = (userId, notification) => {
  if (!notifications.has(userId)) notifications.set(userId, []);
  notifications.get(userId).push({
    id: Date.now().toString(),
    ...notification,
    read: false,
    createdAt: new Date().toISOString(),
  });
};

module.exports = router;
