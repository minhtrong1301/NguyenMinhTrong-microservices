
import { menuApi } from "./api";

// Các hàm giao tiếp với Menu Service
export const menuService = {
    // Lấy toàn bộ danh sách món ăn
    getAll: async () => {
        const response = await menuApi.get("/menu-items");
        return response.data;
    },

    // Lấy thông tin chi tiết một món ăn theo ID
    getById: async (id) => {
        const response = await menuApi.get(`/menu-items/${id}`);
        return response.data;
    },

    // Lấy danh sách danh mục món ăn
    getAllCategories: async () => {
        const response = await menuApi.get("/categories");
        return response.data;
    },

    // Thêm món ăn mới
    create: async (data) => {
        const response = await menuApi.post("/menu-items", data);
        return response.data;
    },

    // Cập nhật thông tin món ăn
    update: async (id, data) => {
        const response = await menuApi.put(`/menu-items/${id}`, data);
        return response.data;
    },

    // Xóa món ăn theo ID
    delete: async (id) => {
        await menuApi.delete(`/menu-items/${id}`);
    },

    // Lấy thông tin danh mục theo ID
    getCategoryById: async (id) => {
        const response = await menuApi.get(`/categories/${id}`);
        return response.data;
    },

    // Thêm danh mục mới
    createCategory: async (data) => {
        const response = await menuApi.post("/categories", data);
        return response.data;
    },

    // Cập nhật danh mục
    updateCategory: async (id, data) => {
        const response = await menuApi.put(`/categories/${id}`, data);
        return response.data;
    },

    // Xóa danh mục
    deleteCategory: async (id) => {
        await menuApi.delete(`/categories/${id}`);
    }

};
