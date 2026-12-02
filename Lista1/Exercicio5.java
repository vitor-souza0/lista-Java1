
public class Exercicio5{
    public static void main(String[] args) {
        String cliente = "Jaison";
        int quantidade = 2;
        double valorUnitario = 79.90;
        boolean pago = true;
        double total = quantidade * valorUnitario;
    

        System.out.println("Cliente: " + cliente);
        System.out.println("Total: R$ " + total);
        System.out.println("Pago? " + pago);
    }
}