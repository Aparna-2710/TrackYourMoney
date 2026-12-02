package controller;

import view.MainFrame;
import view.TransactionFormView;
import model.TransactionStore;
import model.UserDetails;
import model.UserStore;

import view.DashboardView;
import view.HistoryView;

import controller.HistoryController;
import java.awt.event.*;
import view.AuthFrame;
import view.ThankyouPageView;

    
public class MainFrameController {
    private TransactionStore txnStore;
    private MainFrame currentFrame;
    private String userName;

    public MainFrameController(TransactionStore txnStore,MainFrame currentFrame, String userName ){
        this.txnStore = (txnStore==null)? new TransactionStore():txnStore;
        this.currentFrame = currentFrame;
        this.userName = userName;

        addMainNavigationToLeftPanel();
    }

    private void addMainNavigationToLeftPanel(){
        ActionListener navListener = e -> {
            if(e.getSource()==currentFrame.dashboardButton){
                if(!(currentFrame instanceof DashboardView)){
                    DashboardView dView = new DashboardView("TRACK YOUR MONEY: Dashboard", userName);
                    new DashboardController(dView, txnStore, userName);
                    currentFrame = dView;
                    new MainFrameController(txnStore, currentFrame, userName);
                }
            }
            else if(e.getSource()==currentFrame.historyButton){
                if(!(currentFrame instanceof HistoryView)){
                    HistoryView hView = new HistoryView("TRACK YOUR MONEY: History", userName);
                    new HistoryController(hView, txnStore, userName);
                    currentFrame = hView;
                    new MainFrameController(txnStore, currentFrame, userName);
                }
            }
            else if(e.getSource()==currentFrame.addTransactionButton){
                if(!((currentFrame instanceof TransactionFormView) && currentFrame.getTitle().equals("TRACK YOUR MONEY: Add Transaction"))){   //TODO:CHECK  
                    
                    TransactionFormView tView = new TransactionFormView("TRACK YOUR MONEY: Add Transaction", userName, "Add Transaction");
                    new AddTransactionController(tView, txnStore, userName);
                    currentFrame = tView;
                    new MainFrameController(txnStore, currentFrame, userName);
                }
            }
            else if(e.getSource()==currentFrame.modifyButton){
                if(!((currentFrame instanceof TransactionFormView) && currentFrame.getTitle().equals("TRACK YOUR MONEY: Modify Transaction"))){    //TODO: CHECK 
                    
                    TransactionFormView tView = new TransactionFormView("TRACK YOUR MONEY: Modify Transaction", userName, "Modify Transaction");
                    new ModifyTransactionController(tView, txnStore, userName);
                    currentFrame = tView;
                    new MainFrameController(txnStore, currentFrame, userName);
                }
            }
            else if(e.getSource()==currentFrame.logoutButton){
               
                ThankyouPageView tView = new ThankyouPageView("TRACK YOUR MONEY: Thank You");
            }
        };

        currentFrame.dashboardButton.addActionListener(navListener);
        currentFrame.historyButton.addActionListener(navListener);  
        currentFrame.addTransactionButton.addActionListener(navListener);
        currentFrame.modifyButton.addActionListener(navListener);
        currentFrame.logoutButton.addActionListener(navListener);
    }


    
}
