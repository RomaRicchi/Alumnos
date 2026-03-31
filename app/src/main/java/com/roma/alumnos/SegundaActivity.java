package com.roma.alumnos;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.roma.alumnos.databinding.ActivitySegundaBinding;

public class SegundaActivity extends AppCompatActivity {

    private ActivitySegundaBinding b;
    private SegundaViewModel vm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivitySegundaBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        vm = new ViewModelProvider(this, ViewModelProvider.AndroidViewModelFactory.getInstance(getApplication())).get(SegundaViewModel.class);

        vm.getAlumnoMutable().observe(this, new Observer<Alumno>() {
            @Override
            public void onChanged(Alumno alumno) {
                if (alumno != null) {
                    b.tvBienvenida.setText("¡Bienvenido/a!");
                    b.tvNombre.setText("Nombre: " + alumno.getNombre());
                    b.tvApellido.setText("Apellido: " + alumno.getApellido());
                    b.tvEmail.setText("Email: " + alumno.getEmail());
                }
            }
        });

        Alumno alumno = (Alumno) getIntent().getSerializableExtra("alumno");
        vm.setAlumno(alumno);
    }
}