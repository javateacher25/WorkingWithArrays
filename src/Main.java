void main() {
    int[] adaad = {25,12,17,3,550};
    char[] newAddad = new char[10];
    newAddad[6] = 67;

    String fullName =  "Farshad Fallah";

    String[] fullNameSplit = fullName.split(" ");
    String name = fullNameSplit[0];
    String lastName = fullNameSplit[1];

    System.out.println(name);
    System.out.println(lastName);

//    for (int ch : charName){
//        System.out.println(ch);
//    }

//    for (int i = 0; i < adaad.length; i++) {
//        System.out.println(adaad[i]);
//    }
}