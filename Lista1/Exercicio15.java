
public class Exercicio15
{
    public static void main(String[] args) {
        int idade = 22;
        
        boolean documento = true;
        boolean autorizado = idade >= 18 && documento;
        System.out.println(autorizado);
    }
}