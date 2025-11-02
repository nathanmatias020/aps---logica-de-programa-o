import java.util.Scanner;
public class Calculadora {
    public static void main(String[] args) {
        double num1=0, num2=0;
        int operacao=0;
        int numPrimoLido = 0;
        Scanner numero = new Scanner(System.in);
        while (operacao != 7) {

            System.out.println("Escolha uma operacao: ");
            System.out.println("1 - SOMA\n 2 - SUBTRACAO\n 3 - MULTIPLICACAO\n 4 - DIVISAO\n 5 - Raiz\n 6 - MeuPrimo?\n 7 - SAIR");
            operacao = numero.nextInt();
            numero.nextLine();
                switch (operacao) {
                case 1:
                System.out.println("Informe o primeiro numero: ");
                num1 = numero.nextDouble();
                System.out.println("Informe o segundo numero: ");
                num2 = numero.nextDouble();
                System.out.println("O resultado da soma dos numeros e "+ (num1 + num2));
                    
                    break;
                case 2: 
                System.out.println("Informe o primeiro numero: ");
                num1  = numero.nextDouble();
                System.out.println("Informe o segundo numero: ");
                num2 = numero.nextDouble();

                System.out.println("O resultado da subtracao dos numeros é igual a: "+(num1 - num2));
                    break;
                case 3: 
                System.out.println("Informe o primeiro numero: ");
                num1 = numero.nextDouble();
                System.out.println("Informe o segundo numero: ");
                num2 = numero.nextDouble();

                System.out.println("O resultado da multiplicao dos numeros é igual a: "+(num1 * num2));
                    break;
                case 4:
                System.out.println("Informe o primeiro numero: ");
                num1 = numero.nextDouble();
                System.out.println("Informe o segundo numero: ");
                num2 = numero.nextDouble();
                System.out.println("O resultado da divisao dos numeros é igual a: "+(num1 / num2));
                    break;
                    case 5:
                    System.out.println("Informe um numero real: ");
                    num1 = numero.nextDouble();
                    double resultado = Math.sqrt(num1);
                    System.out.println("A raiz quadrada do numero é igual a: "+ resultado);
                    
                    break;

                    case 6:
                    System.out.println("Escolha um numero para saber se é meu primo ou não: ");
                    if (numero.hasNextInt()){
                        numPrimoLido = numero.nextInt();
                    } else {
                        System.out.println("Numero invalido. Informe um numero inteiro.");
                        numero.next();
                        numero.nextLine();
                        break;
                    }

                    numero.nextLine();
                    boolean ehPrimoResultado = ehprimo(numPrimoLido);

                    System.out.println("O numero "+numPrimoLido);
                    if (ehPrimoResultado) {
                        System.out.println("É meu primo ");
                        
                    } else{
                        System.out.println("Não é meu primo ");
                    }
                    break;
                    
                    case 7:
                    System.out.println("Até a próxima...");
                    
                    break;

                default:
                System.out.println("--- ESCOLHA UMA OPERACÃO VALIDA ---");
                break;
            }
            
        }
            numero.close();

    }

    public static boolean ehprimo(int numero) {
    if(numero <=1){
        return false;
    }
    if (numero ==2){
        return true;
    }

    if (numero % 2 ==0){
        return false;
    }

    for (int i = 3; i * i <= numero; i += 2){
        if (numero % i == 0) {
            return false;
        }
    }
    return true;
 }
}
  
