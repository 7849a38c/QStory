package p056;

import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.AbstractC5061;
import p087.C7121;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p091.C7188;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言世子楪兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6577 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6577 f17960 = new C6577();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7121 f17959 = AbstractC5061.m10035("io.modelcontextprotocol.kotlin.sdk.StopReason", C7188.f19190);

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        String strMo6867 = interfaceC7183.mo6867();
        C6579 c6579 = C6579.INSTANCE;
        c6579.getClass();
        if (AbstractC4394.m8917(strMo6867, "stopSequence")) {
            return c6579;
        }
        C6761 c6761 = C6761.INSTANCE;
        c6761.getClass();
        if (AbstractC4394.m8917(strMo6867, "maxTokens")) {
            return c6761;
        }
        C6762 c6762 = C6762.INSTANCE;
        c6762.getClass();
        if (AbstractC4394.m8917(strMo6867, "endTurn")) {
            return c6762;
        }
        strMo6867.getClass();
        return new C6580(strMo6867);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return f17959;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        InterfaceC6578 interfaceC6578 = (InterfaceC6578) obj;
        interfaceC6578.getClass();
        interfaceC7182.mo6813(interfaceC6578.getValue());
    }
}
