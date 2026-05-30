package Tareastructuravirtual.demo.Controllers;

import Tareastructuravirtual.demo.Tools.Calculadora;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class CalculadoraController {

    @PostMapping("/expresion")
    public String calcularInfix(@RequestBody Map<String, String> payload) {
        // Extrae el texto que viene dentro de "infix" en el JSON
        String infix = payload.get("infix");
        
        // 1. Lo convierte a Postfix
        String postfix = Calculadora.convertirApostfix(infix);
        
        // 2. Lo resuelve matemáticamente para dar el número (Ej: 77.0)
        String resultado = Calculadora.resolverExpresionPostfix(postfix);
        
        return resultado;
    }
}