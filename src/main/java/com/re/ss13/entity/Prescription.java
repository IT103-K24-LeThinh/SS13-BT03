package com.re.ss13.entity;

import jakarta.persistence.*;

import java.util.List;

//Phân tích: Giải thích tại sao thiếu CascadeType.ALL lại gây ra lỗi trên? Tại sao nên dùng FetchType.LAZY cho danh sách chi tiết thuốc?
// Vì lưu 1 entity A và bên trong nó liên kết với entity B persist/save xuống db
// Nên dùng FetchType.LAZY vì khi cần dữ liệu hay gọi dữ liệu chi tiết thuốc thì mới bắt đầu load ra
@Entity
public class Prescription {

    @Id
    private Long id;

    @OneToMany(mappedBy = "precription", fetch = FetchType.LAZY)
    private List<PrescriptionDetail> details;
}

// sơ đồ luồng dữ liệu khi thực hiện lệnh session.save(prescription).
// khi session.save, hibernate kiểm tra entity state (transient -> persistent) -> Persistence Context / First-level Cache đọc annotation @Entity, @Table, @ManyToOne -> Hibernate Mapping nếu có quan hệ -> medicine đã lưu ok, chưa lưu lỗi -> SQL Generator tạo câu INSERT -> Transaction -> Db  
