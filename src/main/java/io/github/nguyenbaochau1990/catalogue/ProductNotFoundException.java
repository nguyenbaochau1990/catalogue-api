package io.github.nguyenbaochau1990.catalogue;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(Long id) {
        super("Produit introuvable : " + id);
    }
}