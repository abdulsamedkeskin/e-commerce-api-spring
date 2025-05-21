package com.sametkeskin.ecommerceapi.dto;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DetailsDto {
    private UUID detailId;
    private String detailName;
    private String detailValue;
}
