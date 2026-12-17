import java.util.Scanner;
import java.util.ArrayList;
import java.util.InputMismatchException;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // ArrayList<String> assetName = new ArrayList<>();
        // ArrayList<String> assetCode = new ArrayList<>();
        // ArrayList<String> assetType = new ArrayList<>();
        // int[] purchaseYear = new int[5];
        // double[] assetPrice = new double[5];
        // double[] discountPrice = new double[5];
        // boolean[] isAvailable = new boolean[5];

        // System.out.println("장비 등록을 시작합니다.");

        // //입력
        // for(int i = 0; i < 5; i++) {
        //     System.out.println("[" + (i+1) + "번째 장비 등록]");
        //     System.out.print("장비 이름: ");
        //     assetName.add(scanner.nextLine());

        //     System.out.print("자산 관리 번호: ");
        //     assetCode.add(scanner.nextLine());

        //     System.out.print("장비 종류: ");
        //     assetType.add(scanner.nextLine());

        //     System.out.print("구매 연도: ");
        //     while(true) {
        //         try {
        //             purchaseYear[i] = scanner.nextInt();
        //             break;
        //         } catch(InputMismatchException e) {
        //             System.out.println("[잘못된 입력] 정수로 입력해 주십시오.");
        //             scanner.nextLine();
        //         }
        //     }
        //     scanner.nextLine();

        //     System.out.print("장비 가격: ");
        //     while(true) {
        //         try {
        //             assetPrice[i] = scanner.nextDouble();
        //             break;
        //         } catch(InputMismatchException e) {
        //             System.out.println("[잘못된 입력] 실수로 입력해 주십시오.");
        //             scanner.nextLine();
        //         }
        //     }
        //     scanner.nextLine();
            
        //     System.out.print("할인되는 가격: ");
        //     while(true) {
        //         try {
        //             discountPrice[i] = scanner.nextDouble();
        //             break;
        //         } catch(InputMismatchException e) {
        //             System.out.println("[잘못된 입력] 실수로 입력해 주십시오.");
        //             scanner.nextLine();
        //         }
        //     }
        //     scanner.nextLine();

        //     System.out.print("사용 가능 여부(true/false): ");
        //     while(true) {
        //         try {
        //             isAvailable[i] = scanner.nextBoolean();
        //             break;
        //         } catch(InputMismatchException e) {
        //             System.out.println("[잘못된 입력] true/false로 입력해 주십시오.");
        //             scanner.nextLine();
        //         }
        //     }
        //     scanner.nextLine();

        //     System.out.println("");
        // }

        // //출력
        // for(int i = 0; i < 5; i++) {
        //     System.out.println("[" + (i+1) + "번째 장비 출력]");

        //     //기본 정보
        //     System.out.println("등록된 장비: " + assetName.get(i));        
        //     System.out.println("자산 관리 번호: " + assetCode.get(i));
        //     System.out.println("장비 종류: " + assetType.get(i));
            
        //     //연도
        //     String purchaseYearString = checkPurchaseYear(purchaseYear[i]);

        //     System.out.println("구매 연도: " + purchaseYear[i]);
        //     System.out.println("장비 상태: " + purchaseYearString);

        //     //가격
        //     String assetPriceString = checkAssetPriceType(assetPrice[i]);
        //     double sumPrices = assetPrice[i] + discountPrice[i];
        //     double halfPrice = assetPrice[i] / 2;
        //     double remainderPrice = assetPrice[i] % 7;
        //     boolean isExpensive = assetPrice[i] >= 1000000;

        //     System.out.println("장비 가격: " + assetPrice[i]);
        //     System.out.println("할인된 가격: " + (assetPrice[i] - discountPrice[i]));
        //     System.out.println("장비 등급: " + assetPriceString);

        //     System.out.println("두 금액의 합: " + sumPrices);
        //     System.out.println("가격의 절반: " + halfPrice);
        //     System.out.println("7로 나눈 나머지: " + remainderPrice);
 
        //     System.out.println("비쌈 여부: " + isExpensive);

        //     //연도 및 가격
        //     boolean isManagementTarget  = purchaseYear[i] >= 2023 && assetPrice[i] >= 1000000;
        //     boolean isReplacementTarget = purchaseYear[i] < 2020 || assetPrice[i] < 500000;
        //     System.out.println("관리 대상 여부: " + isManagementTarget );
        //     System.out.println("교체 검토 대상: " + isReplacementTarget);

        //     //사용 여부
        //     String isAvailableString;
        //     if(isAvailable[i]) isAvailableString = "사용 중";
        //     else isAvailableString = "미사용 중";
            
        //     System.out.println("사용 가능 여부: " + isAvailableString);

        //     boolean isUnavailable = !isAvailable[i];
        //     System.out.println("사용 불가능 여부: " + isUnavailable);

        //     //장비 상태 종합 판별
        //     String assetState;
        //     if(purchaseYear[i] >= 2023 && isAvailable[i]) assetState = "정상 장비";
        //     else assetState = "점검 필요";

        //     String assetPriceState = checkAssetPrice(assetPrice[i]);

        //     String assetChecked;
        //     if(purchaseYear[i] < 2023 || !isAvailable[i]) assetChecked = "점검 필요";
        //     else assetChecked = "정상 장비";

        //     System.out.println("장비 상태: " + assetState);
        //     System.out.println("장비 가격 요약: " + assetPriceState);
        //     System.out.println("점검 여부: " + assetChecked);
        //     System.out.println("");
        // }

        // System.out.println("저장된 장비 이름 개수: " + assetName.size());
        // System.out.println("저장된 장비 금액 개수: " + assetPrice.length);

        // //while문 test
        // int n = 0;
        // ArrayList<String> assetLabel = new ArrayList<>();

        // while(n < 3) {
        //     try {
        //         System.out.println("[장비 등록 시작]");
        //         System.out.println("[" + (n+1) + "번째 장비 등록]");

        //         System.out.println("등록할 장비: ");

        //         assetLabel.add(scanner.nextLine());
        //         n++;
        //     } catch(InputMismatchException e) {
        //         System.out.println("장비 등록 중 오류가 발생했습니다.");
        //     } finally {
        //         System.out.println("장비 등록 작업을 종료합니다.");
        //     }
        // }

        // for(int i = 0; i < 3; i++) {
        //     System.out.println("등록된 장비: " + assetLabel.get(i));
        // }

        // //ArrayList에서 삭제
        // assetLabel.remove(1);
        // for(int i = 0; i < assetLabel.size(); i++) {
        //     System.out.println("삭제 후 남아있는 장비: " + assetLabel.get(i));
        // }

        // //break
        // for(int i = 1; i <= 5; i++) {
        //     if(i == 4) break;

        //     System.out.println(i);
        // }

        // //continue
        // for(int i = 1; i <= 5; i++) {
        //     if(i == 3) continue;

        //     System.out.println(i);
        // }

        // Asset testDesktop = new Asset("데스크톱", "PC-001", "PC", 2025, 3500000, 15000, true);
        // printAsset(testDesktop);

        // Asset testLaptop = new Asset("노트북", "PC-002", "노트북", 2023, 1500000, 10000, true);
        // printAsset(testLaptop);

        // testDesktop.setPrice(-5000);
        // System.out.println(testDesktop.getPrice());

        // Computer c_desktop = new Computer("데스크톱_2", "PC-003", "PC", 2023, 2500000, 10000, true, "Intel i5", 32, 1000);
        // Printer p_printer = new Printer("레이저 프린터", "PR-001", "프린터", 2024, 500000, 10000, true, 30, true);
        
        // c_desktop.printInfo();
        // c_desktop.checkAsset();

        // System.out.println();

        // p_printer.printInfo();
        // p_printer.checkAsset();

        // try {
        //     int num1 = 1000000;
        //     int num2 = 0;

        //     System.out.println(num1 / num2);
        // } catch(ArithmeticException e) {
        //     System.out.println("0으로 나눌 수 없습니다.");
        // }        

        // try {
        //     checkPrice(100000);
        // } catch (IllegalArgumentException  e) {
        //     System.out.println("[오류 발생!]" + e.getMessage());
        // }

        // try {
        //     checkPrice(-1000);
        // } catch (IllegalArgumentException  e) {
        //     System.out.println("[오류 발생!]" + e.getMessage());
        // }

        //위의 내용을 객체 형식으로 변환
        ArrayList<Asset> assets = new ArrayList<>();
        // Asset desktop_1 = new Asset("데스크톱_1", "PC-001", "PC", 2025, 4500000, 15000, true);
        // Asset desktop_2 = new Asset("데스크톱_2", "PC-002", "PC", 2021, 3900000, 10000, true);
        // Asset desktop_3 = new Asset("데스크톱_3", "PC-003", "PC", 2026, 5900000, 16000, true);
        // assets.add(desktop_1);
        // assets.add(desktop_2);
        // assets.add(desktop_3);

        // System.out.println(assets.size());

        // printAsset(assets);

        // Asset searchedAsset = searchAsset(assets, scanner);
        // if(searchedAsset != null) printAsset(searchedAsset);

        // addAsset(assets, scanner);

        // boolean isDelete = deleteAsset(assets, scanner);
        // System.out.println("삭제 여부: " + isDelete);

        int menu_number;

        while(true) {
            System.out.println("========== 자산 관리 프로그램 ==========");
            System.out.println("1. 전체 장비 조회");
            System.out.println("2. 장비 등록");
            System.out.println("3. 장비 검색");
            System.out.println("4. 장비 삭제");
            System.out.println("5. 장비 정보 수정");
            System.out.println("6. 프로그램 종료");
            System.out.println("=======================================");

            try {
                System.out.print("메뉴를 선택해 주십시오: ");
                menu_number = scanner.nextInt();
                scanner.nextLine();

                if(menu_number == 6) break;
                switch (menu_number) {
                    case 1:
                        printAsset(assets);
                        break;
                
                    case 2:
                        addAsset(assets, scanner);
                        break;
                        
                    case 3:
                        searchAssetMenu(assets, scanner);
                        break;

                    case 4:
                        deleteAsset(assets, scanner);
                        break;
                        
                    case 5:
                        editAsset(assets, scanner);
                        break;

                    default:
                        System.out.println("[잘못된 입력] 다시 입력해주십시오");
                        break;
                }
                System.out.println();
            } catch(InputMismatchException e) {
                scanner.nextLine();
                System.out.println("[잘못된 입력] 다시 입력해주십시오");
                
            }
        }
        scanner.close();

        System.out.println("===============");
    }

    public static String checkPurchaseYear(int year) {
        if(year >= 2025) return "최신 장비";
        else if(year >= 2023) return "일반 장비";
        else return "구형 장비";
    }

    public static String checkAssetPriceType(double price) {
        if(price >= 2000000) return "고급형";
        else if (price >= 1000000) return "일반형";
        else return "보급형";        
    }

    public static String checkAssetPrice(double price) {
    if(price >= 2000000) return "고가 장비";
    else if(price > 500000) return "보통 장비";
    else return "저가 장비";    
    }

    public static void printAsset(Asset asset) {
        System.out.println("장비 이름: " + asset.getName());
        System.out.println("자산 관리 번호: " + asset.getCode());
        System.out.println("장비 종류: " + asset.getType());
        
        System.out.println("구매 년도: " + asset.getPurchaseYear());
        System.out.println("장비 가격: " + asset.getPrice());
        System.out.println("할인되는 가격: " + asset.getDiscountPrice());

        System.out.println("사용 가능 여부: " + asset.isAvailable());

        System.out.println();
    }

    public static void printAsset(ArrayList<Asset> assets) {
        for(int i = 0; i < assets.size(); i++) {
            Asset a = assets.get(i);

            System.out.println("장비 이름: " + a.getName());
            System.out.println("자산 관리 번호: " + a.getCode());
            System.out.println("장비 종류: " + a.getType());
            
            System.out.println("구매 년도: " + a.getPurchaseYear());
            System.out.println("장비 가격: " + a.getPrice());
            System.out.println("할인되는 가격: " + a.getDiscountPrice());

            System.out.println("사용 가능 여부: " + a.isAvailable());

            System.out.println();
        }
    }

    public static void addAsset(ArrayList<Asset> assets, Asset asset) {
        String addAssetCode = asset.getCode();
        Asset existingAsset = searchAssetByCode(assets, addAssetCode, true);
        if(existingAsset != null) {
            System.out.println("[등록 불가] 이미 등록된 관리 번호를 사용 중인 장비입니다.");
        }
        else {
            assets.add(asset);
            System.out.println("[등록 성공] 정상적으로 장비가 등록되었습니다.");
        }
    }

    public static void addAsset(ArrayList<Asset> assets, Scanner s) {
        System.out.println("[장비 등록]");

        System.out.print("이름:");
        String addAssetName = s.nextLine();

        System.out.print("관리번호:");
        String addAssetCode;
        while(true) {
            addAssetCode = s.nextLine();

            if(searchAssetByCode(assets, addAssetCode, true) != null) {
                System.out.println("[등록 불가] 이미 등록된 관리 번호를 사용 중인 장비입니다.");
            } else {
                break;
            }
        }

        System.out.print("종류:");
        String addAssetType = s.nextLine();

        System.out.print("구매연도:");
        int addAssetPurchaseYear;
        while(true) {
            try {
                addAssetPurchaseYear = s.nextInt();

                if(addAssetPurchaseYear >= 1961 && addAssetPurchaseYear <= 2026) break;
                else System.out.print("[잘못된 입력] 구매연도: ");
            } catch(InputMismatchException e) {
                System.out.print("[잘못된 입력] 구매연도: ");
                s.nextLine();
            }
        }
        s.nextLine();

        System.out.print("가격:");
        double addAssetPrice;
        while(true) {
            try {
                addAssetPrice = s.nextDouble();

                if(addAssetPrice > 0) break;
                else System.out.print("[잘못된 입력] 가격: ");
            } catch(InputMismatchException e) {
                System.out.print("[잘못된 입력] 가격: ");
                s.nextLine();
            }
        }
        s.nextLine();

        System.out.print("할인가격:");
        double addAssetDiscountPrice;
        while(true) {
            try {
                addAssetDiscountPrice = s.nextDouble();

                if(addAssetDiscountPrice >= 0 && addAssetDiscountPrice <= addAssetPrice) break;
                else System.out.print("[잘못된 입력] 할인가격: ");
            } catch(InputMismatchException e) {
                System.out.print("[잘못된 입력] 할인가격: ");
                s.nextLine();
            }
        }
        s.nextLine();

        System.out.print("사용가능여부(true/false):");
        boolean addAssetIsAvailable;
        while(true) {
            try {
                addAssetIsAvailable = s.nextBoolean();
                break;
            } catch(InputMismatchException e) {
                System.out.print("[잘못된 입력] 사용가능여부(true/false): ");
                s.nextLine();
            }
        }
        s.nextLine();

        try {
            Asset asset = new Asset(addAssetName, addAssetCode, addAssetType, addAssetPurchaseYear, addAssetPrice, addAssetDiscountPrice, addAssetIsAvailable);
            addAsset(assets, asset);
        } catch (IllegalArgumentException e) {
            System.out.println("[객체 생성 실패] " + e.getMessage());
        }
    }

    public static void searchAssetMenu(ArrayList<Asset> assets, Scanner s) {
        int search_menu_number;

        while(true) {
            System.out.println("========== 장비 검색 ==========");
            System.out.println("1. 관리 번호로 검색");
            System.out.println("2. 장비 이름으로 검색");
            System.out.println("3. 장비 종류로 검색");
            System.out.println("4. 검색 종료");
            System.out.println("===============================");            
            System.out.print("검색 방법을 선택해주세요: ");
            search_menu_number = s.nextInt();
            s.nextLine();

            if(search_menu_number == 4) return;
            switch (search_menu_number) {
                case 1:
                    Asset searchAsset = searchAssetByCode(assets, s);
                    if(searchAsset != null) printAsset(searchAsset);
                    else System.out.println("검색 결과가 없습니다!");
                    break;
                case 2:
                    System.out.print("검색할 장비 이름: ");
                    String searchAssetName = s.nextLine();
                    searchAssetByName(assets, searchAssetName);
                    break;

                case 3:
                    System.out.print("검색할 장비 종류: ");
                    String searchAssetType = s.nextLine();
                    searchAssetByType(assets, searchAssetType);
                    break;
                    
                default:
                    System.out.println("[오류] 잘못된 입력입니다!");
                    break;
            }
            System.out.println();
        }
    }

    public static Asset searchAssetByCode(ArrayList<Asset> assets, String assetCode) {
        return searchAssetByCode(assets, assetCode, false);
    }

    public static Asset searchAssetByCode(ArrayList<Asset> assets, Scanner s) {
        System.out.print("검색할 코드:");
        String searchCode = s.nextLine();

        return searchAssetByCode(assets, searchCode, false);
    }

    public static Asset searchAssetByCode(ArrayList<Asset> assets, Asset asset) {
        if(asset == null) {
            System.out.println("[오류] 객체 전달이 잘못되었습니다!");
            return null;
        }
        String searchCode = asset.getCode();
        return searchAssetByCode(assets, searchCode, false);
    }

    public static Asset searchAssetByCode(ArrayList<Asset> assets, String assetCode, boolean isAdd) {
        for(int i = 0; i < assets.size(); i++) {
            Asset a = assets.get(i);
            if(a.getCode().equals(assetCode)) {
                return a;
            }
        }

        if(!isAdd) System.out.println("찾으려는 장비가 없습니다.");
        return null;
    }

    public static void searchAssetByName(ArrayList<Asset> assets, String assetName) {
        boolean isFound = false;

        for(int i = 0; i < assets.size(); i++) {
            Asset a = assets.get(i);
            if(a.getName().contains(assetName)) {
                printAsset(a);
                if(!isFound) isFound = true;
            }
        }

        if(!isFound) System.out.println("검색 결과가 없습니다!");
    }

    public static void searchAssetByType(ArrayList<Asset> assets, String assetType) {
        boolean isFound = false;
        for(int i = 0; i < assets.size(); i++) {
            Asset a = assets.get(i);
            if(a.getType().equals(assetType)) {
                printAsset(a);
                if(!isFound) isFound = true;
            }
        }

        if(!isFound) System.out.println("검색 결과가 없습니다!");
    }

    public static boolean deleteAsset(ArrayList<Asset> assets, String s) {
        Asset deleteAsset = searchAssetByCode(assets, s);
        return deleteAsset(assets, deleteAsset);
    }

    public static boolean deleteAsset(ArrayList<Asset> assets, Scanner s) {
        System.out.print("삭제할 에셋 코드: ");
        String deleteCode = s.nextLine();

        return deleteAsset(assets, deleteCode);
    }
    
    public static boolean deleteAsset(ArrayList<Asset> assets, Asset asset) {
        if(asset == null) {
            System.out.println("삭제하려는 에셋이 없습니다.");
            return false;
        }

        return assets.remove(asset);
    }    

    public static void editAsset(ArrayList<Asset> assets, Scanner s) {
        String editAssetCode;
        Asset editAsset;
        int editState = 0;

        System.out.print("수정할 장비의 관리번호: ");

        while(true) {
            editAssetCode = s.nextLine();
            editAsset = searchAssetByCode(assets, editAssetCode);

            if(editAsset == null) {
                System.out.println("== [오류] 관리번호가 잘못 입력되었습니다. ==");
                System.out.println("1. 다시 입력");
                System.out.println("2. 수정 종료");
                System.out.println("=========================================");
                System.out.print("메뉴를 선택해 주십시오: ");
                editState = s.nextInt();
                s.nextLine();

                if(editState == 2) return;
                else if(editState == 1) {
                    System.out.print("관리번호를 다시 입력해 주십시오: ");
                    continue;
                } else {
                    System.out.println("[잘못된 입력] 다시 선택해 주십시오.");
                    continue;
                }
            }

            break;
        }

        while(true) {
            System.out.println("==== 수정하고 싶은 항목을 선택해주세요. ====");
            System.out.println("1. 장비이름");
            System.out.println("2. 관리번호");
            System.out.println("3. 장비종류");
            System.out.println("4. 구매연도");
            System.out.println("5. 가격");
            System.out.println("6. 할인가격");
            System.out.println("7. 사용가능여부");
            System.out.println("8. 수정 종료");
            System.out.println("========================================");            
            System.out.print("메뉴를 선택해 주십시오: ");
            editState = s.nextInt();
            s.nextLine();

            if(editState == 8) break;
            switch (editState) {
                case 1:
                    System.out.print("새 장비이름: ");
                    String newAssetName = s.nextLine();
                    editAsset.setName(newAssetName);
                    break;

                case 2:
                    System.out.print("새 관리번호: ");
                    String newAssetCode = s.nextLine();
                    Asset existingAsset = searchAssetByCode(assets, newAssetCode, true);
                    if(existingAsset != null && existingAsset != editAsset) {
                        System.out.println("[수정 불가] 이미 존재하는 관리 번호입니다.");
                        break;
                    }
                    editAsset.setCode(newAssetCode);
                    break;

                case 3:
                    System.out.print("장비종류 수정: ");
                    String newAssetType = s.nextLine();
                    editAsset.setType(newAssetType);
                    break;

                case 4:
                    System.out.print("구매연도 수정: ");
                    int newAssetPurchaseYear;
                    while(true) {
                        try {
                            newAssetPurchaseYear = s.nextInt();
                            if(newAssetPurchaseYear >= 1961 && newAssetPurchaseYear <= 2026) break;
                            else System.out.print("[잘못된 입력] 구매연도: ");
                        } catch(InputMismatchException e) {
                            System.out.print("[잘못된 입력] 구매연도: ");
                            s.nextLine();
                        }
                    }
                    s.nextLine();
                    try {
                        editAsset.setPurchaseYear(newAssetPurchaseYear);
                    } catch(IllegalArgumentException e) {
                        System.out.println("[수정 불가] " + e.getMessage());
                    }
                    break;

                case 5:
                    System.out.print("가격 수정: ");
                    double newAssetPrice;
                    while(true) {
                        try {
                            newAssetPrice = s.nextDouble();

                            if(newAssetPrice > 0) break;
                            else System.out.print("[잘못된 입력] 가격: ");
                        } catch(InputMismatchException e) {
                            System.out.print("[잘못된 입력] 가격: ");
                            s.nextLine();
                        }
                    }
                    s.nextLine();
                    try {
                        editAsset.setPrice(newAssetPrice);
                    } catch(IllegalArgumentException e) {
                        System.out.println("[수정 불가] " + e.getMessage());
                    }
                    break;

                case 6:
                    System.out.print("할인가격 수정: ");
                    double newAssetDiscountPrice;
                    while(true) {
                        try {
                            newAssetDiscountPrice = s.nextDouble();

                            if(newAssetDiscountPrice >= 0 && newAssetDiscountPrice <= editAsset.getPrice()) break;
                            else System.out.print("[잘못된 입력] 할인가격: ");
                        } catch(InputMismatchException e) {
                            System.out.print("[잘못된 입력] 할인가격: ");
                            s.nextLine();
                        }
                    }
                    s.nextLine();
                    try {
                        editAsset.setDiscountPrice(newAssetDiscountPrice);
                    } catch(IllegalArgumentException e) {
                        System.out.println("[수정 불가] " + e.getMessage());
                    }
                    break;

                case 7:
                    System.out.print("사용가능여부 수정(true/false): ");
                    boolean newAssetAvailable;
                    while(true) {
                        try {
                            newAssetAvailable = s.nextBoolean();
                            break;
                        } catch(InputMismatchException e) {
                            System.out.print("[잘못된 입력] 사용가능여부(true/false): ");
                            s.nextLine();
                        }
                    }
                    s.nextLine();
                    editAsset.setAvailable(newAssetAvailable);
                    break;

                default:
                    System.out.println("[잘못된 입력] 다시 선택해 주십시오.");
                    break;
            }
        }
    }

    public static void checkPrice(double price) throws IllegalArgumentException {
        if(price < 0) throw new IllegalArgumentException("가격은 음수일 수 없습니다.");

        System.out.println("가격이 정상입니다.");
    }
}

//chcp 65001
