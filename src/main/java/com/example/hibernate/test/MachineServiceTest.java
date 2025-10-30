package com.example.hibernate.test;

import com.example.hibernate.entities.Machine;
import com.example.hibernate.entities.Salle;
import com.example.hibernate.services.MachineService;
import com.example.hibernate.services.SalleService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MachineServiceTest {
    
    private MachineService machineService;
    private Machine machine;
    private Salle salle;
    private SalleService salleService;
    
    @BeforeEach
    public void setUp() {
        machineService = new MachineService();
        salleService = new SalleService();
        salle = new Salle("A101"); // Exemple de salle
        
        // Persister la salle avant d'utiliser
        salleService.create(salle);
        
        machine = new Machine();
        machine.setRef("MACH-001");
        machine.setDateAchat(new Date());
        machine.setSalle(salle);
        
        // Créer et persister la machine avant chaque test
        machineService.create(machine);
    }
    
    @AfterEach
    public void tearDown() {
        // Supprimer la machine après chaque test si elle existe
        Machine foundMachine = machineService.findById(machine.getId());
        if (foundMachine != null) {
            machineService.delete(foundMachine);
        }
        
        // Supprimer la salle après chaque test si elle existe
        Salle foundSalle = salleService.findById(salle.getId());
        if (foundSalle != null) {
            salleService.delete(foundSalle);
        }
    }
    
    @Test
    public void testCreate() {
        assertNotNull(machine.getId(), "Machine should have been created with an ID");
    }
    
    @Test
    public void testFindById() {
        Machine foundMachine = machineService.findById(machine.getId());
        assertNotNull(foundMachine, "Machine should be found");
        assertEquals(machine.getRef(), foundMachine.getRef(), "Found machine should match");
    }
    
    @Test
    public void testUpdate() {
        machine.setRef("MACH-002"); // Modifiez la référence pour tester la mise à jour
        boolean result = machineService.update(machine);
        assertTrue(result, "Machine should be updated successfully");
        
        Machine updatedMachine = machineService.findById(machine.getId());
        assertEquals("MACH-002", updatedMachine.getRef(), "Updated machine ref should match");
    }
    
    @Test
    public void testDelete() {
        boolean result = machineService.delete(machine);
        assertTrue(result, "Machine should be deleted successfully");
        
        Machine foundMachine = machineService.findById(machine.getId());
        assertNull(foundMachine, "Machine should not be found after deletion");
    }
    
    @Test
    public void testFindBetweenDate() {
        List<Machine> machines = machineService.findBetweenDate(
        new Date(System.currentTimeMillis() - 86400000), // Hier
        new Date() // Aujourd'hui
        );
        assertNotNull(machines, "Machines list should not be null");
        assertTrue(machines.size() > 0, "Machines list should contain at least one machine");
    }
}
