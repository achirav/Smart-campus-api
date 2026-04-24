package com.achira.smartcampus.store;

import com.achira.smartcampus.model.Room;
import com.achira.smartcampus.model.Sensor;
import com.achira.smartcampus.model.SensorReading;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataStore {

    public static final Map<String, Room> rooms = new HashMap<>();
    public static final Map<String, Sensor> sensors = new HashMap<>();
    public static final Map<String, List<SensorReading>> readingsBySensor = new HashMap<>();

    private DataStore() {
    }
}