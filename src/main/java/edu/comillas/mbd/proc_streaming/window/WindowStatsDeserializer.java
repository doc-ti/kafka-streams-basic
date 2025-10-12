package edu.comillas.mbd.proc_streaming.window;

//WindowStatsDeserializer.java
import org.apache.kafka.common.serialization.Deserializer;
import java.nio.ByteBuffer;
import java.util.Map;

public class WindowStatsDeserializer implements Deserializer<WindowStats> {

 @Override
 public void configure(Map<String, ?> configs, boolean isKey) {
     // no-op
 }

 @Override
 public WindowStats deserialize(String topic, byte[] bytes) {
     if (bytes == null) return null;
     if (bytes.length < Long.BYTES * 4) {
         // bytes insuficientes: devolver un objeto vacío para evitar NPEs
         return new WindowStats();
     }

     ByteBuffer buffer = ByteBuffer.wrap(bytes);
     WindowStats stats = new WindowStats();
     stats.count = buffer.getLong();
     stats.minTimestamp = buffer.getLong();
     stats.maxTimestamp = buffer.getLong();
     return stats;
 }

 @Override
 public void close() {
     // no-op
 }
}
