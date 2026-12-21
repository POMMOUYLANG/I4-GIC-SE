package edu.itc.library.web;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record BorrowRequest(
        @NotNull Long memberId,
        @NotEmpty List<@NotBlank String> barcodes) { }
