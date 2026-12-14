package org.example;

public class PhrasesSlon {
    private String phrase;
    private String greeting;
    private String help;
    private String end;

    public PhrasesSlon(){
        this.phrase = "\", а ты купи слона";
        this.greeting = "Привет! Я бот-Слон. Напиши что-нибудь или \\help для справки.";
        this.help = "Привет! я бот, купи слона или напиши \\q, чтобы закончить. (для повторения инструкции напиши \\help)";
        this.end = "ладно пока";
    }
    public String getGreeting() { return greeting; }

    public String getHelp() {
        return help;
    }

    public String getQuestion(String s){
        return "все говорят \"" + s + phrase;
    }

    public String getEnd(){
        return end;
    }

}
