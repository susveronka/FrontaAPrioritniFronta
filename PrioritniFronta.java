public class PrioritniFronta extends Fronta {

    @Override
    public void vlozit(int data) {
        Uzel novy = new Uzel(data);

        if (zacatek == null) {
            zacatek = konec = novy;
            return;
        }

        // Pokud je číslo liché
        if (data % 2 != 0) {
            Uzel pos = konec;

            // Hledáme poslední liché číslo
            while (pos != null && pos.data % 2 == 0) {
                pos = pos.prev;
            }

            if (pos == null) {
                // žádné liché číslo -> vložíme na začátek
                novy.next = zacatek;
                zacatek.prev = novy;
                zacatek = novy;
            } else if (pos == konec) {
                // všechna čísla jsou lichá -> vložíme na konec
                konec.next = novy;
                novy.prev = konec;
                konec = novy;
            } else {
                // vložíme za poslední liché číslo
                novy.next = pos.next;
                novy.prev = pos;
                pos.next.prev = novy;
                pos.next = novy;
            }
        } else {
            // sudé číslo -> na konec
            konec.next = novy;
            novy.prev = konec;
            konec = novy;
        }
    }
}
