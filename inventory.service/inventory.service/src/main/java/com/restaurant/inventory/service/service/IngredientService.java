package com.restaurant.inventory.service.service;

import com.restaurant.inventory.service.model.Ingredient;
import com.restaurant.inventory.service.repository.IngredientRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class IngredientService {

    private final IngredientRepository repository;

    public IngredientService(IngredientRepository repository) {
        this.repository = repository;
    }

    public List<Ingredient> getAllIngredients() {
        return repository.findAll();
    }

    public Ingredient saveIngredient(Ingredient newIngredient){
        Ingredient existing = repository.findByName(newIngredient.getName());

        if (existing != null) {
            existing.setQuantity(existing.getQuantity() + newIngredient.getQuantity());
            return repository.save(existing);
        }
        return repository.save(newIngredient);
    }

    public void deleteIngredient(Long id) {
        repository.deleteById(id);
    }

    public Ingredient getIngredientById(Long id) {
        return repository.findById(id).orElse(null);
    }
}

//eto naman yung mga functions, liek para may magawa ni controller yung trabaho nya need mag exist ng mga services na gagamitin nya.
//kaya kung makikita nyo meron syang get,save,delete,tas get by id. also kung mapapansin nyo ginagamit ni services si repository kasi
//yung repository yung nakikipagusap sa database. pero what is ilagay nalang natin sya sa controller? naisip ko rin yan e kaso gugulo
//lang yung code tas magiging prone sya sa error.