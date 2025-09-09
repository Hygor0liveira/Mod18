package Oliveira.Hygor;

import java.lang.annotation.*;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.TYPE, ElementType.CONSTRUCTOR})

public @interface PrimeiraAnotacao {

    String value();
    String [] Bairros();
    long numeroCasa();
    double Valores () default 20d;
}
