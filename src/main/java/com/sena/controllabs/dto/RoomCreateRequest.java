package com.sena.controllabs.dto;

public record RoomCreateRequest(
    String code,
    String name,
    String totalPcs,
    String locationBlock
) {

}
