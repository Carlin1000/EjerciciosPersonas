package herenciapersona;

public class ProfesorHora extends Profesor {
    private int hora;
    private Double valorHora;

    public ProfesorHora(String cedula, String nombre, String especialidad, int hora, Double valorHora) {
        super(cedula, nombre, especialidad);
        this.hora = hora;
        this.valorHora = valorHora;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public double calcularSalario() {
        return hora * valorHora;
    }

    @Override
    public String toString() {
        return super.toString() + "\nHoras: " + hora;
    }
}