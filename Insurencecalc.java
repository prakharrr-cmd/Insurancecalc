import java.util.Scanner;
class InsurancePremiumCalculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String buildingType = sc.nextLine();
        double amountInsured = sc.nextDouble();
        int previousClaims = sc.nextInt();
        double premiumRate = 0.0,processingCharge = 0.0, noClaimBonusRate = 0.0;
        if (buildingType.equalsIgnoreCase("Domestic")) {
            if (amountInsured < 100000) {
                premiumRate = 0.003;
            } else {
                premiumRate = 0.0025;
            }
            processingCharge = 50;
            if (previousClaims == 0) {
                noClaimBonusRate = 0.10;
            }
        }
        else if (buildingType.equalsIgnoreCase("Commercial")) {
            if (amountInsured < 250000) {
                premiumRate = 0.005;
            } else {
                premiumRate = 0.0075;
            }
            processingCharge = 80;
            if (previousClaims == 0) {
                noClaimBonusRate = 0.15;
            }
        }
        double basePremium = amountInsured * premiumRate;
        double totalBeforeDiscount = basePremium + processingCharge;
        double discount = totalBeforeDiscount * noClaimBonusRate;
        double finalPremium = totalBeforeDiscount - discount;
        System.out.printf("%.2f", finalPremium);
    }
}
