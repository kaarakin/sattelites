package org.example.factory;

import org.example.domains.CommunicationSatellite;
import org.example.domains.ImagingSatellite;
import org.example.domains.Satellite;
import org.example.factory.impl.CommunicationSatelliteFactory;
import org.example.factory.impl.ImagingSatelliteFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты фабрик спутников")
public class SatelliteFactoryTest {
    private static SatelliteFactory communicationFactory;
    private static SatelliteFactory imagingFactory;

    @BeforeAll
    static void setUp() {
        communicationFactory = new CommunicationSatelliteFactory();
        imagingFactory = new ImagingSatelliteFactory();
    }

    @Test
    @DisplayName("Фабрика спутников связи создает спутник с дефолтными параметрами")
    void setCommunicationFactoryCreatesSatelliteWithDefaultParameters() {
        // Arrange
        String name = "КомСат-1";
        double batteryLevel = 0.8;

        // Act
        Satellite satellite = communicationFactory.createSatellite(name, batteryLevel);

        // Assert
        assertNotNull(satellite);
        assertInstanceOf(CommunicationSatellite.class, satellite);
        assertEquals(name, satellite.getName());
        assertEquals(batteryLevel, satellite.getEnergy().getBatteryLevel(), 0.001);

        CommunicationSatellite commSatellite = (CommunicationSatellite) satellite;
        assertEquals(100.0, commSatellite.getBandwidth(), 0.001);
    }

    @Test
    @DisplayName("Фабрика спутников дистанционного зондирования Земли создает спутник с дефолтными параметрами")
    void setImagingFactoryCreatesSatelliteWithDefaultParameters() {
        // Arrange
        String name = "ЗондСат-1";
        double batteryLevel = 0.8;

        // Act
        Satellite satellite = imagingFactory.createSatellite(name, batteryLevel);

        // Assert
        assertNotNull(satellite);
        assertInstanceOf(ImagingSatellite.class, satellite);
        assertEquals(name, satellite.getName());
        assertEquals(batteryLevel, satellite.getEnergy().getBatteryLevel(), 0.001);

        ImagingSatellite imgSatellite = (ImagingSatellite) satellite;
        assertEquals(10.0, imgSatellite.getResolution(), 0.001);
    }
}
