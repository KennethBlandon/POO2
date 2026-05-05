package ni.edu.uam.ejemplo_api.controllers;

import ni.edu.uam.ejemplo_api.models.Persona;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

public class PersonaController {
   @RestController
   @RequestMapping("/api/personas")
   public static class PersonaControllerResource {
       @PostMapping
       public Map<String,String> validacionEdad(@RequestBody Persona persona){
           Map<String,String> respuesta = new HashMap<>();
           respuesta.put("nombre",persona.getNombre());
           if(persona.getEdad()>=18){
               respuesta.put("mensaje","es mayor a 18");
           }
           else{
               respuesta.put("mensaje","es menor a 18");
           }
           return respuesta;
       }

   }
}
