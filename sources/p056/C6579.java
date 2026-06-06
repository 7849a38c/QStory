package p056;

import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import p089.InterfaceC7177;
import p089.InterfaceC7180;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言世子楪哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6579 implements InterfaceC6578 {
    public static final C6579 INSTANCE = new C6579();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final /* synthetic */ InterfaceC5183 f17961 = AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(27));

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof C6579);
    }

    @Override // p056.InterfaceC6578
    public final String getValue() {
        return "stopSequence";
    }

    public final int hashCode() {
        return 811533554;
    }

    public final InterfaceC7180 serializer() {
        return (InterfaceC7180) f17961.getValue();
    }

    public final String toString() {
        return "StopSequence";
    }
}
