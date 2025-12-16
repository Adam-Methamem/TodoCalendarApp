package com.example.todocalendarapp;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.todocalendarapp.model.Task;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private final List<Task> taskList;
    private final Context context;

    public TaskAdapter(Context context, List<Task> taskList) {
        this.context = context;
        this.taskList = taskList;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);

        holder.title.setText(task.getTitle());
        holder.isCompleted.setChecked(task.isCompleted());

        if (task.getDueDate() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            holder.dueDate.setText("Échéance: " + sdf.format(task.getDueDate()));
        } else {
            holder.dueDate.setText("Échéance: Non définie");
        }

        holder.priority.setText(String.valueOf(task.getPriority()));
        holder.container.setOnClickListener(v -> {
            Intent detailIntent = new Intent(context, DetailActivity.class);

            detailIntent.putExtra(DetailActivity.EXTRA_TASK, task);

            if (context instanceof Activity) {
                ((Activity) context).startActivityForResult(detailIntent, MainActivity.REQUEST_CODE_DETAIL);
            } else {
                context.startActivity(detailIntent);
            }
        });

        holder.isCompleted.setOnCheckedChangeListener((buttonView, isChecked) -> {
            Toast.makeText(context, task.getTitle() + " : Complété = " + isChecked, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }



    public static class TaskViewHolder extends RecyclerView.ViewHolder {
        final TextView title;
        final TextView dueDate;
        final TextView priority;
        final CheckBox isCompleted;
        final LinearLayout container;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);
            container = itemView.findViewById(R.id.taskItemContainer);
            title = itemView.findViewById(R.id.textTaskTitle);
            dueDate = itemView.findViewById(R.id.textTaskDueDate);
            priority = itemView.findViewById(R.id.textPriority);
            isCompleted = itemView.findViewById(R.id.checkBoxCompleted);
        }
    }
}