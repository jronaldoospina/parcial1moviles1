package com.example.demo.Controller;

import com.example.demo.Models.Contacto;
import com.example.demo.Service.ContactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contactos")
public class ContactoController {

    @Autowired
    private ContactoService contactoService;

    @GetMapping
    public List<Contacto> obtenerTodos() {
        return contactoService.obtenerTodos();
    }

    // GET por Id
    @GetMapping("/{id}")
    public ResponseEntity<Contacto> obtenerPorId(@PathVariable int id) {
        Contacto contacto = contactoService.obtenerPorId(id);
        if (contacto != null) {
            return ResponseEntity.ok(contacto);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // POST para crear un contacto
    @PostMapping
    public ResponseEntity<Contacto> crearContacto(@RequestBody Contacto contacto) {
        Contacto nuevoContacto = contactoService.crearContacto(contacto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoContacto);
    }

    // PUT para actualizar un contacto
    @PutMapping("/{id}")
    public ResponseEntity<Contacto> actualizarContacto(@PathVariable int id, @RequestBody Contacto contacto) {
        Contacto actualizado = contactoService.actualizarContacto(id, contacto);
        if (actualizado != null) {
            return ResponseEntity.ok(actualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE para eliminar un contacto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarContacto(@PathVariable int id) {
        boolean eliminado = contactoService.eliminarContacto(id);
        if (eliminado) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}