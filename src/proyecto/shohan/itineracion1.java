package proyecto.shohan;

import java.util.Random;

public class itineracion1 {
    public static void main(String[] args){
        Random r1=new Random();
        int dado1= r1.nextInt(0,7);
        String dado=Integer.toString(dado1);
        switch (dado) {
            case "1":
                System.out.println("""
                ------
                |    |
                |  * |
                |    |
                ------
                """);
            case "2":
                System.out.println("""
                ------
                | *  |
                |    |
                |  * |
                ------
                """);
            case "3":
                System.out.println("""
                ------
                |  * |
                |  * |
                | *  |
                ------
                """);
            case "4":
                System.out.println("""
                ------
                | ** |
                |    |
                | ** |
                ------
                """);
            case "5":
                System.out.println("""
                ------
                | ** |
                |  * |
                | ** |
                ------
                """);
            case "6":
                System.out.println("""
                ------
                | ** |
                | ** |
                | ** |
                ------
                """);
        }


    }
}
