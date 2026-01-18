package test.json_view.demo.config;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.hibernate5.Hibernate5Module;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

/**
*
* @version 1.0
* @author 4ndr33w
*/
@Configuration
public class JacksonConfig {
	
//	@Bean
//	@Primary
//	public ObjectMapper objectMapper() {
//		ObjectMapper mapper = new ObjectMapper();
//
//		// Регистрируем модуль для работы с Hibernate
//		mapper.registerModule(new Hibernate5Module()
//				.configure(Hibernate5Module.Feature.FORCE_LAZY_LOADING, false)
//				.configure(Hibernate5Module.Feature.SERIALIZE_IDENTIFIER_FOR_LAZY_NOT_LOADED_OBJECTS, true)
//				.configure(Hibernate5Module.Feature.USE_TRANSIENT_ANNOTATION, false));
//
//		mapper.configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false);
//		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
//
//		return mapper;
//	}
}
