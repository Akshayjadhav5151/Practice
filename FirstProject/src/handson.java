public class handson {
    long phonenumber = 9876543215L;

    public void firstMethod(){
        int num = 1234;
        char ch = 'A';
        float deciml =1.00f;
        String city = "Baramati";
        System.out.println(num);
        System.out.println(ch);
        System.out.println(deciml);
        System.out.println(city);
    }

    public static void main(String[] args) {
        handson obj = new handson();
        obj.firstMethod();
        System.out.println(obj.phonenumber);
    }

}
