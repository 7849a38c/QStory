package p056;

import kotlin.collections.AbstractC4338;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.AbstractC4395;
import p087.AbstractC7069;
import p088.AbstractC7164;
import p088.AbstractC7172;
import p089.InterfaceC7180;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪苏哲子世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6839 extends AbstractC7069 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C6839 f18285 = new C6839(AbstractC4395.f12971.mo8927(InterfaceC6823.class));

    @Override // p087.AbstractC7069
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC7180 mo12047(AbstractC7172 abstractC7172) {
        abstractC7172.getClass();
        String strMo12397 = AbstractC7164.m12402((AbstractC7172) AbstractC4338.m8780("type", AbstractC7164.m12403(abstractC7172))).mo12397();
        return AbstractC4394.m8917(strMo12397, "ref/resource") ? C6796.Companion.serializer() : AbstractC4394.m8917(strMo12397, "ref/prompt") ? C6846.Companion.serializer() : C6601.Companion.serializer();
    }
}
