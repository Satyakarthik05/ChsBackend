package com.chs.rxhms.customerprofile.config;

import org.chsframework.core.commons.exception.ChsCoreException;
import org.chsframework.core.commons.service.ErrorExceptionsService;
import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class AppConfig {

	@Bean(name = "mapper")
	public ModelMapper getModelMapper() {
		ModelMapper modelMapper = new ModelMapper();
		modelMapper.getConfiguration().setMatchingStrategy(MatchingStrategies.STANDARD);
		return modelMapper;
	}

	@Bean
	public ChsCoreException chsCoreException(ErrorExceptionsService errorExceptionsService) {
		return new ChsCoreException(errorExceptionsService, "ERR_DEFAULT", "DEFAULT_FUNCTIONALITY", "DEFAULT_LANGUAGE");
	}

	@Bean
	public CorsFilter corsFilter() {
		CorsConfiguration config = new CorsConfiguration();
		config.setAllowCredentials(true);
		config.addAllowedOrigin("http://localhost:3000");
		config.addAllowedOrigin("http://localhost:3001");
		config.addAllowedOrigin("http://13.204.131.57");
		config.addAllowedOrigin("http://13.204.131.57:3001");
		config.addAllowedOrigin("http://13.204.131.57:3000");
		config.addAllowedHeader("*");
		config.addAllowedMethod("GET");
		config.addAllowedMethod("POST");
		config.addAllowedMethod("PUT");
		config.addAllowedMethod("DELETE");
		config.addAllowedMethod("PATCH");

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", config);

		return new CorsFilter(source);
	}

}
