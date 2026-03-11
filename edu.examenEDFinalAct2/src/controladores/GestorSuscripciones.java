package controladores;

public class GestorSuscripciones {

    /**
     * Calcula el costo total de una suscripción.
     * REGLAS:
     * 1. Plan "basico": 10 euros al mes. Plan "premium": 15 euros al mes.
     * 2. Descuento anual: Si se contratan 12 o más meses, se aplica un 10% de descuento al total.
     * 3. Código promocional: Si tienePromo es true, se restan 20 euros al total final.
     * 4. El costo final a cobrar NUNCA puede ser negativo (el mínimo es 0.0).
     */
    public double calcularCosto(String plan, int meses, boolean tienePromo) {
        double costoMes = 10.0;
        
        if (plan == "premium") {
            costoMes = 15.0;
        }

        double total = costoMes * meses;
        
        if (meses >= 12) {
            total = total - (total * 0.10);
        }

        if (tienePromo) {
            total -= 20.0;
        }

        return total;
    }

    /**
     * Determina si un usuario tiene acceso a un estreno exclusivo.
     * REGLAS:
     * 1. Los usuarios con plan "premium" siempre pueden ver los estrenos.
     * 2. Los usuarios con plan "basico" solo pueden verlo si llevan 30 o más días suscritos.
     */
    public boolean puedeVerEstreno(String plan, int diasSuscrito) {
        if (plan=="premium") {
            return true;
        }

        if (plan=="basico" && diasSuscrito > 30) {
            return true;
        }

        return false;
    }

    /**
     * Gestiona la solicitud de cambio de plan del usuario.
     * REGLAS:
     * 1. Si el usuario tiene deudas (saldoPendiente > 0), NO puede hacer ningún cambio (retorna false).
     * 2. Se permite mejorar el plan (Upgrade): de "basico" a "premium" (retorna true).
     * 3. NO se permite rebajar el plan (Downgrade): de "premium" a "basico" (retorna false).
     * 4. Si el plan actual y el nuevo son el mismo, no hay cambio (retorna false).
     */
    public boolean cambiarPlan(String planActual, String nuevoPlan, double saldoPendiente) {
        
        if (planActual=="basico" && nuevoPlan=="premium") {
            return true;
        }

        if (saldoPendiente > 0) {
            return false;
        }

        if (planActual=="premium" && nuevoPlan=="basico") {
            return true;
        }

        return false;
    }
}
