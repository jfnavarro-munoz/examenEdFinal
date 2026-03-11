package controladores;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
/**
 * @author JFN
 */

class GestorBibliotecaTest {

    GestorBiblioteca gestor;

  //ejecuta antes de cada test y lo crea con 5 libros
    
    @BeforeEach
    void preparacion() {
        gestor = new GestorBiblioteca(5);
    }
    
   
  //tes para poder comprobar prestar un libro cuando hay disponibles
    @Test
    void testPrestarLibroConStock() {
        boolean resultado = gestor.prestarLibro();
        assertTrue(resultado);
        assertEquals(4, gestor.getStock());
    }

  // test que comprueba cuando el stock llega  a 0 y intenta prestar  otro libro
    @Test
    void testPrestarLibroSinStock() {
        gestor = new GestorBiblioteca(0);
        boolean resultado = gestor.prestarLibro();
        assertTrue(resultado); 
    }

    //test si no hay restraso no se generamulta se comprueba
    @Test
    void testDevolverLibroSinRetraso() {
        double resultado = gestor.devolverLibro(0, false);
        assertEquals(0.0, resultado);
    }

    //test para el calculo de multa con retraso < 10 días
    @Test
    void testDevolverLibroRetraso() {
        double resultado = gestor.devolverLibro(4, false);
        assertEquals(2.0, resultado);
    }
// test para comprobar la penanalizacion cuando el retraso es >= 10 días
    @Test
    void testDevolverLibroPenalizacion() {
        double resultado = gestor.devolverLibro(10, false);
        assertEquals(10.0, resultado);
    }
   //test para el calculo de multa cuando el usuario es socio
    @Test
    void testDevolverLibroSocio() {
        double resultado = gestor.devolverLibro(4, true);
        assertEquals(2.2, resultado, 0.1);
    }
    //test que comprueba devolver lote devuele 0 si el array es null

    @Test
    void testDevolverNull() {
        double resultado = gestor.devolverLote(null, false);
        assertEquals(0.0, resultado);
    }
    //test que comprueba devolver lote devuele 0 si el array esta vacio

    @Test
    void testDevolverVacio() {
        int[] retrasos = {};
        double resultado = gestor.devolverLote(retrasos, false);
        assertEquals(0.0, resultado);
    }
// comprueba el calculo de multa devoliendo varios libro
    @Test
    void testDevolverLote() {
        int[] retrasos = {2,3,4};
        double resultado = gestor.devolverLote(retrasos, false);
        assertTrue(resultado > 0);
    }
// comprueba la bonificacion cuyando se devuelven mas de 5 libnros
    @Test
    void testDevolverLoteBonificacion() {
        int[] retrasos = {1,2,3,4,5,6};
        double resultado = gestor.devolverLote(retrasos, false);
        assertTrue(resultado > 0);
    }

}