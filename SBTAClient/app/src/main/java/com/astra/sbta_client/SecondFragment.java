package com.astra.sbta_client;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.astra.sbta_client.databinding.FragmentSecondBinding;
import com.astra.sbta_client.models.Note;
import com.astra.sbta_client.retrofit.NotesAPI;
import com.astra.sbta_client.retrofit.RetroFitService;
import com.google.android.material.textfield.TextInputEditText;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SecondFragment extends Fragment {

    private FragmentSecondBinding binding;

    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {


        initializeComponents();
        binding = FragmentSecondBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextInputEditText noteName = getView().findViewById(R.id.note_name);
        TextInputEditText noteDesc = getView().findViewById(R.id.note_desc);

        if (getArguments() != null) {
            noteName.setText(getArguments().getString("noteName"));
            noteDesc.setText(getArguments().getString("noteDesc"));
        }

        RetroFitService retroFitService = new RetroFitService();
        NotesAPI notesAPI = retroFitService.getRetrofit().create(NotesAPI.class);

        binding.buttonSave.setOnClickListener(v ->
//                NavHostFragment.findNavController(SecondFragment.this)
//                        .navigate(R.id.action_SecondFragment_to_FirstFragment)
        {
            String name = String.valueOf(noteName.getText());
            String desc = String.valueOf(noteDesc.getText());

            Note note = new Note();
            note.setNotename(name);
            note.setNotedesc(desc);

            notesAPI.save(note).enqueue(
                    new Callback<Note>() {
                        @Override
                        public void onResponse(Call<Note> call, Response<Note> response) {
                            Toast.makeText(getContext(),"Save Successful", Toast.LENGTH_SHORT).show();
                            Log.d("Sending note failed", "onFailure: " + response.toString());

                        }

                        @Override
                        public void onFailure(Call<Note> call, Throwable t) {
                            Toast.makeText(getContext(),"Saving note failed", Toast.LENGTH_SHORT).show();
                            Log.d("Sending note failed", "onFailure: ");
                        }
                    }
            );
        }
        );
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }


    private void initializeComponents(){
    }
}