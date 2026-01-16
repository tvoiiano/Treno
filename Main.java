public class Main {
    public static void main(String[] args) {
        Passegeri p1 = new Passegeri("idk1", 200, "yeaidk", "2067", "A", 30, 5);
        Passegeri p2 = new Passegeri("idk2", 200, "yeaidk", "2067", "B", 50, 23);
        Merci m1 = new Merci("gyatig1", 250, "idksomething", "6767", 150, 300, 167);
        Merci m2 = new Merci("gyatig2", 250, "idksomething", "6767", 150, 300, 21);

        Treno t = new Treno();

        System.out.println(p1);
        System.out.println(m1 + "\n");

        t.aggiungiVagone(p1);
        t.aggiungiVagone(p2);
        t.aggiungiVagone(m1);
        t.aggiungiVagone(m2);

        System.out.println(t);

        System.out.println("--------------------------------\n");

        System.out.println(p1.calcolaPeso() + "kg");
        System.out.println(m1.calcolaPeso() + "kg\n");

        System.out.println("--------------------------------\n");

        System.out.println(t.calcolaPesoComplessivo() + "kg\n");
    }
}
