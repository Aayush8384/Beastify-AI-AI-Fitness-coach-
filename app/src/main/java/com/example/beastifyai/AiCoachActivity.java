package com.example.beastifyai;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AiCoachActivity extends AppCompatActivity {
    private RecyclerView chatRecyclerView;
    private EditText messageInput;
    private ImageButton sendButton;
    private List<ChatMessage> chatMessages;
    private ChatAdapter chatAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ai_coach);

        // Initialize views
        chatRecyclerView = findViewById(R.id.chatRecyclerView);
        messageInput = findViewById(R.id.messageInput);
        sendButton = findViewById(R.id.sendButton);

        // Initialize chat messages
        chatMessages = new ArrayList<>();
        chatAdapter = new ChatAdapter(chatMessages);

        // Set up RecyclerView
        chatRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        chatRecyclerView.setAdapter(chatAdapter);

        // Add welcome message
        addMessage("AI Coach", "Hello! I'm your AI fitness coach. How can I help you today? You can ask me about:\n" +
                "- Workout techniques\n" +
                "- Nutrition advice\n" +
                "- Recovery tips\n" +
                "- Fitness goals");

        // Set up send button click listener
        sendButton.setOnClickListener(v -> {
            String message = messageInput.getText().toString().trim();
            if (!message.isEmpty()) {
                // Add user message
                addMessage("You", message);
                messageInput.setText("");

                // Generate AI response
                generateAiResponse(message);
            }
        });
    }

    private void addMessage(String sender, String message) {
        chatMessages.add(new ChatMessage(sender, message));
        chatAdapter.notifyItemInserted(chatMessages.size() - 1);
        chatRecyclerView.smoothScrollToPosition(chatMessages.size() - 1);
    }

    private void generateAiResponse(String userMessage) {
        // Simulate AI response (replace with actual AI integration)
        String response;
        userMessage = userMessage.toLowerCase();

        if (userMessage.contains("workout") || userMessage.contains("exercise")) {
            response = "For effective workouts, remember to:\n" +
                    "1. Warm up properly\n" +
                    "2. Maintain proper form\n" +
                    "3. Stay hydrated\n" +
                    "4. Follow progressive overload\n" +
                    "Would you like specific exercises for any muscle group?";
        } else if (userMessage.contains("nutrition") || userMessage.contains("diet") || userMessage.contains("food")) {
            response = "For optimal nutrition:\n" +
                    "1. Eat plenty of protein (1.6-2.2g/kg body weight)\n" +
                    "2. Include complex carbs for energy\n" +
                    "3. Don't forget healthy fats\n" +
                    "4. Stay hydrated (2-3 liters/day)\n" +
                    "Would you like a sample meal plan?";
        } else if (userMessage.contains("recovery") || userMessage.contains("rest") || userMessage.contains("sore")) {
            response = "For better recovery:\n" +
                    "1. Get 7-9 hours of sleep\n" +
                    "2. Stay hydrated\n" +
                    "3. Consider foam rolling\n" +
                    "4. Take rest days between intense workouts\n" +
                    "Would you like more specific recovery tips?";
        } else {
            response = "I'm here to help with your fitness journey! Feel free to ask about:\n" +
                    "- Workout techniques\n" +
                    "- Nutrition advice\n" +
                    "- Recovery tips\n" +
                    "- Fitness goals";
        }

        // Add AI response after a short delay
        chatRecyclerView.postDelayed(() -> addMessage("AI Coach", response), 1000);
    }

    // Chat Message class
    public static class ChatMessage {
        String sender;
        String message;

        ChatMessage(String sender, String message) {
            this.sender = sender;
            this.message = message;
        }
    }
} 