public class segment {
        private int extr1;
        private int extr2;

        public Segment(int e1, int e2) {
            this.extr1 = e1;
            this.extr2 = e2;
        }

        public int longueur() {
            return Math.abs(extr2 - extr1);
        }

        public boolean pointAppartient(int point) {
            int min = Math.min(extr1, extr2);
            int max = Math.max(extr1, extr2);
            return point >= min && point <= max;
        }

        public int getExtr1() {
            return extr1;
        }

        public int getExtr2() {
            return extr2;
        }

        public void setExtr1(int e1) {
            this.extr1 = e1;
        }

        public void setExtr2(int e2) {
            this.extr2 = e2;
        }

        public String toString() {
            return "segment (" + Math.min(extr1, extr2) + ", " + Math.max(extr1, extr2) + ")";
        }
    }

