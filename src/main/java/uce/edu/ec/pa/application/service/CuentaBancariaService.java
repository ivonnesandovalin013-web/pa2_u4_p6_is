package uce.edu.ec.pa.application.service;

import java.math.BigDecimal;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.application.interceptor.MedirTiempo;

@ApplicationScoped
@Transactional
public class CuentaBancariaService {

    @MedirTiempo
    public BigDecimal agregaMonto(String numeroCuenta, BigDecimal monto){
        System.out.println("ID"+ Thread.currentThread().threadId());
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            
            e.printStackTrace();
        }
        BigDecimal saldo = BigDecimal.valueOf(1000);
        saldo = saldo.add(monto);
        return saldo;
    }

    @MedirTiempo
    public BigDecimal restaMonto(String numeroCuenta, BigDecimal monto){
        System.out.println("ID"+ Thread.currentThread().threadId());
         try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            
            e.printStackTrace();
        }
        BigDecimal saldo = BigDecimal.valueOf(2000);
        saldo = saldo.subtract(monto);
        return saldo;
    }

    @MedirTiempo
    public Uni<BigDecimal> agregaMontoPromesa(String numeroCuenta, BigDecimal monto){
        return Uni.createFrom().item(this.agregaMonto(numeroCuenta, monto)); //Este intem es la promesa o la logica que va a ejecutarse.
    }

    @MedirTiempo
    public Uni<BigDecimal> restaMontoPromesa(String numeroCuenta, BigDecimal monto){
        return Uni.createFrom().item(()->{
            //todo lo que me demora en ejecutar
            return this.restaMonto(numeroCuenta, monto);

        });
       
    }


}
