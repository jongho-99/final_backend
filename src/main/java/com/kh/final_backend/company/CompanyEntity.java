package com.kh.final_backend.company;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Table(name="COMPANY")
@Getter
public class CompanyEntity {

    @Id
    private String comToken;
    private String comName;

    //대표자명
    private String repName;

    //사업자번호
    private String bizRegNo;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private String delYn;

    public CompanyEntity() {

        delYn = "N";
        createdAt = LocalDateTime.now();
    }

    public static CompanyEntity from(CompanyDto dto) {

        CompanyEntity entity = new CompanyEntity();
        entity.comToken = dto.getComToken();
        entity.comName = dto.getComName();
        entity.bizRegNo = dto.getBizRegNo();
        entity.repName = dto.getRepName();

        return entity;
    }
}
