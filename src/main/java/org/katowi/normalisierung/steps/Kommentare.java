package org.katowi.normalisierung.steps;

import org.katowi.normalisierung.NormalisierungsStep;

public class Kommentare extends AbstractStep implements NormalisierungsStep {

    public Kommentare(){

    }

    public Kommentare(String code){
        super(code);
    }

    @Override
    public NormalisierungsStep run() {

        this.removeMultiLine();
        this.removeSingleLine();
        //System.out.println(this.code);
        return this;
    }




    private void removeMultiLine(){
        String regex = "(?s)\"\"\"(.*?)\"\"\"|'''(.*?)'''";;
        this.setCode(this.getCode().replaceAll(regex, ""));
    }

    private void removeSingleLine(){
        String regex = "#.*";
        this.setCode(this.getCode().replaceAll(regex, ""));
    }


}
