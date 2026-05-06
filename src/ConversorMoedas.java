import java.util.Scanner;

public class ConversorMoedas {
    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);

        //Definindo taxas fixas de câmbio (06/05)
        final double taxaDolar = 4.9391;
        final double taxaEuro = 5.8038;
        final double taxaLibra = 6.7159;
        final double Comissao = 0.10; // 10% de taxa

        System.out.println("--- CONVERSOR DE EXPORTAÇÃO ---");
        System.out.print("Digite o valor do produto em R$: ");
        double valorReais = leitor.nextDouble();

        System.out.println("Escolha a moeda de destino:");
        System.out.println("1 - Dólar (USD)");
        System.out.println("2 - Euro (EUR)");
        System.out.println("3 - Libra Esterlina (GBP)");
        int opcao = leitor.nextInt();

        double valorConvertido = 0;
        String moedaNome = "";

        switch (opcao) {
            case 1:
                valorConvertido = valorReais / taxaDolar;
                moedaNome = "Dólar";
                break;
            case 2:
                valorConvertido = valorReais / taxaEuro;
                moedaNome = "Euro";
                break;
            case 3:
                valorConvertido = valorReais / taxaLibra;
                moedaNome = "Libra Esterlina";
                break;
            default:
                System.out.println("Opção inválida!");
                return;
        }
        double valorComTaxa = valorConvertido - (valorConvertido * Comissao);

        System.out.println("--- RESULTADO ---");
        System.out.printf("Valor em %s: %.2f\n", moedaNome, valorConvertido);
        System.out.printf("Valor líquido (após 10%% de taxa): %.2f\n", valorComTaxa);

        leitor.close();
    }
}