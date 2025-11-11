class BoxDemo {
    public static void main(String[] args) {
       //declare, allocate and initialize new objects
        Box mybox1 = new Box();
        Box mybox2 = new Box();


        //get the volume of the first box
        System.out.println("Volume is " + mybox1.volume());
        //get the volume of the second box
        System.out.println("Volume is " + mybox2.volume());
    }
}