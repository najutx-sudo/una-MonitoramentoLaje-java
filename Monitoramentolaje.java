import java.util.Scanner;

public class Monitoramentolaje {
    public static void main(String[] args) {
      
        Scanner sc = new Scanner(System.in);
        
        double cargaProjeto = 14.0;
        double limiteSegurança = cargaProjeto * 0.8;
        
        System.out.println("Sistema SafeBuild: Monitoramento de carga");
        System.out.println("Digite a leitura atual do sensor (kN/m2)");

        double cargaAtual = sc.nextDouble();

     if (cargaAtual < limiteSegurança) {
        System.out.println("Status: VERDE");
        System.out.println("Decisão: Operação normal. Carga dentro dos parâmetros de segurança.");
    
     } else if ( cargaAtual >= limiteSegurança && cargaAtual <= cargaProjeto) {
       System.out.println("Status: AMARELO");
       System.out.println(" Decisão: Reduzir velocidade de concretagem e evacuar pessoal não essencial."); 
     } else {
        System.out.println("Status: VERMELHO");
        System.out.println("Decisão: INTERROMPER IMEDIATAMENTE! Possível falha catastrófica iminente. Evacuar área total");
    
       if (cargaAtual < (cargaProjeto * 1.2)) {
        System.out.println("ALERTA ADICIONAL: Possível falha catastrófica iminente. Evacuar área total.");}
    }
  }
}
