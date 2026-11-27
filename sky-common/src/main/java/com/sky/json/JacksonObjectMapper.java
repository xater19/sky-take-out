package com.sky.json;

import tools.jackson.databind.DeserializationFeature;
import tools.jackson.databind.ext.javatime.deser.LocalDateDeserializer;
import tools.jackson.databind.ext.javatime.deser.LocalDateTimeDeserializer;
import tools.jackson.databind.ext.javatime.deser.LocalTimeDeserializer;
import tools.jackson.databind.ext.javatime.ser.LocalDateSerializer;
import tools.jackson.databind.ext.javatime.ser.LocalDateTimeSerializer;
import tools.jackson.databind.ext.javatime.ser.LocalTimeSerializer;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.module.SimpleModule;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * 使用课程约定的日期和时间格式进行 JSON 序列化与反序列化。
 */
public class JacksonObjectMapper extends JsonMapper {

    public static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";
    public static final String DEFAULT_DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm";
    public static final String DEFAULT_TIME_FORMAT = "HH:mm:ss";

    public JacksonObjectMapper() {
        super(JsonMapper.builder()
                .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
                .addModule(createDateTimeModule()));
    }

    private static SimpleModule createDateTimeModule() {
        DateTimeFormatter date = DateTimeFormatter.ofPattern(DEFAULT_DATE_FORMAT);
        DateTimeFormatter dateTime = DateTimeFormatter.ofPattern(DEFAULT_DATE_TIME_FORMAT);
        DateTimeFormatter time = DateTimeFormatter.ofPattern(DEFAULT_TIME_FORMAT);

        return new SimpleModule()
                .addDeserializer(LocalDate.class, new LocalDateDeserializer(date))
                .addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(dateTime))
                .addDeserializer(LocalTime.class, new LocalTimeDeserializer(time))
                .addSerializer(LocalDate.class, new LocalDateSerializer(date))
                .addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(dateTime))
                .addSerializer(LocalTime.class, new LocalTimeSerializer(time));
    }
}
