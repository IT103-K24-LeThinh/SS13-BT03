package com.re.ss13.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class PrescriptionDetail {
    @Id
    private Long id;
    private Long prescriptionId;
}
