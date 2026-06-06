package p056;

import androidx.compose.foundation.C1030;
import io.ktor.util.C4210;
import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.jvm.internal.AbstractC4395;
import p087.AbstractC7069;
import p088.AbstractC7164;
import p088.AbstractC7172;
import p089.InterfaceC7180;
import p249.InterfaceC8155;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪哲子世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6787 extends AbstractC7069 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C6787 f18234 = new C6787(AbstractC4395.f12971.mo8927(InterfaceC6836.class));

    @Override // p087.AbstractC7069
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC7180 mo12047(AbstractC7172 abstractC7172) {
        String strMo12397;
        abstractC7172.getClass();
        Object obj = AbstractC7164.m12403(abstractC7172).get("method");
        InterfaceC7180 interfaceC7180Serializer = null;
        if (obj == null) {
            obj = null;
        }
        AbstractC7172 abstractC71722 = (AbstractC7172) obj;
        if (abstractC71722 == null || (strMo12397 = AbstractC7164.m12402(abstractC71722).mo12397()) == null) {
            AbstractC6598.f17981.mo9068(new C1030(abstractC7172, 27));
            C4210.m8602(abstractC7172, "No method in ");
            return null;
        }
        InterfaceC8155 interfaceC8155 = AbstractC6598.f17981;
        Method$Defined method$Defined = Method$Defined.Ping;
        InterfaceC7180 interfaceC7180Serializer2 = strMo12397.equals(method$Defined.getValue()) ? C6744.Companion.serializer() : strMo12397.equals(Method$Defined.Initialize.getValue()) ? C6710.Companion.serializer() : strMo12397.equals(Method$Defined.CompletionComplete.getValue()) ? C6622.Companion.serializer() : strMo12397.equals(Method$Defined.LoggingSetLevel.getValue()) ? C6799.Companion.serializer() : strMo12397.equals(Method$Defined.PromptsGet.getValue()) ? C6706.Companion.serializer() : strMo12397.equals(Method$Defined.PromptsList.getValue()) ? C6661.Companion.serializer() : strMo12397.equals(Method$Defined.ResourcesList.getValue()) ? C6636.Companion.serializer() : strMo12397.equals(Method$Defined.ResourcesTemplatesList.getValue()) ? C6647.Companion.serializer() : strMo12397.equals(Method$Defined.ResourcesRead.getValue()) ? C6828.Companion.serializer() : strMo12397.equals(Method$Defined.ResourcesSubscribe.getValue()) ? C6586.Companion.serializer() : strMo12397.equals(Method$Defined.ResourcesUnsubscribe.getValue()) ? C6590.Companion.serializer() : strMo12397.equals(Method$Defined.ToolsCall.getValue()) ? C6679.Companion.serializer() : strMo12397.equals(Method$Defined.ToolsList.getValue()) ? C6637.Companion.serializer() : null;
        if (interfaceC7180Serializer2 != null) {
            return interfaceC7180Serializer2;
        }
        if (strMo12397.equals(method$Defined.getValue())) {
            interfaceC7180Serializer = C6744.Companion.serializer();
        } else if (strMo12397.equals(Method$Defined.SamplingCreateMessage.getValue())) {
            interfaceC7180Serializer = C6615.Companion.serializer();
        } else if (strMo12397.equals(Method$Defined.RootsList.getValue())) {
            interfaceC7180Serializer = C6650.Companion.serializer();
        }
        return interfaceC7180Serializer == null ? C6604.Companion.serializer() : interfaceC7180Serializer;
    }
}
