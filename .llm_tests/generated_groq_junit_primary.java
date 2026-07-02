package com.wissensalt.test.sar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.context.SecurityContextImpl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AppAuditorAwareTest {

    @Mock
    private SecurityContextHolder securityContextHolder;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private AppAuditorAware appAuditorAware;

    @BeforeEach
    public void setup() {
        SecurityContextHolder.setContext(securityContextHolder);
    }

    @Test
    public void testGetCurrentAuditor_WithValidAuthentication() {
        when(securityContextHolder.getContext()).thenReturn(new SecurityContextImpl(authentication));
        when(authentication.getName()).thenReturn("testUser");

        Optional<String> auditor = appAuditorAware.getCurrentAuditor();

        assertEquals("testUser", auditor.get());
    }

    @Test
    public void testGetCurrentAuditor_WithNullAuthentication() {
        when(securityContextHolder.getContext()).thenReturn(null);

        Optional<String> auditor = appAuditorAware.getCurrentAuditor();

        assertEquals("PUBLIC_USER", auditor.get());
    }

    @Test
    public void testGetCurrentAuditor_WithException() {
        when(securityContextHolder.getContext()).thenThrow(new RuntimeException());

        Optional<String> auditor = appAuditorAware.getCurrentAuditor();

        assertEquals("PUBLIC_USER", auditor.get());
    }

    @Test
    public void testGetCurrentAuditor_WithNullAuthenticationName() {
        when(securityContextHolder.getContext()).thenReturn(new SecurityContextImpl(authentication));
        when(authentication.getName()).thenReturn(null);

        Optional<String> auditor = appAuditorAware.getCurrentAuditor();

        assertEquals("PUBLIC_USER", auditor.get());
    }

    @Test
    public void testGetCurrentAuditor_WithEmptyAuthenticationName() {
        when(securityContextHolder.getContext()).thenReturn(new SecurityContextImpl(authentication));
        when(authentication.getName()).thenReturn("");

        Optional<String> auditor = appAuditorAware.getCurrentAuditor();

        assertEquals("", auditor.get());
    }

    @Test
    public void testGetCurrentAuditor_WithSecurityContextException() {
        doThrow(new RuntimeException()).when(securityContextHolder).getContext();

        Optional<String> auditor = appAuditorAware.getCurrentAuditor();

        assertEquals("PUBLIC_USER", auditor.get());
    }
}