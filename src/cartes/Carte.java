package cartes;

public class Carte {
    private Integer _vie;
    private String _nom;

    public Carte(String nom,int vie){
        this._vie = vie;
        this._nom = nom;
    }
    public Carte(Carte carte) {
        this._vie = carte._vie;
        this._nom = carte._nom;
    }

    public int getVie(){
        return _vie;
    }
    public String getNom(){
        return _nom;
    }
    protected void setVie(int vie){
        this._vie = vie;
    }
    public void recevoirDegats(int degats){
        this._vie -= degats;
        if (this._vie < 0){
            this._vie = 0;
        }
    }
    public int getPuissanceAttaque() {
        return 0;
    }
    public boolean estMorte(){
        return this._vie <= 0;
    }

    public int getSacrifice() {
        return 0;
    }

    public boolean estVolant() {
        return false;
    }


    public void subirEffetPuant() {

    }

    public void subirContactMortel() {

    }

    public int getSang() {
        return 0;
    }


    public boolean subirPiquesPointues() {
        return false;
    }

    public boolean appliquerContactMortel() {
        return false;
    }

    public boolean appliquerCoureur() {
        return false;
    }

    public Integer getOs() {
        return 0;
    }

    public boolean appliquerCroissance() {
        return false;
    }

    public boolean appliquerNombreusesVies() {
        return false;
    }

    public String getNomPouvoir() {
        return "";
    }

    public boolean appliquerPuant() {
        return false;
    }


}
