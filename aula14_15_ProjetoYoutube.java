
package aula14_15.projetoyoutube;

public class ProjetoYoutube {

    public static void main(String[] args) {
        Video v[] = new Video [3];
        v[0] = new Video("Aula 1 de POO");
        v[1] = new Video ("Aula de PHP");
        v[2] = new Video ("Aula 10 de HTML");
        
        Garfanhoto g[] = new Garfanhoto[2];
        g[0] = new Garfanhoto ("Jubileu", 22, "M", "juba");
        g[1] = new Garfanhoto("Creuza",12, "F", "creuzita");
        
        Visualizacao vis[] = new Visualizacao[5];
        vis[0] = new Visualizacao(g[0],v[2]);
        System.out.println(vis[0].toString());
        
        vis[1] = new Visualizacao(g[0], v[1]);
        vis[0].avaliar(87.0f);
        System.out.println(vis[1].toString());
    }
}
