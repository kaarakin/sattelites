package org.example;

import org.example.repository.ConstellationRepository;
import org.example.services.SpaceOperationCenterService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.stereotype.Service;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        System.out.println("ЗАПУСК СИСТЕМЫ УПРАВЛЕНИЯ СПУТНИКОВОЙ ГРУППИРОВКОЙ");
        System.out.println("=".repeat(60));

        ConfigurableApplicationContext context = SpringApplication.run(Main.class, args);

        ConstellationRepository constellationRepository = context.getBean(ConstellationRepository.class);
        SpaceOperationCenterService operationCenter = context.getBean(SpaceOperationCenterService.class);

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
        operationCenter.createAndSaveConstellation("Орбита-1");
        operationCenter.createAndSaveConstellation("Орбита-2");
        System.out.println("=".repeat(45));

        // Добавление спутников в группировки спутников
        System.out.println("\n ДОБАВЛЕНИЕ СПУТНИКОВ:");

        operationCenter.addSatelliteToConstellation("Орбита-1", comSat1);
        operationCenter.addSatelliteToConstellation("Орбита-1", imgSat1);
        operationCenter.addSatelliteToConstellation("Орбита-1", imgSat2);

        operationCenter.addSatelliteToConstellation("Орбита-2", comSat2);
        operationCenter.addSatelliteToConstellation("Орбита-2", imgSat3);
        System.out.println("=".repeat(35));

        // Вывод начального состояния спутников группировки
        operationCenter.showConstellationStatus("Орбита-1");
        operationCenter.showConstellationStatus("Орбита-2");

        // Активация спутников
        operationCenter.activateAllSatellites("Орбита-1");
        operationCenter.executeConstellationMission("Орбита-1");
        operationCenter.showConstellationStatus("Орбита-1");

        System.out.println(constellationRepository.getAllConstellations().toString());

    }
}