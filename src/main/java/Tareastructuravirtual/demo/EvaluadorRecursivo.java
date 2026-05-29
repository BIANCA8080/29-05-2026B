package Tareastructuravirtual.demo;

import java.util.Stack;

public class EvaluadorRecursivo {

    // Método auxiliar para las prioridades de los operadores
    private static int obtenerPrioridad(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return -1;
    }

    // EL MÉTODO DE TU INGENIERO 1: Convierte de Infix a Postfix
    public static String convertirApostfix(String infix) {
        StringBuilder resultado = new StringBuilder();
        Stack<Character> pila = new Stack<>();

        // Quitamos espacios en blanco
        infix = infix.replaceAll("\\s+", "");

        for (int i = 0; i < infix.length(); i++) {
            char c = infix.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                resultado.append(c).append(" ");
            } 
            else if (c == '(') {
                pila.push(c);
            } 
            else if (c == ')') {
                while (!pila.isEmpty() && pila.peek() != '(') {
                    resultado.append(pila.pop()).append(" ");
                }
                pila.pop(); // Saca el '('
            } 
            else {
                while (!pila.isEmpty() && obtenerPrioridad(c) <= obtenerPrioridad(pila.peek())) {
                    resultado.append(pila.pop()).append(" ");
                }
                pila.push(c);
            }
        }

        while (!pila.isEmpty()) {
            resultado.append(pila.pop()).append(" ");
        }

        return resultado.toString().trim();
    }

    // EL MÉTODO DE TU INGENIERO 2: Resuelve la expresión Postfix
    public static String resolverExpresionPostfix(String postfix) {
        Stack<Double> pila = new Stack<>();
        String[] tokens = postfix.split("\\s+");

        try {
            for (String token : tokens) {
                if (token.isEmpty()) continue;

                if (Character.isDigit(token.charAt(0))) {
                    pila.push(Double.parseDouble(token));
                } 
                else {
                    double val2 = pila.pop();
                    double val1 = pila.pop();
                    char op = token.charAt(0);

                    switch (op) {
                        case '+': pila.push(val1 + val2); break;
                        case '-': pila.push(val1 - val2); break;
                        case '*': pila.push(val1 * val2); break;
                        case '/': pila.push(val1 / val2); break;
                    }
                }
            }
            return String.valueOf(pila.pop());
        } catch (Exception e) {
            return "Error al evaluar: " + e.getMessage();
        }
    }
}