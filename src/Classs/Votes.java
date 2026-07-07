package Classs;

import java.util.*;

public class Votes {
    private HashMap<String , ArrayList<String>> vote;
    private HashSet<String> alreadyVoted ;
    public Votes(){
        this.vote = new HashMap<>();
        this.alreadyVoted = new HashSet<>();

    }
    public void Vote (String candidate , String user){
        if(alreadyVoted.contains(user)){
            System.out.println("You have already performed Voting !");
            return ;
        }

        if(vote.containsKey(candidate)){
            vote.get(candidate).add(user);
        }
        else{
            ArrayList<String> st = new ArrayList<>();
            st.add(user);
            vote.put(candidate,st);
        }
        alreadyVoted.add(user);


    }
    public void getResult() {

        if (vote.isEmpty()) {
            System.out.println("No votes have been cast.");
            return;
        }

        List<Map.Entry<String, ArrayList<String>>> list =
                new ArrayList<>(vote.entrySet());

        list.sort((a, b) ->
                Integer.compare(b.getValue().size(), a.getValue().size()));

        System.out.println("=========== Election Results ===========");

        boolean winner = true;

        for (Map.Entry<String, ArrayList<String>> entry : list) {
            System.out.println(entry.getKey() + "      ||      " + entry.getValue().size());

            if (winner) {
                System.out.println("\n🏆 Winner: " + entry.getKey() +
                        " (" + entry.getValue().size() + " votes)");
                winner = false;
            }
        }
    }
}
