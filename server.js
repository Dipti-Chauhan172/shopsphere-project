const express = require("express");
const http = require("http");
const { Server } = require("socket.io");
const cors = require("cors");
require("dotenv").config();

const authMiddleware = require("./middleware/authMiddleware");
const notificationRoutes = require("./routes/notificationRoutes");
const orderRoutes = require("./routes/orderRoutes");
const setupSocketHandlers = require("./socket/socketHandlers");

const app = express();
const server = http.createServer(app);

// ─── Socket.io Setup ─────────────────────────────────────────
const io = new Server(server, {
  cors: {
    origin: process.env.CLIENT_URL || "http://localhost:3000",
    methods: ["GET", "POST"],
    credentials: true,
  },
});

// Make io accessible in routes
app.set("io", io);

// ─── Middleware ───────────────────────────────────────────────
app.use(cors({ origin: process.env.CLIENT_URL, credentials: true }));
app.use(express.json());

// ─── Routes ───────────────────────────────────────────────────
app.use("/api/notifications", authMiddleware, notificationRoutes);
app.use("/api/realtime/orders", orderRoutes);

app.get("/health", (req, res) => {
  res.json({
    status: "✅ ShopSphere Realtime Server Running",
    connectedUsers: connectedUsers.size,
    uptime: process.uptime(),
  });
});

// ─── Connected Users Map ──────────────────────────────────────
// userId → socketId mapping
const connectedUsers = new Map();
app.set("connectedUsers", connectedUsers);

// ─── Socket Event Handlers ────────────────────────────────────
setupSocketHandlers(io, connectedUsers);

// ─── Start Server ─────────────────────────────────────────────
const PORT = process.env.PORT || 5000;
server.listen(PORT, () => {
  console.log(`🔌 ShopSphere Realtime Server running on port ${PORT}`);
  console.log(`📡 Socket.io ready for connections`);
});

module.exports = { app, io };
