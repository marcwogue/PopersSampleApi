package com.example.popers.controler;

import com.example.popers.controler.exceptions.ProductNotFound;
import com.example.popers.model.Products;
import com.example.popers.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {


    final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Products>>  findAll() {
        return  new ResponseEntity<>( repository.findAll(), HttpStatus.OK);
    }

    @PostMapping("/postNew")
    public ResponseEntity<Products> postNew(@RequestBody Products products) {
        if (products.getName().length()>3){
            return new ResponseEntity<>(repository.save(products), HttpStatus.CREATED);
        }
        throw new IllegalArgumentException("le nomm de ce produit est trop court");
    }

    @GetMapping("/getId/{id}")
    public ResponseEntity<Products> getById(@PathVariable Long id) {
        Optional<Products> products = repository.findById(id);
        return products.map(value -> new ResponseEntity<>(value, HttpStatus.OK)).orElseThrow(()-> new ProductNotFound("le produit que vous recherchez \n id :  " + id));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Products> update(@PathVariable Long id, @RequestBody Products products) {
        Optional<Products> products1 = repository.findById(id);
        if(products1.isPresent()) {
            Products products2 = products1.get();
            products2.setDescription(products.getDescription());
            products2.setPrice(products.getPrice());
            products2.setName(products.getName());
            return new ResponseEntity<>(repository.save(products2), HttpStatus.OK);
        }
        else
            throw new ProductNotFound("le produit que vous essayez de mettre à jour n'existe pas \n id :  " + id);

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Products> delete(@PathVariable Long id) {
        Optional<Products> products = repository.findById(id);
        if(products.isPresent()) {
            repository.delete(products.get());
            return new ResponseEntity<>(HttpStatus.OK);
        }
        else
           throw new ProductNotFound("le produit que vous essayez de supprimer n'existe pas \n id :   " + id);
    }

    @DeleteMapping("/deleteAll")
    public ResponseEntity<Products> deleteAll() {
        repository.deleteAll();
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
