package com.example.todocalendarapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.NumberPicker;
import android.widget.Toast;

import com.example.todocalendarapp.model.Task;

import java.util.Calendar;
import java.util.Date;

public class AddTaskActivity extends AppCompatActivity {

    private EditText editTitle;
    private EditText editDescription;
    private DatePicker datePicker;
    private NumberPicker priorityPicker;
    private Button buttonSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        editTitle = findViewById(R.id.editTitle);
        editDescription = findViewById(R.id.editDescription);

        datePicker = findViewById(R.id.datePicker);
        priorityPicker = findViewById(R.id.priorityPicker);

        buttonSave = findViewById(R.id.buttonSaveTask);

        priorityPicker.setMinValue(1);
        priorityPicker.setMaxValue(5);
        priorityPicker.setValue(3);

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveTask();
            }
        });
    }

    private void saveTask() {
        String title = editTitle.getText().toString().trim();
        String description = editDescription.getText().toString().trim();

        if (title.isEmpty()) {
            Toast.makeText(this, "Le titre est requis.", Toast.LENGTH_SHORT).show();
            return;
        }

        int day = datePicker.getDayOfMonth();
        int month = datePicker.getMonth();
        int year = datePicker.getYear();

        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month, day);
        Date dueDate = calendar.getTime();

        int priority = priorityPicker.getValue();

        Task newTask = new Task(0, title, description, dueDate, priority);

        TaskStorage taskStorage = new TaskStorage(this);
        taskStorage.saveNewTask(newTask);

        Intent resultIntent = new Intent();
        resultIntent.putExtra("task_added_success", true);
        setResult(Activity.RESULT_OK, resultIntent);

        finish();
    }
}