package com.sistema.gestao.loja.bs.reports;

import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Utilitários compartilhados pelas classes de relatório.
 */
class ReportUtils {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private ReportUtils() {
    }

    /**
     * Sale.getSaledAt() vem como String "dd/MM/yyyy" (é assim que
     * VendaResponse.toSale() formata). Os relatórios .jrxml esperam
     * java.sql.Date nesse campo, então convertemos aqui.
     */
    static Date parseSaledAt(String saledAt) {
        if (saledAt == null || saledAt.isBlank()) {
            return null;
        }
        try {
            LocalDate localDate = LocalDate.parse(saledAt, FORMATTER);
            return Date.valueOf(localDate);
        } catch (Exception e) {
            return null;
        }
    }
}
