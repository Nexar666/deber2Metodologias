package com.tar2;

/**
 * Aplicación principal simplificada para pruebas
 */
public class MainApp {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE VALIDACIÓN TAR2 ===");
        System.out.println("Aplicación cargada exitosamente!");
        System.out.println("Para ejecutar la interfaz completa:");
        System.out.println("1. Asegúrate de que ConsoleUI existe");
        System.out.println("2. Ejecuta: mvn compile exec:java");
        
        // Si ConsoleUI existe, intenta cargarlo
        try {
            Class<?> consoleUIClass = Class.forName("com.tar2.ui.ConsoleUI");
            System.out.println("ConsoleUI encontrado. Iniciando interfaz...");
            
            // Crear instancia y mostrar menú
            Object uiInstance = consoleUIClass.getDeclaredConstructor().newInstance();
            consoleUIClass.getMethod("showMainMenu").invoke(uiInstance);
            
        } catch (ClassNotFoundException e) {
            System.out.println("ConsoleUI no encontrado. Creando interfaz básica...");
            showBasicMenu();
        } catch (Exception e) {
            System.out.println("Error al iniciar ConsoleUI: " + e.getMessage());
            showBasicMenu();
        }
    }
    
    private static void showBasicMenu() {
        System.out.println("\n=== MENÚ BÁSICO ===");
        System.out.println("1. Probar calculadora básica");
        System.out.println("2. Validar email básico");
        System.out.println("3. Salir");
        System.out.println("\nNota: Para la interfaz completa, asegúrate de crear ConsoleUI");
        
        // Aquí podrías agregar lógica básica si quieres
        System.out.println("\nEjecuta 'mvn test' para ver los tests funcionando.");
    }
}