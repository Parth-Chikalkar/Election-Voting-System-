package Interface;

import Models.Candidate;
import Models.Voter;

import java.util.ArrayList;

public interface Election
{
    public boolean addVoter(Voter v);

    public boolean addCandidate(Candidate c);
    public ArrayList<Candidate> getCadidate();
    public ArrayList<Voter> getVoter();

       public boolean validVoter(Voter vot);

}
