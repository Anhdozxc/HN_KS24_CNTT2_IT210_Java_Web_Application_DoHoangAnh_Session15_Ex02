# Báo cáo ngắn - Bài tập 2: Hủy Đơn Hàng Gấp

## 1) Vì sao câu UPDATE ban đầu không tác động DB?
- Trong Spring Data JPA, `@Query` mặc định là câu lệnh đọc dữ liệu (SELECT).
- Khi muốn chạy câu lệnh thay đổi dữ liệu (`UPDATE`, `DELETE`), bắt buộc phải có `@Modifying`.
- Ngoài ra cần transaction để commit xuống DB. Nếu thiếu transaction, lệnh có thể không được ghi nhận.
- Vì vậy code cũ không lỗi biên dịch nhưng không cập nhật thật vào CSDL.

## 2) Cách sửa đúng
Đã bổ sung tại `OrderRepository`:
- `@Modifying(clearAutomatically = true, flushAutomatically = true)`
- `@Transactional`
- Đổi kiểu trả về sang `int` để biết số dòng đã update.

## 3) Xử lý edge case (bẫy dữ liệu)
### Trường hợp `orderId` âm hoặc rỗng
- Service trả về: `orderId không hợp lệ. Vui lòng nhập số dương.`
- Mục tiêu: chặn dữ liệu bẩn ngay từ đầu.

### Trường hợp đơn đã `DELIVERED`
- Service trả về: `Không thể hủy đơn đã giao thành công (DELIVERED).`
- Mục tiêu: đảm bảo đúng nghiệp vụ.
