package DesignATM.ATMStates;

import DesignATM.ATM;
import DesignATM.Card;

public class CheckBalanceState extends ATMState {
    public CheckBalanceState(){

    }

    public void displayBalance(ATM atmObject, Card card){
        System.out.println("Your Current Balance is: "+card.getBankBalance());
        exit(atmObject);
    }

    @Override
    public void exit(ATM atmObject){
        returnCard();
        atmObject.setCurrentATMState(new IdleState());
        System.out.println("Exit happens");
    }

    @Override
    public void returnCard(){
        System.out.println("Please collect your card");
    }


}
