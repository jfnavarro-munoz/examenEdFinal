package controladores;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
/**
 * @author JFN
 */
class GestorSuscripcionesTest {

    GestorSuscripciones gestor;
    //ejecuta antes de cada test y crea gestor

    @BeforeEach
    void preparacion() {
        gestor = new GestorSuscripciones();
    }

    //calcular costo

    // test que comprueba el costo de plan básico 
    @Test
    void testCalcularCostoBasicoSimple() {
        double resultado = gestor.calcularCosto("basico", 1, false);
        assertEquals(10.0, resultado);
    }

    //test para comprobar el costro de plan premium 
    @Test
    void testCalcularCostoPremiumSimple() {
        double resultado = gestor.calcularCosto("premium", 1, false);
        assertEquals(15.0, resultado);
    }

    //test descuento anual plan basico
    @Test
    void testCalcularCostoBasicoAnual() {
        double resultado = gestor.calcularCosto("basico", 12, false);
        assertEquals(108.0, resultado); 
    }

    //test descuento anual plan premium

    @Test
    void testCalcularCostoPremiumAnual() {
        double resultado = gestor.calcularCosto("premium", 12, false);
        assertEquals(162.0, resultado); 
    }

    // test que comprueba codigo promocional
    @Test
    void testCalcularCostoPromo() {
        double resultado = gestor.calcularCosto("basico", 1, true);
        assertEquals(0.0, resultado);
    }

    //test con descuento anual mas codigo promocional
    @Test
    void testCalcularCostoAnualPromo() {
        double resultado = gestor.calcularCosto("premium", 12, true);
        assertEquals(142.0, resultado);
    }

    //ver estreno

    // test  usuario premium siempre puede ver estrenos
    @Test
    void testVerEstrenoPremium() {
        assertTrue(gestor.puedeVerEstreno("premium", 0));
        assertTrue(gestor.puedeVerEstreno("premium", 10));
    }

    // test que comprueba que un usuario básico con menos de 30 días no puede ver estrenos
    @Test
    void testVerEstrenoBasicoMenos30Dias() {
        assertFalse(gestor.puedeVerEstreno("basico", 20));
    }

    // test que comprueba que un usuario básico con 30 o más dias puede ver estrenos
    @Test
    void testVerEstrenoBasico30Dias() {
        assertTrue(gestor.puedeVerEstreno("basico", 31));
    }

    //cambiar plan

    // test no se puede cambiar de plan si hay saldo pendiente
    @Test
    void testCambiarPlanConSaldoPendiente() {
        assertFalse(gestor.cambiarPlan("basico", "premium", 5.0));
        assertFalse(gestor.cambiarPlan("premium", "basico", 10.0));
    }

    // test que comprueba upgrade de básico a premium sin saldo pendiente
    @Test
    void testUpgradeBasicoAPremium() {
        assertTrue(gestor.cambiarPlan("basico", "premium", 0.0));
    }

    // test que comprueba que no se permite downgrade de premium a básico
    @Test
    void testDowngradePremiumABasico() {
        assertFalse(gestor.cambiarPlan("premium", "basico", 0.0));
    }

    // test no hay cambio si el plan actual y el nuevo son iguales
    @Test
    void testCambioMismoPlan() {
        assertFalse(gestor.cambiarPlan("basico", "basico", 0.0));
        assertFalse(gestor.cambiarPlan("premium", "premium", 0.0));
    }

}