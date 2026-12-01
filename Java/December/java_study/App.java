import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        //입력
        System.out.print("장비 이름: ");
        String assetName = scanner.nextLine();

        System.out.print("자산 관리 번호: ");
        String assetCode = scanner.nextLine();

        System.out.print("장비 종류: ");
        String assetType = scanner.nextLine();

        System.out.print("구매 연도: ");
        int purchaseYear = scanner.nextInt();
        scanner.nextLine();

        System.out.print("장비 가격: ");
        double assetPrice = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("사용 가능 여부(true/false): ");
        boolean isAvailable = scanner.nextBoolean();
        scanner.nextLine();
        
        //출력
        System.out.println("등록된 장비: " + assetName);        
        System.out.println("자산 관리 번호: " + assetCode);
        System.out.println("장비 종류: " + assetType);
        
        String purchaseYearString;
        if(purchaseYear >= 2025) {
            purchaseYearString = "최신 장비";
        } else if(purchaseYear >= 2023) {
            purchaseYearString = "일반 장비";
        } else {
            purchaseYearString = "구형 장비";
        }
        System.out.println("구매 연도: " + purchaseYear);
        System.out.println("장비 상태: " + purchaseYearString);

        String assetPriceString;
        if(assetPrice >= 2000000) {
            assetPriceString = "고급형";
        } else if (assetPrice >= 1000000) {
            assetPriceString = "일반형";
        } else {
            assetPriceString = "보급형";
        }
        System.out.println("장비 가격: " + assetPrice);
        System.out.println("장비 등급: " + assetPriceString);

        String isAvailableString;
        if(isAvailable) {
            isAvailableString = "사용 중";
        } else {
            isAvailableString = "미사용 중";
        }
        System.out.println("사용 가능 여부: " + isAvailableString);

        scanner.close();

        System.out.println("Hello, World!");
    }
}
