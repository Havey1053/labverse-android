package com.example.labverse.ui.login;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.google.firebase.auth.FirebaseAuth;

import dagger.hilt.android.lifecycle.HiltViewModel;
import jakarta.inject.Inject;

@HiltViewModel
public class LoginViewModel extends ViewModel {
    private final MutableLiveData<String> mEmail = new MutableLiveData<>("");
    private final MutableLiveData<String> mPassword = new MutableLiveData<>("");
    private final FirebaseAuth mAuth;

    @Inject
    public LoginViewModel(FirebaseAuth auth) {
        mAuth = auth;
    }

    public LiveData<String> getEmail() {
        return mEmail;
    }

    public LiveData<String> getPassword() {
        return mPassword;
    }

    public void onLoginBtnClick() {

    }
}