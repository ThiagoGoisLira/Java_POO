
package aula11.aula11;
public /*final*/ class Aluno extends Pessoa{
    private int matricula;
    private String curso;
    
    public void PagarMesanlidade(){
        System.out.println("Pagando mensalidade de aluno " + this.getNome());
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }
    
}
