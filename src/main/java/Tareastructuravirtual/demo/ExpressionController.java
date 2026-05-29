package Tareastructuravirtual.demo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExpressionController {

    @PostMapping("/expresion")
    public String calcularInfix(@RequestBody ExpressionRequest request) {
        // 1. Recibe la cadena infix desde el JSON
        String infix = request.getInfix();
        
        // 2. Convierte usando el método con el nombre del ingeniero
        String postfix = EvaluadorRecursivo.convertirApostfix(infix);
        
        // 3. Resuelve usando el método con el nombre del ingeniero
        String resultado = EvaluadorRecursivo.resolverExpresionPostfix(postfix);
        
        // Retorna directamente el resultado final
        return resultado;
    }
}