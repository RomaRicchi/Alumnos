package com.roma.alumnos;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

public class SegundaActivityViewModel extends AndroidViewModel {

    private MutableLiveData<String> nombre;
    private MutableLiveData<String> apellido;
    private MutableLiveData<String> email;
    private MutableLiveData<String> bienvenida;

    public SegundaActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public void obtenerNombre(String n) {
        if (nombre == null) nombre = new MutableLiveData<>();
        nombre.setValue(n);

        if (apellido == null) apellido = new MutableLiveData<>();
        apellido.setValue("asd");

        if (email == null) email = new MutableLiveData<>();
        email.setValue("algo@correo");

        if (bienvenida == null) bienvenida = new MutableLiveData<>();
        bienvenida.setValue("¡Bienvenido/a, " + n + "!");
    }

    public LiveData<String> getNombre() {
        if (nombre == null) {
            nombre = new MutableLiveData<>();
        }
        return nombre;
    }

    public LiveData<String> getApellido() {
        if (apellido == null) {
            apellido = new MutableLiveData<>();
        }
        return apellido;
    }

    public LiveData<String> getEmail() {
        if (email == null) {
            email = new MutableLiveData<>();
        }
        return email;
    }

    public LiveData<String> getBienvenida() {
        if (bienvenida == null) {
            bienvenida = new MutableLiveData<>();
        }
        return bienvenida;
    }
}
