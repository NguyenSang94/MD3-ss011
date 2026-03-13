package ra.ss11.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.ACCEPTED.INTERNAL_SERVER_ERROR)
    public ApiResponseError handleException(Exception e) {
        log.error("Lỗi hệ thống xảy ra: ", e);
        return new ApiResponseError(
                "Hệ thống đang gặp lỗi, vui lòng thử lại sau",
                500
        );
    }
}
