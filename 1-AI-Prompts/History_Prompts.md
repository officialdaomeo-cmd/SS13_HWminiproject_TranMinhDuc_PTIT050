# Nhật ký Prompt Engineering - Đồ án TechNova Shop

Tài liệu này ghi lại toàn bộ quá trình sử dụng AI (ChatGPT/Claude/Gemini) đóng vai trò là Pair-Programmer và System Analyst để hoàn thành đồ án xây dựng hệ thống E-Shop cho TechNova.

---

## GIAI ĐOẠN 1: Phân tích Nghiệp vụ và Viết tài liệu SRS

### 1. Chuẩn hóa Yêu cầu (Requirements Elicitation)
**Mục tiêu:** Bóc tách các Actors, Functional Requirements (FR), và Non-functional Requirements (NFR) từ yêu cầu thô của khách hàng.

**Prompt:**
> "Bạn là một Senior Business Analyst. Khách hàng của tôi là Giám đốc công ty TechNova, muốn xây dựng hệ thống Smart E-Shop. Dưới đây là yêu cầu thô từ khách hàng: 
> 
> *'Tôi muốn một cái hệ thống web để bán hàng. Khách hàng có thể lên đó xem điện thoại, laptop, bỏ vào giỏ hàng rồi thanh toán. Cơ mà trước khi mua họ phải đăng ký tài khoản và đăng nhập nhé. Hệ thống phải bảo mật, không được để lộ thông tin khách. Về phần nhân viên của tôi, họ cần một trang quản trị (Admin). Trong đó, nhân viên kho thì chỉ được thêm, sửa, xóa sản phẩm. Còn quản lý (Manager) thì được xem thống kê doanh thu và cấp quyền cho nhân viên khác. Khách hàng tuyệt đối không được mò vào trang của Admin. Hệ thống sau này dự kiến có hàng chục ngàn người truy cập cùng lúc nên API phải chạy nhanh, cơ sở dữ liệu không được sập.'*
> 
> Dựa vào đoạn trên, hãy bóc tách chi tiết thành:
> 1. Danh sách các Tác nhân (Actors).
> 2. Các yêu cầu chức năng (Functional Requirements - FR).
> 3. Các yêu cầu phi chức năng (Non-functional Requirements - NFR)."

### 2. Thiết kế Sơ đồ (UML Design)
**Mục tiêu:** Sinh mã Mermaid để trực quan hóa Use Case và Entity-Relationship Diagram (ERD).

**Prompt:**
> "Dựa trên các Actors và Yêu cầu chức năng vừa phân tích, hãy viết mã code Mermaid để vẽ:
> 1. **Sơ đồ Use Case tổng quan** thể hiện các chức năng của Customer, Staff, và Manager.
> 2. **Sơ đồ Thực thể Liên kết (ERD)** bao gồm các bảng cốt lõi: `Users`, `Roles`, `Products`, `Orders`, `Order_Items`. Đảm bảo chuẩn hóa các mối quan hệ 1-N và N-N hợp lý, chỉ dùng cú pháp Mermaid chuẩn (erDiagram)."

### 3. Lập tài liệu Đặc tả (SRS Creation)
**Mục tiêu:** Tổng hợp thành tài liệu phần mềm chuẩn IEEE.

**Prompt:**
> "Sử dụng tất cả các thông tin đã phân tích (FR, NFR, Actors) và hai sơ đồ Mermaid vừa tạo, hãy tổng hợp lại thành một tài liệu Software Requirements Specification (SRS) theo chuẩn IEEE. Tài liệu cần có các mục chính: 1. Introduction (Purpose, Scope), 2. Overall Description, 3. Specific Requirements. Trình bày bằng Markdown rõ ràng, chuyên nghiệp."

---

## GIAI ĐOẠN 2: Phát triển Backend API bằng Spring Boot

### 4. Khởi tạo và Thiết kế Database (JPA/Hibernate)
**Mục tiêu:** Sinh Entity Classes và xử lý bài toán N+1 Query.

**Prompt:**
> "Tôi đang code Spring Boot 3 và Java 17. Hãy sinh mã code cho các class Entity tương ứng với ERD (Users, Roles, Products, Orders, OrderItems). 
> **Yêu cầu kỹ thuật BẮT BUỘC:** 
> 1. Dùng Lombok để giảm boilerplate. 
> 2. Thiết lập quan hệ (OneToMany, ManyToOne, ManyToMany) với `FetchType.LAZY` để tối ưu.
> 3. Cung cấp các Interface Repository (Spring Data JPA) tương ứng. Đặc biệt, tại UserRepository và OrderRepository, hãy dùng `@EntityGraph` để xử lý triệt để bài toán N+1 Query khi load User kèm Roles, và load Order kèm OrderItems."

### 5. Xây dựng luồng Bảo mật (Security & RBAC)
**Mục tiêu:** Cấu hình Spring Security 6 với JWT và xử lý lỗi Authorization.

**Prompt:**
> "Bây giờ, hãy viết code cấu hình Spring Security 6 và JWT cho dự án.
> 1. Triển khai JWT Generation và Validation (`JwtUtils` và `JwtAuthenticationFilter`). 
> 2. Cấu hình RBAC trong `SecurityFilterChain`:
>    - API `/api/v1/public/**`: Cho phép tất cả.
>    - API `/api/v1/admin/products/**`: Yêu cầu quyền STAFF hoặc MANAGER.
>    - API `/api/v1/admin/users/**`: Yêu cầu quyền MANAGER.
> 3. Cấu hình Custom Exception để khi xảy ra lỗi 401 (Unauthorized) hoặc 403 (Forbidden), hệ thống không trả về HTML mặc định của Spring mà phải trả về JSON format (có errorCode, message)."

### 6. Phát triển Core Business Logic & Validation
**Mục tiêu:** Hoàn thiện Controller, Service, DTO với Data Validation.

**Prompt:**
> "Viết code cho luồng quản lý Product (DTO, Service, Controller).
> Yêu cầu:
> 1. Tạo `ProductRequestDTO` để nhận data từ client. Bắt buộc có Data Validation bằng `jakarta.validation` (vd: Tên sản phẩm `@NotBlank`, Giá tiền `@Positive`).
> 2. Service interface và implementation xử lý logic Create/Update.
> 3. RestController định nghĩa các endpoint và xử lý bắt lỗi Validation thông qua `@RestControllerAdvice` (trả về lỗi Bad Request dạng JSON). Code không được để lộ logic nghiệp vụ ra Controller."
