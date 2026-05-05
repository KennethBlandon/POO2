package ni.edu.uam.ejemplo_api.controllers;

import ni.edu.uam.ejemplo_api.models.Producto;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

public class ProductoController {
    @RestController
    @RequestMapping("/api/descuentoProducto")
    public static class ProductoControllerResource{
        @PostMapping
        public Map<String,Object> addProducto(@RequestBody Producto producto){
           Map<String,Object> respuesta=new HashMap<>();
           respuesta.put("nombre",producto.getNombre());
           respuesta.put("precio",producto.getPrecio());
           respuesta.put("descuento",producto.getDescuento());

           double nuevoPrecio=producto.getPrecio()* producto.getDescuento();
           respuesta.put("precio con descuento",nuevoPrecio);
            return respuesta;
        }

    }

}
