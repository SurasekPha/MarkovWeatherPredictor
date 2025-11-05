import java.util.Scanner;

public class MarkovWeatherPredictor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.print("ป้อนจำนวนวันที่ต้องการพยากรณ์: ");
        int days = scanner.nextInt();
        scanner.nextLine(); 

        System.out.print("ป้อนสถานะเริ่มต้น (แดดออก, มีเมฆ, ฝนตก, พายุ): ");
        String initialState = scanner.nextLine().trim();


        /*
 * P (Transition Matrix): เมทริกซ์การเปลี่ยนแปลงสถานะ
 *
 * เมทริกซ์นี้แสดงถึง "ความน่าจะเป็น" ที่สภาพอากาศจะเปลี่ยนจากสถานะหนึ่งไปยังอีกสถานะหนึ่ง
 * ในวันถัดไป (ตามหลักการของ Markov Chain ลำดับที่หนึ่ง)
 *
 * แถว (Row) หมายถึง สภาพอากาศในวันปัจจุบัน (Today's Weather)
 * คอลัมน์ (Column) หมายถึง สภาพอากาศในวันถัดไป (Tomorrow's Weather)
 *
 * ลำดับสถานะ: S[0]=แดดออก, S[1]=มีเมฆ, S[2]=ฝนตก, S[3]=พายุ
 */
        double[] S = new double[4];
        switch (initialState) {
            case "แดดออก": S[0] = 1; break;
            case "มีเมฆ": S[1] = 1; break;
            case "ฝนตก": S[2] = 1; break;
            case "พายุ": S[3] = 1; break;
            default:
                System.out.println("สถานะไม่ถูกต้อง! ใช้ค่าเริ่มต้นเป็น 'มีเมฆ'");
                S[1] = 1;
        }

        double[][] P = {
            {0.0, 0.1429, 0.4286, 0.4286},
            {0.125, 0.5, 0.25, 0.125},  
            {0.5714, 0.1429, 0.1429, 0.1429},  
            {0.375, 0.125, 0.25, 0.25}   
        };


        System.out.println("------------------------------------------------------");
        System.out.printf("| %-6s | %-10s | %-10s | %-10s | %-10s |\n", 
                          "Day", "แดดออก(%)", "มีเมฆ(%)", "ฝนตก(%)", "พายุ(%)");
        System.out.println("------------------------------------------------------");

    
        for (int d = 0; d < days; d++) {
            S = multiplyMatrix(S, P);
            System.out.printf("| %-6d | %-10.2f | %-10.2f | %-10.2f | %-10.2f |\n",
                d + 1, S[0] * 100, S[1] * 100, S[2] * 100, S[3] * 100);
        }
        System.out.println("------------------------------------------------------");

        scanner.close();
    }

  
    public static double[] multiplyMatrix(double[] vector, double[][] matrix) {
        double[] result = new double[vector.length];
        for (int i = 0; i < matrix.length; i++) {
            result[i] = 0;
            for (int j = 0; j < matrix[i].length; j++) {
                result[i] += vector[j] * matrix[j][i];
            }
        }
        return result;
    }
}
