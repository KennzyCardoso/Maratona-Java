package academy.devdojo.maratonajava.introducao;

public class Aula02TiposPrimitivos {
    public static void main(String[] args) {
        //int, double, float, char, byte, short long, boolean
        int idade = 10;
        long numeroGrande = 100000;
        double salarioDouble = 2000;
        float salarioFloat = 2500;
        byte idadeByte = 10;
        short idadeShort = 10;
        boolean veradeiro = true;
        boolean falso = false;
        char caractere = 'M';
        String nome = "Goku";
        var nome2 = "Vegeta";
        System.out.println("A idade é "+idade+" anos");
        System.out.println(veradeiro);
        System.out.println(falso);
        System.out.println(caractere);
        System.out.println(numeroGrande);
        System.out.println("Oi meu nome é: "+nome);
    }
}
