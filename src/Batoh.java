import java.sql.SQLOutput;
import java.util.Scanner;

public class Batoh {
    Scanner sc = new Scanner(System.in);
    private int top = -1;
    private int kapacita = 10;
    private int size;
    Predmet[] batoh = new Predmet[kapacita];

    public Batoh(){

    }

    public void addPredmet(Predmet p){
        if (top == kapacita -1){
            System.err.println("Batoh je plný");
        }else{
            top++;
            batoh[top] = p;
            size++;
        }
    }

    public Predmet removePredmet(){
        if (top == -1){
            System.err.println("Batoh je prázdný");
        }
        Predmet p = batoh[top];
        top--;
        size--;
        return p;
    }

    public void printAll(){
        if (top != -1){
            for(int i = top; i >= 0; i--){
                Predmet p = batoh[i];
                System.out.println(p.toString());
            }
        }else{
            System.err.println("Batoh je prázdný");
        }
    }

    public Predmet printFirst(){
        if (top != -1){
            Predmet p = batoh[top];
            System.out.println(p);
            return p;
        }else{
            System.err.println("Batoh je prázdný");
        }
        return null;
    }

    public void vyhledaniTypu(){
        if (top != -1){
            System.out.println("Zadej typ předmětu: ");
            String typ = sc.nextLine();
            for(int i = top; i >= 0; i--){
                Predmet p = batoh[i];
                if (p.getTyp().equals(typ)){
                    System.out.println(p);
                }
            }
        }else{
            System.err.println("Batoh je prázdný");
        }
    }
}
