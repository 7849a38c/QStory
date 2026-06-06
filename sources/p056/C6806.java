package p056;

import java.util.List;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import p087.AbstractC7140;
import p089.InterfaceC7177;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪子兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6806 {
    public static final C6814 Companion = new C6814();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final InterfaceC5183[] f18252 = {AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(18)), null, null, null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Double f18253;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Double f18254;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Double f18255;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final List f18256;

    public C6806(int i, List list, Double d, Double d2, Double d3) {
        if (15 != (i & 15)) {
            AbstractC7140.m12394(i, 15, C6813.f18260.getDescriptor());
            throw null;
        }
        this.f18256 = list;
        this.f18255 = d;
        this.f18254 = d2;
        this.f18253 = d3;
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            if (dDoubleValue < 0.0d || dDoubleValue > 1.0d) {
                C5880.m11230("costPriority must be in 0.0 <= x <= 1.0 value range");
                throw null;
            }
        }
        if (d2 != null) {
            double dDoubleValue2 = d2.doubleValue();
            if (dDoubleValue2 < 0.0d || dDoubleValue2 > 1.0d) {
                C5880.m11230("costPriority must be in 0.0 <= x <= 1.0 value range");
                throw null;
            }
        }
        if (d3 != null) {
            double dDoubleValue3 = d3.doubleValue();
            if (dDoubleValue3 < 0.0d || dDoubleValue3 > 1.0d) {
                C5880.m11230("intelligencePriority must be in 0.0 <= x <= 1.0 value range");
                throw null;
            }
        }
    }
}
