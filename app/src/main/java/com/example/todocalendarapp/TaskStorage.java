package com.example.todocalendarapp;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.example.todocalendarapp.model.Task;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TaskStorage {

    private static final String PREF_NAME = "TaskPrefs";
    private static final String KEY_TASK_LIST = "taskListJson";
    private final SharedPreferences preferences;
    private final Gson gson;

    public TaskStorage(Context context) {
        preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    public void saveTasks(List<Task> tasks) {
        String json = gson.toJson(tasks);
        preferences.edit().putString(KEY_TASK_LIST, json).apply();
    }

    public List<Task> loadTasks() {
        String json = preferences.getString(KEY_TASK_LIST, null);
        if (json == null) {
            return new ArrayList<>();
        }
        Type type = new TypeToken<ArrayList<Task>>() {}.getType();
        return gson.fromJson(json, type);
    }

    public void saveNewTask(Task task) {
        List<Task> currentTasks = loadTasks();

        int newId = 1;
        if (!currentTasks.isEmpty()) {
            newId = currentTasks.stream()
                    .mapToInt(Task::getId)
                    .max()
                    .orElse(0) + 1;
        }
        task.setId(newId);

        currentTasks.add(task);
        saveTasks(currentTasks);
    }

    public void deleteTask(int taskId) {
        List<Task> currentTasks = loadTasks();

        List<Task> updatedTasks = currentTasks.stream()
                .filter(t -> t.getId() != taskId)
                .collect(Collectors.toList());

        saveTasks(updatedTasks);
    }

    public void updateTask(Task updatedTask) {
        List<Task> currentTasks = loadTasks();

        for (int i = 0; i < currentTasks.size(); i++) {
            if (currentTasks.get(i).getId() == updatedTask.getId()) {
                currentTasks.set(i, updatedTask);
                break;
            }
        }

        saveTasks(currentTasks);
    }



}