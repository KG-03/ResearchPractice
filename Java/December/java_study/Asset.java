public class Asset {
    private String name;
    private String code;
    private String type;

    private int purchaseYear;
    private double price;
    private double discountPrice;

    private boolean isAvailable;

    public Asset() {}

    public Asset(String name, String code, String type,
        int purchaseYear, double price, double discountPrice, boolean isAvailable) {
        this.name = name;
        this.code = code;
        this.type = type;

        setPurchaseYear(purchaseYear);
        setPrice(price);
        setDiscountPrice(discountPrice);
        
        this.isAvailable = isAvailable;
    }

    //function
    public void printInfo() {
        System.out.println("장비 정보 출력");

        System.out.println("[장비 이름] " + name);
        System.out.println("[관리 번호] " + code);
        System.out.println("[장비 종류] " + type);

        System.out.println("[구매 년도] " + purchaseYear);
        System.out.println("[장비 가격] " + price);
        System.out.println("[할인 금액] " + discountPrice);
        
        System.out.println("[사용 가능 여부(true/false)] " + isAvailable);        
    }

    //getter
    public String getName() { return name; }
    public String getCode() { return code; }
    public String getType() { return type; }
    public int getPurchaseYear() { return purchaseYear; }
    public double getPrice() { return price; }
    public double getDiscountPrice() { return discountPrice; }
    public boolean isAvailable() { return isAvailable; }
    
    //setter
    public void setName(String name) { this.name = name; }
    public void setCode(String code) { this.code = code; }
    public void setType(String type) { this.type = type; }
    public void setPurchaseYear(int year) {
        if(year <= 1960) { this.purchaseYear = 1960; }
        else this.purchaseYear = year;
    }
    public void setPrice(double price) {
        if(price <= 0) { this.price = 0; }
        else this.price = price;
    }
    public void setDiscountPrice(double discountPrice) {
        if(discountPrice <= 0) { this.discountPrice = 0; }
        else this.discountPrice = discountPrice;
    }
    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
}
