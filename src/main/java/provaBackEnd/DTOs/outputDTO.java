package provaBackEnd.DTOs;

public class outputDTO {
    private double restoDivisao;
    private String imparPar;

    public outputDTO(double restoDivisao, String imparPar){
        this.restoDivisao = restoDivisao;
        this.imparPar = imparPar;
    }

    public double getRestoDivisao() {
        return restoDivisao;
    }

    public void setRestoDivisao(double restoDivisao) {
        this.restoDivisao = restoDivisao;
    }

    public String getImparPar() {
        return imparPar;
    }

    public void setImparPar(String imparPar) {
        this.imparPar = imparPar;
    }
}
