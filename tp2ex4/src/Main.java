public class Main {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: java EssaiSegment <extr1> <extr2> <point>");
            return;
        }

        try {
            int extr1 = Integer.parseInt(args[0]);
            int extr2 = Integer.parseInt(args[1]);
            int point = Integer.parseInt(args[2]);

            Segment segment = new Segment(extr1, extr2);

            System.out.println("Segment créé: " + segment.toString());
            System.out.println("Longueur du segment: " + segment.longueur());

            if (segment.pointAppartient(point)) {
                System.out.println("Le point " + point + " appartient au segment");
            } else {
                System.out.println("Le point " + point + " n'appartient pas au segment");
            }

        } catch (NumberFormatException e) {
            System.out.println("Erreur: Les arguments doivent être des nombres entiers");
        }
    }
}