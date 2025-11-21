/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poe3;

/**
 *
 * @author RC_Student_Lab
 */
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.Random;
import java.util.Arrays;

import javax.swing.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Comparator;


public class App { // Class name: App

    // User info
    String firstname;
    String lastname;
    String registredUsername;
    String loginUserName;
    String registeredPassword;
    String registeredPhone;

    // Message storage
    ArrayList<String> disregardMessage = new ArrayList<>();
    ArrayList<String> storeMessage = new ArrayList<>();
    ArrayList<String> sentMessage = new ArrayList<>();
    ArrayList<String> recipientPhone = new ArrayList<>();
    ArrayList<String> hashID = new ArrayList<>();
    ArrayList<String> uniqueMessageID = new ArrayList<>();

    // Validate username
    public boolean checkUserName(String username) {
        return username != null && username.contains("_") && username.length() <= 5;
    }

    // Validate password
    public boolean checkPasswordComplexity(String password) {
        return password != null && password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[!@#$%^&*_+=-])(?=\\S+$).{8,}$");
    }

    // Validate phone
    public boolean checkCellphoneNumber(String cellphone) {
        if (cellphone == null) return false;
        return cellphone.matches("^(\\+27|0)[6-8][0-9]{8}$") && (cellphone.startsWith("+27") || cellphone.length() <= 10);
    }

    // Validate message ID length
    public boolean checkMessageIdLength(String messageId) {
        return messageId.length() <= 10;
    }

    // Get recipient phone length
    public int checkRecipientCellLength(String cellphone) {
        return cellphone.length();
    }

    // User registration
    public String registerUser() {
        String userName, userPassword, userCellNumber;

        // Input names
        firstname = JOptionPane.showInputDialog(null, "Please enter your first name:", "First Name Input", JOptionPane.PLAIN_MESSAGE);
        lastname = JOptionPane.showInputDialog(null, "Please enter your last name:", "Last Name Input", JOptionPane.PLAIN_MESSAGE);

        if (firstname == null || lastname == null) return "Registration cancelled";

        // Username loop
        do {
            userName = JOptionPane.showInputDialog(null, "Enter your username (max 5 chars, must contain '_'):", "Username Registration", JOptionPane.PLAIN_MESSAGE);
            if (userName == null) return "Registration cancelled";
            if (!checkUserName(userName)) JOptionPane.showMessageDialog(null, "Invalid username: ensure it contains an underscore and is no more than 5 characters.");
        } while (!checkUserName(userName));
        registredUsername = userName;
        JOptionPane.showMessageDialog(null, "Username successfully captured.");

        // Password loop
        do {
            userPassword = JOptionPane.showInputDialog(null, "Enter your password (min 8 chars, must contain uppercase, number, and special character):", "Password Registration", JOptionPane.PLAIN_MESSAGE);
            if (userPassword == null) return "Registration cancelled";
            if (!checkPasswordComplexity(userPassword)) JOptionPane.showMessageDialog(null, "Invalid password: must contain at least eight characters, a capital letter, a number, and a special character.");
        } while (!checkPasswordComplexity(userPassword));
        registeredPassword = userPassword;
        JOptionPane.showMessageDialog(null, "Password successfully captured.");

        // Cellphone loop
        do {
            userCellNumber = JOptionPane.showInputDialog(null, "Enter your cellphone number (e.g., +27... or 0...):", "Cellphone Registration", JOptionPane.PLAIN_MESSAGE);
            if (userCellNumber == null) return "Registration cancelled";
            if (!checkCellphoneNumber(userCellNumber)) JOptionPane.showMessageDialog(null, "Invalid cellphone number: must contain international code (+27) or local code (0).");
        } while (!checkCellphoneNumber(userCellNumber));
        registeredPhone = userCellNumber;
        JOptionPane.showMessageDialog(null, "Cellphone number successfully added.");

        JOptionPane.showMessageDialog(null, "User registration complete for " + registredUsername + ".");
        return "Registration successful";
    }

    // User login
    public boolean loginUser() {
        loginUserName = JOptionPane.showInputDialog(null, "Enter your username:", "User Login", JOptionPane.PLAIN_MESSAGE);
        String loginPassword = JOptionPane.showInputDialog(null, "Enter your password:", "User Login", JOptionPane.PLAIN_MESSAGE);

        if (loginUserName != null && loginPassword != null &&
            loginUserName.equals(registredUsername) && loginPassword.equals(registeredPassword)) {

            JOptionPane.showMessageDialog(null, "Welcome " + firstname + " " + lastname + ". It is great to see you again.");
            JOptionPane.showMessageDialog(null, "Login successful!");
            JOptionPane.showMessageDialog(null, "Welcome to QuickChat!");

            // Main menu loop
            String menu = """
            Welcome to QuickChat!
            Please choose an option:
            1. Send Message
            2. Message Management
            3. Message Reports
            4. Exit
            """;

            while (true) {
                String input = JOptionPane.showInputDialog(null, menu, "QuickChat Menu", JOptionPane.PLAIN_MESSAGE);
                
                // Added check for null input (Cancel button)
                if (input == null) continue;

                switch (input.trim()) {
                    case "1" -> SentMessage();
                    case "2" -> messageManagement();
                    case "3" -> messageReports();
                    case "4" -> {
                        JOptionPane.showMessageDialog(null, "Exiting QuickChat, goodbye!!");
                        System.exit(0);
                    }
                    default -> JOptionPane.showMessageDialog(null, "Invalid option. Please enter 1, 2, 3 or 4.");
                }
            }

        } else {
            JOptionPane.showMessageDialog(null, "Unsuccessful login, please try again");
            return false;
        }
    }

    // Return login status
    public String returnLoginStatus() {
        return loginUser() ? "successful login" : "unsuccessful login, please try again";
    }

    // Create message hash
    public String createMessageHash(String messageId, String messageContent) {
        String msgContent = messageContent.toUpperCase().replaceAll("[^A-Z\\s]", "");
        String[] words = msgContent.split("\\s+");
        String firstTwoNumbers = messageId.length() >= 2 ? messageId.substring(0, 2) : (messageId.length() == 1 ? messageId.substring(0, 1) + "0" : "00");
        String firstWord = words.length > 0 ? words[0] : "";
        String lastWord = words.length > 1 ? words[words.length - 1] : firstWord;
        return String.format("%s:%s:%s", firstTwoNumbers, firstWord, lastWord).toUpperCase();
    }

    // Send message
    public void SentMessage() {
        String recipientNumber;
        do {
            recipientNumber = JOptionPane.showInputDialog(null, "Enter the recipient's phone number:", "Recipient Number Input", JOptionPane.PLAIN_MESSAGE);
            if (recipientNumber == null) return;
            if (!checkCellphoneNumber(recipientNumber)) JOptionPane.showMessageDialog(null, "Invalid recipient number");
        } while (!checkCellphoneNumber(recipientNumber));

        checkRecipientCellLength(recipientNumber);

        String messageNumber = JOptionPane.showInputDialog(null, "How many messages do you want to send?", "Message Count Input", JOptionPane.PLAIN_MESSAGE);
        
        // Added check for null input (Cancel button)
        if (messageNumber == null || messageNumber.trim().isEmpty()) return;

        try {
            int messageCount = Integer.parseInt(messageNumber);
            for (int i = 0; i < messageCount; i++) {
                String messageContent;
                do {
                    messageContent = JOptionPane.showInputDialog(null, String.format("Enter your message (%d of %d, max 250 characters):", i + 1, messageCount), "Message Content Input", JOptionPane.PLAIN_MESSAGE);
                    if (messageContent == null) return;
                    if (messageContent.length() > 250) JOptionPane.showMessageDialog(null, "Please enter a message of less than 250 characters.");
                } while (messageContent.length() > 250);

                String[] options = {"Send Message", "Store Message to send later", "Disregard Message"};
                int actions = JOptionPane.showOptionDialog(null, "What action do you want to take with this message?", "Message Action", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);

                String id = checkMessageId();
                String hash = createMessageHash(id, messageContent);

                if (!checkMessageIdLength(id)) {
                    JOptionPane.showMessageDialog(null, "Internal Error: Generated Message ID is too long.");
                    return;
                }

                // Handle message actions
                switch (actions) {
                    case 0 -> {
                        sentMessage.add(messageContent);
                        uniqueMessageID.add(id);
                        recipientPhone.add(recipientNumber);
                        hashID.add(hash);
                        JOptionPane.showMessageDialog(null, "Message sent! \n Message ID: " + id + "\n Hash ID: " + hash);
                    }
                    case 1 -> {
                        storeMessage.add(messageContent);
                        JOptionPane.showMessageDialog(null, "Message stored for later.");
                    }
                    case 2 -> {
                        disregardMessage.add(messageContent);
                        JOptionPane.showMessageDialog(null, "Message disregarded.");
                    }
                    default -> {}
                }
            }

            printMessages();
            JOptionPane.showMessageDialog(null, "Total messages sent: " + returnTotalMessages());
            String jsonFilename = JOptionPane.showInputDialog(null, "Enter filename to store sent messages as JSON (e.g., messages.json):", "JSON Export", JOptionPane.PLAIN_MESSAGE);
            if (jsonFilename != null && !jsonFilename.trim().isEmpty()) {
                storeMessagesAsJson(jsonFilename.trim());
            }

        } catch (NumberFormatException e) {
            // Corrected error handling: informs user and returns to menu.
            JOptionPane.showMessageDialog(null, "Please enter a valid number for message count.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Generate message ID
    public String checkMessageId() {
        Random r = new Random();
        long randomNum = r.nextLong(9_000_000_000L) + 1_000_000_000L; 
        return Long.toString(randomNum);
    }

    // Total sent messages
    public int returnTotalMessages() {
        return sentMessage.size();
    }

    // Display messages
    public void printMessages() {
        if (sentMessage.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No message was sent.");
            return;
        }
        StringBuilder display = new StringBuilder("SENT MESSAGES\n");
        for (int i = 0; i < sentMessage.size(); i++) {
            display.append("\nMessage ").append(i + 1).append(":\n");
            display.append("\tMessage ID:\t").append(uniqueMessageID.get(i)).append("\n");
            display.append("\tMessage Hash:\t").append(hashID.get(i)).append("\n");
            display.append("\tRecipient:\t").append(recipientPhone.get(i)).append("\n");
            display.append("\tMessage:\t").append(sentMessage.get(i)).append("\n");
        }
        JOptionPane.showMessageDialog(null, display.toString());
    }

    // Store messages as JSON
    public void storeMessagesAsJson(String filename) {
        if (sentMessage.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No sent messages to store in JSON.", "No Data", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        List<Map<String, String>> messagesList = new ArrayList<>();
        for (int i = 0; i < sentMessage.size(); i++) {
            Map<String, String> messageData = new HashMap<>();
            messageData.put("id", uniqueMessageID.get(i));
            messageData.put("hash", hashID.get(i));
            messageData.put("recipient", recipientPhone.get(i));
            // Escape quotes in content for valid JSON
            messageData.put("content", sentMessage.get(i).replace("\"", "\\\"")); 
            messagesList.add(messageData);
        }

        StringBuilder jsonBuilder = new StringBuilder("[\n");
        for (int i = 0; i < messagesList.size(); i++) {
            Map<String, String> msg = messagesList.get(i);
            jsonBuilder.append("  {\n");
            jsonBuilder.append("    \"message_id\": \"").append(msg.get("id")).append("\",\n");
            jsonBuilder.append("    \"hash_id\": \"").append(msg.get("hash")).append("\",\n");
            jsonBuilder.append("    \"recipient_phone\": \"").append(msg.get("recipient")).append("\",\n");
            jsonBuilder.append("    \"message_content\": \"").append(msg.get("content")).append("\"\n");
            jsonBuilder.append("  }").append(i < messagesList.size() - 1 ? ",\n" : "\n");
        }
        jsonBuilder.append("]\n");

        try (FileWriter file = new FileWriter(filename)) {
            file.write(jsonBuilder.toString());
            JOptionPane.showMessageDialog(null, "Successfully stored " + sentMessage.size() + " messages to " + filename + "!", "JSON Export Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "An error occurred while writing the file: " + e.getMessage(), "File Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Message Management Menu
    public void messageManagement(){
        String[] options = {"Search by Id","Delete by Hash", "Return to Menu"};
        int action = JOptionPane.showOptionDialog(null,"Message Management","Management",JOptionPane.DEFAULT_OPTION,JOptionPane.INFORMATION_MESSAGE,null,options,options[0]);
        
        // Check for dialog close/cancel
        if (action == JOptionPane.CLOSED_OPTION) return;

        switch (action){
            case 0 -> searchById();
            case 1 -> deleteByHash();
            case 2 -> {}
            default -> {}
        }
    }
    
    // Search Message by ID (Part 3 Requirement 2.c)
    public void searchById(){
        String uniqueId = JOptionPane.showInputDialog(null, "Enter the unique ID of the message you want to search:", "Search by ID", JOptionPane.PLAIN_MESSAGE);
        if(uniqueId == null || uniqueId.trim().isEmpty()){
            return;
        }
        
        if (uniqueMessageID.isEmpty()) {
            JOptionPane.showMessageDialog(null,"No sent messages to search.", "Search Result", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        int index = uniqueMessageID.indexOf(uniqueId); 
        
        if(index == -1){
            JOptionPane.showMessageDialog(null,"Message with ID '" + uniqueId + "' was not found.", "Search Result", JOptionPane.WARNING_MESSAGE);
        } else {
            String hash = hashID.get(index);
            String recipient = recipientPhone.get(index);
            String content = sentMessage.get(index);
            
            StringBuilder display = new StringBuilder("\n*** MESSAGE DETAILS (Index: " + (index + 1) + ") ***\n");
            display.append("\tMessage ID:\t").append(uniqueId).append("\n");
            display.append("\tMessage Hash:\t").append(hash).append("\n");
            display.append("\tRecipient:\t").append(recipient).append("\n");
            display.append("\tContent:\t").append(content).append("\n");
            
            JOptionPane.showMessageDialog(null, display.toString(), "Message Found", JOptionPane.INFORMATION_MESSAGE);
        }
    }
    
    // Delete Message by Hash (Part 3 Requirement 2.e)
    public void deleteByHash() {
        String hashToDelete = JOptionPane.showInputDialog(null, "Enter the message hash ID you want to delete:", "Delete by Hash", JOptionPane.PLAIN_MESSAGE);
        if(hashToDelete == null || hashToDelete.trim().isEmpty()){
            return;
        }
        
        if (hashID.isEmpty()) {
            JOptionPane.showMessageDialog(null,"No sent messages to delete.", "Deletion Result", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        int index = hashID.indexOf(hashToDelete); 
        
        if(index == -1){
            JOptionPane.showMessageDialog(null,"Message with Hash ID '" + hashToDelete + "' was not found.", "Deletion Result", JOptionPane.WARNING_MESSAGE);
        } else {
            // Requirement: Save the deleted message content to the disregardMessage array
            disregardMessage.add(sentMessage.get(index)); 
            
            String deletedId = uniqueMessageID.remove(index);
            String deletedHash = hashID.remove(index);
            recipientPhone.remove(index);
            sentMessage.remove(index);
            
            JOptionPane.showMessageDialog(null, 
                "Message successfully deleted!\n" +
                "Deleted Message ID: " + deletedId + "\n" +
                "Deleted Hash ID: " + deletedHash, 
                "Deletion Successful", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    // Menu for Message Reports
    public void messageReports() {
        String[] options = {"Sender & Recipient", "Longest Message", "Search by Recipient", "Display Full Report", "Return to Menu"};
        int action = JOptionPane.showOptionDialog(null, "Message Reporting Menu", "Reports", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);
        
        // Check for dialog close/cancel
        if (action == JOptionPane.CLOSED_OPTION) return;

        switch (action) {
            case 0 -> displaySenderAndRecipient();
            case 1 -> displayLongestSentMessage();
            case 2 -> searchForMessageByRecipient();
            case 3 -> displayFullReport();
            case 4 -> {}
            default -> {}
        }
    }

    // Display the sender and recipient of all sent messages. (Part 3 Requirement 2.a)
    public void displaySenderAndRecipient() {
        if (sentMessage.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages sent yet to display sender and recipient.", "Report", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder display = new StringBuilder("SENDER AND RECIPIENT REPORT\n");
        display.append("Sender: ").append(registeredPhone).append(" (You)\n\n");
        
        for (int i = 0; i < recipientPhone.size(); i++) {
            display.append("Message ").append(i + 1).append(":\n");
            display.append("\tRecipient:\t").append(recipientPhone.get(i)).append("\n");
        }
        JOptionPane.showMessageDialog(null, display.toString(), "Sender/Recipient Report", JOptionPane.PLAIN_MESSAGE);
    }

    // Display the longest sent message. (Part 3 Requirement 2.b)
    public void displayLongestSentMessage() {
        if (sentMessage.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages sent yet to find the longest message.", "Report", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String longestMessage = sentMessage.stream()
            .max(Comparator.comparingInt(String::length))
            .orElse(null);
        
        int length = longestMessage.length();
        int index = sentMessage.indexOf(longestMessage);

        String recipient = recipientPhone.get(index);
        String id = uniqueMessageID.get(index);

        String display = String.format(
            "LONGEST SENT MESSAGE\n\n" +
            "Length: %d characters\n" +
            "Message ID: %s\n" +
            "Recipient: %s\n" +
            "Content:\n\"%s\"", 
            length, id, recipient, longestMessage
        );
        
        JOptionPane.showMessageDialog(null, display, "Longest Message Report", JOptionPane.PLAIN_MESSAGE);
    }

    // Search for all messages sent to a particular recipient. (Part 3 Requirement 2.d)
    public void searchForMessageByRecipient() {
        String searchRecipient = JOptionPane.showInputDialog(null, "Enter the recipient's phone number to search:", "Search by Recipient", JOptionPane.PLAIN_MESSAGE);
        if (searchRecipient == null || searchRecipient.trim().isEmpty()) return;

        if (recipientPhone.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages sent yet.", "Search Result", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder display = new StringBuilder("MESSAGES SENT TO: ").append(searchRecipient).append("\n");
        int count = 0;

        for (int i = 0; i < recipientPhone.size(); i++) {
            if (recipientPhone.get(i).equals(searchRecipient)) {
                count++;
                display.append("\n--- Message ").append(count).append(" ---\n");
                display.append("  ID: ").append(uniqueMessageID.get(i)).append("\n");
                display.append("  Hash: ").append(hashID.get(i)).append("\n");
                display.append("  Content: ").append(sentMessage.get(i)).append("\n");
            }
        }

        if (count == 0) {
            JOptionPane.showMessageDialog(null, "No messages found for recipient: " + searchRecipient, "Search Result", JOptionPane.WARNING_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, display.toString(), "Recipient Search Results", JOptionPane.PLAIN_MESSAGE);
        }
    }

    // Display a report that lists the full details of all sent messages. (Part 3 Requirement 2.f)
    public void displayFullReport() {
        printMessages();
    }
    
    // Helper method to populate arrays with test data (Part 3 Requirement 3)
    public void populateTestData() {
        // Test Data Message 1
        String recipient = "+2783457896";
        String content = "Did you get the cake?";
        String testId = "1234567890";
        String testHash = createMessageHash(testId, content);

        uniqueMessageID.add(testId);
        recipientPhone.add(recipient);
        sentMessage.add(content);
        hashID.add(testHash);
        
        // Test Data Message 2 (for longest message test)
        String recipient2 = "0821112222";
        String content2 = "Remember to bring the longest message ever so the search function works correctly!";
        String testId2 = "9876543210";
        String testHash2 = createMessageHash(testId2, content2);

        uniqueMessageID.add(testId2);
        recipientPhone.add(recipient2);
        sentMessage.add(content2);
        hashID.add(testHash2);
        
        JOptionPane.showMessageDialog(null, "Test data populated for 2 messages.", "Test Setup", JOptionPane.INFORMATION_MESSAGE);
    }
    
    
    }

//end of class
    

