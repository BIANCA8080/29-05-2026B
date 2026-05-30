package Tareastructuravirtual.demo.Tools;

import java.util.Stack;

public class Calculadora {

    public static String convertirApostfix(String exp) {
        if (exp == null || exp.isEmpty()) {
            return "Error: La expresión está vacía.";
        }
        StringBuilder resultado = new StringBuilder();
        Stack<Character> pila = new Stack<>();
        exp = exp.replaceAll("\\s+", "");

        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                resultado.append(c);
            } else if (c == '(') {
                pila.push(c);
            } else if (c == ')') {
                while (!pila.isEmpty() && pila.peek() != '(') {
                    resultado.append(pila.pop());
                }
                if (!pila.isEmpty() && pila.peek() != '(') {
                    return "Expresión inválida"; 
                } else {
                    pila.pop();
                }
            } else {
                while (!pila.isEmpty() && obtenerPrioridad(c) <= obtenerPrioridad(pila.peek())) {
                    resultado.append(pila.pop());
                }
                pila.push(c);
            }
        }
        while (!pila.isEmpty()) {
            if (pila.peek() == '(') {
                return "Expresión inválida";
            }
            resultado.append(pila.pop());
        }
        return resultado.toString();
    }

    // NUEVO MÉTODO: Evalúa la expresión postfix y devuelve el número con decimales (.0)
    public static String resolverExpresionPostfix(String postfix) {
        Stack<Double> pila = new Stack<>();
        
        for (int i = 0; i < postfix.length(); i++) {
            char c = postfix.charAt(i);
            
            if (Character.isDigit(c)) {
                pila.push((double)(c - '0'));
            } else {
                if (pila.size() < 2) return "Error";
                double val2 = pila.pop();
                double val1 = pila.pop();
                
                switch (c) {
                    case '+': pila.push(val1 + val2); break;
                    case '-': pila.push(val1 - val2); break;
                    case '*': pila.push(val1 * val2); break;
                    case '/': pila.push(val1 / val2); break;
                    case '^': pila.push(Math.pow(val1, val2)); break;
                }
            }
        }
        return pila.isEmpty() ? "0.0" : String.valueOf(pila.pop());
    }

    private static int obtenerPrioridad(char ch) {
        switch (ch) {
            case '+': case '-': return 1;
            case '*': case '/': return 2;
            case '^': return 3;
        }
        return -1;
    }
}