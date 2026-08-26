public class index {
    public static void main(String[] args) {
        char estado_civil = 'd';
        switch (estado_civil) {
            case 'c':
                System.out.println("opçao casado");
                break;
            case 'd':
                System.out.println("opçao divorciado");
                break;
            case 'e':
                System.out.println("opçao solteiro");
                break;
            case 'f':
                System.out.println("opçao Víuvo");
                break;
            default:
                System.out.println("invalido!!");
                break;
        }
    }
}
