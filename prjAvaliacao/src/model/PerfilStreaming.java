package model;

public class PerfilStreaming {
    private int idPerfil;
    private String apelido;
    private String idiomaPreferido;

    public PerfilStreaming(){

    }

    public PerfilStreaming(int idPerfil, String apelido, String idiomaPreferido) {
        this.idPerfil = idPerfil;
        this.apelido = apelido;
        this.idiomaPreferido = idiomaPreferido;
    }

    public int getIdPerfil() {
        return idPerfil;
    }

    public void setIdPerfil(int idPerfil) {
        this.idPerfil = idPerfil;
    }

    public String getApelido() {
        return apelido;
    }

    public void setApelido(String apelido) {
        this.apelido = apelido;
    }

    public String getIdiomaPreferido() {
        return idiomaPreferido;
    }

    public void setIdiomaPreferido(String idiomaPreferido) {
        this.idiomaPreferido = idiomaPreferido;
    }
}
