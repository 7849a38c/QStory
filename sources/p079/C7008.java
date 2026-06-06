package p079;

import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: 飘花落叶言世楪子苏兰哲.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7008 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C7009 f18838;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f18839;

    public /* synthetic */ C7008(C7009 c7009, int i) {
        this.f18839 = i;
        this.f18838 = c7009;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        int i = this.f18839;
        C7009 c7009 = this.f18838;
        switch (i) {
            case 0:
                C4690 c4690 = (C4690) obj;
                if (c4690 != null) {
                    return c7009.m12327(c4690, c7009.m12326().mo9175(c4690, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
                }
                C7009.m12325(8);
                throw null;
            default:
                C4690 c46902 = (C4690) obj;
                if (c46902 != null) {
                    return c7009.m12327(c46902, c7009.m12326().mo9177(c46902, NoLookupLocation.FOR_NON_TRACKED_SCOPE));
                }
                C7009.m12325(4);
                throw null;
        }
    }
}
