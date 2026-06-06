package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.collections.AbstractC4338;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.AbstractC4395;
import p087.AbstractC7069;
import p088.AbstractC7164;
import p088.AbstractC7172;
import p089.InterfaceC7180;
import p249.InterfaceC8155;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪子兰苏哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6810 extends AbstractC7069 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C6810 f18258 = new C6810(AbstractC4395.f12971.mo8927(InterfaceC6809.class));

    @Override // p087.AbstractC7069
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC7180 mo12047(AbstractC7172 abstractC7172) {
        abstractC7172.getClass();
        InterfaceC8155 interfaceC8155 = AbstractC6598.f17981;
        String strMo12397 = AbstractC7164.m12402((AbstractC7172) AbstractC4338.m8780("method", AbstractC7164.m12403(abstractC7172))).mo12397();
        Method$Defined method$Defined = Method$Defined.NotificationsCancelled;
        InterfaceC7180 interfaceC7180Serializer = null;
        InterfaceC7180 interfaceC7180Serializer2 = AbstractC4394.m8917(strMo12397, method$Defined.getValue()) ? C6700.Companion.serializer() : AbstractC4394.m8917(strMo12397, Method$Defined.NotificationsProgress.getValue()) ? C6750.Companion.serializer() : AbstractC4394.m8917(strMo12397, Method$Defined.NotificationsInitialized.getValue()) ? C6671.Companion.serializer() : AbstractC4394.m8917(strMo12397, Method$Defined.NotificationsRootsListChanged.getValue()) ? C6766.Companion.serializer() : null;
        if (interfaceC7180Serializer2 != null) {
            return interfaceC7180Serializer2;
        }
        String strMo123972 = AbstractC7164.m12402((AbstractC7172) AbstractC4338.m8780("method", AbstractC7164.m12403(abstractC7172))).mo12397();
        if (AbstractC4394.m8917(strMo123972, method$Defined.getValue())) {
            interfaceC7180Serializer = C6700.Companion.serializer();
        } else if (AbstractC4394.m8917(strMo123972, Method$Defined.NotificationsProgress.getValue())) {
            interfaceC7180Serializer = C6750.Companion.serializer();
        } else if (AbstractC4394.m8917(strMo123972, Method$Defined.NotificationsMessage.getValue())) {
            interfaceC7180Serializer = C6818.Companion.serializer();
        } else if (AbstractC4394.m8917(strMo123972, Method$Defined.NotificationsResourcesUpdated.getValue())) {
            interfaceC7180Serializer = C6786.Companion.serializer();
        } else if (AbstractC4394.m8917(strMo123972, Method$Defined.NotificationsResourcesListChanged.getValue())) {
            interfaceC7180Serializer = C6798.Companion.serializer();
        } else if (AbstractC4394.m8917(strMo123972, Method$Defined.ToolsList.getValue())) {
            interfaceC7180Serializer = C6566.Companion.serializer();
        } else if (AbstractC4394.m8917(strMo123972, Method$Defined.PromptsList.getValue())) {
            interfaceC7180Serializer = C6737.Companion.serializer();
        }
        return interfaceC7180Serializer == null ? C6604.Companion.serializer() : interfaceC7180Serializer;
    }
}
