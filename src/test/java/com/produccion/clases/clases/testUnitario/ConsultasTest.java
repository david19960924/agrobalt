package com.produccion.clases.clases.testUnitario;

import com.produccion.clases.dao.BalancesAndConsultas;
import com.produccion.clases.util.BalanceAnual;
import com.produccion.clases.util.BalanceMensual;
import com.produccion.clases.util.Dato;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class ConsultasTest {
    @Autowired
    BalancesAndConsultas consultas;

    @Test
    void verBalancesPorMes(){
        List< BalanceMensual> balances = consultas.getBalancesByAño(2025);
        Assertions.assertFalse(balances.isEmpty());
        Assertions.assertEquals(balances.size(), 12);

        for (BalanceMensual b: balances){
            System.out.println(b.toString());
        }
    }

    @Test
    void verBalancesPorAño(){
        List<BalanceAnual> balances = consultas.getBalances();
        Assertions.assertFalse(balances.isEmpty());
        for (BalanceAnual b: balances){
            System.out.println(b.toString());
        }
    }

}
