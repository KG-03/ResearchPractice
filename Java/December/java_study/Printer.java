public class Printer extends Asset implements AssetManager {
    private int printSpeed;
    private boolean colorSupported;
    
    public Printer(String name, String code, String type,
        int purchaseYear, double price, double discountPrice, boolean isAvailable) {
        super(name, code, type, purchaseYear, price, discountPrice, isAvailable);
    }

    public Printer(Asset asset) {
        super(asset.getName(), asset.getCode(), asset.getType(), asset.getPurchaseYear(), asset.getPrice(), asset.getDiscountPrice(), asset.isAvailable());
    }

    public Printer(String name, String code, String type,
        int purchaseYear, double price, double discountPrice, boolean isAvailable,
        int printSpeed, boolean colorSupported) {
        super(name, code, type, purchaseYear, price, discountPrice, isAvailable);

        this.printSpeed = printSpeed;
        this.colorSupported = colorSupported;
    }

    public Printer(Asset asset, int printSpeed, boolean colorSupported) {
        super(asset.getName(), asset.getCode(), asset.getType(), asset.getPurchaseYear(), asset.getPrice(), asset.getDiscountPrice(), asset.isAvailable());

        this.printSpeed = printSpeed;
        this.colorSupported = colorSupported;       
    }

    //function
    @Override
    public void printInfo() {
        super.printInfo();

        System.out.println("[프린터 속도] " + printSpeed);
        System.out.println("[컬러 지원(true/false)] " + colorSupported);
    }

    @Override
    public void checkAsset() {
        System.out.println("프린터 장비를 점검합니다.");
    }
}
