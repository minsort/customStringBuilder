package main.java.com.example.myproject;

import main.java.com.example.myproject.service.CustomStringBuilder;

public class Main {
    public static void main(String[] args) {
        CustomStringBuilder sb = new CustomStringBuilder();
        //Append + undo
        sb.append("Я");
        sb.append(" люблю");
        System.out.println(sb); //Я люблю

        sb.undo();
        System.out.println(sb); //Я

        //Insert + undo
        sb.insert(1, " люблю ");
        System.out.println(sb); //Я люблю
        sb.undo();
        System.out.println(sb); //Я


        sb.append(" люблю");
        sb.append(" кодить");
        System.out.println(sb); //Я люблю кодить

        //delete + undo
        sb.delete(0, 2);
        System.out.println(sb); //люблю кодить
        sb.undo();
        System.out.println(sb); //Я люблю кодить

        //replace + undo
        sb.replace(2, 7, "хочу");
        System.out.println(sb); //Я хочу кодить
    }
}
