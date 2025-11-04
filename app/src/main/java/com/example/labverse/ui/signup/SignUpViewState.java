package com.example.labverse.ui.signup;

public final class SignUpViewState {
    public final boolean loading;
    public final Object data;
    public final String errorMessage;

    private SignUpViewState(boolean loading, Object data, String errorMessage) {
        this.loading = loading;
        this.data = data;
        this.errorMessage = errorMessage;
    }

    public boolean isLoading() {
        return loading;
    }

    public Object getData() {
        return data;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public static SignUpViewState loading() {
        return new SignUpViewState(true, null, null);
    }

    public static SignUpViewState success(Object data) {
        return new SignUpViewState(false, data, null);
    }

    public static SignUpViewState error(String errorMessage) {
        return new SignUpViewState(false, null, errorMessage);
    }
}
