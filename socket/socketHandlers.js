// socket/socketHandlers.js
// Handles all real-time Socket.io events for ShopSphere

const jwt = require("jsonwebtoken");

function setupSocketHandlers(io, connectedUsers) {

  // ─── Authentication Middleware for Socket ────────────────────
  io.use((socket, next) => {
    const token = socket.handshake.auth.token;
    if (!token) {
      return next(new Error("Authentication error: No token provided"));
    }
    try {
      const decoded = jwt.verify(token, process.env.JWT_SECRET);
      socket.userId = decoded.sub;
      socket.userEmail = decoded.sub;
      next();
    } catch (err) {
      next(new Error("Authentication error: Invalid token"));
    }
  });

  io.on("connection", (socket) => {
    console.log(`✅ User connected: ${socket.userEmail} | Socket: ${socket.id}`);

    // Register user in connected map
    connectedUsers.set(socket.userId, socket.id);

    // ─── Join personal room ──────────────────────────────────
    socket.join(`user:${socket.userId}`);
    socket.emit("connected", {
      message: "🛒 Connected to ShopSphere realtime server",
      socketId: socket.id,
    });

    // ─── Order Updates ───────────────────────────────────────
    socket.on("subscribe:order", ({ orderId }) => {
      socket.join(`order:${orderId}`);
      console.log(`📦 ${socket.userEmail} subscribed to order: ${orderId}`);
    });

    socket.on("unsubscribe:order", ({ orderId }) => {
      socket.leave(`order:${orderId}`);
    });

    // ─── Admin Room ──────────────────────────────────────────
    socket.on("join:admin", () => {
      // Only allow if admin - in production validate role from JWT
      socket.join("admin:room");
      console.log(`👑 Admin joined: ${socket.userEmail}`);
    });

    // ─── Chat / Support ──────────────────────────────────────
    socket.on("support:message", (data) => {
      io.to("admin:room").emit("support:new_message", {
        userId: socket.userId,
        email: socket.userEmail,
        message: data.message,
        timestamp: new Date().toISOString(),
      });
    });

    // ─── Cart Sync (multi-device) ────────────────────────────
    socket.on("cart:updated", (cartData) => {
      // Broadcast to all user's other devices
      socket.to(`user:${socket.userId}`).emit("cart:sync", cartData);
    });

    // ─── Disconnect ──────────────────────────────────────────
    socket.on("disconnect", () => {
      connectedUsers.delete(socket.userId);
      console.log(`❌ User disconnected: ${socket.userEmail}`);
    });
  });
}

// ─── Utility: Send notification to specific user ──────────────
function sendNotificationToUser(io, connectedUsers, userId, event, data) {
  const socketId = connectedUsers.get(userId);
  if (socketId) {
    io.to(`user:${userId}`).emit(event, data);
    return true;
  }
  return false; // User is offline
}

// ─── Utility: Broadcast to all admins ────────────────────────
function notifyAdmins(io, event, data) {
  io.to("admin:room").emit(event, data);
}

// ─── Utility: Send order status update ───────────────────────
function sendOrderUpdate(io, orderId, userId, status, message) {
  const payload = {
    orderId,
    status,
    message,
    timestamp: new Date().toISOString(),
  };
  io.to(`order:${orderId}`).emit("order:status_update", payload);
  io.to(`user:${userId}`).emit("notification:order", {
    type: "ORDER_UPDATE",
    title: "Order Update",
    body: message,
    ...payload,
  });
}

module.exports = setupSocketHandlers;
module.exports.sendNotificationToUser = sendNotificationToUser;
module.exports.notifyAdmins = notifyAdmins;
module.exports.sendOrderUpdate = sendOrderUpdate;
