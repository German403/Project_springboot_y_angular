package com.example.project_springboot_y_angular.backend.controller.api;

import com.example.project_springboot_y_angular.backend.dto.input.CreateProductDTO;
import com.example.project_springboot_y_angular.backend.dto.input.UpdateProducDTO;
import com.example.project_springboot_y_angular.backend.dto.output.ProductOutputDTO;
import com.example.project_springboot_y_angular.backend.service.ProductService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "2. Productos")
@RestController
@RequestMapping("/api/productos")
public class ApiController {

    private final ProductService productService;

    public ApiController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public List<ProductOutputDTO> getAllProducts() { return productService.getAllProducts();}

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ProductOutputDTO getProductById(@PathVariable int id) {return productService.getProductById(id);}

    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public ProductOutputDTO searchProduct(@RequestParam String term) {
        return productService.searchProduct(term);
    }

    @PostMapping("/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ProductOutputDTO createProduct(@RequestBody CreateProductDTO createProductDTO) {
        return productService.addProduct(createProductDTO);
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public boolean deleteProduct(@PathVariable int id) {
        return productService.deleteProduct(id);
    }


    @PutMapping("/update")
    @PreAuthorize("hasRole('ADMIN')")
    public ProductOutputDTO updateProduct(@RequestBody UpdateProducDTO updateProducDTO){
        return productService.updateProduct(updateProducDTO);
    }
}

//    @GetMapping("/all")
//    public List<Product> getAllProducts() {
//        return productService.getAllProducts();
//    }

//    @GetMapping("/{id}")
//    public Product getProductById(@PathVariable int id) {
//        return productService.getProductById(id);
//    }

//    @PostMapping("/create")
//    public Product createProduct(@RequestBody Product product) {
//        return productService.addProduct(product);
//    }

//    @PutMapping("/update")
//    public Product updateProduct(@RequestBody Product product){
//        return productService.updateProduct(product);
//    }