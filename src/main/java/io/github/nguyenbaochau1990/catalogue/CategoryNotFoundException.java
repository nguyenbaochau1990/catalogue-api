package io.github.nguyenbaochau1990.catalogue;

public class CategoryNotFoundException extends RuntimeException {
    public CategoryNotFoundException(Long id) {
        super("Category introuvable : " + id);
    }
}
