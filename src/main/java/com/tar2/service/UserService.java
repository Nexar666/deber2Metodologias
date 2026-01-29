package com.tar2.service;

import com.tar2.validator.EmailValidator;

/**
 * Servicio para gestión de usuarios con validación de email.
 */
public class UserService {
    
    private final EmailValidator emailValidator;
    
    public UserService() {
        this.emailValidator = new EmailValidator();
    }
    
    public UserService(EmailValidator emailValidator) {
        this.emailValidator = emailValidator;
    }
    
    /**
     * Registra un nuevo usuario.
     * @param email Email del usuario
     * @param password Contraseña del usuario
     * @return true si el registro fue exitoso
     * @throws IllegalArgumentException si el email o contraseña no son válidos
     */
    public boolean registerUser(String email, String password) {
        validateEmail(email);
        validatePassword(password);
        
        // Simular registro en base de datos
        System.out.println("[INFO] Usuario registrado exitosamente: " + email);
        return true;
    }
    
    /**
     * Valida credenciales de usuario.
     * @param email Email del usuario
     * @param password Contraseña del usuario
     * @return true si las credenciales son válidas
     */
    public boolean login(String email, String password) {
        if (!emailValidator.isValidEmail(email)) {
            System.out.println("[ERROR] Email inválido: " + email);
            return false;
        }
        
        if (password == null || password.length() < 8) {
            System.out.println("[ERROR] Contraseña muy corta");
            return false;
        }
        
        // Simular validación en base de datos
        boolean isValid = isValidUser(email, password);
        if (isValid) {
            System.out.println("[INFO] Login exitoso para: " + email);
        } else {
            System.out.println("[ERROR] Credenciales incorrectas para: " + email);
        }
        
        return isValid;
    }
    
    /**
     * Obtiene el estado de un usuario.
     * @param email Email del usuario
     * @return Estado del usuario (ADMIN, TEST_USER, ACTIVE, INVALID_EMAIL)
     */
    public String getUserStatus(String email) {
        if (!emailValidator.isValidEmail(email)) {
            return "INVALID_EMAIL";
        }
        
        // Simular consulta a base de datos
        if (email.contains("admin") || email.contains("administrator")) {
            return "ADMIN";
        } else if (email.contains("test") || email.contains("demo")) {
            return "TEST_USER";
        } else {
            return "ACTIVE";
        }
    }
    
    /**
     * Cambia la contraseña de un usuario.
     * @param email Email del usuario
     * @param oldPassword Contraseña actual
     * @param newPassword Nueva contraseña
     * @return true si el cambio fue exitoso
     */
    public boolean changePassword(String email, String oldPassword, String newPassword) {
        if (!login(email, oldPassword)) {
            return false;
        }
        
        validatePassword(newPassword);
        System.out.println("[INFO] Contraseña cambiada exitosamente para: " + email);
        return true;
    }
    
    /**
     * Verifica si un usuario existe en el sistema.
     * @param email Email del usuario
     * @return true si el usuario existe
     */
    public boolean userExists(String email) {
        if (!emailValidator.isValidEmail(email)) {
            return false;
        }
        
        // Simular consulta a base de datos
        return !email.contains("nonexistent") && !email.contains("deleted");
    }
    
    private void validateEmail(String email) {
        if (!emailValidator.isValidEmail(email)) {
            throw new IllegalArgumentException("Formato de email inválido: " + email);
        }
    }
    
    private void validatePassword(String password) {
        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 8 caracteres");
        }
        
        // Validación adicional de complejidad
        if (!password.matches(".*[A-Z].*")) {
            throw new IllegalArgumentException("La contraseña debe contener al menos una letra mayúscula");
        }
        
        if (!password.matches(".*[0-9].*")) {
            throw new IllegalArgumentException("La contraseña debe contener al menos un número");
        }
        
        if (!password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*")) {
            throw new IllegalArgumentException("La contraseña debe contener al menos un carácter especial");
        }
    }
    
    private boolean isValidUser(String email, String password) {
        // Simulación simple de validación
        // En un caso real, esto consultaría una base de datos
        return "SecurePass123!".equals(password) || 
               email.startsWith("test") || 
               email.contains("admin");
    }
}