package academy.devdojo.maratonajava.introducao;
/*
Prática
Crie variáveis para os campos descritos abaixo entre <> e imprima a seguinte mensagem:
Eu <nome>, morando no endereço <endereço>,
confirmo que recebi o salário de <salario>, na data <data>
 */
public class Aula03TiposPrimitivosExercicio {
    public static void main(String[] args) {
        String nome = "Kuririn";
        String endereco = "Castanhal/Pa";
        float salario = 3300.33F;
        String dataRecebimentoSalario = "06/01/2026";

        System.out.println("Eu "+nome+" morando no endereço: "+endereco+", confirmo que recebi o salário de "+salario+", na data "+dataRecebimentoSalario);
    }
}
