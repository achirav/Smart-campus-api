package com.achira.smartcampus.config;

import com.achira.smartcampus.filter.LoggingFilter;
import com.achira.smartcampus.mapper.GlobalExceptionMapper;
import com.achira.smartcampus.mapper.LinkedResourceNotFoundExceptionMapper;
import com.achira.smartcampus.mapper.RoomNotEmptyExceptionMapper;
import com.achira.smartcampus.mapper.SensorUnavailableExceptionMapper;
import com.achira.smartcampus.resource.DiscoveryResource;
import com.achira.smartcampus.resource.RoomResource;
import com.achira.smartcampus.resource.SensorResource;
import java.util.HashSet;
import java.util.Set;
import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;

@ApplicationPath("/api/v1")
public class SmartCampusApplication extends Application {

    @Override
    public Set<Class<?>> getClasses() {
        Set<Class<?>> classes = new HashSet<>();

        classes.add(DiscoveryResource.class);
        classes.add(RoomResource.class);
        classes.add(SensorResource.class);

        classes.add(RoomNotEmptyExceptionMapper.class);
        classes.add(LinkedResourceNotFoundExceptionMapper.class);
        classes.add(SensorUnavailableExceptionMapper.class);
        classes.add(GlobalExceptionMapper.class);

        classes.add(LoggingFilter.class);

        return classes;
    }
}