package com.restaurant.inventory.service.controller;

import com.restaurant.inventory.service.model.Ingredient;
import com.restaurant.inventory.service.service.IngredientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin(origins = "*")
public class IngredientController {

    private final IngredientService service;

    public IngredientController(IngredientService service) {
        this.service = service;
    }

    //This is for viewing the database, eto yung read sa crud.
    @GetMapping("/items")
    public List <Ingredient> getAll() {
        return service.getAllIngredients();
    }

    //For creating an item inside the database, eto naman yung create.
    @PostMapping("/items")
    public Ingredient addIngredient(@RequestBody Ingredient ingredient) {
        return service.saveIngredient(ingredient);
    }

    //For updating the items, update sa crud.
    @PutMapping("/items/{id}")
    public ResponseEntity <Ingredient> updateIngredient(@PathVariable Long id, @RequestBody Ingredient updatedIngredient) {
        Ingredient existing = service.getIngredientById(id);

        if (existing != null) {
            existing.setName(updatedIngredient.getName());
            existing.setQuantity(updatedIngredient.getQuantity());
            existing.setUnit(updatedIngredient.getUnit());
            existing.setReorderLevel(updatedIngredient.getReorderLevel());

            return ResponseEntity.ok(service.saveIngredient(existing));
        }
        return ResponseEntity.notFound().build();
    }

    //For deleting the items in database.
    @DeleteMapping("/items/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteIngredient(id);
    }
}

//so basically the controller is sya yung bridge between sa user and sa web, dawg panget non kung makakapasok lang basta basta yung user
// sa database. kasi kung mapapansin nyo ginagamit lang din ni controller. yung function ni IngredientService. also kung makikita nyo yung
// mga links like /items and such, yan naman yung routes liek diba nag request ka sa requestMapping na ng /api/service ngayon yan na yung
// route mo para sa web, ngayon kung dudugtungan mo sya ng ng /items yan na yung route para maview mo yung items, kasi ngani inaaccess mo
// na yung getmapping which is viewing. para di kayo malito, kasi nga parehas yung getmapping tsaka postmapping ng route which is /items,
// makikita nyo na magkaiba sila ng service o function na ginagawa.