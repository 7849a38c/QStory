package p104;

import kotlin.reflect.jvm.internal.impl.load.java.descriptors.C4564;

/* JADX INFO: renamed from: 飘花落叶言世苏楪子兰哲.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7282 extends AbstractC7286 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ int f19392;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C7282 f19391 = new C7282("must have no value parameters", 0);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C7282 f19390 = new C7282("must have a single value parameter", 1);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7282(String str, int i) {
        super(str, 1);
        this.f19392 = i;
    }

    @Override // p104.InterfaceC7276
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final boolean mo12471(C4564 c4564) {
        switch (this.f19392) {
            case 0:
                return c4564.mo9045().isEmpty();
            default:
                return c4564.mo9045().size() == 1;
        }
    }
}
