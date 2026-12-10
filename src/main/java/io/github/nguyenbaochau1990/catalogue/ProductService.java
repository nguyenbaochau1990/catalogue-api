package io.github.nguyenbaochau1990.catalogue;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {
    private final ProductRepository repo;
    private final CategoryRepository categoryRepo;

    public ProductService(ProductRepository repo, CategoryRepository categoryRepo) {
        this.repo = repo;
        this.categoryRepo = categoryRepo;
    }

    @Transactional(readOnly = true)
    public List<ProductDto> search(String name, Long categoryId, Boolean inStock) {
        List<Product> products;
        if (name != null && !name.isBlank()) {
            products = repo.findByNameContainingIgnoreCase(name);
        } else if (categoryId != null) {
            products = repo.findByCategoryId(categoryId);
        } else if (Boolean.TRUE.equals(inStock)) {
            products = repo.findByStockGreaterThan(0);
        } else {
            products = repo.findAll();
        }
        return products.stream().map(ProductDto::from).toList();
    }

    @Transactional(readOnly = true)
    public ProductDto getById(Long id) {
        Product product = repo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return ProductDto.from(product);
    }

    @Transactional
    public ProductDto create(ProductDto dto) {
        Product product = new Product(dto.sku(), dto.name(), dto.price(), dto.stock());
        product.setCategory(resolveCategory(dto.categoryId()));
        return ProductDto.from(repo.save(product));
    }

    @Transactional
    public ProductDto update(Long id, ProductDto dto) {
        Product product = repo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        product.setSku(dto.sku());
        product.setName(dto.name());
        product.setPrice(dto.price());
        product.setStock(dto.stock());
        product.setCategory(resolveCategory(dto.categoryId()));
        return ProductDto.from(repo.save(product));
    }

    @Transactional
    public void delete(Long id) {
        Product product = repo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        repo.delete(product);
    }

    private Category resolveCategory(Long categoryId) {
        if (categoryId == null) {
            return null;
        }
        return categoryRepo.findById(categoryId)
                .orElseThrow(() -> new CategoryNotFoundException(categoryId));
    }
}
