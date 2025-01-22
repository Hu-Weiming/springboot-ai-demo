package com.example.springbootaidemo.config;

import com.example.springbootaidemo.function.WeatherFunction;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.util.function.Function;

@Configuration
public class FunctionConfig {

    @Bean
    @Description("Get the current weather for a given location")
    public Function<WeatherFunction.Request, WeatherFunction.Response> currentWeather() {
        return new WeatherFunction();
    }
}
