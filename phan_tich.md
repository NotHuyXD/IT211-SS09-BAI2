# PHÂN TÍCH BÀI 2 - PHÂN LOẠI LOG LEVELS

## 1. Vấn đề hiện tại

Hệ thống đang dùng `logger.info()` cho mọi tình huống, bao gồm cả thành công, lỗi người dùng và lỗi hệ thống.

Điều này khiến file log bị rối, khó lọc lỗi quan trọng. Khi xảy ra sự cố thật trên Production, đội phát triển khó biết đâu là lỗi cần xử lý gấp.

## 2. Phân loại log level đúng

### Trường hợp 1: Áp dụng mã giảm giá thành công

Nên dùng:

```java
logger.info(...)

Lý do: Đây là hành vi bình thường của hệ thống, không phải lỗi.

Ví dụ:

logger.info("Áp dụng mã giảm giá thành công cho user: {}", userId);
Trường hợp 2: Người dùng nhập mã sai hoặc mã hết hạn

Nên dùng:

logger.warn(...)

Lý do: Đây là lỗi nghiệp vụ hoặc lỗi do người dùng nhập sai. Hệ thống vẫn hoạt động bình thường, không cần báo động khẩn cấp như lỗi server.

Ví dụ:

logger.warn("Mã giảm giá đã hết hạn hoặc không hợp lệ: {}", code);
Trường hợp 3: Lỗi logic hệ thống hoặc lỗi database

Nên dùng:

logger.error(...)

Lý do: Đây là lỗi nghiêm trọng ở phía hệ thống, có thể ảnh hưởng đến chức năng và cần lập trình viên kiểm tra.

Ví dụ:

logger.error("Lỗi mất kết nối DB khi kiểm tra mã giảm giá: {}", code);
3. Kết luận

Cách phân loại đúng:

Thành công: INFO
Lỗi nghiệp vụ do người dùng nhập sai hoặc mã hết hạn: WARN
Lỗi hệ thống, lỗi database, lỗi logic nghiêm trọng: ERROR

Việc phân loại đúng log level giúp hệ thống dễ giám sát, dễ lọc lỗi và dễ bảo trì hơn trên môi trường Production.


---

# 2. Code `DemoService.java` sau khi sửa

```java
package com.example.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class DemoService {

    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    public void applyDiscount(String userId, String code) {
        if ("VIP".equals(code)) {

            // Thành công -> INFO
            logger.info("Áp dụng mã giảm giá thành công cho user: {}", userId);

        } else if ("EXPIRED".equals(code)) {

            // Người dùng nhập mã hết hạn -> WARN
            logger.warn("Mã giảm giá đã hết hạn. userId={}, code={}", userId, code);

        } else {

            // Lỗi hệ thống/database -> ERROR
            logger.error("Lỗi mất kết nối DB khi kiểm tra mã giảm giá. userId={}, code={}", userId, code);
        }
    }
}
3. Giải thích ngắn gọn
INFO

Dùng cho hoạt động bình thường của hệ thống.

logger.info("Áp dụng mã giảm giá thành công cho user: {}", userId);

Ví dụ: user dùng mã VIP thành công.

WARN

Dùng cho tình huống bất thường nhưng chưa làm hệ thống chết.

logger.warn("Mã giảm giá đã hết hạn. userId={}, code={}", userId, code);

Ví dụ: user nhập mã hết hạn hoặc mã không còn hiệu lực.

ERROR

Dùng cho lỗi nghiêm trọng từ hệ thống.

logger.error("Lỗi mất kết nối DB khi kiểm tra mã giảm giá. userId={}, code={}", userId, code);

Ví dụ: lỗi database, lỗi logic, lỗi server.

4. Kết quả log mong đợi
Khi mã đúng
INFO  DemoService - Áp dụng mã giảm giá thành công cho user: U001
Khi mã hết hạn
WARN  DemoService - Mã giảm giá đã hết hạn. userId=U001, code=EXPIRED
Khi lỗi hệ thống/database
ERROR DemoService - Lỗi mất kết nối DB khi kiểm tra mã giảm giá. userId=U001, code=ABC
5. Kết luận

Sau khi sửa, hệ thống không còn dùng logger.info() cho mọi trường hợp.
Log được phân loại rõ ràng:

INFO  → Thành công
WARN  → Lỗi nghiệp vụ / người dùng nhập sai
ERROR → Lỗi hệ thống / database