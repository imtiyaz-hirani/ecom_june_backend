package com.springboot.ecom.dto.response;

import java.util.Date;

public record TokenDto(
        String token,
        Date expiration,
        String role
) {
}
