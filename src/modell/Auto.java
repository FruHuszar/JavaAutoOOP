package modell;

public class Auto {

    private boolean uzemanyag;
    private boolean beinditva;

    public Auto() {
        this(false, false);
    }

    public Auto(boolean uzemanyag, boolean beinditva) {
        this.uzemanyag = uzemanyag;
        this.beinditva = beinditva;
    }

    public void setBeindit(boolean beindit) {
        this.beinditva = beindit;
    }

    public void megy() {
        if (beinditva && uzemanyag) {
            this.uzemanyag = false;
        }
    }

    public void tankol() {
        if (!beinditva) {
            this.uzemanyag = true;
        }
    }

    public String sikerultE(String emoji) {
        boolean allapot = false;

        switch (emoji) {
            case "🚗":
                allapot = this.uzemanyag && this.beinditva;
                break;
            case "🔑":
                allapot = this.beinditva;
                break;
            case "⛽":
                allapot = !this.beinditva;
                break;
        }

        String jel = allapot ? "✓" : "X";
        return emoji + ": " + jel;
    }

    public boolean isUzemanyag() {
        return uzemanyag;
    }

    public boolean isBeinditva() {
        return beinditva;
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 97 * hash + (this.uzemanyag ? 1 : 0);
        hash = 97 * hash + (this.beinditva ? 1 : 0);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Auto other = (Auto) obj;
        if (this.uzemanyag != other.uzemanyag) {
            return false;
        }
        return this.beinditva == other.beinditva;
    }

    @Override
    public String toString() {
        String uzemanyagKarakter = uzemanyag ? "✓" : "X";
        String beinditvaKarakter = beinditva ? "✓" : "X";
        return "Üzemanyag: " + uzemanyagKarakter + "\nBeindítva: " + beinditvaKarakter;
    }

}
