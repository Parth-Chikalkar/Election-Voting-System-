package Main;

import Classs.Votes;
import Interface.Election;
import Models.Candidate;
import Models.Voter;
import Utils.StringChecker;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
  final private static String admin_Name = "Parth";
  final private static String admin_pass = "1234";
  final private static String voter_pass = "1234";
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Election elc = new Classs.Election();
        Votes vss = new Votes();
        System.out.println("=============================================================");
        System.out.println("|              Welcome to the Election Portal               |");
        System.out.println("=============================================================");


        while(true){
            System.out.println("1. Registrations\n" +
                     "2. Caste your Vote\n" +
                    "3. Exit & Results\n");
            System.out.println("========================");
            System.out.println("|      Your Choice      |");
            System.out.println("========================");
            System.out.print(" Your Choice : ");
            int n = sc.nextInt();
            switch(n){
                case 1 :
                    System.out.println("========Registration Portal=========");
                    System.out.print("User name : ");
                    String name = sc.next();
                    if(StringChecker.checkString(name)){
                        System.out.println("⚠️ Name Cannot be empty");
                        continue;
                    }

                    System.out.print("Pass : ");
                    String pass = sc.next();
                    if(StringChecker.checkString(pass)){
                        System.out.println("⚠️ Pass cannot be empty");
                        continue;
                    }


                    if(!name.equals(Main.admin_Name) || !(pass.equals(Main.admin_pass))) {
                        System.out.println("‼️Invalid Credentials");
                        break;
                    }
                    System.out.println("=============================================");
                    System.out.println("| 1. To register a Candidate                 |");
                    System.out.println("| 2. To register a Voter                     |");
                    System.out.println("| 3. To Go Back                              |");
                    System.out.println("=============================================");
                   lab1 :  while(true){
                    System.out.println("========================");
                    System.out.println("| Registration Choice  |");
                    System.out.println("========================");
                       System.out.print("Choice : ");
                       int n1 = sc.nextInt();
                    switch (n1){
                        case 1 :
                            System.out.println("===Fill the candidate Reg Form===");
                            System.out.println("==================================");
                            System.out.println("|        Candidate Name           |");
                            System.out.println("==================================");
                            System.out.print("Name : ");
                            String c_name = sc.next();
                            if(StringChecker.checkString(c_name)){
                                System.out.println("⚠️ Pass cannot be empty");
                                continue;
                            }
                            System.out.println("==================================");
                            System.out.println("|          Party Name            |");
                            System.out.println("==================================");
                            System.out.print("Party Name : ");
                            String p_name = sc.next();
                            if(StringChecker.checkString(p_name)){
                                System.out.println("⚠️ Name cannot be empty");
                                continue;
                            }
                            System.out.println("==================================");
                            System.out.println("|          Candidate Age         |");
                            System.out.println("==================================");
                            System.out.print("Age : ");
                            int age = sc.nextInt();

                            Candidate can = new Candidate(c_name,p_name,age);
                            if(elc.addCandidate(can)) {
                                System.out.println("===============Added Sucessfully=================");

                            }
                            else {
                                System.out.println("=================ERROR Happended=================");

                            }
                            break;


                        case 2 :
                            System.out.println("===Fill the voter reg form===");
                            System.out.println("==================================");
                            System.out.println("|          Voter Name            |");
                            System.out.println("==================================");
                            System.out.print("Voter Name : ");
                            String v_name = sc.next();
                            if(StringChecker.checkString(v_name)){
                                System.out.println("Pass cannot be empty");
                                continue;
                            }
                            System.out.println("==================================");
                            System.out.println("|           Voter Age            |");
                            System.out.println("==================================");
                            System.out.print("Age : ");
                            int v_age = sc.nextInt();
                            Voter v = new Voter(v_name,v_age,1000+v_age);
                            if(elc.addVoter(v)) {
                                System.out.println("===============Added Sucessfully=================");

                                break;
                            }
                            else {
                                System.out.println("=================ERROR Happended=================");

                            }

                        case 3 :
                            break lab1;

                        default:
                            System.out.println("=======================================");
                            System.out.println("|        ⚠️ Enter a valid input         |");
                            System.out.println("=======================================");

                    }

                    }

                case 2 :
                    System.out.println("===========Voting Portal==========");
                    System.out.println("==================================");
                    System.out.println("|           Your Name             ");
                    System.out.println("==================================");
                    String v1_name = sc.next();
                    System.out.println("==================================");
                    System.out.println("|            Your Pass           |");
                    System.out.println("==================================");
                    String v1_pass = sc.next();
                    System.out.println("==================================");
                    System.out.println("|               Age              |");
                    System.out.println("==================================");
                    int age = sc.nextInt();
                    Voter v = new Voter(v1_name,age,1000+age);
                    if(!elc.validVoter(v) || v1_pass!=Main.voter_pass){
                        System.out.println("Not eligible for voting !");
                    }
                    ArrayList<Candidate> cd =  elc.getCadidate();
                    System.out.println("================================Vote Your Candidate=============================");
                    for (int i = 0; i < cd.size(); i++) {
                    System.out.println(" || "+i+1 +". "+cd.get(i).getName()+"     ||     "+cd.get(i).getParty()+"      || ");
                    }
                    System.out.println("================================================================================");
                    System.out.println("====================================");
                    System.out.println("|     Select your Candidate No     |");
                    System.out.println("====================================");
                    int can = sc.nextInt();
                    if(can<1 || can > cd.size()) {
                        System.out.println("⚠️ Invalid Input , Voilation of Elction Law !!!");
                        return;
                    }
                    can--;
                    Candidate elected = cd.get(can);

                    vss.Vote(elected.getName(),v1_name);
                    System.out.println("Thank You for ur Vote 🎊 !");
                    break;

                case 3 :

                    vss.getResult();
                    System.out.println("Thank You !!");
                    return;







            }

        }

    }
}
