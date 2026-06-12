package vallegrande.edu.pe.sistemalogin.controller;

import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.view.JasperViewer;
import vallegrande.edu.pe.sistemalogin.config.Conexion;

import java.io.File;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;

public class ReporteController {

    private static final String JRXML_PATH = "/reportes/ProductoReporte.jrxml";

    /**
     * Compila el .jrxml, llena el reporte con datos de MySQL
     * y abre el JasperViewer integrado.
     */
    public void verReporte() {
        try (Connection con = Conexion.getConexion()) {
            JasperPrint print = generarPrint(con);
            if (print != null) {
                JasperViewer.viewReport(print, false);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error al generar reporte: " + e.getMessage(), e);
        }
    }

    /**
     * Exporta el reporte a un archivo PDF en la ruta indicada.
     *
     * @param destino ruta completa del archivo PDF a generar
     */
    public void exportarPDF(String destino) {
        try (Connection con = Conexion.getConexion()) {
            JasperPrint print = generarPrint(con);
            if (print == null) return;

            JRPdfExporter exporter = new JRPdfExporter();
            exporter.setExporterInput(new SimpleExporterInput(print));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(new File(destino)));
            exporter.exportReport();
        } catch (Exception e) {
            throw new RuntimeException("Error al exportar PDF: " + e.getMessage(), e);
        }
    }

    // ─── Helper ──────────────────────────────────────────────────────────────────
    private JasperPrint generarPrint(Connection con) throws JRException {
        InputStream stream = getClass().getResourceAsStream(JRXML_PATH);
        if (stream == null) {
            throw new RuntimeException("No se encontró el archivo: " + JRXML_PATH);
        }
        JasperReport jasperReport = JasperCompileManager.compileReport(stream);
        Map<String, Object> params = new HashMap<>();
        params.put("REPORT_TITLE", "Reporte de Productos - ValleTech");
        return JasperFillManager.fillReport(jasperReport, params, con);
    }
}
