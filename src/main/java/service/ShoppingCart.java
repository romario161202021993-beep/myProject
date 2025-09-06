package service;

import model.Food;

public class ShoppingCart {
    private Food[] foods;

    public ShoppingCart(Food[] foods) {
        this.foods = foods;
    }

    // Общая сумма без скидки
    public double getTotalPriceWithoutDiscount() {
        double total = 0.0;
        for (Food food : foods) {
            total += food.getAmount() * food.getPrice();
        }
        return total;
    }

    // Общая сумма со скидкой
    public double getTotalPriceWithDiscount() {
        double total = 0.0;
        for (Food food : foods) {
            double discountedPrice = food.getPrice() * (1 - food.getDiscountPercent() / 100);
            total += food.getAmount() * discountedPrice;
        }
        return total;
    }

    // Сумма вегетарианских продуктов без скидки
    public double getTotalVegetarianPriceWithoutDiscount() {
        double total = 0.0;
        for (Food food : foods) {
            if (food.isVegetarian()) {
                total += food.getAmount() * food.getPrice();
            }
        }
        return total;
    }
}