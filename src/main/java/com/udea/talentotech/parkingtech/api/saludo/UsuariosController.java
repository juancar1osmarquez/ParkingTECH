package com.udea.talentotech.parkingtech.api.saludo;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UsuariosController {
	private static final String template = "Hello, %s!";
	private final AtomicLong counter = new AtomicLong();

	@GetMapping("/usuarios")
	public Greeting greeting(@RequestParam(defaultValue = "") String id,
							 @RequestParam(defaultValue = "") String cedula,
							 @RequestParam(defaultValue = "") String nombre,
							 @RequestParam(defaultValue = "") String correo,
							 @RequestParam(defaultValue = "") String usuario,
							 @RequestParam(defaultValue = "") String contrasena){
		return new Greeting(counter.incrementAndGet(), String.format(template, id, cedula, nombre, correo, usuario, contrasena));
	}

	@PostMapping("path")
    public String postMethodName(@RequestBody String entity) {
        //TODO: process POST request
        
        return entity;
    }

    @PutMapping("path/{id}")
    public String putMethodName(@PathVariable String id, @RequestBody String entity) {
        //TODO: process PUT request
        
        return entity;
    }

    @RequestMapping("path", method=RequestMethod.GET)
    public String requestMethodName(@RequestParam String param) {
        return new String();
    }
}