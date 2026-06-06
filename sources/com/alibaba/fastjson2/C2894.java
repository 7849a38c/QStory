package com.alibaba.fastjson2;

import java.time.ZoneId;
import p291.C8544;
import p291.InterfaceC8528;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: com.alibaba.fastjson2.飘花落叶言子哲世楪苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2894 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final ZoneId f9148 = ZoneId.systemDefault();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f9149;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public ZoneId f9150;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public long f9151;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8544 f9152;

    public C2894(C8544 c8544, JSONWriter$Feature... jSONWriter$FeatureArr) {
        if (c8544 == null) {
            C5880.m11230("objectWriterProvider must not null");
            throw null;
        }
        String str = AbstractC2932.f9287;
        this.f9151 = 0L;
        this.f9152 = c8544;
        this.f9150 = null;
        this.f9149 = AbstractC2932.f9295;
        for (JSONWriter$Feature jSONWriter$Feature : jSONWriter$FeatureArr) {
            this.f9151 |= jSONWriter$Feature.mask;
        }
        String str2 = AbstractC2932.f9287;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ZoneId m5980() {
        if (this.f9150 == null) {
            this.f9150 = f9148;
        }
        return this.f9150;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC8528 m5981(Class cls, Class cls2) {
        return this.f9152.m14085(cls, cls2, (this.f9151 & JSONWriter$Feature.FieldBased.mask) != 0);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC8528 m5982(Class cls) {
        return this.f9152.m14085(cls, cls, (this.f9151 & JSONWriter$Feature.FieldBased.mask) != 0);
    }

    public C2894(C8544 c8544) {
        if (c8544 != null) {
            String str = AbstractC2932.f9287;
            this.f9151 = 0L;
            this.f9152 = c8544;
            this.f9150 = null;
            this.f9149 = AbstractC2932.f9295;
            return;
        }
        C5880.m11230("objectWriterProvider must not null");
        throw null;
    }
}
