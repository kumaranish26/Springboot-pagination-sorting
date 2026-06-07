package spring_sorting_pagination.demo;

import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository)
    {
        this.productRepository = productRepository;
    }
    public Page<Product> findAll(Pageable pageable)
    {
        return productRepository.findAll(pageable);
    }

}
