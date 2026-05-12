package com.re.ss13.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//Tại sao Hibernate bắt buộc phải có @Id? Cách cấu hình để tên bảng trong DB khác với tên Class trong Java?
// @Id là để định danh bảng tức là để gắn cho 1 cái thuộc tính là khoá chính
// Nếu ko có cấu hình @Table thì db sẽ tự lấy tên class trong java. Tương tự với @Column
@Entity
@Table(name = "medicines")
public class Medicine {
    @Id
    private Long id;
    private String name;
    private String unit;
}
