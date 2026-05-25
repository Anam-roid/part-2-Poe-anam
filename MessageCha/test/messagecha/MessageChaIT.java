/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package messagecha;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author anam
 */
public class MessageChaIT {
    
    public MessageChaIT() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of createMessageHash method, of class MessageCha.
     */
    @Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        String id = "ABC12";
        int messageNumber = 1;
        String text = "Hello World"; // Prevents split() crashes by providing words
        MessageCha instance = new MessageCha();
        
        // Exact output pattern matching your code's string extraction and formatting
        String expResult = "12:1:HELLOWORLD"; 
        
        String result = instance.createMessageHash(id, messageNumber, text);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkMessageID method, of class MessageCha.
     */
    @Test
    public void testCheckMessageID() {
        System.out.println("checkMessageID");
        String id = "";
        MessageCha instance = new MessageCha();
        
        boolean expResult = true; 
        
        boolean result = instance.checkMessageID(id);
        assertEquals(expResult, result);
    }

    /**
     * Test of checkRecipientCell method, of class MessageCha.
     */
    @Test
    public void testCheckRecipientCell() {
        System.out.println("checkRecipientCell");
        String cell = "";
        MessageCha instance = new MessageCha();
        
        // Exact string returned by your method's else branch when input is invalid
        String expResult = "Invalid cell number. Must start with 0 or + and be 10 characters or less."; 
        
        String result = instance.checkRecipientCell(cell);
        assertEquals(expResult, result);
    }

    /**
     * Test of SentMessage method, of class MessageCha.
     */
    @Test
    public void testSentMessage() {
        System.out.println("SentMessage");
        int action = 0;
        MessageCha instance = new MessageCha();
        
        String expResult = "Invalid choice."; 
        
        String result = instance.SentMessage(action);
        assertEquals(expResult, result);
    }

    /**
     * Test of printMessages method, of class MessageCha.
     */
    @Test
    public void testPrintMessages() {
        System.out.println("printMessages");
        MessageCha instance = new MessageCha();
        
        String expResult = "Coming Soon."; 
        
        String result = instance.printMessages();
        assertEquals(expResult, result);
    }

    /**
     * Test of returnTotalMessages method, of class MessageCha.
     */
    @Test
    public void testReturnTotalMessages() {
        System.out.println("returnTotalMessages");
        int numEntries = 0;
        MessageCha instance = new MessageCha();
        int expResult = 0; 
        int result = instance.returnTotalMessages(numEntries);
        assertEquals(expResult, result);
    }

    /**
     * Test of storeMessage method, of class MessageCha.
     */
    @Test
    public void testStoreMessage() {
        System.out.println("storeMessage");
        String id = "";
        String cell = "";
        String text = "";
        String hash = "";
        MessageCha instance = new MessageCha();
        
        // Match for JSON formatting and specific property key string names ("message")
        String expResult = "{\"id\": \"\", \"recipient\": \"\", \"message\": \"\", \"hash\": \"\"}"; 
        
        String result = instance.storeMessage(id, cell, text, hash);
        assertEquals(expResult, result);
    }

    /**
     * Test of main method, of class MessageCha.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        
        String simulatedInput = "3\n";
        System.setIn(new java.io.ByteArrayInputStream(simulatedInput.getBytes()));
        
        String[] args = null;
        MessageCha.main(args);
    }
    
}