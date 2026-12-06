package com.courthub;

public class User extends Person {
    private String studentId;

    public User(String studentId, String name) {
        super(name);
        if (studentId == null || studentId.isBlank()) {
            throw new BookingException("学号不能为空");
        }
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    @Override
    public String toString() {
        return "User{" +
                "studentId='" + studentId + '\'' +
                ", name='" + getName() + '\'' +
                '}';
    }
    @Override
    public String getRole() {
        return "STUDENT";
    }
}

