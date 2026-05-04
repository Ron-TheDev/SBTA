package com.astra.sbta_client.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.astra.sbta_client.R;
import com.astra.sbta_client.models.Note;

import java.util.List;

public class NotesRVAdapter extends RecyclerView.Adapter<NotesRVHolder> {

    private List<Note> notes;
    TextView notename, notedesc;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Note note);
    }

    public NotesRVAdapter(List<Note> notes, OnItemClickListener listener){
        this.notes = notes;
        this.listener = listener;
    }

    @NonNull
    @Override
    public NotesRVHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.rv_item, parent, false);
        return new NotesRVHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NotesRVHolder holder, int position) {
        Note note = notes.get(position);
        holder.notename.setText(note.getNotename());
        holder.notedesc.setText(note.getNotedesc());

        holder.itemView.setOnClickListener(v -> {
            listener.onItemClick(note);
        });
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }
}
