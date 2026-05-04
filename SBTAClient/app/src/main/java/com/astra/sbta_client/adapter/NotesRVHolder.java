package com.astra.sbta_client.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.astra.sbta_client.R;

public class NotesRVHolder extends RecyclerView.ViewHolder {

    TextView notename, notedesc;

    public NotesRVHolder(@NonNull View listView){
        super(listView);
        notename = itemView.findViewById(R.id.item_name);
        notedesc = itemView.findViewById(R.id.item_desc);
    }
}
