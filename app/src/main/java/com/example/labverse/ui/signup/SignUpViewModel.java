package com.example.labverse.ui.signup;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.google.firebase.auth.FirebaseAuth;

import dagger.hilt.android.lifecycle.HiltViewModel;
import jakarta.inject.Inject;

@HiltViewModel
public class SignUpViewModel extends ViewModel {

    private final MutableLiveData<String> _fullName = new MutableLiveData<>("");

    private final MutableLiveData<String> _email = new MutableLiveData<>("");

    private final MutableLiveData<String> _password = new MutableLiveData<>("");

    private final MutableLiveData<String> _confirmPassword = new MutableLiveData<>("");

    private final FirebaseAuth _auth;

    @Inject
    public SignUpViewModel(FirebaseAuth auth) {
        _auth = auth;
    }

    public LiveData<String> getFullName() {
        return _fullName;
    }

    public LiveData<String> getEmail() {
        return _email;
    }

    public LiveData<String> getPassword() {
        return _password;
    }

    public LiveData<String> getConfirmPassword() {
        return _confirmPassword;
    }


}
