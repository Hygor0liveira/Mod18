package Oliveira.Hygor;

import com.sun.jdi.Value;

@PrimeiraAnotacao (value = "Oliveira", Bairros = "Monjolos", numeroCasa = 266)
public class ClasseComAnotacao {

    @PrimeiraAnotacao(value = "Hygor", Bairros = {"Teste", "Teste"}, numeroCasa = 1, Valores = 487)
    private String nome;

    @PrimeiraAnotacao(value = "Olive", Bairros = "Marambaia", numeroCasa = 266)
    public ClasseComAnotacao() {

    }
}
