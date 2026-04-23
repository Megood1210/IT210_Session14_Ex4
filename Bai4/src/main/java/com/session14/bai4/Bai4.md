Phần 1 
*I/O
-Input
+productId
+quantity
+userId
+action:checkout (giữ hàng), payment success, timeout / cancel
-Output 
+Nếu checkout:Tạo đơn hàng trạng thái PENDING, trừ stock tạm thời (reserved)
+Nếu thanh toán thành công:CONFIRMED, trừ kho vĩnh viễn
+Nếu timeout:CANCELLED, hoàn kho
*Giải pháp 1: Transaction, trạng thái đơn hàng
-Ý tưởng
+Không trừ thẳng stock
+Tạo order với trạng thái:PENDING → CONFIRMED → CANCELLED
-Flow
+Checkout:begin transaction, check stock, giảm stock , tạo order PENDING + timestamp, commit
+Payment success:update → CONFIRMED
+Timeout:update → CANCELLED + hoàn kho
-Vấn đề: Không có cơ chế tự động timeout nên phải kết hợp job

*Giải pháp 2: Scheduled Task (quét đơn hết hạn)
-Ý tưởng
+Khi checkout thì lưu expiredAt
+Chạy job mỗi phút:SELECT orders WHERE status = PENDING AND expired_at < now() để hoàn kho
-Flow
+Checkout:tạo order PENDING, expiredAt = now + 15 phút
+Scheduler:tìm order hết hạn, rollback stock

Phần 2
| Tiêu chí         | Giải pháp 1 (Transaction) | Giải pháp 2 (Scheduler)    |
| ---------------- | ------------------------- | -------------------------- |
| Tốc độ           | Nhanh                     | Trung bình (delay do scan) |
| An toàn dữ liệu  | Cao                       | Cao (nếu viết đúng)        |
| Bộ nhớ           | Thấp                      | Trung bình                 |
| Khả năng mở rộng | Trung bình                | Cao                        |
| Bảo trì          | Dễ                        | Trung bình                 |
| Xử lý timeout    | Không                     | Có                         |

Giải pháp phù hợp nhất với bối cảnh thương mại điện tử có lượng truy cập cao: kết hợp cả 2 
giải pháp