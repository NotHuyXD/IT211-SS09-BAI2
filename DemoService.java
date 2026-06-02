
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