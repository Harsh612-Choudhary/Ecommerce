package com.example.Ecommerce.exception;

public class ResourceNotFoundException extends RuntimeException {
    String resourceName;
    String fileName;
    String field;
    Long fieldId;

    public ResourceNotFoundException(String resourceName, String fileName, String field, Long fieldId) {
        super(String.format("Resource %s not found with name %s : %s", resourceName, fileName, fieldId));
        this.resourceName = resourceName;
        this.fileName = fileName;
        this.field = field;
    }

    public ResourceNotFoundException(String field, String resourceName, Long fieldId) {
        super(String.format("Resource %s not found with name %s : %s", resourceName, resourceName, fieldId));
        this.field = field;
        this.resourceName = resourceName;
        this.fieldId = fieldId;
    }


}
