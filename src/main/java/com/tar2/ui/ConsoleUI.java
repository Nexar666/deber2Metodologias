package com.tar2.ui;

import com.tar2.calculator.Calculator;
import com.tar2.service.UserService;
import com.tar2.validator.EmailValidator;

import java.util.Scanner;

/**
 * Interfaz de línea de comandos para interactuar con el usuario
 */
public class ConsoleUI {
    private final Scanner scanner;
    private final Calculator calculator;
    private final EmailValidator emailValidator;
    private final UserService userService;
    
    public ConsoleUI() {
        this.scanner = new Scanner(System.in);
        this.calculator = new Calculator();
        this.emailValidator = new EmailValidator();
        this.userService = new UserService(emailValidator);
    }
    
    /**
     * Muestra el menú principal
     */
    public void showMainMenu() {
        boolean exit = false;
        
        while (!exit) {
            System.out.println("\n=== SISTEMA DE VALIDACIÓN Y CÁLCULO TAR2 ===");
            System.out.println("1. Calculadora");
            System.out.println("2. Validación de Email");
            System.out.println("3. Gestión de Usuarios");
            System.out.println("4. Ejecutar todos los tests automáticamente");
            System.out.println("5. Salir");
            System.out.print("\nSeleccione una opción: ");
            
            String option = scanner.nextLine();
            
            switch (option) {
                case "1":
                    showCalculatorMenu();
                    break;
                case "2":
                    showEmailValidatorMenu();
                    break;
                case "3":
                    showUserServiceMenu();
                    break;
                case "4":
                    runAllTests();
                    break;
                case "5":
                    exit = true;
                    System.out.println("¡Gracias por usar el sistema!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        }
        scanner.close();
    }
    
    /**
     * Menú para la calculadora
     */
    private void showCalculatorMenu() {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n=== CALCULADORA ===");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Factorial");
            System.out.println("6. Potencia");
            System.out.println("7. Módulo (resto)");
            System.out.println("8. Módulo matemático");
            System.out.println("9. Raíz cuadrada");
            System.out.println("10. Realizar múltiples operaciones");
            System.out.println("11. Volver al menú principal");
            System.out.print("\nSeleccione una operación: ");
            
            String option = scanner.nextLine();
            
            switch (option) {
                case "1":
                    performAddition();
                    break;
                case "2":
                    performSubtraction();
                    break;
                case "3":
                    performMultiplication();
                    break;
                case "4":
                    performDivision();
                    break;
                case "5":
                    performFactorial();
                    break;
                case "6":
                    performPower();
                    break;
                case "7":
                    performModulo();
                    break;
                case "8":
                    performMathematicalModulo();
                    break;
                case "9":
                    performSquareRoot();
                    break;
                case "10":
                    performMultipleOperations();
                    break;
                case "11":
                    back = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
    
    /**
     * Menú para validación de emails
     */
    private void showEmailValidatorMenu() {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n=== VALIDACIÓN DE EMAIL ===");
            System.out.println("1. Validar email");
            System.out.println("2. Extraer dominio");
            System.out.println("3. Verificar si es email genérico");
            System.out.println("4. Verificar si es email corporativo");
            System.out.println("5. Validar dominio específico");
            System.out.println("6. Validar contra lista de dominios");
            System.out.println("7. Volver al menú principal");
            System.out.print("\nSeleccione una opción: ");
            
            String option = scanner.nextLine();
            
            switch (option) {
                case "1":
                    validateEmail();
                    break;
                case "2":
                    extractDomain();
                    break;
                case "3":
                    checkGenericEmail();
                    break;
                case "4":
                    checkCorporateEmail();
                    break;
                case "5":
                    checkSpecificDomain();
                    break;
                case "6":
                    validateDomainList();
                    break;
                case "7":
                    back = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
    
    /**
     * Menú para gestión de usuarios
     */
    private void showUserServiceMenu() {
        boolean back = false;
        
        while (!back) {
            System.out.println("\n=== GESTIÓN DE USUARIOS ===");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Iniciar sesión");
            System.out.println("3. Verificar estado de usuario");
            System.out.println("4. Cambiar contraseña");
            System.out.println("5. Verificar si usuario existe");
            System.out.println("6. Volver al menú principal");
            System.out.print("\nSeleccione una opción: ");
            
            String option = scanner.nextLine();
            
            switch (option) {
                case "1":
                    registerUser();
                    break;
                case "2":
                    loginUser();
                    break;
                case "3":
                    checkUserStatus();
                    break;
                case "4":
                    changePassword();
                    break;
                case "5":
                    checkUserExists();
                    break;
                case "6":
                    back = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
    
    // ========== MÉTODOS PARA CALCULADORA ==========
    
    private void performAddition() {
        System.out.println("\n=== SUMA ===");
        try {
            System.out.print("Ingrese primer número: ");
            int a = Integer.parseInt(scanner.nextLine());
            System.out.print("Ingrese segundo número: ");
            int b = Integer.parseInt(scanner.nextLine());
            
            int result = calculator.add(a, b);
            System.out.println("Resultado: " + a + " + " + b + " = " + result);
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar números válidos.");
        }
    }
    
    private void performSubtraction() {
        System.out.println("\n=== RESTA ===");
        try {
            System.out.print("Ingrese minuendo: ");
            int a = Integer.parseInt(scanner.nextLine());
            System.out.print("Ingrese sustraendo: ");
            int b = Integer.parseInt(scanner.nextLine());
            
            int result = calculator.subtract(a, b);
            System.out.println("Resultado: " + a + " - " + b + " = " + result);
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar números válidos.");
        }
    }
    
    private void performMultiplication() {
        System.out.println("\n=== MULTIPLICACIÓN ===");
        try {
            System.out.print("Ingrese primer factor: ");
            int a = Integer.parseInt(scanner.nextLine());
            System.out.print("Ingrese segundo factor: ");
            int b = Integer.parseInt(scanner.nextLine());
            
            int result = calculator.multiply(a, b);
            System.out.println("Resultado: " + a + " × " + b + " = " + result);
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar números válidos.");
        }
    }
    
    private void performDivision() {
        System.out.println("\n=== DIVISIÓN ===");
        try {
            System.out.print("Ingrese dividendo: ");
            int a = Integer.parseInt(scanner.nextLine());
            System.out.print("Ingrese divisor: ");
            int b = Integer.parseInt(scanner.nextLine());
            
            try {
                double result = calculator.divide(a, b);
                System.out.println("Resultado: " + a + " ÷ " + b + " = " + result);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar números válidos.");
        }
    }
    
    private void performFactorial() {
        System.out.println("\n=== FACTORIAL ===");
        try {
            System.out.print("Ingrese un número (0-20): ");
            int n = Integer.parseInt(scanner.nextLine());
            
            try {
                int result = calculator.factorial(n);
                System.out.println("Resultado: " + n + "! = " + result);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número válido.");
        }
    }
    
    private void performPower() {
        System.out.println("\n=== POTENCIA ===");
        try {
            System.out.print("Ingrese base: ");
            double base = Double.parseDouble(scanner.nextLine());
            System.out.print("Ingrese exponente (entero): ");
            int exponent = Integer.parseInt(scanner.nextLine());
            
            double result = calculator.power(base, exponent);
            System.out.println("Resultado: " + base + "^" + exponent + " = " + result);
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar números válidos.");
        }
    }
    
    private void performModulo() {
        System.out.println("\n=== MÓDULO (RESTO) ===");
        try {
            System.out.print("Ingrese dividendo: ");
            int a = Integer.parseInt(scanner.nextLine());
            System.out.print("Ingrese divisor: ");
            int b = Integer.parseInt(scanner.nextLine());
            
            try {
                int result = calculator.modulo(a, b);
                System.out.println("Resultado: " + a + " % " + b + " = " + result);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar números válidos.");
        }
    }
    
    private void performMathematicalModulo() {
        System.out.println("\n=== MÓDULO MATEMÁTICO ===");
        try {
            System.out.print("Ingrese dividendo: ");
            int a = Integer.parseInt(scanner.nextLine());
            System.out.print("Ingrese divisor: ");
            int b = Integer.parseInt(scanner.nextLine());
            
            try {
                int result = calculator.mathematicalModulo(a, b);
                System.out.println("Resultado: " + a + " mod " + b + " = " + result);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar números válidos.");
        }
    }
    
    private void performSquareRoot() {
        System.out.println("\n=== RAÍZ CUADRADA ===");
        try {
            System.out.print("Ingrese un número: ");
            double n = Double.parseDouble(scanner.nextLine());
            
            try {
                double result = calculator.sqrt(n);
                System.out.println("Resultado: √" + n + " = " + result);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar un número válido.");
        }
    }
    
    private void performMultipleOperations() {
        System.out.println("\n=== MÚLTIPLES OPERACIONES ===");
        try {
            System.out.print("Ingrese primer número: ");
            int a = Integer.parseInt(scanner.nextLine());
            System.out.print("Ingrese segundo número: ");
            int b = Integer.parseInt(scanner.nextLine());
            
            int sum = calculator.add(a, b);
            int sub = calculator.subtract(a, b);
            int mul = calculator.multiply(a, b);
            double div = calculator.divide(a, b);
            int mod = calculator.modulo(a, b);
            
            System.out.println("\nResultados para " + a + " y " + b + ":");
            System.out.println("Suma: " + sum);
            System.out.println("Resta: " + sub);
            System.out.println("Multiplicación: " + mul);
            System.out.println("División: " + div);
            System.out.println("Módulo: " + mod);
        } catch (NumberFormatException e) {
            System.out.println("Error: Debe ingresar números válidos.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error en operación: " + e.getMessage());
        }
    }
    
    // ========== MÉTODOS PARA VALIDACIÓN DE EMAIL ==========
    
    private void validateEmail() {
        System.out.println("\n=== VALIDAR EMAIL ===");
        System.out.print("Ingrese email: ");
        String email = scanner.nextLine();
        
        boolean isValid = emailValidator.isValidEmail(email);
        System.out.println("El email '" + email + "' es " + (isValid ? "VÁLIDO" : "INVÁLIDO"));
    }
    
    private void extractDomain() {
        System.out.println("\n=== EXTRAER DOMINIO ===");
        System.out.print("Ingrese email: ");
        String email = scanner.nextLine();
        
        String domain = emailValidator.extractDomain(email);
        if (!domain.isEmpty()) {
            System.out.println("Dominio extraído: " + domain);
        } else {
            System.out.println("No se pudo extraer dominio (email inválido)");
        }
    }
    
    private void checkGenericEmail() {
        System.out.println("\n=== VERIFICAR EMAIL GENÉRICO ===");
        System.out.print("Ingrese email: ");
        String email = scanner.nextLine();
        
        boolean isGeneric = emailValidator.isGenericEmail(email);
        System.out.println("El email '" + email + "' es " + (isGeneric ? "GENÉRICO" : "NO GENÉRICO"));
    }
    
    private void checkCorporateEmail() {
        System.out.println("\n=== VERIFICAR EMAIL CORPORATIVO ===");
        System.out.print("Ingrese email: ");
        String email = scanner.nextLine();
        
        boolean isCorporate = emailValidator.isCorporateEmail(email);
        System.out.println("El email '" + email + "' es " + (isCorporate ? "CORPORATIVO" : "NO CORPORATIVO"));
    }
    
    private void checkSpecificDomain() {
        System.out.println("\n=== VERIFICAR DOMINIO ESPECÍFICO ===");
        System.out.print("Ingrese email: ");
        String email = scanner.nextLine();
        System.out.print("Ingrese dominio a verificar: ");
        String domain = scanner.nextLine();
        
        boolean isFromDomain = emailValidator.isFromDomain(email, domain);
        System.out.println("El email '" + email + "' " + 
                          (isFromDomain ? "SÍ pertenece" : "NO pertenece") + 
                          " al dominio '" + domain + "'");
    }
    
    private void validateDomainList() {
        System.out.println("\n=== VALIDAR CONTRA LISTA DE DOMINIOS ===");
        System.out.print("Ingrese email: ");
        String email = scanner.nextLine();
        
        System.out.print("Ingrese dominios permitidos (separados por comas): ");
        String domainsInput = scanner.nextLine();
        String[] domains = domainsInput.split(",");
        
        // Limpiar espacios
        for (int i = 0; i < domains.length; i++) {
            domains[i] = domains[i].trim();
        }
        
        boolean isValid = emailValidator.isValidDomain(email, domains);
        System.out.println("El email '" + email + "' es " + 
                          (isValid ? "VÁLIDO" : "INVÁLIDO") + 
                          " para los dominios especificados");
    }
    
    // ========== MÉTODOS PARA GESTIÓN DE USUARIOS ==========
    
    private void registerUser() {
        System.out.println("\n=== REGISTRAR USUARIO ===");
        System.out.print("Ingrese email: ");
        String email = scanner.nextLine();
        System.out.print("Ingrese contraseña (mín 8 caracteres, 1 mayúscula, 1 número, 1 especial): ");
        String password = scanner.nextLine();
        
        try {
            boolean success = userService.registerUser(email, password);
            if (success) {
                System.out.println("Usuario registrado exitosamente.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private void loginUser() {
        System.out.println("\n=== INICIAR SESIÓN ===");
        System.out.print("Ingrese email: ");
        String email = scanner.nextLine();
        System.out.print("Ingrese contraseña: ");
        String password = scanner.nextLine();
        
        boolean success = userService.login(email, password);
        System.out.println("Login " + (success ? "EXITOSO" : "FALLIDO"));
    }
    
    private void checkUserStatus() {
        System.out.println("\n=== ESTADO DE USUARIO ===");
        System.out.print("Ingrese email: ");
        String email = scanner.nextLine();
        
        String status = userService.getUserStatus(email);
        System.out.println("Estado del usuario: " + status);
    }
    
    private void changePassword() {
        System.out.println("\n=== CAMBIAR CONTRASEÑA ===");
        System.out.print("Ingrese email: ");
        String email = scanner.nextLine();
        System.out.print("Ingrese contraseña actual: ");
        String oldPassword = scanner.nextLine();
        System.out.print("Ingrese nueva contraseña: ");
        String newPassword = scanner.nextLine();
        
        boolean success = userService.changePassword(email, oldPassword, newPassword);
        System.out.println("Cambio de contraseña " + (success ? "EXITOSO" : "FALLIDO"));
    }
    
    private void checkUserExists() {
        System.out.println("\n=== VERIFICAR USUARIO EXISTENTE ===");
        System.out.print("Ingrese email: ");
        String email = scanner.nextLine();
        
        boolean exists = userService.userExists(email);
        System.out.println("El usuario " + (exists ? "EXISTE" : "NO EXISTE") + " en el sistema.");
    }
    
    // ========== MÉTODO PARA EJECUTAR TESTS ==========
    
    private void runAllTests() {
        System.out.println("\n=== EJECUTANDO TESTS AUTOMÁTICOS ===");
        System.out.println("Esta función ejecuta las pruebas unitarias programáticamente.");
        System.out.println("Nota: Para una cobertura completa, use 'mvn test' en la terminal.\n");
        
        // Aquí podrías agregar lógica para ejecutar tests programáticamente
        System.out.println("Funcionalidad en desarrollo...");
        System.out.println("Por ahora, ejecute 'mvn test' en la terminal para ver todos los tests.");
    }
}