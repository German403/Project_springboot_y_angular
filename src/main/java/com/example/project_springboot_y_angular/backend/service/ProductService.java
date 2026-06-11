package com.example.project_springboot_y_angular.backend.service;

import com.example.project_springboot_y_angular.backend.dto.input.CreateProductDTO;
import com.example.project_springboot_y_angular.backend.dto.input.UpdateProducDTO;
import com.example.project_springboot_y_angular.backend.dto.output.ProductOutputDTO;
import com.example.project_springboot_y_angular.backend.model.AuditAction;
import com.example.project_springboot_y_angular.backend.model.Product;
import com.example.project_springboot_y_angular.backend.repository.ProductRepository;
import org.springframework.stereotype.Service;
//import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final AuditService auditService;

    public ProductService(ProductRepository productRepository, AuditService auditService) {
        this.productRepository = productRepository;
        this.auditService = auditService;
    }

    public List<ProductOutputDTO> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(product -> new ProductOutputDTO(
                        product.getId(),
                        product.getNombre(),
                        product.getPrecio()
                ))
                .toList();
    }

    public ProductOutputDTO addProduct(CreateProductDTO createProductDTO) {

        Product product = new Product(
                createProductDTO.getNombre(),
                createProductDTO.getPrecio()
        );

        Product saveProduct = productRepository.save(product);

        auditService.log(AuditAction.CREATE, saveProduct.getId()); // Tarea de auditoria

        System.out.println("Nuevo producto añadido: " + saveProduct.getNombre());

        return new ProductOutputDTO(
                saveProduct.getId(),
                saveProduct.getNombre(),
                saveProduct.getPrecio()
        );
    }

    public ProductOutputDTO getProductById(int id) {

        Product product = productRepository.findById(id)
                .orElse(null);

        if (product == null) {
            return null;
        }

        return new ProductOutputDTO(
                product.getId(),
                product.getNombre(),
                product.getPrecio()
        );
    }

    public ProductOutputDTO searchProduct(String term) {

        Product product = null;

        try {
            int id = Integer.parseInt(term);

            product = productRepository
                    .findById(id)
                    .orElse(null);

        } catch (NumberFormatException e) {

            product = productRepository
                    .findByNombreIgnoreCase(term);
        }

        if (product == null) {
            return null;
        }

        return new ProductOutputDTO(
                product.getId(),
                product.getNombre(),
                product.getPrecio()
        );
    }

    public boolean deleteProduct(int id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            auditService.log(AuditAction.DELETE, id); // Tarea de auditoria
            System.out.println("Producto " + id + " eliminado");
            return true;
        }
        return false;
    }

    public ProductOutputDTO updateProduct(UpdateProducDTO updateProducDTO) {

        Product product = productRepository
                .findById(updateProducDTO.getId())
                .orElse(null);

        if (product == null) {
            return null;
        }

        product.setNombre(updateProducDTO.getNombre());
        product.setPrecio(updateProducDTO.getPrecio());

        Product updatedProduct = productRepository.save(product);

        auditService.log(AuditAction.UPDATE, updatedProduct.getId()); // Tarea de auditoria

        System.out.println("Producto acutalizado: " + updatedProduct.getNombre());

        return new ProductOutputDTO(
                updatedProduct.getId(),
                updatedProduct.getNombre(),
                updatedProduct.getPrecio()
        );
    }
}

//    public List<Product> getAllProducts() {
//        return productRepository.findAll();
//    }

//    public Product addProduct(Product product) {
//        System.out.println("Producto añadido");
//        return productRepository.save(product);
//    }

//    public Product getProductById(int id) {
//        return productRepository.findById(id).orElse(null);
//    }




//    public Product updateProduct(Product product) {
//        if (productRepository.existsById(product.getId())) {
//            System.out.println("Producto " + product.getId() + " actualizado");
//            return productRepository.save(product);
//        }
//        return null;
//    }



//    private final List<Product> products = new ArrayList<>();
//
//    public ProductService() {
//        products.add(new Product(1, "Teclado", 30.00));
//        products.add(new Product(2, "Ratón", 20.00));
//        products.add(new Product(3, "Monitor", 150.00));
//        products.add(new Product(4, "Cargador", 12.00));
//        products.add(new Product(5, "Portatil", 600.00));
//    }

//    public Product addProduct(Product product) {
//        Product nuevoProducto = new Product(
//                (products.size() + 1),
//                product.getNombre(),
//                product.getPrecio()
//        );
//        products.add(nuevoProducto);
//        return nuevoProducto;
//    }

//    public Product getProductById(int id) {
//        for (Product producto : products) {
//            if (producto.getId() == id) {
//                return producto;
//            }
//        }
//        return null;
//    }

//    public boolean deleteProduct(int id) {
//        return products.removeIf(
//                producto -> producto.getId() == id
//        );
//    }

//    public Product updateProduct(Product product) {
//        for (Product producto : products) {
//            if (producto.getId() == product.getId()) {
//                producto.setNombre(product.getNombre());
//                producto.setPrecio(product.getPrecio());
//                return producto;
//            }
//        }
//        return null;
//    }