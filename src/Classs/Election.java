package Classs;

import Exceptions.EntityAlreadyExists;
import Exceptions.InvalidAgeException;
import Models.Candidate;
import Models.Voter;

import java.lang.foreign.PaddingLayout;
import java.util.ArrayList;

public class Election implements Interface.Election {
     ArrayList<Candidate> cadidate ;
     ArrayList<Voter> voter;

    public Election(){
this.cadidate = new ArrayList<>();
this.voter = new ArrayList<>();

     }


    @Override
  public boolean addCandidate(Candidate c){
        try {
            if(this.cadidate.contains(c)) throw new EntityAlreadyExists();
        }
        catch (EntityAlreadyExists e ) {
            System.out.println(e.getMessage());
            return false;
        }


        try{
            if(c.getAge() < 18){
                throw new InvalidAgeException();
            }
        } catch (InvalidAgeException e){
            System.out.println(e.getMessage());
            return false;
        }
     this.cadidate.add(c);
        return true;
  }

  @Override
  public boolean addVoter(Voter v){
        try{
            if(this.voter.contains(v)) throw new EntityAlreadyExists();
        } catch(EntityAlreadyExists e ){
            System.out.println(e.getMessage());
            return false;
        }

        try{
            if(v.getAge()< 18) throw new InvalidAgeException();
        } catch (InvalidAgeException e){
            System.out.println(e.getMessage());
            return false;
        }
        this.voter.add(v);
        return true;
  }
@Override
    public ArrayList<Candidate> getCadidate() {
        return cadidate;
    }
@Override
    public ArrayList<Voter> getVoter() {
        return voter;
    }
    @Override
    public boolean validVoter(Voter vot){
        for (int i = 0; i < voter.size(); i++) {
            if(vot.getName().equals(voter.get(i).getName())) return true;
        }
        return false;
    }
}
