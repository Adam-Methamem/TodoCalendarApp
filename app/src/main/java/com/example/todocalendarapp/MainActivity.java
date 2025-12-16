package com.example.todocalendarapp;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.todocalendarapp.model.Task;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    public static final int REQUEST_CODE_ADD_TASK = 1;
    public static final int REQUEST_CODE_DETAIL = 3;

    private RecyclerView recyclerViewTasks;
    private TaskAdapter taskAdapter;
    private final List<Task> taskList = new ArrayList<>();
    private TaskStorage taskStorage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        taskStorage = new TaskStorage(this);

        recyclerViewTasks = findViewById(R.id.recyclerViewTasks);

        taskList.addAll(taskStorage.loadTasks());

        if (taskList.isEmpty()) {
            loadDummyData();
            taskStorage.saveTasks(taskList);
        }

        recyclerViewTasks.setLayoutManager(new LinearLayoutManager(this));

        taskAdapter = new TaskAdapter(this, taskList);
        recyclerViewTasks.setAdapter(taskAdapter);

        FloatingActionButton fab = findViewById(R.id.fabAdd);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
                startActivityForResult(intent, REQUEST_CODE_ADD_TASK);
            }
        });
    }


    @Override
    protected void onPause() {
        super.onPause();
        if (taskStorage != null) {
            taskStorage.saveTasks(taskList);
        }
    }

    private void refreshTaskList() {
        taskList.clear();
        taskList.addAll(taskStorage.loadTasks());
        taskAdapter.notifyDataSetChanged();
        Toast.makeText(this, "Liste de tâches rafraîchie.", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == Activity.RESULT_OK) {
            refreshTaskList();
        }
    }


    private void loadDummyData() {
        Calendar cal = Calendar.getInstance();

        cal.add(Calendar.DAY_OF_YEAR, 0);
        taskList.add(new Task(1, "Rapport de Projet Android", "Finaliser les 5 activités et les 5 exigences.", cal.getTime(), 1));

        cal.add(Calendar.DAY_OF_YEAR, 7);
        taskList.add(new Task(2, "Implémentation RecyclerView", "Coder l'Adapter.", cal.getTime(), 2));

        cal.add(Calendar.DAY_OF_YEAR, -7); // Retour à aujourd'hui
        taskList.add(new Task(3, "Vérifier la classe Task", "S'assurer qu'elle est Serializable.", cal.getTime(), 3));
        taskList.get(2).setCompleted(true);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_calendar) {
            Intent calendarIntent = new Intent(MainActivity.this, CalendarViewActivity.class);
            startActivity(calendarIntent);
            return true;
        } else if (id == R.id.action_sort) {
            Toast.makeText(this, "Option Trier sélectionnée (Fonctionnalité à implémenter)", Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}