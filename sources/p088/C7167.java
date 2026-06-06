package p088;

import io.ktor.util.C4206;
import io.ktor.util.C4210;
import kotlin.reflect.jvm.internal.AbstractC5061;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p091.C7186;
import p091.C7189;
import p091.InterfaceC7187;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲楪子.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7167 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C7167 f19143 = new C7167();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7186 f19142 = AbstractC5061.m10033("kotlinx.serialization.json.JsonElement", C7189.f19197, new InterfaceC7187[0], new C4206(27));

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        return AbstractC9121.m14659(interfaceC7183).mo10655();
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return f19142;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        AbstractC7172 abstractC7172 = (AbstractC7172) obj;
        abstractC7172.getClass();
        AbstractC9121.m14661(interfaceC7182);
        if (abstractC7172 instanceof AbstractC7144) {
            interfaceC7182.mo10670(C7150.f19122, abstractC7172);
            return;
        }
        if (abstractC7172 instanceof C7148) {
            interfaceC7182.mo10670(C7146.f19116, abstractC7172);
        } else if (abstractC7172 instanceof C7153) {
            interfaceC7182.mo10670(C7151.f19124, abstractC7172);
        } else {
            C4210.m8621();
        }
    }
}
