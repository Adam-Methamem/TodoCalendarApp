package com.example.todocalendarapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.CalendarView;
import android.widget.TextView;
import com.example.todocalendarapp.model.Task;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class CalendarViewActivity extends AppCompatActivity {

    private CalendarView calendarView;
    private TextView textTasksForDay;
    private TaskStorage taskStorage;
    private List<Task> allTasks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendar_view);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Calendrier des Tâches");

        calendarView = findViewById(R.id.calendarView);
        textTasksForDay = findViewById(R.id.textTasksForDay);

        taskStorage = new TaskStorage(this);
        allTasks = taskStorage.loadTasks();

        Calendar today = Calendar.getInstance();
        displayTasksForDate(today.getTimeInMillis());

        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {
            @Override
            public void onSelectedDayChange(CalendarView view, int year, int month, int dayOfMonth) {
                Calendar selectedDate = Calendar.getInstance();
                selectedDate.set(year, month, dayOfMonth);
                displayTasksForDate(selectedDate.getTimeInMillis());
            }
        });
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void displayTasksForDate(long timeInMillis) {
        Calendar selectedCal = Calendar.getInstance();
        selectedCal.setTimeInMillis(timeInMillis);

        selectedCal.set(Calendar.HOUR_OF_DAY, 0);
        selectedCal.set(Calendar.MINUTE, 0);
        selectedCal.set(Calendar.SECOND, 0);
        selectedCal.set(Calendar.MILLISECOND, 0);

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        String dateString = dateFormat.format(selectedCal.getTime());

        StringBuilder tasksSummary = new StringBuilder();
        tasksSummary.append("Tâches Complétées pour le ").append(dateString).append(":\n\n");
        boolean foundTask = false;

        for (Task task : allTasks) {
            if (task.getDueDate() != null) {
                Calendar taskDueCal = Calendar.getInstance();
                taskDueCal.setTime(task.getDueDate());

                taskDueCal.set(Calendar.HOUR_OF_DAY, 0);
                taskDueCal.set(Calendar.MINUTE, 0);
                taskDueCal.set(Calendar.SECOND, 0);
                taskDueCal.set(Calendar.MILLISECOND, 0);

                if (taskDueCal.getTimeInMillis() == selectedCal.getTimeInMillis() && task.isCompleted()) {
                    tasksSummary.append("-> ").append(task.getTitle())
                            .append(" (Priorité: ").append(task.getPriority()).append(")\n");
                    foundTask = true;
                }
            }
        }

        if (!foundTask) {
            tasksSummary.append("Aucune tâche complétée pour cette date.");
        }

        textTasksForDay.setText(tasksSummary.toString());
    }
}