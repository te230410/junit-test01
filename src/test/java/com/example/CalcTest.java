package com.example;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import org.junit.jupiter.api.AfterAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class CalcTest {
    static Calc calc = null;
    @BeforeAll
    static void テスト前処理() {
        calc = new Calc();
    }
    @Test
    void addテスト_正常() {
        assertEquals(calc.add(1,2),3);
        assertThat(calc.add(1,2))
            .as("加算結果の確認")
            .isEqualTo(3);
    }
    @Test
    void subテスト_正常() {
        assertEquals(calc.sub(1,2),-1);
        assertThat(calc.sub(1,2))
            .as("減算結果の確認")
            .isEqualTo(-1);
    }
    @Test
    void divテスト_正常() {
        assertEquals(calc.div(1,2),0);
        assertThat(calc.div(1,2))
            .as("正常＿除算結果の確認")
            .isEqualTo(0);
    }
    @Test
    void divテスト_異常() {
        Throwable exception = 
        catchThrowable( () -> {
            calc.div(4,0);
        } );

        //
        assertThat(exception)
        .as("異常＿除算結果の確認")
        .isInstanceOf(ArithmeticException.class)
        .hasMessageStartingWith("by zero");
    }
    @Test
    void mulテスト_正常() {
        assertEquals(calc.mul(1,2),2);
        assertThat(calc.mul(1,2))
            .as("乗算結果の確認")
            .isEqualTo(2);
    }

    @AfterAll
    static void テスト後処理() {
        calc = null;
    }
}
