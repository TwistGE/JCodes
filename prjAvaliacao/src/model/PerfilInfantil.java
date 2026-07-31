package model;

public class PerfilInfantil extends PerfilStreaming{


    private int faixaEtariaLimite;
    private Boolean controleDosPaisAtivo;

    public PerfilInfantil(int idPerfil, String apelido, String idiomaPreferid, int faixaEtariaLimite, Boolean controleDosPaisAtivo){

    }

    public int getFaixaEtariaLimite() {
        return faixaEtariaLimite;
    }

    public void setFaixaEtariaLimite(int faixaEtariaLimite) {
        this.faixaEtariaLimite = faixaEtariaLimite;
    }

    public Boolean isControleDosPaisAtivo() {
        return controleDosPaisAtivo;
    }

    public void setControleDosPaisAtivo(Boolean controleDosPaisAtivo) {
        this.controleDosPaisAtivo = controleDosPaisAtivo;
    }


}
