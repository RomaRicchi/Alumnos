package com.roma.alumnos;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

public class SegundaViewModel extends AndroidViewModel {
    private MutableLiveData<Alumno> alumnoMutable;

    public SegundaViewModel(@NonNull Application application) {
        super(application);
    }

    public LiveData<Alumno> getAlumnoMutable() {
        if (alumnoMutable == null) {
            alumnoMutable = new MutableLiveData<>();
        }
        return alumnoMutable;
    }

    public void setAlumno(Alumno alumno) {
        if (alumnoMutable == null) {
            alumnoMutable = new MutableLiveData<>();
        }
        alumnoMutable.setValue(alumno);
    }
}