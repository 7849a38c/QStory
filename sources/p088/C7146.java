package p088;

import java.util.Map;
import p087.C7073;
import p087.C7131;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p091.InterfaceC7187;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲楪子.飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7146 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C7146 f19116 = new C7146();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7147 f19115 = C7147.f19118;

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        AbstractC9121.m14659(interfaceC7183);
        return new C7148((Map) new C7073(C7131.f19093, C7167.f19143, 1).deserialize(interfaceC7183));
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return f19115;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C7148 c7148 = (C7148) obj;
        c7148.getClass();
        AbstractC9121.m14661(interfaceC7182);
        new C7073(C7131.f19093, C7167.f19143, 1).serialize(interfaceC7182, c7148);
    }
}
