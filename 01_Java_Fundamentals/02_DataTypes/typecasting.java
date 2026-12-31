/*public class typecasting {
    public static void main(String[] args) {
        // Widening// 
        // Put smaller data into larger datatype//
        // everything was widening so far because we did not encouter lossi convertion//

        int num = 100;
        int result = num;// updating the varibale
        System.out.println(result);
    }
}*/
//Narrowing//
public class typecasting {

    public static void main(String[] args) {
        int num = 100;
        byte result = (byte) num;// byte na yak bardidivi andre typecasting andre num integer ithu adhna byte
                                 // madi amel print madidhu
        System.out.println(result);
    }
}