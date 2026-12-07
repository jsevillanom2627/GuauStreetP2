public class GameRecord {

    //atributos
    private String username;
    private int aciertos;
    private int totalPreguntas;
    private double porcentaje;
    private String mensajeRendimiento; // MR

    //constructor

    public GameRecord(String username, int aciertos, int totalPreguntas, double porcentaje, String mensajeRendimiento) {
        this.username = username;
        this.aciertos = aciertos;
        this.totalPreguntas = totalPreguntas;
        this.porcentaje = porcentaje;
        this.mensajeRendimiento = mensajeRendimiento;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getAciertos() {
        return this.aciertos;
    }

    public void setAciertos(int aciertos) {
        this.aciertos = aciertos;
    }

    public int getTotalPreguntas() {
        return this.totalPreguntas;
    }

    public void setTotalPreguntas(int totalPreguntas) {
        this.totalPreguntas = totalPreguntas;
    }

    public double getPorcentaje() {
        return this.porcentaje;
    }

    public void setPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    public String getMensajeRendimiento() {
        return this.mensajeRendimiento;
    }

    public void setMensajeRendimiento(String mensajeRendimiento) {
        this.mensajeRendimiento = mensajeRendimiento;
    }

    @Override
    public String toString() {
        return "jugador: "+this.username+
                "|Aciertos:"+this.aciertos+"/"+this.totalPreguntas+
                "("+String.format("%.1f", this.porcentaje)+"%)"+
                "|Nota: " + this.mensajeRendimiento;
    }



}
