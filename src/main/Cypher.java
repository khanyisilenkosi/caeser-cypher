import java.util.Scanner;

import static java.awt.SystemColor.text;


public class Cypher {
    public String encrypt(String text, int shift){
    StringBuilder result = new StringBuilder();

    for ( char character : text.toCharArray()) {
        if (Character.isLetter(character)) {
            char base = Character.isLowerCase(character);
            char shifted = (char) ((character - base + shift) % 26 + base);
            result.append(shifted);
        }else {
            result.append(character);
        }
    }
    return result.toString();
    }

//    char[] chars = text.toCharArray();
//
//    for (int i = 0; i < chars.length; i++) {
//        char character = chars[i];
//    }
//    for (char character : text.toCharArray()) {
//        if (Character.isLetter(character)) {
//
//        }
}
