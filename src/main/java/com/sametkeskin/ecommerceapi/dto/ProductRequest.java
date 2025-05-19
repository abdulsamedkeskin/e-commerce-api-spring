package com.sametkeskin.ecommerceapi.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {
    private String productName;
    private String productDescription;
    private int productStock;
    private BigDecimal productPrice;
    private UUID categoryId;
    private List<DetailsRequest> details;
}
