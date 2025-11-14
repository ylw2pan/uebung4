package h2;

public class H2_main {
    public static void main(String[] args) {

        boolean x, y, a, b, c;
        int input = 10;

        
        switch(input){
            case 10:
                x = true;
                y = false;
                break;

            case 11:
                x = true;
                y = true;
                break;

            case 0:
                x = false;
                y = false;
                break;

            case 1:
                x = false;
                y = true;
                break;

            default:
                x = false; 
                y = false;}


        boolean E1 = x;
        boolean E2 = y;
        boolean E3 = (x != y);

        a = (E1 && E2);
        b = (E1 || E3);

        if (x==true && y==true) c = false;
        else if (x==true && y==false) c = true;
        else if (x==false && y==true) c = false;
        else c = true;

        System.out.println("x: "+x+" y: "+y+" a: "+a+" b: "+b+" c: "+c);
    }
}
