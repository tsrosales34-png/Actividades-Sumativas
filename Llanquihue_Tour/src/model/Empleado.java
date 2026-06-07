package model;

public class Empleado extends Persona {

    private String cargo;

    public Empleado(String rut, String nombre, Direccion direccion, String Cargo) {
        //Uso de super para llamar al constructor
        super(rut, nombre, direccion);
        this.cargo = Cargo;

    }
    // Getter and Setter


    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return super.toString() + " | Cargo: " + cargo;
    }
}

