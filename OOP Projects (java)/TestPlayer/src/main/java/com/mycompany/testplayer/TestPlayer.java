/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.testplayer;
import java.util.ArrayList;
/**
 *
 * @author ooohhh
 */
public class TestPlayer {

    public static void main(String[] args) {
        //FA22-BSE-123          MUHAMMAD ZOHAIB YAR KHAN
         
        Batsman bat=new Batsman("58","Babar",true,120);
        Bowler bowl=new Bowler("10","Shaheen",false,9);
        ArrayList<Player> team=new ArrayList<>();
        team.add(bat);
        team.add(bowl);
        for(Player i:team){

            System.out.println(i.toString());
            
            System.out.println(i.playerAverage());
           
        }
Batsman[] BAT={bat};
Bowler[] BOWL={bowl};

    }
}
