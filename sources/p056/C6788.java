package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.AbstractC5061;
import p087.C7121;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p091.C7188;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪哲子世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6788 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6788 f18236 = new C6788();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7121 f18235 = AbstractC5061.m10035("io.modelcontextprotocol.kotlin.sdk.Method", C7188.f19190);

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        Object next;
        String strMo6867 = interfaceC7183.mo6867();
        Iterator<E> it = Method$Defined.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (AbstractC4394.m8917(((Method$Defined) next).getValue(), strMo6867)) {
                break;
            }
        }
        Method$Defined method$Defined = (Method$Defined) next;
        return method$Defined != null ? method$Defined : new C6819(strMo6867);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return f18235;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        InterfaceC6812 interfaceC6812 = (InterfaceC6812) obj;
        interfaceC6812.getClass();
        interfaceC7182.mo6813(interfaceC6812.getValue());
    }
}
