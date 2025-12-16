package com.example.todocalendarapp;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.todocalendarapp.model.Task;

import java.text.SimpleDateFormat;
import java.util.Locale;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_TASK = "com.example.todocalendarapp.EXTRA_TASK";

    private Task currentTask;
    private static final int REQUEST_CODE_EDIT = 2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Détails de la Tâche");
        }

        currentTask = (Task) getIntent().getSerializableExtra(EXTRA_TASK);

        if (currentTask == null) {
            Toast.makeText(this, "Erreur: Tâche introuvable.", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        displayTaskDetails(currentTask);

        Button btnEdit = findViewById(R.id.btnEdit);
        Button btnDelete = findViewById(R.id.btnDelete);
        Button btnShare = findViewById(R.id.btnShare);

        btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DetailActivity.this, EditActivity.class);
                intent.putExtra(DetailActivity.EXTRA_TASK, currentTask);
            }
        });

        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDeleteConfirmationDialog(currentTask);
            }
        });

        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(DetailActivity.this, "Fonctionnalité de partage à implémenter", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void displayTaskDetails(Task task) {
        TextView title = findViewById(R.id.textDetailTitle);
        TextView description = findViewById(R.id.textDetailDescription);
        TextView dueDate = findViewById(R.id.textDetailDueDate);
        TextView priority = findViewById(R.id.textDetailPriority);

        title.setText(task.getTitle());
        description.setText(task.getDescription());

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        dueDate.setText("Échéance : " + dateFormat.format(task.getDueDate()));

        priority.setText("Priorité : " + task.getPriority());
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE_EDIT && resultCode == Activity.RESULT_OK) {
            setResult(Activity.RESULT_OK);
            finish();
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showDeleteConfirmationDialog(final Task taskToDelete) {
        new AlertDialog.Builder(this)
                .setTitle("Confirmation de Suppression")
                .setMessage("Êtes-vous sûr de vouloir supprimer la tâche : " + taskToDelete.getTitle() + " ?")
                .setPositiveButton("Supprimer", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        TaskStorage storage = new TaskStorage(DetailActivity.this);
                        storage.deleteTask(taskToDelete.getId());

                        Toast.makeText(DetailActivity.this, "Tâche supprimée.", Toast.LENGTH_SHORT).show();

                        setResult(Activity.RESULT_OK);
                        finish();
                    }
                })
                .setNegativeButton("Annuler", null)
                .show();
    }
}