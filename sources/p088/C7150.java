package p088;

import androidx.profileinstaller.AbstractC2442;
import kotlin.jvm.internal.AbstractC4395;
import kotlin.reflect.jvm.internal.AbstractC5061;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.internal.AbstractC5506;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p091.C7186;
import p091.C7188;
import p091.InterfaceC7187;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲楪子.飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7150 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C7150 f19122 = new C7150();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7186 f19121 = AbstractC5061.m10032("kotlinx.serialization.json.JsonPrimitive", C7188.f19190, new InterfaceC7187[0]);

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7174 interfaceC7174M14659 = AbstractC9121.m14659(interfaceC7183);
        AbstractC7172 abstractC7172Mo10655 = interfaceC7174M14659.mo10655();
        if (abstractC7172Mo10655 instanceof AbstractC7144) {
            return (AbstractC7144) abstractC7172Mo10655;
        }
        String strM4555 = AbstractC2442.m4555(AbstractC4395.f12971, abstractC7172Mo10655.getClass(), new StringBuilder("Unexpected JSON element, expected JsonPrimitive, had "));
        String string = interfaceC7174M14659.mo10643().f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172Mo10655.toString()).toString() : null;
        throw new JsonDecodingException(AbstractC5506.m10701(strM4555, null, null, -1, string), strM4555, -1, null, string, null);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return f19121;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        AbstractC7144 abstractC7144 = (AbstractC7144) obj;
        abstractC7144.getClass();
        AbstractC9121.m14661(interfaceC7182);
        if (abstractC7144 instanceof C7159) {
            interfaceC7182.mo10670(C7160.f19137, C7159.INSTANCE);
        } else {
            interfaceC7182.mo10670(C7161.f19139, (C7157) abstractC7144);
        }
    }
}
