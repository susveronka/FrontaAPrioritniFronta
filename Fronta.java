public class Fronta implements IFronta {
    protected Uzel zacatek;
    protected Uzel konec;

    public Fronta() {
        this.zacatek = null;
        this.konec = null;
    }

    @Override
    public void vlozit(int data) {
        Uzel novy = new Uzel(data);
        if (zacatek == null) {
            zacatek = konec = novy;
        } else {
            konec.next = novy;
            novy.prev = konec;
            konec = novy;
        }
    }

    @Override
    public int odebrat() {
        if (zacatek == null) {
            throw new IllegalStateException("Fronta je prázdná!");
        }

        int hodnota = zacatek.data;
        zacatek = zacatek.next;

        if (zacatek != null) {
            zacatek.prev = null;
        } else {
            konec = null;
        }

        return hodnota;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Uzel tmp = zacatek;
        while (tmp != null) {
            sb.append(tmp.data);
            if (tmp.next != null) sb.append(", ");
            tmp = tmp.next;
        }
        sb.append("]");
        return sb.toString();
    }
}
