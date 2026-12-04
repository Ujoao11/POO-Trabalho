package nexar;

import nexar.modelo.Estoque;
import nexar.ui.Menu;

public class Main {
    public static void main(String[] args) {
        Estoque armazem = new Estoque();

        armazem.criarEspaco("S01", 2.0, 150.0);
        armazem.criarEspaco("S02", 1.0, 90.0);
        armazem.criarEspaco("S03", 0.3, 40.0);

        new Menu(armazem).iniciar();
    }
}
