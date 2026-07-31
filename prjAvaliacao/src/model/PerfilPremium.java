package model;

public class PerfilPremium extends PerfilStreaming{
    private String qualidadeVideoMax;
    private Boolean downloadPermitido;

    public String getQualidadeVideoMax() {
        return qualidadeVideoMax;
    }

    public void setQualidadeVideoMax(String qualidadeVideoMax) {
        this.qualidadeVideoMax = qualidadeVideoMax;
    }

    public Boolean getDownloadPermitido() {
        return downloadPermitido;
    }

    public void setDownloadPermitido(Boolean downloadPermitido) {
        this.downloadPermitido = downloadPermitido;
    }


}
