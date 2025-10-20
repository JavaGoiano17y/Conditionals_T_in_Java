public class Conditionals_T {
public static void main(String[]args){

//doar salario > 5000//

    double salario = 2000;
    String mensagemDoar = "eu vou doar 500 reais pro governo goiano";
    String mensagemNaoDoar = "não irei doar 500 reais para o  governo goiano";
    String resultado;


    if(salario>5000) {
    resultado = mensagemDoar;
    System.out.println(resultado);
    }else if(salario<5000)
    {
        resultado = mensagemNaoDoar;
        System.out.println(resultado);
    }

    //opcional clean code//

//String resultado=salario>5000 ?"Vou doar":"Não vou doar"
//
//boolean=resultado
//
//if(true){}
//else if(false){}
}
}

