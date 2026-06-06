package p087;

import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p091.C7188;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7112 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C7112 f19057 = new C7112();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7121 f19056 = new C7121("kotlin.Char", C7188.f19192);

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        return Character.valueOf(interfaceC7183.mo6881());
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return f19056;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        interfaceC7182.mo6795(((Character) obj).charValue());
    }
}
