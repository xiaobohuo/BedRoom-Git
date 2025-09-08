package com.dom.bedroom;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ChatAdapter adapter;
    private List<ChatMessage> messageList;
    private EditText editText;
    private Button button;
    private ChatDecoration itemDecoration;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.layout_main);

        recyclerView = findViewById(R.id.recyclerView);
        editText = findViewById(R.id.editText);
        button = findViewById(R.id.button);

        messageList = new ArrayList<>();
        adapter = new ChatAdapter(messageList);

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);
        itemDecoration = new ChatDecoration(this);
        recyclerView.addItemDecoration(itemDecoration);

        button.setOnClickListener(v -> {
            String question = editText.getText().toString();
            if (!question.isEmpty()) {
                // 添加用户消息
                ChatMessage userMessage = new ChatMessage(question, true);
                messageList.add(userMessage);
                if (itemDecoration != null) {
                    recyclerView.removeItemDecoration(itemDecoration);
                }
                itemDecoration = new ChatDecoration(MainActivity.this);
                recyclerView.addItemDecoration(itemDecoration);
                adapter.notifyItemRangeChanged(messageList.size()-2, messageList.size() - 1);
                // 清空输入框
                editText.setText("");

                // 模拟 AI 回复
                simulateAIResponse(question);
            }
        });
    }

    private void simulateAIResponse(String question) {
        // 模拟 AI 回复
        String aiResponse = "AI 对 " + question + " 的回复";

        // 添加 AI 回复消息
        ChatMessage aiMessage = new ChatMessage(aiResponse, false);
        messageList.add(aiMessage);
        adapter.notifyItemInserted(messageList.size() - 1);
        recyclerView.smoothScrollToPosition(messageList.size() - 1);
    }
}
