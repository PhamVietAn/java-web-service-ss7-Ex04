# 1. So sánh `@RestControllerAdvice` và `@AfterThrowing`

| Tiêu chí | `@RestControllerAdvice` | `@AfterThrowing` |
|---|---|---|
| **Bản chất** | Cơ chế xử lý ngoại lệ tập trung cho tầng Controller/Web API | Advice của Spring AOP, chạy sau khi một method ném exception |
| **Phạm vi hoạt động** | Chủ yếu hoạt động ở tầng Web, bắt lỗi phát sinh khi request đi qua Controller | Có thể áp dụng cho Service, Repository hoặc bất kỳ bean nào theo pointcut |
| **Khả năng đổi HTTP Response** | Rất tốt. Có thể trả về status code, message, body JSON chuẩn | Không phù hợp để đổi response HTTP vì không làm việc trực tiếp với request/response |
| **Khả năng đổi cấu trúc JSON trả về** | Có. Có thể trả JSON dạng: `{"status":404,"message":"Không tìm thấy"}` | Không nên dùng để tạo JSON response |
| **Khả năng ghi log ngầm** | Có thể ghi log, nhưng không phải mục đích chính | Rất phù hợp để ghi log ngầm, audit log, debug log |
| **Mức độ tách biệt nghiệp vụ** | Giúp Controller không phải try-catch nhiều | Giúp Service không bị rác bởi try-catch chỉ để ghi log |
| **Nguy cơ lộ StackTrace ra API** | Kiểm soát tốt nếu chỉ trả message an toàn | Nếu dùng sai mục đích có thể khó kiểm soát response |
| **Vai trò phù hợp** | Xử lý lỗi trả về cho Client | Ghi log nội bộ bí mật |

---

# 2. Lựa chọn giải pháp

| Nhu cầu | Công cụ nên dùng |
|---|---|
| **Trả JSON lỗi chuẩn cho Frontend** | `@RestControllerAdvice` |
| **Ghi log chi tiết lỗi nội bộ ra file** | `@AfterThrowing` |
| **Không để lộ StackTrace ra API** | `@RestControllerAdvice` |
| **Không làm rác tầng Service bằng try-catch** | `@AfterThrowing` |

---

## Kết luận

Nên kết hợp cả hai:

- Dùng `@RestControllerAdvice` ở tầng Web để gom lỗi và trả JSON chuẩn cho Client.
- Dùng `@AfterThrowing` ở tầng Service để ghi log chi tiết lỗi nội bộ.
- Service chỉ cần `throw exception`, không cần `try-catch` lồng nhau.
- Client chỉ nhận thông báo an toàn, không thấy StackTrace.