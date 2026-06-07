package spring_sorting_pagination.demo;

import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")

public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService)
    {
        this.productService=productService;
    }
    @GetMapping
    public Page<Product> getAllProducts(@RequestParam(defaultValue="0") int page,
                                        @RequestParam(defaultValue="5") int size,
                                        @RequestParam(defaultValue="id") String sortBy,
                                        @RequestParam(defaultValue="true") boolean ascending)
    {
          Sort sort=ascending?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
          Pageable pageable=PageRequest.of(page,size,sort);
          return productService.findAll(pageable);

    }
}
