package com.example.mvp.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.mvp.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity implements MovieView{
    private ActivityMainBinding binding;
    private MoviePresenter presenter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        View view = binding.getRoot();
        setContentView(view);
        presenter = new MoviePresenter(this);
        binding.getMovieNameBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                presenter.getMovieName();
            }
        });
    }

    @Override
    public void showMovieDetails(String name) {
        binding.text.setText(name);
    }
}