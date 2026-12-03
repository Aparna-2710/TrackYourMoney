package controller;

import view.AuthFrame;
import view.RegisterPageView;

import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import model.UserStore;

public class RegisterPageController {
    RegisterPageView rpView;
    UserStore userStore;
    AuthFrame authFrame;
    String username;
    String dob;
    long phone;
    String password;


    public RegisterPageController(RegisterPageView view, UserStore userStore, AuthFrame authFrame) {
        this.rpView = view;
        this.userStore = (userStore==null)? new UserStore() : userStore;
        this.authFrame = authFrame;
        addRegisterPageListeners();
    }

    private void addRegisterPageListeners(){
        ActionListener buttonAction = e ->{
            if(e.getSource()==rpView.loginButton){
                authFrame.cardLayout.show(authFrame.container, "LOGIN");
            }
            else if(e.getSource()==rpView.registerButton){
                try{
                    username = rpView.usernameField.getText().strip();
                    dob = rpView.dobField.getText().strip();
                    phone = Long.parseLong(rpView.phoneField.getText().strip());
                    password = rpView.passwordField.getText().strip();

                    if(userStore.searchUser(username)){
                        JOptionPane.showMessageDialog(rpView, "Username already exists. Please choose a different username.","Error", JOptionPane.ERROR_MESSAGE);
                    }
                    else if(username.isBlank()){
                        JOptionPane.showMessageDialog(rpView, "Please enter a username.","Error", JOptionPane.ERROR_MESSAGE);
                    }
                    else if(password.isBlank()){
                        JOptionPane.showMessageDialog(rpView, "Please enter a password.","Error", JOptionPane.ERROR_MESSAGE);
                    }
                    else if(dob.isBlank()){
                        JOptionPane.showMessageDialog(rpView, "Please enter your date of birth.","Error", JOptionPane.ERROR_MESSAGE);
                    }
                    else if(phone <= 0){
                        JOptionPane.showMessageDialog(rpView, "Please enter a valid phone number.","Error", JOptionPane.ERROR_MESSAGE);
                    }
                    else{
                        try{
                            userStore.addUser(new model.UserDetails(username, dob, phone, password, null));
                            JOptionPane.showMessageDialog(rpView, "Registration successful!","Success", JOptionPane.INFORMATION_MESSAGE);

                        }
                        catch(Exception ex){
                            JOptionPane.showMessageDialog(rpView, "An error occurred: " + ex.getMessage(),"Error", JOptionPane.ERROR_MESSAGE);
                        }
                    }

                }catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(rpView, "Invalid phone number. Please enter a valid number.","Error", JOptionPane.ERROR_MESSAGE);
                }catch(NullPointerException ex){
                    JOptionPane.showMessageDialog(rpView, "Invalid input. Please fill all fields.","Error", JOptionPane.ERROR_MESSAGE);
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(rpView, "An error occurred: " + ex.getMessage(),"Error", JOptionPane.ERROR_MESSAGE);
                }

                
            }
        };
        rpView.registerButton.addActionListener(buttonAction);
        rpView.loginButton.addActionListener(buttonAction);

    }

    
}
