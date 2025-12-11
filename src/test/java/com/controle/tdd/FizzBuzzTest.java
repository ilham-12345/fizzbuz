package com.controle.tdd;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class FizzBuzzTest {
     FizzBuzz  fizz;
     /* 	FizzBuzz.de(1)  "1"
        FizzBuzz.de(2)  "2"
        FizzBuzz.de(3)  "Fizz"
        FizzBuzz.de(4)  "4"
         FizzBuzz.de(5)  "Buzz"
          FizzBuzz.de(15)  "FizzBuzz"
          On commence par les cas simples (nombre normal), puis divisible par 3,
          ensuite divisible par 5, puis les deux.
  */
     @Test
 void fizzBuzz_de_1_devrait_retourner_1(){
       String result=FizzBuzz.de(1);
         assertThat(result).isEqualTo("1");
     }
    @Test
    void fizzBuzz_de_2_devrait_retourner_2(){
        String result=FizzBuzz.de(2);
        assertThat(result).isEqualTo("2");
    }
    @Test
    void fizzBuzz_de_3_devrait_retourner_Fizz(){
        String result=FizzBuzz.de(3);
        assertThat(result).isEqualTo("Fizz");
    }
    @Test
    void fizzBuzz_de_4_devrait_retourner_4(){
        String result=FizzBuzz.de(4);
        assertThat(result).isEqualTo("4");
    }
    @Test
    void fizzBuzz_de_5_devrait_retourner_Buzz(){
        String result=FizzBuzz.de(5);
        assertThat(result).isEqualTo("Buzz");
    }
    @Test
    void fizzBuzz_de_15_devrait_retourner_FizzBuzz(){
        String result=FizzBuzz.de(15);
        assertThat(result).isEqualTo("FizzBuzz");
    }
    @ParameterizedTest
    @CsvSource({"1,1","2,2","3,Fizz","5,Buzz","15,FizzBuzz","18,Fizz","20,Buzz"})
    void FizzBuzzparam(int nb,String cs){
         String result =FizzBuzz.de(nb);
         assertThat(result).isEqualTo(cs);
    }
    @BeforeEach
    void setUp() {
         fizz= new FizzBuzz();
    }
    @AfterEach
    void tearDown() {
         fizz=null;
    }
}