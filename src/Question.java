public class Question {


    //ATRIBUTOS

    private String texto;
    private String categoria;
    private Answer[] answers; // array opciones A,B,C


    //CONSTRUCTOR
    public Question(String texto, String categoria, Answer[] answers) {
        this.texto = texto;
        this.categoria = categoria;
        this.answers = answers;
    }

    //GETTERS AND SETTERS
    public String getTexto() {
        return this.texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getCategoria() {
        return this.categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Answer[] getAnswers() {

        return this.answers;
    }

    public void setAnswers(Answer[] answers) {

        this.answers = answers;
    }
}
