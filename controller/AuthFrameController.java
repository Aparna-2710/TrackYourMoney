package controller;

import model.UserStore;
import view.AuthFrame;
import view.LoginPageView;
import view.RegisterPageView;
import view.ThankyouPageView;

public class AuthFrameController {
    private final AuthFrame authFrame;
    private final UserStore userStore;

    public AuthFrameController(AuthFrame authFrame, UserStore userStore) {
        this.authFrame = authFrame;
        this.userStore = (userStore == null) ? new UserStore() : userStore;

        LoginPageView loginView = new LoginPageView("TRACK YOUR MONEY: Login");
        RegisterPageView registerView = new RegisterPageView("TRACK YOUR MONEY: Register");
        ThankyouPageView thankYouView = new ThankyouPageView("TRACK YOUR MONEY: Thank You");

        authFrame.container.add(loginView, "LOGIN");
        authFrame.container.add(registerView, "REGISTER");
        authFrame.container.add(thankYouView, "THANKYOU");

        new LoginPageController(loginView, this.userStore, authFrame);
        new RegisterPageController(registerView, this.userStore, authFrame);

        authFrame.cardLayout.show(authFrame.container, "LOGIN");
    }
}
