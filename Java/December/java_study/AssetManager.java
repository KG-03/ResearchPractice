public interface AssetManager {
    void checkAsset();
}

//Interface(인터페이스): 클래스가 반드시 구현해야 하는 기능의 규칙을 정의하는 것.
//여러 인터페이스를 가져가는 것이 가능. (ex: public class Computer implements AssetManager, Runnable { ... })

//서로 다른 클래스에 공통된 기능의 규칙을 적용 가능.
//클래스: 공통 데이터와 기능 제공, extends를 사용. 예로 장비 이름, 가격, 구매연도 등.
//인터페이스: 구현해야 할 기능 규칙 정의, implements를 사용. 예로 장비 점검 등.
