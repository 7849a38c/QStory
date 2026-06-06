package p088;

import kotlin.reflect.jvm.internal.AbstractC5061;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.internal.AbstractC5506;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p091.C7186;
import p091.C7192;
import p091.InterfaceC7187;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲楪子.飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7160 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C7160 f19137 = new C7160();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7186 f19136 = AbstractC5061.m10032("kotlinx.serialization.json.JsonNull", C7192.f19209, new InterfaceC7187[0]);

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        AbstractC9121.m14659(interfaceC7183);
        if (interfaceC7183.mo6865()) {
            throw new JsonDecodingException(AbstractC5506.m10701("Expected 'null' literal", null, null, -1, null), "Expected 'null' literal", -1, null, null, null);
        }
        return C7159.INSTANCE;
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return f19136;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        ((C7159) obj).getClass();
        AbstractC9121.m14661(interfaceC7182);
        interfaceC7182.mo6799();
    }
}
