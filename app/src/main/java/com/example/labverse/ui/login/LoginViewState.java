package com.example.labverse.ui.login;

public final class LoginViewState {
    private final Object data;
    private final Boolean isLoading;
    private final String errorMessage;

    private LoginViewState(Object data, Boolean isLoading, String errorMessage) {
        this.data = data;
        this.isLoading = isLoading;
        this.errorMessage = errorMessage;
    }

    public Object getData() {
        return data;
    }

    public Boolean getLoading() {
        return isLoading;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public static LoginViewState loading() {
        return new LoginViewState(null, true, null);
    }

    public static LoginViewState error(String errorMessage) {
        return new LoginViewState(null, false, errorMessage);
    }

    public static LoginViewState success(Object data) {
        return new LoginViewState(data, false, null);
    }
}
