package com.vidsonet_backend.dto.chat;

import lombok.Builder;

@Builder
public record ChatResponse(String message) {
}
