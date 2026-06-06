package p088;

import java.util.Iterator;
import java.util.List;
import p087.C7099;
import p087.C7100;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p091.InterfaceC7187;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲楪子.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7151 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C7151 f19124 = new C7151();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7152 f19123 = C7152.f19126;

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        AbstractC9121.m14659(interfaceC7183);
        return new C7153((List) new C7099(C7167.f19143, 0).m12376(interfaceC7183, null));
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return f19123;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C7153 c7153 = (C7153) obj;
        c7153.getClass();
        AbstractC9121.m14661(interfaceC7182);
        C7167 c7167 = C7167.f19143;
        InterfaceC7187 descriptor = c7167.getDescriptor();
        descriptor.getClass();
        C7100 c7100 = new C7100(descriptor, 1);
        int size = c7153.size();
        InterfaceC7184 interfaceC7184Mo10712 = interfaceC7182.mo10712(c7100, size);
        Iterator<AbstractC7172> it = c7153.iterator();
        for (int i = 0; i < size; i++) {
            interfaceC7184Mo10712.mo6791(c7100, i, c7167, it.next());
        }
        interfaceC7184Mo10712.mo6801(c7100);
    }
}
