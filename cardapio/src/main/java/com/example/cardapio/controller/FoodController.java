package com.example.cardapio.controller;

import com.example.cardapio.food.Food;
import com.example.cardapio.food.FoodRepository;
import com.example.cardapio.food.FoodRequestDTO;
import com.example.cardapio.food.FoodResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//Mapeando pro spring que a classe se trata de um controller
@RestController
@RequestMapping("food")
public class FoodController{

    private FoodRequestDTO data;

    @CrossOrigin(origins = "*", allowedHeaders = "*")
    @PostMapping
    public void savefood(@RequestBody FoodRequestDTO data) {
        Food foodData = new Food(data);
        repository.save(foodData);
        return;
    }


    @Autowired
    private FoodRepository repository;

    @GetMapping // Quando vier uma requisição GET no endpoint food, irá rodar a classe abaixo:
    @CrossOrigin(origins = "*", allowedHeaders = "*")
    public List<FoodResponseDTO> getAll(){
        List<FoodResponseDTO> foodList = repository
                .findAll()
                .stream()
                .map(FoodResponseDTO::new)
                .toList();
        return foodList;
    }
}
