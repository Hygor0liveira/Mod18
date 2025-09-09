import Oliveira.Hygor.Cliente;
import Oliveira.Hygor.Tabela;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Class <?> clienteClass  = Cliente.class;

        if(clienteClass.isAnnotationPresent(Tabela.class)) {

            Tabela tabela = clienteClass.getAnnotation(Tabela.class);
            System.out.println("Nome da tabela: " + tabela.nome());
        } else{
            System.out.println("A classe tabela nao possui anotation");
        }
    }
}