package com.roma.alumnos;

import android.app.Application;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.ArrayList;
import java.util.List;

public class AlumnosViewModel extends AndroidViewModel {
    private List<Alumno> alumnos;
    private MutableLiveData<String> encontrado;

    public AlumnosViewModel(@NonNull Application application) {
        super(application);
        iniciarLista();
    }

    private void iniciarLista() {
        alumnos = new ArrayList<>();
        alumnos.add(new Alumno("Pepe", "Argento", "pepe@mail.com"));
        alumnos.add(new Alumno("Juan", "Perez", "juan@mail.com"));
        alumnos.add(new Alumno("Carlitos", "Bala", "carlitos@mail.com"));
        alumnos.add(new Alumno("Laucha", "García", "laucha@mail.com"));
        alumnos.add(new Alumno("Roma", "Ricchi", "roma@mail.com"));
    }

    public LiveData<String> getEncontrado() {
        if (encontrado == null) {
            encontrado = new MutableLiveData<>();
        }
        return encontrado;
    }

    public void buscar(String nombre) {
        for (Alumno a : alumnos) {
            if (a.getNombre().equalsIgnoreCase(nombre)) {
                Intent i = new Intent(getApplication(), SegundaActivity.class);
                i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                i.putExtra("alumno", a); // Aquí pasamos el objeto Serializable
                getApplication().startActivity(i);
                return;
            }
        }
        if (encontrado == null) {
            encontrado = new MutableLiveData<>();
        }
        encontrado.setValue("No encontrado");
    }
}