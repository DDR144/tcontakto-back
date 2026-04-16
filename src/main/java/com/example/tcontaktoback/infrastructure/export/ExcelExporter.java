package com.example.tcontaktoback.infrastructure.export;

import com.example.tcontaktoback.infrastructure.persistence.entity.PrestamoEntity;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

@Component
public class ExcelExporter {

    public byte[] exportarPrestamos(List<PrestamoEntity> prestamos) throws IOException {
        try (Workbook workbook = new XSSFWorkbook();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            Sheet sheet = workbook.createSheet("Reporte de Ventas");

            // Estilo encabezado
            CellStyle headerStyle = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            headerStyle.setFont(font);
            headerStyle.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            // Encabezados
            String[] headers = {"ID", "Cliente", "DNI", "Ejecutivo", "Banco",
                    "Monto", "Estado", "Fecha"};
            Row headerRow = sheet.createRow(0);
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            // Datos
            int rowIdx = 1;
            for (PrestamoEntity p : prestamos) {
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(p.getId());
                row.createCell(1).setCellValue(p.getCliente().getNombre());
                row.createCell(2).setCellValue(p.getCliente().getDni());
                row.createCell(3).setCellValue(p.getUsuario().getNombre());
                row.createCell(4).setCellValue(p.getBanco());
                row.createCell(5).setCellValue(p.getMonto().doubleValue());
                row.createCell(6).setCellValue(p.getEstado().name());
                row.createCell(7).setCellValue(p.getFechaRegistro().toString());
            }

            // Auto-ancho de columnas
            for (int i = 0; i < headers.length; i++) sheet.autoSizeColumn(i);

            workbook.write(out);
            return out.toByteArray();
        }
    }
}
