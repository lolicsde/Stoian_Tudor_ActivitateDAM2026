package com.example.aplicatienotite;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private Button bttn_addNote;
    private List<Note> notes = new ArrayList<>();
    private ListView lv_noteList;
    private NoteListAdapter noteListAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        bttn_addNote = findViewById(R.id.bttn_addNote);
        lv_noteList = findViewById(R.id.lv_noteList);

        noteListAdapter = new NoteListAdapter(notes, getApplicationContext());
        lv_noteList.setAdapter(noteListAdapter);

        bttn_addNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addNote();
            }
        });

        lv_noteList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                modifyNote(position);
            }
        });
    }

    private void addNote(){
        View v = getLayoutInflater().inflate(R.layout.complete_note_details, null);

        EditText et_inputTitle = v.findViewById(R.id.et_inputTitle);
        EditText et_inputContent = v.findViewById(R.id.et_inputContent);
        Button bttn_returnContents = v.findViewById(R.id.bttn_returnContents);

        AlertDialog ad = new AlertDialog.Builder(this).setView(v).create();

        bttn_returnContents.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = et_inputTitle.getText().toString().trim();
                String content = et_inputContent.getText().toString().trim();

                if(title.isEmpty()){
                    et_inputTitle.setError("Input a title!");
                    return;
                }

                Note note = new Note(title, content);
                notes.add(note);
                noteListAdapter.notifyDataSetChanged();
                ad.dismiss();
            }
        });

        ad.show();
    }

    private void modifyNote(int position){
        View v = getLayoutInflater().inflate(R.layout.complete_note_details, null);

        Note note = notes.get(position);

        EditText et_inputTitle = v.findViewById(R.id.et_inputTitle);
        et_inputTitle.setText(note.getTitle());

        EditText et_inputContent = v.findViewById(R.id.et_inputContent);
        et_inputContent.setText(note.getContent());

        Button bttn_returnContents = v.findViewById(R.id.bttn_returnContents);

        AlertDialog ad = new AlertDialog.Builder(this).setView(v).create();

        bttn_returnContents.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = et_inputTitle.getText().toString().trim();
                String content = et_inputContent.getText().toString().trim();

                if(title.isEmpty()){
                    et_inputTitle.setError("Input a title!");
                }

                note.setTitle(title);
                note.setContent(content);
                notes.set(position, note);
                noteListAdapter.notifyDataSetChanged();
                ad.dismiss();
            }
        });

        ad.show();
    }
}