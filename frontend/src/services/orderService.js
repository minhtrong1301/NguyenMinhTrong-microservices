
import { orderApi } from "./api";

// Các hàm gọi API của Order Service
export const orderService = {

    // Tạo đơn hàng từ danh sách món ăn
    create: async (data) => {
        const response = await orderApi.post("/orders/create", data);
        return response.data;
    }
};
