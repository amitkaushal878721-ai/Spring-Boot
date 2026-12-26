package org.akbhai.SpringBootCoreDemo2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.json.BasicJsonParser;
import org.springframework.boot.json.JsonParser;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringBootCoreDemo2Application {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SpringBootCoreDemo2Application.class, args);

		OrderService order1 = context.getBean(OrderService.class);
		order1.PlaceOrder();

//		@Bean
//		public JsonParser getJasonParserBean(){
//			 return new BasicJsonParser();
//		}
	}
}
