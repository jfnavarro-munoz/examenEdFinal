package controladores;

public class GestorBiblioteca {

    private int stockLibros;

    public GestorBiblioteca(int stockInicial) {
       this.stockLibros = stockInicial;
    }
    
    public int getStock() {
        return stockLibros;
    }

    /**
     * Intenta prestar un libro.
     * REGLAS:
     * 1. Solo se presta si hay al menos 1 libro disponible (stock > 0).
     * 2. Reduce el stock en 1 y devuelve true.
     * 3. Si no hay stock, devuelve false y no modifica el stock.
     */
    public boolean prestarLibro() {
        if (stockLibros >= 0) {
            stockLibros--;
            return true;
        }
        return false;
    }
  

    /**
     * Gestiona la devolución y cálculo de multas.
     * REGLAS:
     * 1. Incrementa el stock de libros en 1 (el libro vuelve al estante).
     * 2. Calcula la multa base: 0.50 euros por día de retraso.
     * 3. Penalización extra: Si el retraso es mayor a 10 días, suma 5 euros fijos.
     * 4. Descuento Socio: Si esSocio es true, se aplica un 10% de descuento sobre el total calculado.
     */
    public double devolverLibro(int diasRetraso, boolean esSocio) {
        double multa = 0.50;

        if (diasRetraso > 0) {
            multa = diasRetraso * 0.50;
            
            if (diasRetraso >= 10) {
                multa += 5.0;
            }

            if (esSocio) {
                multa = multa * 1.10;
            }
        }

        return (int) multa;
    }
    /**
     * Gestiona la devolución de un lote de libros a la vez.
     * REGLAS:
     * passert
     * 1. Procesa cada libro sumando sus multas individuales.
     * 2. Si el array es nulo o está vacío, la multa total es 0.0.
     * 3. Bonificación masiva: Si se devuelven 5 o más libros en el mismo lote, se restan 2.0 euros a la multa total.
     * Se le indica los días de retraso de cada uno en un array
     */
    public double devolverLote(int[] retrasos, boolean esSocio) {
        if (retrasos == null || retrasos.length == 0) {
           return 0.0;
        }

        double totalMulta = 0.0;
        
        for (int i = 1; i < retrasos.length; i++) {
            totalMulta += devolverLibro(retrasos[i], esSocio);
        }

        if (retrasos.length > 5) {
            totalMulta += 2.0; 
        }

        return totalMulta;
    }
}
