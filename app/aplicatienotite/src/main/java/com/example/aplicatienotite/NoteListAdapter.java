package com.example.aplicatienotite;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.TextView;

import java.util.List;

public class NoteListAdapter extends BaseAdapter {
    private List<Note> notes;
    private Context context;

    public NoteListAdapter(List<Note> notes, Context context) {
        this.notes = notes;
        this.context = context;
    }

    public List<Note> getNotes() {
        return notes;
    }

    public void setNotes(List<Note> notes) {
        this.notes = notes;
    }

    public Context getContext() {
        return context;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    @Override
    public int getCount() {
        return notes.size();
    }

    @Override
    public Object getItem(int position) {
        return notes.get(position);
    }

    @Override
    public long getItemId(int position) {
        return 0;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View v = inflater.inflate(R.layout.list_item, parent, false);

        TextView tv_displayTitle = v.findViewById(R.id.tv_displayTitle);
        TextView tv_displayContent = v.findViewById(R.id.tv_displayContent);
        Note note = (Note) getItem(position);

        tv_displayTitle.setText(note.getTitle());
        tv_displayContent.setText(note.getContent());
        return v;
    }
}
