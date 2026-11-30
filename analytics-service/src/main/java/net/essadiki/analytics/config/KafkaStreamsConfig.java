package net.essadiki.analytics.config;

import net.essadiki.analytics.dtos.OrderEvent;
import net.essadiki.analytics.dtos.OrderStats;

import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.common.utils.Bytes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.*;
import org.apache.kafka.streams.state.WindowStore;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafkaStreams;
import org.springframework.kafka.support.serializer.JsonSerde;

import java.time.Duration;

@Configuration
@EnableKafkaStreams
public class KafkaStreamsConfig {

    @Bean
    public KStream<String, OrderStats> orderAnalytics(
            StreamsBuilder builder) {

        JsonSerde<OrderEvent> eventSerde =
                new JsonSerde<>(OrderEvent.class);

        JsonSerde<OrderStats> statsSerde =
                new JsonSerde<>(OrderStats.class);

        KStream<String, OrderEvent> stream = builder.stream(
                "orders-events",
                Consumed.with(Serdes.String(), eventSerde)
        );

        KStream<String, OrderStats> result = stream

                .filter((key, event) -> event != null)

                .groupBy(
                        (key, event) -> "orders",
                        Grouped.with(Serdes.String(), eventSerde)
                )

                .windowedBy(
                        TimeWindows.ofSizeWithNoGrace(
                                Duration.ofSeconds(5)
                        )
                )

                .aggregate(
                        () -> new OrderStats(0, 0),

                        (key, event, stats) -> new OrderStats(
                                stats.count() + 1,
                                stats.total() + event.total()
                        ),

                        Materialized
                                .<String, OrderStats,
                                        WindowStore<Bytes, byte[]>>
                                        as("orders-stats-store")
                                .withKeySerde(Serdes.String())
                                .withValueSerde(statsSerde)
                )

                .toStream()

                .selectKey((window, stats) ->
                        window.window().start()
                                + "-" + window.window().end()
                );

        result.to(
                "orders-analytics",
                Produced.with(Serdes.String(), statsSerde)
        );

        result.foreach((key, stats) ->
                System.out.println(
                        "Window: " + key
                                + " | Nombre: " + stats.count()
                                + " | Total: " + stats.total()
                )
        );

        return result;
    }
}