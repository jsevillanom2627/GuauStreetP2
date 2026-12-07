public class Answer {

    //ATRIBUTOS PRIV
    private String texto;
    private boolean correcto;


    // CONSTRUCTOR
    public Answer(String texto, boolean correcto) {
        this.texto = texto;
        this.correcto = correcto;
    }


    //GETTER AND SETTERS
    public String getTexto() {

        return this.texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public boolean isCorrecto() {

        return this.correcto;
    }

    public void setCorrecto(boolean correcto) {

        this.correcto = correcto;
    }
}
