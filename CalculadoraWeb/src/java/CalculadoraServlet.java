package tu.paquete;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "CalculadoraServlet", urlPatterns = {"/CalculadoraServlet"})
public class CalculadoraServlet extends HttpServlet {

    private static final DecimalFormat DF = new DecimalFormat("#.####");

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Buen estándar: la ruta “GET” muestra el formulario
        response.sendRedirect("calculadora.html");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html; charset=UTF-8");

        String sNum1 = request.getParameter("num1");
        String sNum2 = request.getParameter("num2");
        String opKey = request.getParameter("op");

        String html;

        try {
            // Validación mínima
            if (isBlank(sNum1) || isBlank(sNum2) || isBlank(opKey)) {
                throw new IllegalArgumentException("Faltan datos. Completa todos los campos.");
            }

            double num1 = Double.parseDouble(sNum1.trim());
            double num2 = Double.parseDouble(sNum2.trim());

            Calculadora.Operacion op = Calculadora.Operacion.fromKey(opKey.trim());
            double resultado = Calculadora.operar(num1, num2, op);

            html = paginaResultado(num1, num2, op.getSimbolo(), resultado);

        } catch (NumberFormatException e) {
            html = paginaError("Valores numéricos inválidos. Revisa los campos.");
        } catch (ArithmeticException e) {
            html = paginaError(e.getMessage());
        } catch (IllegalArgumentException e) {
            html = paginaError(e.getMessage());
        } catch (Exception e) {
            html = paginaError("Ocurrió un error inesperado.");
        }

        try (PrintWriter out = response.getWriter()) {
            out.print(html);
        }
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    // ✅ Carga el mismo CSS que el formulario (porque está en Web Pages/)
    private String head(String titulo) {
        return "<!DOCTYPE html><html lang='es'><head>"
                + "<meta charset='UTF-8'>"
                + "<meta name='viewport' content='width=device-width, initial-scale=1.0'>"
                + "<title>" + escape(titulo) + "</title>"
                + "<link rel='stylesheet' href='calculadora.css'>"
                + "</head>";
    }

    private String paginaResultado(double num1, double num2, String simbolo, double resultado) {
        return head("Resultado")
                + "<body>"
                + "<div class='contenedor'>"
                + "<section class='inicio'>"
                + "<h1>Resultado</h1>"
                + "<p>OPERACIÓN REALIZADA</p>"
                + "<div class='card'>"
                + "<div class='resultado'>"
                + "<p><b>Operación:</b> " + DF.format(num1) + " " + escape(simbolo) + " " + DF.format(num2) + "</p>"
                + "<p><b>Resultado:</b> " + DF.format(resultado) + "</p>"
                + "</div>"
                + "<div class='contenedor-botones'>"
                + "<a class='btn btn2' href='calculadora.html'>Volver</a>"
                + "</div>"
                + "</div>"
                + "</section>"
                + "</div>"
                + "</body></html>";
    }

    private String paginaError(String mensaje) {
        return head("Error")
                + "<body>"
                + "<div class='contenedor'>"
                + "<section class='inicio'>"
                + "<h1>Error</h1>"
                + "<p>REVISA LOS DATOS</p>"
                + "<div class='card error'>"
                + "<div class='resultado'>"
                + "<p>" + escape(mensaje) + "</p>"
                + "</div>"
                + "<div class='contenedor-botones'>"
                + "<a class='btn btn2' href='calculadora.html'>Volver</a>"
                + "</div>"
                + "</div>"
                + "</section>"
                + "</div>"
                + "</body></html>";
    }

    // Escapa texto para evitar problemas con caracteres en HTML
    private String escape(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
