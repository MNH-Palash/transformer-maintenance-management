package com.palash.tmlm.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Transformer(
        long id, String assetCode, String location, BigDecimal capacityKva,
        String manufacturer, LocalDate installationDate, String status) {}
