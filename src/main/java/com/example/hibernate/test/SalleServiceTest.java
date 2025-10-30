package com.example.hibernate.test;

import com.example.hibernate.entities.Salle;
import com.example.hibernate.services.SalleService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SalleServiceTest {
    
    private SalleService salleService;
    private Salle salle;
    
    @BeforeEach
    public void setUp() {
        salleService = new SalleService();
        salle = new Salle();
        salle.setCode("A101"); // Exemple de code pour la salle
        
        // Créer et persister la salle avant chaque test
        salleService.create(salle);
    }
    
    @AfterEach
    public void tearDown() {
        // Supprimer la salle après chaque test si elle existe
        Salle foundSalle = salleService.findById(salle.getId());
        if (foundSalle != null) {
            salleService.delete(foundSalle);
        }
    }
    
    @Test
    public void testCreate() {
        assertNotNull(salle.getId(), "Salle should have been created with an ID");
    }
    
    @Test
    public void testFindById() {
        Salle foundSalle = salleService.findById(salle.getId());
        assertNotNull(foundSalle, "Salle should be found");
        assertEquals(salle.getCode(), foundSalle.getCode(), "Found salle should match");
    }
    
    @Test
    public void testUpdate() {
        salle.setCode("B202"); // Modifiez le code pour tester la mise à jour
        boolean result = salleService.update(salle);
        assertTrue(result, "Salle should be updated successfully");
        
        Salle updatedSalle = salleService.findById(salle.getId());
        assertEquals("B202", updatedSalle.getCode(), "Updated salle code should match");
    }
    
    @Test
    public void testDelete() {
        boolean result = salleService.delete(salle);
        assertTrue(result, "Salle should be deleted successfully");
        
        Salle foundSalle = salleService.findById(salle.getId());
        assertNull(foundSalle, "Salle should not be found after deletion");
    }
    
    @Test
    public void testFindAll() {
        List<Salle> salles = salleService.findAll();
        assertNotNull(salles, "Salles list should not be null");
        assertTrue(salles.size() > 0, "Salles list should contain at least one salle");
    }
}
