package enterprise.sharma.prateek.cacheflow.config;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.springframework.cache.transaction.TransactionAwareCacheManagerProxy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

@Configuration
public class RedisCacheConfig {

	@Bean
	public TransactionAwareCacheManagerProxy cacheManager(RedisConnectionFactory connectionFactory) {

		ObjectMapper objectMapper = new ObjectMapper();

		objectMapper.registerModule(new JavaTimeModule());

		objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

		GenericJackson2JsonRedisSerializer jsonSerializer = new GenericJackson2JsonRedisSerializer(objectMapper);

		RedisCacheConfiguration defaultConfig = RedisCacheConfiguration.defaultCacheConfig()
				.entryTtl(Duration.ofMinutes(5)).disableCachingNullValues()
				.computePrefixWith(cacheName -> "cacheflow::" + cacheName + "::")
				.serializeKeysWith(
						RedisSerializationContext.SerializationPair.fromSerializer(new StringRedisSerializer()))
				.serializeValuesWith(RedisSerializationContext.SerializationPair.fromSerializer(jsonSerializer));

		Map<String, RedisCacheConfiguration> cacheConfigurations = new HashMap<>();

		// Individual product cache: 10 minutes
		cacheConfigurations.put("productById", defaultConfig.entryTtl(Duration.ofMinutes(10)));

		// Entire active product catalog: 2 minutes
		cacheConfigurations.put("activeProducts", defaultConfig.entryTtl(Duration.ofMinutes(2)));

		// Category-specific products: 5 minutes
		cacheConfigurations.put("productsByCategory", defaultConfig.entryTtl(Duration.ofMinutes(5)));

		RedisCacheManager redisCacheManager = RedisCacheManager.builder(connectionFactory).cacheDefaults(defaultConfig)
				.withInitialCacheConfigurations(cacheConfigurations).enableStatistics().build();

		// Defer cache writes and evictions until transaction commit
		return new TransactionAwareCacheManagerProxy(redisCacheManager);
	}

}
