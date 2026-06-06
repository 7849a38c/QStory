package kotlinx.serialization.protobuf.internal;

import com.bumptech.glide.AbstractC3064;
import p030.C6304;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: kotlinx.serialization.protobuf.internal.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5514 extends C5520 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final long f15242;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5514(C6304 c6304, C5524 c5524, long j, InterfaceC7187 interfaceC7187) {
        super(c6304, c5524, interfaceC7187);
        interfaceC7187.getClass();
        this.f15242 = j;
    }

    @Override // kotlinx.serialization.protobuf.internal.C5520
    /* JADX INFO: renamed from: 飘花落叶言子哲楪兰世苏, reason: contains not printable characters */
    public final long mo10704(InterfaceC7187 interfaceC7187, int i) {
        long signature;
        long j;
        interfaceC7187.getClass();
        int i2 = i % 2;
        long j2 = this.f15242;
        if (i2 == 0) {
            signature = AbstractC3064.m6757(j2).getSignature();
            j = 1;
        } else {
            signature = AbstractC3064.m6757(j2).getSignature();
            j = 2;
        }
        return signature | j;
    }
}
