package com.esotericsoftware.kryo.serializers;

import com.esotericsoftware.kryo.serializers.RecordSerializer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.esotericsoftware.kryo.serializers.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3072 implements Function {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f9826;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        RecordSerializer.RecordComponent recordComponent = (RecordSerializer.RecordComponent) obj;
        switch (this.f9826) {
            case 0:
                return recordComponent.type();
            case 1:
                return Integer.valueOf(recordComponent.index());
            default:
                return recordComponent.name();
        }
    }
}
