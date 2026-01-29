package com.tar2.validator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class EmailValidatorSimpleTest {
    
    private EmailValidator emailValidator;
    
    @BeforeEach
    void setUp() {
        emailValidator = new EmailValidator();
    }
    
    @Test
    void testBasicValidEmails() { 
        assertTrue(emailValidator.isValidEmail("test@example.com"));
        assertTrue(emailValidator.isValidEmail("user@domain.com"));
        assertTrue(emailValidator.isValidEmail("a@b.co"));
    }
    
    @Test
    void testBasicInvalidEmails() {
        assertFalse(emailValidator.isValidEmail(null));
        assertFalse(emailValidator.isValidEmail(""));
        assertFalse(emailValidator.isValidEmail(" "));
        assertFalse(emailValidator.isValidEmail("invalid"));
        assertFalse(emailValidator.isValidEmail("@domain.com"));
        assertFalse(emailValidator.isValidEmail("user@"));
    }
    
    @Test 
    void testExtractDomain() {
        assertEquals("example.com", emailValidator.extractDomain("test@example.com"));
        assertEquals("", emailValidator.extractDomain("invalid"));
    }
}