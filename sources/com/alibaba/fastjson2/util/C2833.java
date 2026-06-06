package com.alibaba.fastjson2.util;

import com.alibaba.fastjson2.AbstractC2898;
import com.alibaba.fastjson2.C2942;
import com.alibaba.fastjson2.reader.C2740;
import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/* JADX INFO: renamed from: com.alibaba.fastjson2.util.飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2833 extends C2740 {
    @Override // com.alibaba.fastjson2.reader.C2740, com.alibaba.fastjson2.reader.InterfaceC2787
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final Object mo5418(AbstractC2898 abstractC2898, Type type, Object obj, long j) {
        boolean zMo6135 = abstractC2898.mo6135();
        C2942 c2942 = abstractC2898.f9199;
        if (zMo6135) {
            long jMo6164 = abstractC2898.mo6164();
            if (this.f23068) {
                jMo6164 *= 1000;
            }
            return new Timestamp(jMo6164);
        }
        if (abstractC2898.mo6105()) {
            return null;
        }
        if (this.f23069 == null || this.f23066 || this.f23067) {
            LocalDateTime localDateTimeMo6176 = abstractC2898.mo6176();
            if (localDateTimeMo6176 != null) {
                return Timestamp.valueOf(localDateTimeMo6176);
            }
            if (abstractC2898.f9194) {
                return null;
            }
            long jM6159 = abstractC2898.m6159();
            if (jM6159 == 0 && abstractC2898.f9194) {
                return null;
            }
            return new Timestamp(jM6159);
        }
        String strMo6139 = abstractC2898.mo6139();
        if (strMo6139.isEmpty()) {
            return null;
        }
        DateTimeFormatter dateTimeFormatterM13850 = m13850();
        Instant instant = !this.f23075 ? LocalDateTime.of(LocalDate.parse(strMo6139, dateTimeFormatterM13850), LocalTime.MIN).atZone(c2942.m6351()).toInstant() : LocalDateTime.parse(strMo6139, dateTimeFormatterM13850).atZone(c2942.m6351()).toInstant();
        long epochMilli = instant.toEpochMilli();
        int nano = instant.getNano();
        Timestamp timestamp = new Timestamp(epochMilli);
        if (nano != 0) {
            timestamp.setNanos(nano);
        }
        return timestamp;
    }

    @Override // com.alibaba.fastjson2.reader.C2740, com.alibaba.fastjson2.reader.InterfaceC2787
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final Object mo5422(AbstractC2898 abstractC2898, Type type, Object obj, long j) {
        if (abstractC2898.mo6135()) {
            long jMo6164 = abstractC2898.mo6164();
            if (this.f23068) {
                jMo6164 *= 1000;
            }
            return new Timestamp(jMo6164);
        }
        if (abstractC2898.mo6073()) {
            return null;
        }
        if (abstractC2898.mo6138() != -88) {
            return mo5418(abstractC2898, type, obj, j);
        }
        Instant instant = abstractC2898.mo6176().atZone(abstractC2898.f9199.m6351()).toInstant();
        long epochMilli = instant.toEpochMilli();
        int nano = instant.getNano();
        Timestamp timestamp = new Timestamp(epochMilli);
        if (nano != 0) {
            timestamp.setNanos(nano);
        }
        return timestamp;
    }
}
