import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.println("장비 등록을 시작합니다.");

        //입력
        for(int i = 1; i <= 5; i++) {
            System.out.println("[" + i + "번째 장비 등록]");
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
            
            System.out.print("할인되는 가격: ");
            double discountPrice = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("사용 가능 여부(true/false): ");
            boolean isAvailable = scanner.nextBoolean();
            scanner.nextLine();

            System.out.println("");

            //출력
            //기본 정보
            System.out.println("등록된 장비: " + assetName);        
            System.out.println("자산 관리 번호: " + assetCode);
            System.out.println("장비 종류: " + assetType);
            
            //연도
            String purchaseYearString;
            if(purchaseYear >= 2025) purchaseYearString = "최신 장비";
            else if(purchaseYear >= 2023) purchaseYearString = "일반 장비";
            else purchaseYearString = "구형 장비";
            
            System.out.println("구매 연도: " + purchaseYear);
            System.out.println("장비 상태: " + purchaseYearString);

            //가격
            String assetPriceString;
            if(assetPrice >= 2000000) assetPriceString = "고급형";
            else if (assetPrice >= 1000000) assetPriceString = "일반형";
            else assetPriceString = "보급형";

            System.out.println("장비 가격: " + assetPrice);
            System.out.println("할인된 가격: " + (assetPrice - discountPrice));
            System.out.println("장비 등급: " + assetPriceString);

            double totalPrice = assetPrice + discountPrice;
            double halfPrice = assetPrice / 2;
            double remainderPrice = assetPrice % 7;

            System.out.println("두 금액의 합: " + totalPrice);
            System.out.println("가격의 절반: " + halfPrice);
            System.out.println("7로 나눈 나머지: " + remainderPrice);

            boolean isExpensive = assetPrice >= 1000000;        
            System.out.println("비쌈 여부: " + isExpensive);

            //연도 및 가격
            boolean isManagementTarget  = purchaseYear >= 2023 && assetPrice >= 1000000;
            boolean isReplacementTarget = purchaseYear < 2020 || assetPrice < 500000;
            System.out.println("관리 대상 여부: " + isManagementTarget );
            System.out.println("교체 검토 대상: " + isReplacementTarget);

            //사용 여부
            String isAvailableString;
            if(isAvailable) isAvailableString = "사용 중";
            else isAvailableString = "미사용 중";
            
            System.out.println("사용 가능 여부: " + isAvailableString);

            boolean isUnavailable = !isAvailable;
            System.out.println("사용 불가능 여부: " + isUnavailable);

            //장비 상태 종합 판별
            String assetState;
            if(purchaseYear >= 2023 && isAvailable) assetState = "정상 장비";
            else assetState = "점검 필요";

            String assetPriceState;
            if(assetPrice >= 2000000) assetPriceState = "고가 장비";
            else if(assetPrice > 500000) assetPriceState = "보통 장비";
            else assetPriceState = "저가 장비";


            String assetChecked;
            if(purchaseYear < 2023 || !isAvailable) assetChecked = "점검 필요";
            else assetChecked = "정상 장비";

            System.out.println("장비 상태: " + assetState);
            System.out.println("장비 가격 요약: " + assetPriceState);
            System.out.println("점검 여부: " + assetChecked);
        }

        int n = 1;

        while(n <= 3) {
            System.out.println("[" + n + "번째 장비 등록]");
            System.out.print("등록된 장비: ");
            String assetName = scanner.nextLine();

            System.out.println("등록된 장비: " + assetName);

            n++;
        }

        for(int i = 1; i <= 5; i++) {
            if(i == 4) break;

            System.out.println(i);
        }

        for(int i = 1; i <= 5; i++) {
            if(i == 3) continue;

            System.out.println(i);
        }

        scanner.close();

        System.out.println("===============");
    }
}

//chcp 65001
