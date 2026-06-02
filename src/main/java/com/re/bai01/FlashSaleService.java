package com.re.bai01;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FlashSaleService {

    // Khởi tạo Logger cho class FlashSaleService
    private static final Logger logger = LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {
        // Sử dụng Placeholders {} để tối ưu hiệu năng nối chuỗi
        logger.info("Đang xử lý mã: {} cho user: {}", code, userId);

        try {
            // ... Giả định logic xử lý Flash Sale ở đây ...

            logger.info("Áp dụng mã giảm giá {} thành công cho user: {}", code, userId);
        } catch (Exception e) {
            // Ghi nhận lỗi kèm theo context (code, userId) và bắt trọn vẹn Stack Trace
            logger.error("Lỗi xảy ra khi áp dụng mã: {} cho user: {}. Chi tiết lỗi: ", code, userId, e);
        }
    }
}