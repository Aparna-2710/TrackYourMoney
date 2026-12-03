package controller;

import view.AuthFrame;
import view.LoginPageView;
import view.MainFrame;
import model.UserDetails;
import model.TransactionRepository;
import model.UserStore;
import java.awt.event.*;
import view.RegisterPageView;


import javax.swing.JOptionPane;

public class LoginPageController {
    LoginPageView lpView;
    UserStore userStore;
    AuthFrame authFrame;
    String userName;
    String password;

    public LoginPageController(LoginPageView lpView, UserStore userStore, AuthFrame authFrame) {
        this.lpView = lpView;
        this.userStore = userStore;
        this.authFrame = authFrame;
        addLoginPageListeners();    
    }

    private void addLoginPageListeners(){
        ActionListener buttonActions = e -> {
            if(e.getSource()==lpView.loginButton){
                try{
                    userName = lpView.usernameField.getText().strip();
                    password = new String(lpView.passwordField.getPassword()).strip();
                    System.out.println("Username: " + userName);
                    System.out.println("Password: " + password);  
                    //getPassword() returns char[]
                    if(userName.isBlank()){
                        JOptionPane.showMessageDialog(lpView, "Please enter a username.","Error", JOptionPane.ERROR_MESSAGE);
                    }
                    else if(password.isBlank()){
                        JOptionPane.showMessageDialog(lpView, "Please enter a password.","Error", JOptionPane.ERROR_MESSAGE);
                    }
                    else{
                        if(userStore.validateUser(userName, password)){

                            //get user details and txn history from userStore and pass to MainFrameController
                            UserDetails user = userStore.getUser(userName);
                            TransactionRepository userTxnStore = user.getTxnStore();
                            authFrame.dispose(); // Close the AuthFrame after successful login
                            new MainFrameController(userTxnStore, new MainFrame("TRACK YOUR MONEY: Dashboard", userName), userName);
                        }
                        else{
                            JOptionPane.showMessageDialog(lpView, "Invalid User Name or Password!","Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(lpView, "Invalid input. Please try again.","Error", JOptionPane.ERROR_MESSAGE);
                }
                
            }
            else if(e.getSource()==lpView.registerButton){
                //TODO: go to register page
                authFrame.cardLayout.show(authFrame.container, "REGISTER");


            }  
        };

        lpView.loginButton.addActionListener(buttonActions);
        lpView.registerButton.addActionListener(buttonActions);

    }

    
    
    
}
