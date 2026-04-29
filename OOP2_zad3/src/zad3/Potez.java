package zad3;

public enum Potez {
    KAMEN, PAPIR, MAKAZE, GUSTER, SPOK;

    public static Potez fromInt(int i) {
        return values()[i];
    }

    public static Rezultat odrediRezultat(Potez igrac, Potez server) {
    	Rezultat rezultat;
    	
        if (igrac == server) return Rezultat.NERESENO;

        switch (igrac) {
        	case KAMEN:
        		if (server == MAKAZE || server == GUSTER)
        			rezultat = Rezultat.POBEDA;
        		else
        			rezultat = Rezultat.PORAZ;
        		break;
        	case PAPIR:
        		if (server == KAMEN || server == SPOK)
        			rezultat = Rezultat.POBEDA;
        		else
                	rezultat = Rezultat.PORAZ;
        		break;
        	case MAKAZE:
        		if (server == PAPIR || server == GUSTER)
        			rezultat = Rezultat.POBEDA;
        		else
        			rezultat = Rezultat.PORAZ;
        		break;
        	case GUSTER:
        		if (server == PAPIR || server == SPOK)
        			rezultat = Rezultat.POBEDA;
        		else
        			rezultat = Rezultat.PORAZ;
        		break;
        	case SPOK:
        		if (server == KAMEN || server == MAKAZE)
        			rezultat = Rezultat.POBEDA;
        		else
        			rezultat = Rezultat.PORAZ;
        		break;
        	default:
        		throw new IllegalArgumentException("Nepoznat potez: " + igrac);
        }

        return rezultat;
    }
}
