package laboral;

public class CalcularNominas {
    //Aquí imprime el empleado sin el suelo
    public void escribe(Empleado e) {
        System.out.println("Nombre: " + e.getNombre());
        System.out.println("DNI: " + e.getDni());
        System.out.println("Sexo: " + e.getSexo());
        System.out.println("Categoria: " + e.getCategoria());
        System.out.println("Años: " + e.anyo);
    }
    // aquí con el sueldo
    public void escribe(Empleado e, Nomina n) {
        System.out.println("Nombre: " + e.getNombre());
        System.out.println("DNI: " + e.getDni());
        System.out.println("Sexo: " + e.getSexo());
        System.out.println("Categoria: " + e.getCategoria());
        System.out.println("Años: " + e.anyo);

        // Calculamos e imprimimos el sueldo con ayuda de la clase Nomina
        System.out.println("Sueldo: " + n.sueldo(e));
    }
}
