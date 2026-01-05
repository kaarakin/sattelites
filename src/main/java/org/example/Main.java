package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("ЗАПУСК СИСТЕМЫ УПРАВЛЕНИЯ СПУТНИКОВОЙ ГРУППИРОВКОЙ");
        System.out.println("=".repeat(60));

        System.out.println("СОЗДАНИЕ СПЕЦИАЛИЗИРОВАННЫХ СПУТНИКОВ");
        System.out.println("=".repeat(45));

        // Создание спутников связи
        CommunicationSatellite comSat1 = new CommunicationSatellite("Связь-1", 0.85, 500);
        CommunicationSatellite comSat2 = new CommunicationSatellite("Связь-2", 0.75, 1000);

        // Создание спутников дистанционного зондирования Земли
        ImagingSatellite imgSat1 = new ImagingSatellite("ДЗЗ-1", 0.92, 2.5);
        ImagingSatellite imgSat2 = new ImagingSatellite("ДЗЗ-2", 0.45, 1.0);
        ImagingSatellite imgSat3 = new ImagingSatellite("ДЗЗ-3", 0.15, 0.5); // Низкий заряд
        System.out.println("=".repeat(45));

        // Создание группировки
        SatelliteConstellation constellation = new SatelliteConstellation("RU Basic");
        System.out.println("=".repeat(45));

        // Добавление спутников в группировку спутников
        System.out.println("ФОРМИРОВАНИЕ ГРУППИРОВКИ");
        System.out.println("=".repeat(35));

        constellation.addSattelite(comSat1);
        constellation.addSattelite(comSat2);
        constellation.addSattelite(imgSat1);
        constellation.addSattelite(imgSat2);
        constellation.addSattelite(imgSat3);

        System.out.println("=".repeat(35));

        // Вывод начального состояния спутников группировки
        System.out.println(constellation.getSatellites());
        System.out.println("=".repeat(35));

        // Активация спутников
        System.out.println("АКТИВАЦИЯ СПУТНИКОВ");
        System.out.println("=".repeat(25));

        comSat1.activate();
        comSat2.activate();
        imgSat1.activate();
        imgSat2.activate();
        imgSat3.activate();

        // Выполнение миссий спутников группировки
        constellation.executeAllMissions();

        // Вывод состояния спутников группировки после выполнения миссий
        System.out.println(constellation.getSatellites());
    }
}