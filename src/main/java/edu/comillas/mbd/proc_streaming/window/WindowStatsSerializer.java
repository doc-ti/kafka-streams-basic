package edu.comillas.mbd.proc_streaming.window;

//WindowStatsSerializer.java
import org.apache.kafka.common.serialization.Serializer;
import java.nio.ByteBuffer;
import java.util.Map;

public class WindowStatsSerializer implements Serializer<WindowStats> {

 @Override
 public void configure(Map<String, ?> configs, boolean isKey) {
     // no-op
 }

 @Override
 public byte[] serialize(String topic, WindowStats data) {
     if (data == null) return null;

     // Guardamos: count, sum, minTimestamp, maxTimestamp (4 long = 32 bytes)
     ByteBuffer buffer = ByteBuffer.allocate(Long.BYTES * 4);
     buffer.putLong(data.count);
     buffer.putLong(data.minTimestamp);
     buffer.putLong(data.maxTimestamp);
     return buffer.array();
 }

 @Override
 public void close() {
     // no-op
 }
}
