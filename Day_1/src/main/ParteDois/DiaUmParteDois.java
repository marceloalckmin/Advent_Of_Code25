package src.main.ParteDois;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import src.main.ParteUm.Instruction;

public class DiaUmParteDois {
    ArrayList<String> dialInstructionsRaw = new ArrayList<String>();
    ArrayList<Instruction> dialInstructions = new ArrayList<Instruction>();
    BufferedReader reader;
    int dial = 50;
    int zeroCounter = 0;

    public DiaUmParteDois(){}

    public DiaUmParteDois(String inputPath){

        // Reading the input file and creating the instruction list
        try{
        this.reader = new BufferedReader(new FileReader(inputPath));

        String line;
        while((line = reader.readLine()) != null)
            this.dialInstructionsRaw.add(line);
        }
        catch(FileNotFoundException e){
            System.out.println("FILE NOT FOUND");
        }
        catch(IOException e){
            System.out.println("SOMETHING WENT WRONG CHRISTMAS IS RUINED!!!");
        }

        int aux = 0;
        while(aux != dialInstructionsRaw.size()){
            dialInstructions.add(this.ParseInstruction(aux));
            aux++;
        }

    }

    public Instruction ParseInstruction(int index){
        String input = this.dialInstructionsRaw.get(index);
        char direction = input.charAt(0);
        String numSubstring = input.substring(1);
        int distance = Integer.parseInt(numSubstring);

        Instruction instruction = new Instruction(direction, distance);
        return instruction;
    }

    public void SafeTesting(){
        for(int i=0; i<dialInstructions.size() ;i++){
            Instruction instruction = dialInstructions.get(i);
            for(int j=0; j<instruction.distance;j++){
                if(instruction.direction == 'L'){
                    this.dial--;
                }
                else{
                    this.dial++;
                }
                
                if((this.dial) % 100 == 0){
                    this.zeroCounter++;
                }
            }
        }
    }
    public static void main(String[] args) {
    }
}

