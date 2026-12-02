package controller;

import view.LoginPageView;
import model.UserStore;
import java.awt.event.*;
import view.RegisterPageView;


import javax.swing.JOptionPane;

public class LoginPageController {
    LoginPageView lpView;
    UserStore userStore;
    String userName;
    String password;

    public LoginPageController(LoginPageView lpView, UserStore userStore) {
        this.lpView = lpView;
        this.userStore = userStore;
        addLoginPageListeners();    
    }

    private void addLoginPageListeners(){
        ActionListener buttonActions = e -> {
            if(e.getSource()==lpView.loginButton){
                try{
                    userName = lpView.usernameField.getText().strip();
                    password = new String(lpView.passwordField.getPassword()).strip();  
                    //getPassword() returns char[]
                    if(userName.isBlank()){
                        JOptionPane.showMessageDialog(lpView, "Please enter a username.","Error", JOptionPane.ERROR_MESSAGE);
                    }
                    else if(password.isBlank()){
                        JOptionPane.showMessageDialog(lpView, "Please enter a password.","Error", JOptionPane.ERROR_MESSAGE);
                    }
                    else{
                        if(userStore.validateUser(userName, password)){
                            JOptionPane.showMessageDialog(lpView, "Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                            //TODO: GO TO DASHBOARD PAGE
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
            }  
        };

        lpView.loginButton.addActionListener(buttonActions);

    }

    
    
    
}
