public class Computer extends Asset implements AssetManager {
    private String cpu;
    private int ram;
    private int storage;
    
    public Computer(String name, String code, String type,
        int purchaseYear, double price, double discountPrice, boolean isAvailable) {
        super(name, code, type, purchaseYear, price, discountPrice, isAvailable);
    }

    public Computer(Asset asset) {
        super(asset.getName(), asset.getCode(), asset.getType(), asset.getPurchaseYear(), asset.getPrice(), asset.getDiscountPrice(), asset.isAvailable());
    }

    public Computer(String name, String code, String type,
        int purchaseYear, double price, double discountPrice, boolean isAvailable,
        String cpu, int ram, int storage) {
        super(name, code, type, purchaseYear, price, discountPrice, isAvailable);

        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
    }

    public Computer(Asset asset, String cpu, int ram, int storage) {
        super(asset.getName(), asset.getCode(), asset.getType(), asset.getPurchaseYear(), asset.getPrice(), asset.getDiscountPrice(), asset.isAvailable());

        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;        
    }

    //function
    @Override
    public void printInfo() {
        super.printInfo();

        System.out.println("[CPU] " + cpu);
        System.out.println("[RAM] " + ram + "GB");
        System.out.println("[저장 공간] " + storage + "GB");
    }

    @Override
    public void checkAsset() {
        System.out.println("컴퓨터 장비를 점검합니다.");
    }
}
