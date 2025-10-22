import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Separador {

    public static void main(String[] args) {
        String nome;
        String sexo;
        List<String> masc = new ArrayList<String>();
        List<String> fem = new ArrayList<String>();

        Scanner scan = new Scanner(System.in);

        boolean cond = true;
        while (cond) {
            String resp;
            System.out.println("Digite o Nome: ");
            nome = scan.next();
            System.out.println("Digite o Sexo (M - Maculino ou F - Feminino ou qualquer tecla para sair:");
            sexo = scan.next().toUpperCase();
            if (sexo.equals("M")) {
                masc.add(nome);
            } else if (sexo.equals("F")) {
                fem.add(nome);
            }
            System.out.println("Digite S para Sair ou Qualquer Tecla para Inserir Nova Pessoa");
            resp = scan.next().toUpperCase();
            cond = !resp.equals("S");
        }
        scan.close();

        System.out.println("\n===== NOMES MASCULINOS =====");
        if (masc.isEmpty()) {
            System.out.println("(Nenhum nome cadastrado)");
        } else {
            for (String n : masc) {
                System.out.println("- " + n);
            }
        }

        System.out.println("\n===== NOMES FEMININOS =====");
        if (fem.isEmpty()) {
            System.out.println("(Nenhum nome cadastrado)");
        } else {
            for (String n : fem) {
                System.out.println("- " + n);
            }
        }
    }
}
