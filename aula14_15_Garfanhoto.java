
package aula14_15.projetoyoutube;
public class Garfanhoto extends Pessoa {
    private String login;
    private int totAssistindo;

    public Garfanhoto(String nome, int idade, String sexo, String login) {
        super(nome, idade, sexo);
        this.login = login;
        this.totAssistindo = 0;
    }

    
    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public int getTotAssistindo() {
        return totAssistindo;
    }

    public void setTotAssistindo(int totAssistindo) {
        this.totAssistindo = totAssistindo;
    }

    @Override
    public String toString() {
        return "Garfanhoto{" + super.toString() + "\nlogin=" + login + ", totAssistindo=" + totAssistindo + '}';
    }
    
}
