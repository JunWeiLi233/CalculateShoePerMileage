import java.util.Scanner;

public class CalculateShoePrice{
    public static void Main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        //let's check the user's input
        try{
           System.out.println("Please input your shoe's price: \n$");
           String price = scanner.nextLine();

           System.out.println("Please input your aimed mileage(default 1000km):");
           String mileage = scanner.nextLine();

           System.out.println("Is mileage counted as MILE or KM?:");
           String measureUnit = scanner.nextLine();

           double priceInDouble = Double.parseDouble(price.trim());
           double milleageInDouble = Double.parseDouble(mileage.trim()); 
        }
        catch(NumberFormatException e)
        {
            System.err.println("Please input valid number!\n Make sure mileage and price is a number");
        }

        double perMileagePrice = price / mileage;
        //check the measureUnit
        measureUnit = measureUnit.toLowerCase();
        measureUnit = measureUnit.trim();
        if(measureUnit.equals("km"))
        {
            System.out.println("Price in per km: $"+perMileagePrice);
        }else if(measureUnit.equals("mile"))
        {
            System.out.println("Price in per mile: $"+perMileagePrice);
        }else{
            System.err.println("Make sure you input KM or MILE");
        }

        System.out.println("Do you want to convert to another measure unit?(Y/N)");
        String answer = scanner.nextLine();
        answer = answer.trim();
        if(measureUnit.equals("km") && answer.equals("Y"))
        {

            double convertedPerMileagePrice = perMileagePrice / 0.621371;
            System.out.println("Price in per mile: $"+convertedPerMileagePrice);
        }else if(measureUnit.equals("mile") && answer.equals("Y"))
        {
            double convertedPerMileagePrice = perMileagePrice * 0.621371;
            System.out.println("Price in per km: $"+convertedPerMileagePrice);
        }else if(answer.equals("N"))
        {
            System.out.println("Thank you for using this program! :>");
        }else{
            System.out.println("Please input Y or N");
        }

    }
}