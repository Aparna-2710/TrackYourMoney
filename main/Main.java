package main;

import controller.AuthFrameController;

import view.AuthFrame;
import main.SampleData;

public class Main {
    public static void main(String[] args) {
        SampleData sampleData = new SampleData();
        AuthFrame authFrame = new AuthFrame("TRACK YOUR MONEY: Login");
        new AuthFrameController(authFrame, sampleData.getUserStore());
    }
    
}
