/**
 * @author Jesus Rodriguez Cobo
 * @version 1.0
 *
 */


public class GestorEnvios {

    public static final double COSTE_URGENTE = 15.0;
    public static final double COSTE_ESTANDAR = 8.0;
    public static final double COSTE_ECONOMICO = 4.0;
    public static final double DESCUENTO = 100.0;

    // Variable sin uso ni sentido (Detectar con el analizador estático)
    //Para renombrar los nombres de las variables he usado la combinacion de teclas de shift mas f6
    public double calcularCoste(double pesoKg, int tipoEnvio, double descuentoFidelidad) {
        double costeFinal = tarifaBase(pesoKg, tipoEnvio);

        // Lógica de Descuento: Si supera los 100€ de coste base, se aplica el descuento por fidelidad
        return bonificacion(descuentoFidelidad, costeFinal);
    }

    /**
     * Este metodo lo que hace es segun el tipo de envio que solicites te lo multiplicara mas o menos por el peso
     * @param pesoKg
     * @param tipoEnvio
     * @return
     */
    private static double tarifaBase(double pesoKg, int tipoEnvio) {
        double costeFinal = 0.0;
        //Para extraer las constantes he usado la combinacion de teclas de control+al+c
        // Lógica de Tarifas por Tipo de Envío: 1 (Urgente), 2 (Estándar), 3 (Económico)
        if (tipoEnvio == 1) {
            costeFinal = pesoKg * COSTE_URGENTE;
        } else if (tipoEnvio == 2) {
            costeFinal = pesoKg * COSTE_ESTANDAR;
        } else if (tipoEnvio == 3) {
            costeFinal = pesoKg * COSTE_ECONOMICO;
        }
        return costeFinal;
    }

    /**
     * Este metodo te aplica un descuento al coste final en el caso de que seas un cliente habitual en la tienda
     * @param descuentoFidelidad
     * @param costeFinal
     * @return
     */

    private static double bonificacion(double descuentoFidelidad, double costeFinal) {
        if (costeFinal > DESCUENTO) {
            costeFinal = costeFinal - descuentoFidelidad;
        }

        System.out.println("DEBUG: Proceso de cálculo finalizado.");
        return costeFinal;
    }
}