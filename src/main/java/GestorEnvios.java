public class GestorEnvios {

    // Variable sin uso ni sentido (Detectar con el analizador estático)
    private String de_paso = "temporal";

    public double calcularCoste(double p, int e, double d) {
        double r = 0.0;

        // Lógica de Tarifas por Tipo de Envío: 1 (Urgente), 2 (Estándar), 3 (Económico)
        if (e == 1) {
            r = p * 15.0;
        } else if (e == 2) {
            r = p * 8.0;
        } else if (e == 3) {
            r = p * 4.0;
        }

        // Lógica de Descuento: Si supera los 100€ de coste base, se aplica el descuento por fidelidad
        if (r > 100.0) {
            r = r - d;
        }

        System.out.println("DEBUG: Proceso de cálculo finalizado.");
        return r;
    }
}