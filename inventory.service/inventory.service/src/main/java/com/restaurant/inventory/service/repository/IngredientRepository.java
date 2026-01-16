package com.restaurant.inventory.service.repository;

import com.restaurant.inventory.service.model.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
    Ingredient findByName(String name);
}

//kita nyo yung extends JpaRepository tas may parameters, yan na yon. ang ginagawalang naman ni repository is sya yung kakausap mismo sa
//database. saur ang magiging siste nila dyan is diba magbibigay si user ng data, ngayong kay controller binigay yung mga data nayon,
//ngayon etong si controller ichecheck nya yan kung maayos ba yung data bago ibigay kay service, si service naman yung magdedecide kung
//isasave ba yung data or hindi, bago nya ibigay kay repository, tas si repository yung bahala mag store ng mga data sa database.