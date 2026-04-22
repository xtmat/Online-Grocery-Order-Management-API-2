package com.onlinegrocery.ordermanagement.Dto;

import java.util.List;
import lombok.Data;

@Data
public class OrderRequest {
    private Long customerId;
    private List<Long> groceryItemIds;
}
