package Enums;

    public enum ReviewScore {
        VERY_GOOD("Very good: 8+"),
        WONDERFUL("Wonderful: 9+"),
        GOOD("Good: 7+"),
        PLEASANT("Pleasant: 6+");


        private final String label;
        ReviewScore(String label) {
            this.label = label; }
        public String getLabel() {
            return label; }

}
