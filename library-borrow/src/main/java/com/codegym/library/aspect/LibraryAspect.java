package com.codegym.library.aspect;

import com.codegym.library.model.Loan;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

@Aspect
@Component
public class LibraryAspect {

    private static final Logger log = LoggerFactory.getLogger(LibraryAspect.class);
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    // Đếm số lượt ghé thăm thư viện
    private final AtomicInteger visitCount = new AtomicInteger();

    // ===== 1. Ghi log mọi hành động làm thay đổi trạng thái sách (chỉ khi thực hiện thành công) =====
    @AfterReturning(
            pointcut = "execution(* com.codegym.library.service.IBookService.borrow(..))",
            returning = "loan")
    public void logBorrow(Loan loan) {
        log.info("[THAY ĐỔI TRẠNG THÁI] MƯỢN sách \"{}\" | mã mượn = {} | số lượng còn lại = {} | thời gian = {}",
                loan.getBookTitle(), loan.getCode(), loan.getRemainingQuantity(), now());
    }

    @AfterReturning(
            pointcut = "execution(* com.codegym.library.service.IBookService.returnBook(..))",
            returning = "loan")
    public void logReturn(Loan loan) {
        log.info("[THAY ĐỔI TRẠNG THÁI] TRẢ sách \"{}\" | mã mượn = {} | số lượng còn lại = {} | thời gian = {}",
                loan.getBookTitle(), loan.getCode(), loan.getRemainingQuantity(), now());
    }

    // ===== 2. Ghi log số lượt ghé thăm thư viện: mỗi thao tác của người dùng (@Before) =====
    @Before("execution(* com.codegym.library.controller.LibraryController.*(..))")
    public void countVisit(JoinPoint joinPoint) {
        int count = visitCount.incrementAndGet();
        log.info("[LƯỢT GHÉ THĂM] Tổng số lượt ghé thăm thư viện: {} (thao tác: {})",
                count, joinPoint.getSignature().getName());
    }

    private String now() {
        return LocalDateTime.now().format(FORMATTER);
    }
}
