package org.example;

// Абстрактный класс Satellite предоставляет абстракцию спутника
public abstract class Satellite {
    protected String    name;
    protected boolean   isActive;
    protected double    batteryLevel;

    // Конструктор абстрактного класса Satellite принимает название и уровень заряда спутника
    public Satellite(String name, double batteryLevel) {
        this.name           = name;
        this.batteryLevel   = Math.max(0.0, Math.min(1.0, batteryLevel));
        this.isActive       = false;
        System.out.println("Создан спутник: " + name + " (заряд: " + (int)(batteryLevel * 100) + "%)");
    }

    // Геттер getName возвращает название спутника
    public String getName() {
        return name;
    }

    // Геттер isActive возвращает активность спутника
    public boolean isActive() {
        return isActive;
    }

    // Геттер getBatteryLevel возвращает уровень заряда  спутника
    public double getBatteryLevel() {
        return batteryLevel;
    }

    // Метод activate производит активацию спутника, возвращает true, если успешно, false, если не успешно
    public boolean activate() {
        if (batteryLevel > 0.2 && !isActive) {
            isActive = true;
            System.out.println("✅ " + name + ": Активация успешна");
            return true;
        }
        System.out.println("❌ " + name + ": Ошибка активации (заряд: " + (int)(batteryLevel * 100) + "%)");
        return false;
    }

    // Метод deactivate производит деактивацию спутника
    public void deactivate() {
        if (isActive) {
            isActive = false;
            System.out.println("❌ " + name + ": Деактивирован");
        }
    }

    // Абстрактный метод performMission выполняет миссию спутника
    public abstract void performMission();

    // Метод consumeBattery выполняет потребление энергии спутника и выключение при малом заряде
    public void consumeBattery(double amount) {
        if (amount > 0) {
            batteryLevel = Math.max(0.0, batteryLevel - amount);
            if (batteryLevel <= 0.2 && isActive) {
                System.out.println("❌ НИЗКИЙ ЗАРЯД!" + name + " деактивируется...");
                deactivate();
            }
        }
    }
}
