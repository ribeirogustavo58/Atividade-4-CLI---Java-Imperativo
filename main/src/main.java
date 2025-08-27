public class main {
    public static class Main {
        public static void main(String[] args) {
            if (args.length != 3) {
                System.out.println("Uso correto: <num1> <operador> <num2>");
                System.out.println("Exemplo: java Main 2 + 3");
                return;
            }

            double num1 = Double.parseDouble(args[0]);
            String operador = args[1];
            double num2 = Double.parseDouble(args[2]);
            double resultado = 0;
            String operacao = "";

            switch (operador) {
                case "+":
                    resultado = num1 + num2;
                    operacao = "soma";
                    break;
                case "-":
                    resultado = num1 - num2;
                    operacao = "subtração";
                    break;
                case "x":
                    resultado = num1 * num2;
                    operacao = "multiplicação";
                    break;
                case ":":
                    if (num2 == 0) {
                        System.out.println("Erro: divisão por zero não é permitida.");
                        return;
                    }
                    resultado = num1 / num2;
                    operacao = "divisão";
                    break;
                case "^":
                    resultado = Math.pow(num1, num2);
                    operacao = "exponenciação";
                    break;
                default:
                    System.out.println("Operador inválido! Use +, -, x, :, ^");
                    return;
            }

            if (resultado == (int) resultado) {
                System.out.println("O resultado da " + operacao + " foi: " + (int) resultado);
            } else {
                System.out.println("O resultado da " + operacao + " foi: " + resultado);
            }
        }
    }

}
