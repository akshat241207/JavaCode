class guessDice_roll {

    int roll(){
        double random = Math.random() * 6;
        int result =(int) Math.ceil(random);
        return result;
    }
    public static void main(String[] args) {
        guessDice_roll dice = new guessDice_roll();
        for (long i = 0; i < 10; i++){
            System.out.println(dice.roll());
        }
    }
}
