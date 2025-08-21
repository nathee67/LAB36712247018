package com.example.lab36712247018;

public class TexNote extends Note{
    private String textContent;
    public String getTextContent(){
        return textContent;
    }

    public void setTextContent(String newContent){
        this.textContent = newContent;
    }

    public String getSummary(){
        return title+":"+textContent+"("+createdDate+")";
    }
}
