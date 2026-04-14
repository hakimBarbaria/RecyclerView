package com.example.recyclerview;

import android.os.Bundle;

import com.example.recyclerview.adapter.WordListAdapter;
import com.example.recyclerview.data.DataSource;
import com.example.recyclerview.model.Word;
import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;


import com.example.recyclerview.databinding.ActivityMainBinding;

import java.util.LinkedList;


public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private WordListAdapter mAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        DataSource mDataSource = new DataSource();
        setSupportActionBar(binding.toolbar);
        LinkedList<Word> mWordList = mDataSource.loadWords();
        // Créer une instance de l'adaptateur en passant la liste des mots comme paramètre
        mAdapter = new WordListAdapter(mWordList);
// Lier RecyclerView à son adaptateur
// binding.contentMain.recyclerview remplace findViewById(R.id.recyclerview)
        binding.contentMain.recyclerview.setAdapter(mAdapter);
        binding.contentMain.recyclerview.setHasFixedSize(true);
        binding.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int wordListSize = mWordList.size();
// Ajoutez un nouveau mot à la liste de mots.
                mWordList.addLast(new Word("+ Word " + wordListSize));
// Notifiez l'adaptateur qu'une nouvelle donnée a été insérée.
                binding.contentMain.recyclerview.getAdapter().notifyItemInserted(wordListSize);
// Faites défiler jusqu'en bas
                binding.contentMain.recyclerview.smoothScrollToPosition(wordListSize);
            }
        });
    }
}