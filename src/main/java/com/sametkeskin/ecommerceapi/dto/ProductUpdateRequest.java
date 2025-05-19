package com.sametkeskin.ecommerceapi.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductUpdateRequest {
    private UUID productId;
    private String productName;
    private String productDescription;
    private Integer productStock;
    private BigDecimal productRating;
    private BigDecimal productPrice;
    private UUID categoryId;
    // TODO
    // private List<DetailsRequest> details;
}
