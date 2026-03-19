package provaBackEnd.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import provaBackEnd.DTOs.outputDTO;

@CrossOrigin(origins = "*")
@Controller
@RequestMapping("/prova")
public class eImparController {

    @GetMapping("/validarNumero")
    public ResponseEntity<outputDTO> eImpar(@RequestParam double numero){

        double resto = numero % 2;
        String impar = resto != 0 ? "impar" : "Par";

        outputDTO result = new outputDTO(resto, impar);

        return ResponseEntity.status(200).body(result);

    }
}
