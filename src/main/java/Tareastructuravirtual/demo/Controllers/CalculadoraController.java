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
        
        String infix = payload.get("infix");
        
       
        String postfix = Calculadora.convertirApostfix(infix);
        
       
        String resultado = Calculadora.resolverExpresionPostfix(postfix);
        
        return resultado;
    }
}