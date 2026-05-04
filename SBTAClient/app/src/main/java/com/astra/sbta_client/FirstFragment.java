package com.astra.sbta_client;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.astra.sbta_client.adapter.NotesRVAdapter;
import com.astra.sbta_client.databinding.FragmentFirstBinding;
import com.astra.sbta_client.models.Note;
import com.astra.sbta_client.retrofit.NotesAPI;
import com.astra.sbta_client.retrofit.RetroFitService;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FirstFragment extends Fragment {

    private FragmentFirstBinding binding;
    private RecyclerView recyclerView;

    private LinearLayout failedLayout;
    private Button buttonRefresh;


    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {

        binding = FragmentFirstBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = getView().findViewById(R.id.rv_notes);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        failedLayout = getView().findViewById(R.id.load_failed_layout);
        buttonRefresh = getView().findViewById(R.id.button_refresh);
        buttonRefresh.setOnClickListener(v -> loadNotes());

        loadNotes();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    private void loadNotes(){
        RetroFitService retroFitService = new RetroFitService();
        NotesAPI notesAPI = retroFitService.getRetrofit().create(NotesAPI.class);

        notesAPI.getAllNotes().enqueue(new Callback<List<Note>>() {
            @Override
            public void onResponse(Call<List<Note>> call, Response<List<Note>> response) {
                failedLayout.setVisibility(View.GONE);
                setupRecyclerView(response.body());
            }

            @Override
            public void onFailure(Call<List<Note>> call, Throwable t) {
                Toast.makeText(getContext(),"Failed to load notes", Toast.LENGTH_SHORT).show();
                failedLayout.setVisibility(View.VISIBLE);
            }
        });
    }

    private void setupRecyclerView(List<Note> notes){
//        NotesRVAdapter notesRVAdapter = new NotesRVAdapter(notes);

        NotesRVAdapter notesRVAdapter = new NotesRVAdapter(notes, note -> {

            Bundle bundle = new Bundle();
            bundle.putString("noteName", note.getNotename());
            bundle.putString("noteDesc", note.getNotedesc());

            NavHostFragment.findNavController(this)
                    .navigate(R.id.action_FirstFragment_to_SecondFragment, bundle);
        });

        recyclerView.setAdapter(notesRVAdapter);
    }
}

