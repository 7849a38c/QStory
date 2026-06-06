package p101;

import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C4800;
import p052.InterfaceC6539;
import p066.AbstractC6872;
import p253.AbstractC8186;

/* JADX INFO: renamed from: 飘花落叶言世苏子楪哲兰.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public final class C7255 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C7252 f19350;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f19351;

    public /* synthetic */ C7255(C7252 c7252, int i) {
        this.f19351 = i;
        this.f19350 = c7252;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = this.f19351;
        C7252 c7252 = this.f19350;
        switch (i) {
            case 0:
                C4800 c4800 = c7252.f19345;
                return AbstractC8186.m13658(AbstractC6872.m12106(c4800), AbstractC6872.m12107(c4800));
            default:
                return c7252.f19344 ? AbstractC8186.m13657(AbstractC6872.m12102(c7252.f19345)) : EmptyList.INSTANCE;
        }
    }
}
