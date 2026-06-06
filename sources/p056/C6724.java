package p056;

import io.modelcontextprotocol.kotlin.sdk.ErrorCode$Defined;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.AbstractC5061;
import p087.C7121;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p091.C7188;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6724 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6724 f18160 = new C6724();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7121 f18159 = AbstractC5061.m10035("io.modelcontextprotocol.kotlin.sdk.ErrorCode", C7188.f19196);

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        Object next;
        int iMo6868 = interfaceC7183.mo6868();
        Iterator<E> it = ErrorCode$Defined.getEntries().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((ErrorCode$Defined) next).getCode() == iMo6868) {
                break;
            }
        }
        ErrorCode$Defined errorCode$Defined = (ErrorCode$Defined) next;
        return errorCode$Defined != null ? errorCode$Defined : new C6726(iMo6868);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return f18159;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        InterfaceC6723 interfaceC6723 = (InterfaceC6723) obj;
        interfaceC6723.getClass();
        interfaceC7182.mo6790(interfaceC6723.getCode());
    }
}
