package com.controle.tdd;

import javax.lang.model.element.NestingKind;

public class FizzBuzz {
public static String de(int nbre) {
    if (nbre% 3== 0) return"Fuzz";
    else if (nbre% 5== 0) return "Buzz";
    return String.valueOf(nbre);
}
}
