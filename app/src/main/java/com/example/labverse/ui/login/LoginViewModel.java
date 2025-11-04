package com.example.labverse.ui.login;

import static com.example.labverse.utils.StringUtils.isBlank;

import android.view.View;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.google.firebase.auth.FirebaseAuth;

import java.util.Optional;

public class LoginViewModel extends ViewModel {
    private final MutableLiveData<String> mEmail = new MutableLiveData<>("");
    private final MutableLiveData<String> mPassword = new MutableLiveData<>("");
    private final MutableLiveData<LoginViewState> mStatus = new MutableLiveData<>();

    public final LiveData<LoginViewState> status = mStatus;

    private final FirebaseAuth auth = FirebaseAuth.getInstance();

    public MutableLiveData<String> getEmail() {
        return mEmail;
    }

    public MutableLiveData<String> getPassword() {
        return mPassword;
    }


    public void onLoginBtnClick(View view) {
        if (isBlank(mEmail.getValue()) || isBlank(mPassword.getValue())) {
            mStatus.setValue(LoginViewState.error("Email and password are required"));
            return;
        }

        mStatus.setValue(LoginViewState.loading());
        auth.signInWithEmailAndPassword(mEmail.getValue(), mPassword.getValue())
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        var user = auth.getCurrentUser();
                        mStatus.setValue(LoginViewState.success(user));
                    } else {
                        mStatus.setValue(
                                LoginViewState.error(
                                        Optional.ofNullable(task.getException())
                                                .orElse(new RuntimeException("Something went wrong"))
                                                .getMessage()
                                ));
                    }
                });
    }
}