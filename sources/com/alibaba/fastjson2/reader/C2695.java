package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.AbstractC2898;
import com.alibaba.fastjson2.C2942;
import java.lang.reflect.Type;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import p278.AbstractC8360;

/* JADX INFO: renamed from: com.alibaba.fastjson2.reader.飘花落叶言子兰世哲苏楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2695 extends AbstractC8360 implements InterfaceC2787 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final C2695 f8169 = new C2695(null, null);

    @Override // com.alibaba.fastjson2.reader.InterfaceC2787
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final Object mo5418(AbstractC2898 abstractC2898, Type type, Object obj, long j) {
        DateTimeFormatter dateTimeFormatterM13850;
        if (abstractC2898.f9197) {
            return abstractC2898.mo6176();
        }
        C2942 c2942 = abstractC2898.f9199;
        boolean zMo6135 = abstractC2898.mo6135();
        boolean z = this.f23066;
        boolean z2 = this.f23067;
        boolean z3 = this.f23079;
        boolean z4 = this.f23068;
        if (zMo6135) {
            if (!z3 && !z2 && !z && !z4 && (dateTimeFormatterM13850 = m13850()) != null) {
                return LocalDateTime.parse(abstractC2898.mo6139(), dateTimeFormatterM13850);
            }
            long jMo6164 = abstractC2898.mo6164();
            if (z4) {
                jMo6164 *= 1000;
            }
            return LocalDateTime.ofInstant(Instant.ofEpochMilli(jMo6164), c2942.m6351());
        }
        if (abstractC2898.mo6073()) {
            return null;
        }
        if (this.f23069 == null || this.f23070 || this.f23071 || z3 || z) {
            return abstractC2898.mo6176();
        }
        String strMo6139 = abstractC2898.mo6139();
        if (strMo6139.isEmpty()) {
            return null;
        }
        if (!z2 && !z4) {
            c2942.getClass();
            DateTimeFormatter dateTimeFormatterM13849 = m13849();
            return !this.f23075 ? LocalDateTime.of(LocalDate.parse(strMo6139, dateTimeFormatterM13849), LocalTime.MIN) : !this.f23065 ? LocalDateTime.of(LocalDate.of(1970, 1, 1), LocalTime.parse(strMo6139, dateTimeFormatterM13849)) : LocalDateTime.parse(strMo6139, dateTimeFormatterM13849);
        }
        long j2 = Long.parseLong(strMo6139);
        if (z4) {
            j2 *= 1000;
        }
        return LocalDateTime.ofInstant(Instant.ofEpochMilli(j2), c2942.m6351());
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC2787
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Class mo5453() {
        return LocalDateTime.class;
    }

    @Override // com.alibaba.fastjson2.reader.InterfaceC2787
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final Object mo5422(AbstractC2898 abstractC2898, Type type, Object obj, long j) {
        return abstractC2898.mo6176();
    }
}
