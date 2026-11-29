package com.courthub;

public class BookingException extends RuntimeException {
    public BookingException(String message) {
        super(message); // 把报错提示交给父类保存，后面靠 e.getMessage() 取出来
    }
}