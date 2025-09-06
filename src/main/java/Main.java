import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        // Создание продуктов
        Meat meat = new Meat(5, 100);
        Apple redApple = new Apple(10, 50, Colour.RED);
        Apple greenApple = new Apple(8, 60, Colour.GREEN);

        // Массив продуктов
        Food[] foods = {meat, redApple, greenApple};

        // Корзина
        ShoppingCart cart = new ShoppingCart(foods);

        // Вывод через printf (с двумя знаками после запятой)
        System.out.println("Общая сумма без скидки: " + cart.getTotalPriceWithoutDiscount());
        System.out.println("Общая сумма со скидкой: " + cart.getTotalPriceWithDiscount());
        System.out.println("Сумма вегетарианских продуктов без скидки: " +
                cart.getTotalVegetarianPriceWithoutDiscount());
    }
}