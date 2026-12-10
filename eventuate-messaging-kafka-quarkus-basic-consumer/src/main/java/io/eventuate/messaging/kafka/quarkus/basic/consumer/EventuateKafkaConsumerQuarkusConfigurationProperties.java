package io.eventuate.messaging.kafka.quarkus.basic.consumer;

import io.eventuate.messaging.kafka.basic.consumer.BackPressureConfig;
import jakarta.inject.Singleton;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.util.Map;

import static io.eventuate.common.json.mapper.JSonMapper.fromJson;

// Not a @ConfigMapping, which rejects the Spring-style properties, such as properties.key.serializer,
// that eventuate-messaging-kafka-integration-test sets under the same prefix
@Singleton
public class EventuateKafkaConsumerQuarkusConfigurationProperties {

  @ConfigProperty(name = "eventuate.local.kafka.consumer.back-pressure.low", defaultValue = "0")
  int backPressureLow;

  @ConfigProperty(name = "eventuate.local.kafka.consumer.back-pressure.high", defaultValue = "2147483647")
  int backPressureHigh;

  @ConfigProperty(name = "eventuate.local.kafka.consumer.poll-timeout", defaultValue = "100")
  long pollTimeout;

  @ConfigProperty(name = "eventuate.local.kafka.consumer.properties", defaultValue = "{}")
  String properties;

  public BackPressureProperties getBackPressure() {
    return new BackPressureProperties(backPressureLow, backPressureHigh);
  }

  public long getPollTimeout() {
    return pollTimeout;
  }

  public String getProperties() {
    return properties;
  }

  public Map<String, String> getPropertiesAsMap() {
    return fromJson(properties, Map.class);
  }

  public static class BackPressureProperties {
    private final int low;
    private final int high;

    public BackPressureProperties(int low, int high) {
      this.low = low;
      this.high = high;
    }

    public int getLow() {
      return low;
    }

    public int getHigh() {
      return high;
    }

    public BackPressureConfig toBackPressureConfig() {
      return new BackPressureConfig(low, high);
    }
  }
}
