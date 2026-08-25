public class index {
    public static void main(String[] args) {
        double preco = 100;
        double desconto;
        double valor_final;

        if(preco >= 5000){
            System.out.println("o desconto para esse valor é 13% ");
             desconto = 13;
        } else if(preco >= 4500 && preco <= 5000){
            System.out.println("o desconto é de 10%");
             desconto = 10;
        } else if(preco >= 3000 && preco <= 4500){
            System.out.println("o desconto é de 9%");
             desconto = 9;
        } else if(preco >= 2500 && preco <= 3000){
            System.out.println("o desconto é de 7%");
             desconto = 7;
        } else{
            System.out.println("nenhum desconto foi aplicado");
             desconto = 0;
        }
        valor_final = preco - (preco * desconto / 100);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Desconto: " + desconto + "%");
        System.out.println("Valor final: R$ " + valor_final);
    }
}
