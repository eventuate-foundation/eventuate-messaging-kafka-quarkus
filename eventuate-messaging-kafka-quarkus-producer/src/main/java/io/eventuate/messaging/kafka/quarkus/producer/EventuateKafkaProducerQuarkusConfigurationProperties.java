package io.eventuate.messaging.kafka.quarkus.producer;

import io.eventuate.common.json.mapper.JSonMapper;
import jakarta.inject.Singleton;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.Map;

// Not a @ConfigMapping, which rejects the Spring-style properties, such as properties.value.serializer,
// that eventuate-messaging-kafka-integration-test sets under the same prefix
@Singleton
public class EventuateKafkaProducerQuarkusConfigurationProperties {

  @ConfigProperty(name = "eventuate.local.kafka.producer.properties", defaultValue = "{}")
  String properties;

  public String getProperties() {
    return properties;
  }

  public Map<String, String> getPropertiesAsMap() {
    return JSonMapper.fromJson(properties, Map.class);
  }
}
