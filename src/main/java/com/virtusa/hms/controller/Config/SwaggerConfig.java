//package com.virtusa.hms.controller.Config;
//
//
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.stereotype.Component;
//import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
//import com.google.common.base.Predicate;
//
//import springfox.documentation.RequestHandler;
//import springfox.documentation.builders.PathSelectors;
//import springfox.documentation.builders.RequestHandlerSelectors;
//import springfox.documentation.spi.DocumentationType;
//import springfox.documentation.spring.web.plugins.Docket;
//import springfox.documentation.swagger2.annotations.EnableSwagger2;
//
////  http://localhost:8080/v2/api-docs
////  http://localhost:8080/swagger-ui.html
//
//@Component
//@Configuration
//@EnableSwagger2
//public class SwaggerConfig implements WebMvcConfigurer {
//	
//	@Override
//	public void addResourceHandlers(ResourceHandlerRegistry registry) {
//		registry
//		.addResourceHandler("swagger-ui.html")
//		.addResourceLocations("classpath:/META-INF/resources/");
//		
//		registry
//		.addResourceHandler("/webjars/**")
//		.addResourceLocations("classpath:/META-INF/resources/webjars/");
//	}
//
//	@Bean
//public Docket api() {
//    return new Docket(DocumentationType.SWAGGER_2)
//            .apiInfo(null)
//            .securityContexts(null)
//            .securitySchemes(null)
//            .select()
//            .apis((Predicate<RequestHandler>) RequestHandlerSelectors.any())
//            .paths((Predicate<String>) PathSelectors.any())
//            .build();
//            
//}
//}
