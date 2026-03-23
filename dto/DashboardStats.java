package com.shopsphere.dto;

public class DashboardStats {
    private long totalUsers, totalProducts, totalOrders, pendingOrders, deliveredOrders;
    private double totalRevenue;
    public DashboardStats() {}
    public DashboardStats(long totalUsers, long totalProducts, long totalOrders, double totalRevenue, long pendingOrders, long deliveredOrders) {
        this.totalUsers = totalUsers; this.totalProducts = totalProducts; this.totalOrders = totalOrders;
        this.totalRevenue = totalRevenue; this.pendingOrders = pendingOrders; this.deliveredOrders = deliveredOrders;
    }
    public long getTotalUsers() { return totalUsers; } public void setTotalUsers(long v) { totalUsers = v; }
    public long getTotalProducts() { return totalProducts; } public void setTotalProducts(long v) { totalProducts = v; }
    public long getTotalOrders() { return totalOrders; } public void setTotalOrders(long v) { totalOrders = v; }
    public double getTotalRevenue() { return totalRevenue; } public void setTotalRevenue(double v) { totalRevenue = v; }
    public long getPendingOrders() { return pendingOrders; } public void setPendingOrders(long v) { pendingOrders = v; }
    public long getDeliveredOrders() { return deliveredOrders; } public void setDeliveredOrders(long v) { deliveredOrders = v; }
}
