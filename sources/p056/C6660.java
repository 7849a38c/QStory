package p056;

import kotlin.jvm.internal.AbstractC4395;
import p087.AbstractC7069;
import p088.AbstractC7164;
import p088.AbstractC7172;
import p088.C7148;
import p089.InterfaceC7180;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子哲世苏楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6660 extends AbstractC7069 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C6660 f18067 = new C6660(AbstractC4395.f12971.mo8927(InterfaceC6657.class));

    @Override // p087.AbstractC7069
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC7180 mo12047(AbstractC7172 abstractC7172) {
        abstractC7172.getClass();
        C7148 c7148M12403 = AbstractC7164.m12403(abstractC7172);
        return c7148M12403.containsKey("message") ? C6670.Companion.serializer() : !c7148M12403.containsKey("method") ? C6675.Companion.serializer() : c7148M12403.containsKey("id") ? C6674.Companion.serializer() : C6656.Companion.serializer();
    }
}
