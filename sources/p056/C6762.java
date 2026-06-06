package p056;

import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import p089.InterfaceC7177;
import p089.InterfaceC7180;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪兰哲苏子世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6762 implements InterfaceC6578 {
    public static final C6762 INSTANCE = new C6762();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final /* synthetic */ InterfaceC5183 f18208 = AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(25));

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof C6762);
    }

    @Override // p056.InterfaceC6578
    public final String getValue() {
        return "endTurn";
    }

    public final int hashCode() {
        return 959342473;
    }

    public final InterfaceC7180 serializer() {
        return (InterfaceC7180) f18208.getValue();
    }

    public final String toString() {
        return "EndTurn";
    }
}
