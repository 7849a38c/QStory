package com.google.protobuf;

import java.util.function.ToIntFunction;

/* JADX INFO: renamed from: com.google.protobuf.飘花落叶言楪子哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3666 implements ToIntFunction {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f11397;

    public /* synthetic */ C3666(int i) {
        this.f11397 = i;
    }

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        switch (this.f11397) {
            case 0:
                return ((C3663) obj).f11381.getNumber();
            default:
                return ((C3656) obj).f11350.getNumber();
        }
    }
}
