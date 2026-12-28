package Atribuição_e_Referencia;

public class Main {
    public static void main (String[] args){

        //atribução de tipo primitivo
        int intA = 1;
        int intB = intA;


        System.out.println(intA);

        intA = 2;
        System.out.println(intB);


        //atribuição de objeto
        MeuObj objA= new MeuObj(1);
        MeuObj objB= objA;

        System.out.println(objA+"---"+objB);
        objA.setNum(2);

        System.out.println(objA+"---"+objB);

    }

}
