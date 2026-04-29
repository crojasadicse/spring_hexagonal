package com.todo.hexagonal.domain.model;

public class Student {

    private Long id;
    private String name;
    private String lastname;
    private String address;
    private String email;

    // Constructor vacío
    public Student() {
    }

    // Constructor con todas las propiedades
    public Student(Long id, String name, String lastname, String address, String email) {
        this.id = id;
        this.name = name;
        this.lastname = lastname;
        this.address = address;
        this.email = email;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Patrón Builder
    public static class Builder {
        private Long id;
        private String name;
        private String lastname;
        private String address;
        private String email;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder lastname(String lastname) {
            this.lastname = lastname;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Student build() {
            return new Student(id, name, lastname, address, email);
        }
    }

    public static Builder builder() {
        return new Builder();
    }
}
