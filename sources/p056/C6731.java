package p056;

import kotlin.collections.AbstractC4338;
import kotlin.jvm.internal.AbstractC4395;
import p087.AbstractC7069;
import p088.AbstractC7164;
import p088.AbstractC7172;
import p089.InterfaceC7180;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪世兰苏哲子, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6731 extends AbstractC7069 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C6731 f18167 = new C6731(AbstractC4395.f12971.mo8927(InterfaceC6732.class));

    @Override // p087.AbstractC7069
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC7180 mo12047(AbstractC7172 abstractC7172) {
        abstractC7172.getClass();
        String strMo12397 = AbstractC7164.m12402((AbstractC7172) AbstractC4338.m8780("type", AbstractC7164.m12403(abstractC7172))).mo12397();
        int iHashCode = strMo12397.hashCode();
        if (iHashCode != -341064690) {
            if (iHashCode != 3556653) {
                if (iHashCode == 100313435 && strMo12397.equals("image")) {
                    return C6716.Companion.serializer();
                }
            } else if (strMo12397.equals("text")) {
                return C6583.Companion.serializer();
            }
        } else if (strMo12397.equals("resource")) {
            return C6609.Companion.serializer();
        }
        return C6595.Companion.serializer();
    }
}
