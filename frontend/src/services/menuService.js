
import { menuApi } from "./api";

// Các hàm gọi API của Menu Service
export const menuService = {

    // Lấy danh sách tất cả món ăn
    getAll: async () => {
        const response = await menuApi.get("/menu-items");
        return response.data;
    },

    // Lấy thông tin một món ăn theo ID
    getById: async (id) => {
        const response = await menuApi.get(`/menu-items/${id}`);
        return response.data;
    }
};
