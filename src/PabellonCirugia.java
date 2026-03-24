public class PabellonCirugia {
    private int numero;
    private String especialidad;
    private Estado estado;

    public PabellonCirugia(int num, String especialidad) {
        this.numero = num;
        this.especialidad = especialidad;
        this.estado = Estado.DISPONIBLE;
    }

    public int getNumero() {
        return numero;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        String estadoTexto = (this.estado == Estado.OCUPADO) ? "ocupado" : "disponible";
        return numero + ", " + especialidad + ", " + estadoTexto;
    }

    @Override
    public boolean equals(Object otro) {
        if (this == otro) return true;
        if (otro == null || getClass() != otro.getClass()) return false;
        PabellonCirugia queOtro = (PabellonCirugia) otro;
        return numero == queOtro.numero;
    }
}