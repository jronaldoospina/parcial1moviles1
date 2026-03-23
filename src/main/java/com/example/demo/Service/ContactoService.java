package com.example.demo.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.stereotype.Service;

import com.example.demo.Models.Contacto;

@Service
public class ContactoService {
    private List<Contacto> listaContactos = new ArrayList<>();
    private AtomicInteger contadorId;

    public ContactoService() {
        // Datos iniciales
        listaContactos.add(new Contacto(1, "William Silva", "3001234567", "willys@gmail.com", "Calle 123 #45-67"));
        listaContactos.add(new Contacto(2, "Alex Mora", "3007654321", "alexm@gmail.com", "Calle 234"));
        listaContactos.add(new Contacto(3, "Diego Mendoza", "3011112222", "diegom@yahoo.com", "Calle 345"));
        listaContactos.add(new Contacto(4, "Juan Ortiz", "3009537503", "juanoq@outlook.com", "Calle 456"));
        listaContactos.add(new Contacto(5, "Juan Quiñonez", "3506014521", "juanq@gmail.com", "Calle 341"));
        listaContactos.add(new Contacto(6, "Jesus Chinchilla", "3115328745", "jesus@unicesar.edu.co.com", "Calle 432"));
        
        // Calcular el ID más alto existente
        int maxId = listaContactos.stream()
                .mapToInt(Contacto::getId)
                .max()
                .orElse(0);
        
        // Iniciar el contador desde el siguiente ID disponible
        contadorId = new AtomicInteger(maxId + 1);
        
        System.out.println("📌 Contador de IDs iniciado en: " + contadorId.get());
    }

    // Obtener todos
    public List<Contacto> obtenerTodos() {
        return listaContactos;
    }

    // Obtener por ID
    public Contacto obtenerPorId(int id) {
        Optional<Contacto> contacto = listaContactos.stream()
                .filter(c -> c.getId() == id)
                .findFirst();
        return contacto.orElse(null);
    }

    // Crear nuevo contacto
    public Contacto crearContacto(Contacto contacto) {
        int nuevoId = contadorId.getAndIncrement();
        contacto.setId(nuevoId);
        listaContactos.add(contacto);
        System.out.println("✅ Nuevo contacto creado: " + contacto.getNombre() + " con ID: " + nuevoId);
        return contacto;
    }

    // Actualizar contacto existente
    public Contacto actualizarContacto(int id, Contacto contactoActualizado) {
        for (int i = 0; i < listaContactos.size(); i++) {
            if (listaContactos.get(i).getId() == id) {
                contactoActualizado.setId(id);
                listaContactos.set(i, contactoActualizado);
                System.out.println("✏️ Contacto actualizado: " + contactoActualizado.getNombre() + " ID: " + id);
                return contactoActualizado;
            }
        }
        return null;
    }

    // Eliminar contacto
    public boolean eliminarContacto(int id) {
        boolean eliminado = listaContactos.removeIf(c -> c.getId() == id);
        if (eliminado) {
            System.out.println("🗑️ Contacto eliminado con ID: " + id);
        }
        return eliminado;
    }
}