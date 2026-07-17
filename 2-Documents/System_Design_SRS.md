# Tài Liệu Đặc Tả Yêu Cầu Phần Mềm (SRS)
**Dự án:** Smart E-Shop "TechNova"
**Phiên bản:** 1.0

---

## 1. Introduction (Giới thiệu)

### 1.1 Purpose (Mục đích)
Tài liệu này cung cấp mô tả chi tiết về các yêu cầu phần mềm cho hệ thống "Smart E-Shop" của công ty bán lẻ thiết bị điện tử TechNova. Hệ thống nhằm mục đích số hóa quy trình bán hàng, chuyển đổi từ quản lý sổ sách/Excel sang nền tảng web trực tuyến.

### 1.2 Scope (Phạm vi)
Hệ thống sẽ cung cấp một nền tảng Web E-Commerce bao gồm:
- **Client-facing (Dành cho khách hàng):** Đăng ký/đăng nhập, xem sản phẩm, quản lý giỏ hàng, và đặt hàng thanh toán.
- **Admin-facing (Dành cho nhân viên):** Quản lý kho hàng (thêm, sửa, xóa sản phẩm), xem thống kê doanh thu, và phân quyền quản trị (RBAC).

---

## 2. Overall Description (Mô tả tổng quan)

### 2.1 Các tác nhân (Actors)
1. **Customer (Khách hàng):** Người dùng hệ thống để tìm kiếm và mua thiết bị điện tử. Phải đăng nhập để mua hàng.
2. **Staff (Nhân viên kho):** Nhân viên nội bộ có quyền quản lý danh mục và thông tin sản phẩm (CRUD sản phẩm).
3. **Manager (Quản lý):** Người quản trị cấp cao, có toàn quyền trên hệ thống bao gồm xem thống kê và cấp quyền cho Staff.

### 2.2 Sơ đồ Use Case (Use Case Diagram)

```mermaid
usecaseDiagram
    actor Customer as "Customer"
    actor Staff as "Warehouse Staff"
    actor Manager as "Manager"

    package "Smart E-Shop System" {
        usecase "View Products" as UC1
        usecase "Register Account" as UC2
        usecase "Login" as UC3
        usecase "Manage Cart" as UC4
        usecase "Checkout/Payment" as UC5
        
        usecase "Manage Products (CRUD)" as UC6
        usecase "View Revenue Stats" as UC7
        usecase "Manage Roles/Users" as UC8
    }

    Customer --> UC1
    Customer --> UC2
    Customer --> UC3
    Customer --> UC4
    Customer --> UC5
    
    UC4 ..> UC3 : <<include>>
    UC5 ..> UC3 : <<include>>

    Staff --> UC3
    Staff --> UC6

    Manager --> UC3
    Manager --> UC6
    Manager --> UC7
    Manager --> UC8
```

---

## 3. Specific Requirements (Yêu cầu chi tiết)

### 3.1 Functional Requirements (Yêu cầu chức năng)

**FR1: Quản lý Tài khoản & Xác thực (Authentication)**
- Hệ thống cho phép Khách hàng đăng ký tài khoản mới.
- Hệ thống hỗ trợ đăng nhập sử dụng JWT (JSON Web Token) để cấp quyền truy cập.

**FR2: Quản lý Sản phẩm (Product Management)**
- Khách hàng có thể xem danh sách sản phẩm.
- Staff và Manager có thể Thêm mới, Sửa, Xóa thông tin sản phẩm (Admin Panel).

**FR3: Quản lý Đơn hàng (Order & Cart)**
- Khách hàng có thể thêm sản phẩm vào giỏ hàng và tiến hành đặt hàng (Checkout).

**FR4: Quản lý Hệ thống & Phân quyền (Authorization)**
- Manager có thể thay đổi/cấp quyền (Role) cho các nhân viên khác.
- Manager có thể xem thống kê doanh thu bán hàng.

### 3.2 Non-Functional Requirements (Yêu cầu phi chức năng)

- **Performance (Hiệu năng):** Hệ thống có khả năng chịu tải hàng chục ngàn người truy cập cùng lúc. API phản hồi dưới 500ms. Cơ sở dữ liệu phải được tối ưu (xử lý N+1 Query).
- **Security (Bảo mật):** 
  - Mật khẩu phải được mã hóa (BCrypt) trước khi lưu.
  - Phân quyền chặt chẽ: Khách hàng không thể truy cập API `/admin`. Lỗi phân quyền trả về chuẩn JSON (401/403).
- **Reliability (Độ tin cậy):** Đảm bảo tính toàn vẹn dữ liệu, không sập DB dưới tải cao.

---

## 4. Database Design (Thiết kế Cơ sở dữ liệu)

### 4.1 Sơ đồ Thực thể Liên kết (ERD)

```mermaid
erDiagram
    USERS {
        Long id PK
        String username
        String password
        String email
    }
    
    ROLES {
        Long id PK
        String name
    }
    
    USER_ROLES {
        Long user_id FK
        Long role_id FK
    }
    
    PRODUCTS {
        Long id PK
        String name
        Double price
        Integer stock_quantity
    }
    
    ORDERS {
        Long id PK
        Long user_id FK
        Double total_amount
        String status
        DateTime created_at
    }
    
    ORDER_ITEMS {
        Long id PK
        Long order_id FK
        Long product_id FK
        Integer quantity
        Double price
    }

    USERS ||--o{ USER_ROLES : has
    ROLES ||--o{ USER_ROLES : assigned_to
    
    USERS ||--o{ ORDERS : places
    ORDERS ||--|{ ORDER_ITEMS : contains
    PRODUCTS ||--o{ ORDER_ITEMS : included_in
```
