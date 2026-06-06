package p088;

import androidx.profileinstaller.AbstractC2442;
import com.bumptech.glide.AbstractC3054;
import kotlin.C5178;
import kotlin.jvm.internal.AbstractC4395;
import kotlin.reflect.jvm.internal.AbstractC5061;
import kotlin.text.AbstractC5137;
import kotlin.text.AbstractC5138;
import kotlinx.serialization.json.JsonDecodingException;
import kotlinx.serialization.json.internal.AbstractC5506;
import p087.C7093;
import p087.C7121;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p091.C7188;
import p091.InterfaceC7187;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲楪子.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7161 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C7161 f19139 = new C7161();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7121 f19138 = AbstractC5061.m10035("kotlinx.serialization.json.JsonLiteral", C7188.f19190);

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        InterfaceC7174 interfaceC7174M14659 = AbstractC9121.m14659(interfaceC7183);
        AbstractC7172 abstractC7172Mo10655 = interfaceC7174M14659.mo10655();
        if (abstractC7172Mo10655 instanceof C7157) {
            return (C7157) abstractC7172Mo10655;
        }
        String strM4555 = AbstractC2442.m4555(AbstractC4395.f12971, abstractC7172Mo10655.getClass(), new StringBuilder("Unexpected JSON element, expected JsonLiteral, had "));
        String string = interfaceC7174M14659.mo10643().f19132.f19165 ? AbstractC5506.m10694(-1, abstractC7172Mo10655.toString()).toString() : null;
        throw new JsonDecodingException(AbstractC5506.m10701(strM4555, null, null, -1, string), strM4555, -1, null, string, null);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return f19138;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        C7157 c7157 = (C7157) obj;
        c7157.getClass();
        String str = c7157.f19134;
        AbstractC9121.m14661(interfaceC7182);
        if (c7157.f19135) {
            interfaceC7182.mo6813(str);
            return;
        }
        InterfaceC7187 interfaceC7187 = c7157.f19133;
        if (interfaceC7187 != null) {
            interfaceC7182.mo6808(interfaceC7187).mo6813(str);
            return;
        }
        Long lM10135 = AbstractC5138.m10135(str);
        if (lM10135 != null) {
            interfaceC7182.mo6817(lM10135.longValue());
            return;
        }
        C5178 c5178M6581 = AbstractC3054.m6581(str);
        if (c5178M6581 != null) {
            interfaceC7182.mo6808(C7093.f19022).mo6817(c5178M6581.f14742);
            return;
        }
        Double dM10122 = AbstractC5137.m10122(str);
        if (dM10122 != null) {
            interfaceC7182.mo6811(dM10122.doubleValue());
            return;
        }
        Boolean bool = str.equals("true") ? Boolean.TRUE : str.equals("false") ? Boolean.FALSE : null;
        if (bool != null) {
            interfaceC7182.mo6806(bool.booleanValue());
        } else {
            interfaceC7182.mo6813(str);
        }
    }
}
