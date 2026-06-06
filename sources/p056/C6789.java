package p056;

import kotlin.jvm.internal.AbstractC4395;
import p087.AbstractC7069;
import p088.AbstractC7164;
import p088.AbstractC7172;
import p088.C7148;
import p089.InterfaceC7180;
import p249.InterfaceC8155;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪哲子兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6789 extends AbstractC7069 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C6789 f18237 = new C6789(AbstractC4395.f12971.mo8927(InterfaceC6792.class));

    @Override // p087.AbstractC7069
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC7180 mo12047(AbstractC7172 abstractC7172) {
        abstractC7172.getClass();
        InterfaceC8155 interfaceC8155 = AbstractC6598.f17981;
        C7148 c7148M12403 = AbstractC7164.m12403(abstractC7172);
        InterfaceC7180 interfaceC7180Serializer = null;
        InterfaceC7180 interfaceC7180Serializer2 = c7148M12403.containsKey("model") ? C6613.Companion.serializer() : c7148M12403.containsKey("roots") ? C6651.Companion.serializer() : null;
        if (interfaceC7180Serializer2 != null) {
            return interfaceC7180Serializer2;
        }
        C7148 c7148M124032 = AbstractC7164.m12403(abstractC7172);
        if (c7148M124032.containsKey("tools")) {
            interfaceC7180Serializer = C6641.Companion.serializer();
        } else if (c7148M124032.containsKey("resources")) {
            interfaceC7180Serializer = C6632.Companion.serializer();
        } else if (c7148M124032.containsKey("resourceTemplates")) {
            interfaceC7180Serializer = C6646.Companion.serializer();
        } else if (c7148M124032.containsKey("prompts")) {
            interfaceC7180Serializer = C6665.Companion.serializer();
        } else if (c7148M124032.containsKey("capabilities")) {
            interfaceC7180Serializer = C6711.Companion.serializer();
        } else if (c7148M124032.containsKey("description")) {
            interfaceC7180Serializer = C6703.Companion.serializer();
        } else if (c7148M124032.containsKey("completion")) {
            interfaceC7180Serializer = C6628.Companion.serializer();
        } else if (c7148M124032.containsKey("toolResult")) {
            interfaceC7180Serializer = C6689.Companion.serializer();
        } else if (c7148M124032.containsKey("contents")) {
            interfaceC7180Serializer = C6825.Companion.serializer();
        } else if (c7148M124032.containsKey("content")) {
            interfaceC7180Serializer = C6701.Companion.serializer();
        }
        return interfaceC7180Serializer == null ? C6607.Companion.serializer() : interfaceC7180Serializer;
    }
}
