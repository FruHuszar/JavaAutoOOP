# Java Auto OOP

## Tervtől eltérés, extra metódus

```java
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

//Felhasználás:
        kocsi.megy();
        System.out.println(kocsi.sikerultE("🚗"));
```
