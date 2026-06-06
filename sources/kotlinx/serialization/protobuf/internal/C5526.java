package kotlinx.serialization.protobuf.internal;

import com.bumptech.glide.AbstractC3064;
import io.ktor.client.plugins.AbstractC3932;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import kotlinx.serialization.SerializationException;
import p090.InterfaceC7185;
import p091.C7189;
import p091.C7194;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: kotlinx.serialization.protobuf.internal.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5526 extends C5520 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public boolean f15274;

    @Override // kotlinx.serialization.protobuf.internal.C5520, p090.InterfaceC7183
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final InterfaceC7185 mo6876(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        AbstractC4921 kind = interfaceC7187.getKind();
        if (!AbstractC4394.m8917(kind, C7194.f19212) && !AbstractC4394.m8917(kind, C7194.f19213) && !(kind instanceof C7189)) {
            throw new SerializationException("Type " + interfaceC7187.getKind() + " cannot be directly child of oneof element");
        }
        long jM4255 = m4255();
        if (jM4255 == 19500 && AbstractC4394.m8917(this.f15257, interfaceC7187)) {
            return this;
        }
        if (AbstractC3064.m6778(jM4255)) {
            throw new SerializationException("An oneof element cannot be directly child of another oneof element");
        }
        return new C5520(this.f15263, AbstractC3932.m8307(this.f15258, jM4255), interfaceC7187);
    }

    @Override // kotlinx.serialization.protobuf.internal.C5520, p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏 */
    public final int mo10672(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        if (this.f15274) {
            return -1;
        }
        this.f15274 = true;
        return 0;
    }
}
