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

public class EditActivity extends AppCompatActivity {

    private EditText editTitle;
    private EditText editDescription;
    private DatePicker datePicker;
    private NumberPicker priorityPicker;
    private Button buttonSave;
    private Task taskToEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_task);
        editTitle = findViewById(R.id.editTitle);
        editDescription = findViewById(R.id.editDescription);
        datePicker = findViewById(R.id.datePicker);
        priorityPicker = findViewById(R.id.priorityPicker);
        buttonSave = findViewById(R.id.buttonSaveTask);
        priorityPicker.setMinValue(1);
        priorityPicker.setMaxValue(5);
        taskToEdit = (Task) getIntent().getSerializableExtra(DetailActivity.EXTRA_TASK);

        if (taskToEdit == null) {
            Toast.makeText(this, "Erreur: Tâche à modifier introuvable", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        initializeUIWithTaskData(taskToEdit);
        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateTaskAndSave();
            }
        });
    }


    private void initializeUIWithTaskData(Task task) {
        editTitle.setText(task.getTitle());
        editDescription.setText(task.getDescription());

        priorityPicker.setValue(task.getPriority());

        if (task.getDueDate() != null) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(task.getDueDate());
            datePicker.updateDate(
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
            );
        }
    }


    private void updateTaskAndSave() {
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
        Date newDueDate = calendar.getTime();

        int newPriority = priorityPicker.getValue();

        taskToEdit.setTitle(title);
        taskToEdit.setDescription(description);
        taskToEdit.setDueDate(newDueDate);
        taskToEdit.setPriority(newPriority);

        TaskStorage taskStorage = new TaskStorage(this);
        taskStorage.updateTask(taskToEdit);

        Toast.makeText(this, "Tâche modifiée avec succès.", Toast.LENGTH_SHORT).show();

        setResult(Activity.RESULT_OK);
        finish();
    }
}