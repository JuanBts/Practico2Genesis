public class PabellonCirugia {

    private int numero;
    private String especialidad;
    private boolean disponible;

    public PabellonCirugia(int numero, String especialidad) {
        this.numero = numero;
        this.especialidad = especialidad;
        this.disponible = true;
    }

    public int getNumero() {
        return numero;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        String estado;

        if (disponible) {
            estado = "disponible";
        } else {
            estado = "ocupado";
        }

        return numero + "," + especialidad + "," + estado;
    }

    @Override
    public boolean equals(Object obj) {

        if (obj instanceof PabellonCirugia) {
            PabellonCirugia otro = (PabellonCirugia) obj;
            return this.numero == otro.numero;
        }

        return false;
    }
}