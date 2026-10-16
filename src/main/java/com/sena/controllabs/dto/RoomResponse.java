package com.sena.controllabs.dto;

import java.time.LocalDateTime;

public record RoomResponse(Long id,
    String code,
    String name,
    String totalPcs,
    String locationBlock,
    String status,
    LocalDateTime createdAt
    
    ) {

}
