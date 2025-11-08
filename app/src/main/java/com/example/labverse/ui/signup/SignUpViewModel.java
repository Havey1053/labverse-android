package com.example.labverse.ui.signup;

import static com.example.labverse.utils.StringUtils.isBlank;

import android.util.Log;
import android.view.View;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.labverse.data.model.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class SignUpViewModel extends ViewModel {
    private static final String TAG = "SignUpViewModel";

    private final MutableLiveData<String> mFullName = new MutableLiveData<>("");

    private final MutableLiveData<String> mEmail = new MutableLiveData<>("");

    private final MutableLiveData<String> mInstitution = new MutableLiveData<>("");

    private final MutableLiveData<List<String>> mRole = new MutableLiveData<>();

    private final MutableLiveData<String> mSelectedRole = new MutableLiveData<>();

    private final MutableLiveData<String> mPassword = new MutableLiveData<>("");

    private final MutableLiveData<String> mConfirmPassword = new MutableLiveData<>("");

    private final MutableLiveData<Boolean> mChecked = new MutableLiveData<>(false);

    private final MutableLiveData<SignUpViewState> mState = new MutableLiveData<>();

    public LiveData<SignUpViewState> getState() {
        return mState;
    }

    private final FirebaseAuth auth = FirebaseAuth.getInstance();

    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    public SignUpViewModel() {
        mRole.setValue(List.of("Principal Investigator", "Researcher", "Student"));
    }

    public MutableLiveData<Boolean> getChecked() {
        return mChecked;
    }

    public MutableLiveData<List<String>> getRole() {
        return mRole;
    }

    public MutableLiveData<String> getFullName() {
        return mFullName;
    }

    public MutableLiveData<String> getEmail() {
        return mEmail;
    }

    public MutableLiveData<String> getInstitution() {
        return mInstitution;
    }

    public MutableLiveData<String> getPassword() {
        return mPassword;
    }

    public MutableLiveData<String> getConfirmPassword() {
        return mConfirmPassword;
    }

    public void onRoleSelected(String role) {
        Log.d(TAG, "Selected role: " + role);
        mSelectedRole.setValue(role);
    }

    public void onSignUpBtnClick(View v) {
//        Log.d();
        if (isBlank(mFullName.getValue()) ||
                isBlank(mEmail.getValue()) ||
                isBlank(mPassword.getValue()) ||
                isBlank(mConfirmPassword.getValue()) ||
                isBlank(mSelectedRole.getValue()) ||
                isBlank(mInstitution.getValue())) {
            mState.setValue(SignUpViewState.error("All fields are required"));
            return;
        }

        if (mChecked == null || Boolean.FALSE.equals(mChecked.getValue())) {
            mState.setValue(SignUpViewState.error("You must agree to the terms of service and privacy policy"));
            return;
        }

        if (!mPassword.getValue().equals(mConfirmPassword.getValue())) {
            mState.setValue(SignUpViewState.error("Passwords do not match"));
            return;
        }

        mState.setValue(SignUpViewState.loading());

        auth.createUserWithEmailAndPassword(mEmail.getValue(), mPassword.getValue()).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                saveUser();
            } else {
                mState.setValue(SignUpViewState.error(
                        Optional.ofNullable(task.getException())
                                .orElse(new RuntimeException("Something went wrong"))
                                .getMessage()));
            }
        });
    }

    private void saveUser() {
        if (auth.getCurrentUser() == null) {
            return;
        }

        var user = new User();
        user.setName(mFullName.getValue());
        user.setInstitution(mInstitution.getValue());
        user.setRole(mSelectedRole.getValue());

        String email = auth.getCurrentUser().getEmail();
        if (email != null) {
            user.setEmail(email.trim().toLowerCase(Locale.ROOT));
        }

        db.collection("users")
                .document(auth.getCurrentUser().getUid())
                .set(user)
                .addOnCompleteListener(task -> mState.setValue(SignUpViewState.success(user)));
    }
}
