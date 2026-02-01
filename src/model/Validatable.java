package model;


public interface Validatable<T> {
    boolean validate(T input);
}