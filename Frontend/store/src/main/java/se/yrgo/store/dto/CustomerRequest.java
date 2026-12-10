package se.yrgo.store.dto;

public record CustomerRequest(String name, String address, String email, String password) {
}
