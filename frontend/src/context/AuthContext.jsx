
import { createContext, useContext, useState } from "react";

// Tạo Context để chia sẻ trạng thái đăng nhập
const AuthContext = createContext(null);

// Tạo Provider quản lý đăng nhập
export function AuthProvider({ children }) {
  // Kiểm tra thông tin đăng nhập đã lưu trước đó
  const [user, setUser] = useState(() => {
    const savedUser = localStorage.getItem("cafe_user");
    return savedUser ? JSON.parse(savedUser) : null;
  });

  // Hàm đăng nhập giả lập
  const login = (username, password) => {
    if (username === "admin" && password === "123456") {
      const userData = {
        username: "admin",
        role: "ADMIN",
      };

      setUser(userData);
      localStorage.setItem("cafe_user", JSON.stringify(userData));

      return true;
    }

    return false;
  };

  // Hàm đăng xuất
  const logout = () => {
    setUser(null);
    localStorage.removeItem("cafe_user");
  };

  return (
    <AuthContext.Provider
      value={{
        user,
        login,
        logout,
        isAuthenticated: !!user,
      }}
    >
      {children}
    </AuthContext.Provider>
  );
}

// Hook để các component sử dụng thông tin đăng nhập
export function useAuth() {
  return useContext(AuthContext);
}
