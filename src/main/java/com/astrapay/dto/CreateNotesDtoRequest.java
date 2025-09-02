package com.astrapay.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateNotesDtoRequest {
    private String title;
    private String content;
}
