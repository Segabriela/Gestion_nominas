package laboral;

public class Main {
    public static void main(String[] args) {
        try {
            Empleado e1 = new Empleado("James Cosling", "32000032G", 'M', 4, 7);
            Empleado e2 = new Empleado("Ada Lovelace", "32000031R", 'F');

            Nomina nomina = new Nomina();
            CalcularNominas cn = new CalcularNominas();

            // Imprimir ambos empleados con sueldo
            System.out.println("----Datos principales----");
            cn.escribe(e1, nomina);
            System.out.println();
            cn.escribe(e2, nomina);

            //Incrementamos los años del empleado 2 y cambiamos la categoría de e1
            e2.incrAyo();
            e1.setCategoria(9);

            //Imprimimos otra vez
            System.out.println(" ---Datos modificados---");
            cn.escribe(e1, nomina);
            System.out.println();
            cn.escribe(e2, nomina);

        } catch (DatosNoCorrectosException ex) {
            System.err.println("Error al crear/modificar empleado: " + ex.getMessage());
        }
    }
}
