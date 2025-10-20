public class Conditionals_T02{
    public static void main(String[] args) {
        double salario=1500;
        double primeiraFaixa=9.70/100;
        double segundaFaixa=37.35/100;
        double terceiraFaixa=49.50/100;

        if(salario>1 && salario<34712) {
            System.out.println("seu imposto é "+(salario*primeiraFaixa));
        }
        else if(salario>34713 && salario<68587) {
System.out.println("seu imposto é "+ (salario * segundaFaixa));
        }else if(salario>68587 && salario<168507)  {
System.out.println("seu imposto é "+(salario * terceiraFaixa));
        }
    
    }
}