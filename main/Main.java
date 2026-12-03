package main;

import controller.AuthFrameController;
import model.Transaction;
import model.TransactionStore;
import model.UserDetails;
import model.UserStore;
import view.AuthFrame;
import main.SampleData;

public class Main {
    public static void main(String[] args) {
        SampleData sampleData = new SampleData();
        AuthFrame authFrame = new AuthFrame("TRACK YOUR MONEY: Login");
        new AuthFrameController(authFrame, sampleData.getUserStore());
    }
    
}
