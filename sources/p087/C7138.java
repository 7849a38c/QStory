package p087;

import kotlin.jvm.internal.AbstractC4394;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7138 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7137 f19102;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC7180 f19103;

    public C7138(InterfaceC7180 interfaceC7180) {
        interfaceC7180.getClass();
        this.f19103 = interfaceC7180;
        this.f19102 = new C7137(interfaceC7180.getDescriptor());
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        if (interfaceC7183.mo6865()) {
            return interfaceC7183.mo10644(this.f19103);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C7138.class == obj.getClass() && AbstractC4394.m8917(this.f19103, ((C7138) obj).f19103);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return this.f19102;
    }

    public final int hashCode() {
        return this.f19103.hashCode();
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        if (obj != null) {
            interfaceC7182.mo10670(this.f19103, obj);
        } else {
            interfaceC7182.mo6799();
        }
    }
}
