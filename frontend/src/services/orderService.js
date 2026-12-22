
import { orderApi } from "./api";

// Các hàm gọi API quản lý đơn hàng
export const orderService = {
    // Lấy danh sách đơn hàng
    getAll: async () => {
        const response = await orderApi.get("/orders");
        return response.data;
    },

    // Lấy chi tiết đơn hàng theo ID
    getById: async (id) => {
        const response = await orderApi.get(`/orders/${id}`);
        return response.data;
    },

    // // Tạo đơn hàng thông thường
    // create: async (data) => {
    //     const response = await orderApi.post("/orders", data);
    //     return response.data;
    // },

    // Tạo đơn hàng từ danh sách món ăn trên Client
    createFromMenu: async (data) => {
        const response = await orderApi.post("/orders/create", data);
        return response.data;
    },

    // Cập nhật thông tin đơn hàng
    update: async (id, data) => {
        const response = await orderApi.put(`/orders/${id}`, data);
        return response.data;
    },

    // Xác nhận đơn hàng
    confirm: async (id) => {
        const response = await orderApi.put(`/orders/${id}/confirm`);
        return response.data;
    },

    // Hoàn thành đơn hàng
    complete: async (id) => {
        const response = await orderApi.put(`/orders/${id}/complete`);
        return response.data;
    },

    // Hủy đơn hàng
    cancel: async (id) => {
        const response = await orderApi.put(`/orders/${id}/cancel`);
        return response.data;
    },

    // Xóa đơn hàng
    delete: async (id) => {
        await orderApi.delete(`/orders/${id}`);
    },

    // Lấy chi tiết đơn hàng kèm danh sách món ăn
    getDetail: async (id) => {
        const response = await orderApi.get(`/orders/${id}/detail`);
        return response.data;
    },
};
