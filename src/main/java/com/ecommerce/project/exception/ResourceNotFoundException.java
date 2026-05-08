package com.ecommerce.project.exception;

public class ResourceNotFoundException extends RuntimeException {
    String resourceName;
    String field;
    String fieldName;
    Long fieldId;

    public ResourceNotFoundException() {
    }

    public ResourceNotFoundException(String field, String fieldName, String resourceName) {
        super(String.format("%s: %s olan %s bulunamadı!", field, fieldName, resourceName));
        this.resourceName = resourceName;
        this.field = field;
        this.fieldName = fieldName;
    }

    public ResourceNotFoundException(String field, Long fieldId, String resourceName) {
        super(String.format("%s: %d olan %s bulunamadı!", field, fieldId, resourceName));
        this.resourceName = resourceName;
        this.field = field;
        this.fieldId = fieldId;
    }
}
