package com.kh.final_backend.company;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class CompanyDto {
    private String comToken;
    private String comName;

    //대표자명
    private String repName;

    //사업자번호
    private String bizRegNo;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private String delYn;


    public static CompanyDto from(CompanyEntity entity) {
        CompanyDto dto = new CompanyDto();
        dto.comToken = entity.getComToken();
        dto.comName = entity.getComName();
        dto.bizRegNo = entity.getBizRegNo();
        dto.repName = entity.getRepName();

        dto.createdAt = entity.getCreatedAt();
        dto.updatedAt = entity.getUpdatedAt();

        dto.delYn = entity.getDelYn();

        return dto;
    }
}
