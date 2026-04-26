Phần A: Phân tích & Đề xuất (Đa giải pháp)
1. Phân tích Input/Output (I/O)
Input: categoryName (String), discountPercentage (Double).
Output: Thông báo kết quả

2. Đề xuất 2 giải pháp Spring Data JPA
Giải pháp 1: Duyệt Entity trên RAM
Cơ chế: Lấy tất cả 50.000 bản ghi lên RAM -> Chạy vòng lặp setPrice() -> Spring tự động cập nhật khi kết thúc Transaction hoặc gọi saveAll().

Giải pháp 2: Thực thi trực tiếp tại Database (@Modifying + @Query)
Cơ chế: Gửi duy nhất 1 câu lệnh UPDATE products SET price = ... WHERE ... xuống Database. Database tự thực hiện tính toán và thay đổi dữ liệu.

Phần B: So sánh và Lựa chọn
Tiêu tốn RAM
Giải pháp 1: Phải chứa 50.000 Object trên bộ nhớ. Dễ gây lỗi OutOfMemory.
Giải pháp 2: Rất thấp: Chỉ chứa các tham số truyền vào câu lệnh SQL.

Tốc độ
Giải pháp 1: Chậm: Hibernate sinh ra 50.000 câu lệnh UPDATE riêng lẻ.
Giải pháp 2: Cực nhanh: Chỉ 1 câu lệnh duy nhất xử lý tại chỗ.

Rủi ro dữ liệu
Giải pháp 1: An toàn hơn nếu có Logic nghiệp vụ phức tạp trong Java.
Giải pháp 2: Cần lưu ý làm mới Persistence Context nếu dùng chung phiên làm việc.

-> Giải pháp phù hợp: Giải pháp 2