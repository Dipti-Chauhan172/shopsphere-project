// src/context/SocketContext.js
import React, { createContext, useContext, useEffect, useState } from "react";
import { io } from "socket.io-client";
import { useAuth } from "./AuthContext";
import { toast } from "react-toastify";

const SocketContext = createContext(null);

export const SocketProvider = ({ children }) => {
  const { token, isAuthenticated } = useAuth();
  const [socket, setSocket]               = useState(null);
  const [notifications, setNotifications] = useState([]);
  const [unreadCount, setUnreadCount]     = useState(0);

  useEffect(() => {
    if (!isAuthenticated || !token) {
      if (socket) { socket.disconnect(); setSocket(null); }
      return;
    }

    const newSocket = io(
      process.env.REACT_APP_SOCKET_URL || "http://localhost:5000",
      { auth: { token }, transports: ["websocket"] }
    );

    newSocket.on("connect", () => {
      console.log("🔌 Socket connected:", newSocket.id);
    });

    newSocket.on("notification:order", (data) => {
      toast.info(`🛒 ${data.title}: ${data.body}`, { autoClose: 5000 });
      addNotification(data);
    });

    newSocket.on("notification:flash_sale", (data) => {
      toast.warning(`⚡ ${data.title}`, { autoClose: 8000 });
      addNotification(data);
    });

    newSocket.on("order:status_update", (data) => {
      toast.success(`📦 ${data.message}`);
      addNotification({ type: "ORDER_UPDATE", title: "Order Update", body: data.message, ...data });
    });

    newSocket.on("disconnect", () => console.log("Socket disconnected"));
    newSocket.on("connect_error", (err) => console.error("Socket error:", err.message));

    setSocket(newSocket);
    return () => newSocket.disconnect();
  }, [isAuthenticated, token]);

  const addNotification = (notif) => {
    setNotifications(prev => [{ ...notif, id: Date.now(), read: false, createdAt: new Date() }, ...prev].slice(0, 50));
    setUnreadCount(prev => prev + 1);
  };

  const markAllRead = () => {
    setNotifications(prev => prev.map(n => ({ ...n, read: true })));
    setUnreadCount(0);
  };

  const subscribeToOrder = (orderId) => {
    socket?.emit("subscribe:order", { orderId });
  };

  return (
    <SocketContext.Provider value={{
      socket, notifications, unreadCount,
      markAllRead, subscribeToOrder
    }}>
      {children}
    </SocketContext.Provider>
  );
};

export const useSocket = () => useContext(SocketContext);
