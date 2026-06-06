package p056;

import io.ktor.util.C4210;
import kotlin.collections.AbstractC4346;
import kotlin.text.AbstractC5143;
import kotlinx.serialization.json.JsonDecodingException;
import p088.AbstractC7144;
import p088.AbstractC7164;
import p088.AbstractC7172;
import p088.InterfaceC7165;
import p088.InterfaceC7174;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p091.C7186;
import p091.C7191;
import p091.C7194;
import p091.InterfaceC7187;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪苏兰哲世子, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6831 implements InterfaceC7180 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7186 f18280;

    public C6831() {
        InterfaceC7187[] interfaceC7187Arr = new InterfaceC7187[0];
        if (AbstractC5143.m10164("RequestId")) {
            C5880.m11230("Blank serial names are prohibited");
            throw null;
        }
        C7191 c7191 = new C7191("RequestId");
        this.f18280 = new C7186("RequestId", C7194.f19212, c7191.f19205.size(), AbstractC4346.m8850(interfaceC7187Arr), c7191);
    }

    @Override // p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        Long lValueOf;
        InterfaceC7174 interfaceC7174 = interfaceC7183 instanceof InterfaceC7174 ? (InterfaceC7174) interfaceC7183 : null;
        if (interfaceC7174 == null) {
            C5880.m11233("Can only deserialize JSON");
            return null;
        }
        AbstractC7172 abstractC7172Mo10655 = interfaceC7174.mo10655();
        if (!(abstractC7172Mo10655 instanceof AbstractC7144)) {
            C5880.m11233("Invalid RequestId format");
            return null;
        }
        AbstractC7144 abstractC7144 = (AbstractC7144) abstractC7172Mo10655;
        if (abstractC7144.mo12396()) {
            return new C6829(abstractC7144.mo12397());
        }
        try {
            lValueOf = Long.valueOf(AbstractC7164.m12408(abstractC7144));
        } catch (JsonDecodingException unused) {
            lValueOf = null;
        }
        if (lValueOf == null) {
            C5880.m11233("Invalid RequestId type");
            return null;
        }
        try {
            return new C6833(AbstractC7164.m12408(abstractC7144));
        } catch (JsonDecodingException e) {
            throw new NumberFormatException(e.getMessage());
        }
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return this.f18280;
    }

    @Override // p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        InterfaceC6832 interfaceC6832 = (InterfaceC6832) obj;
        interfaceC6832.getClass();
        InterfaceC7165 interfaceC7165 = interfaceC7182 instanceof InterfaceC7165 ? (InterfaceC7165) interfaceC7182 : null;
        if (interfaceC7165 == null) {
            C5880.m11233("Can only serialize JSON");
            return;
        }
        if (interfaceC6832 instanceof C6829) {
            interfaceC7165.mo6813(((C6829) interfaceC6832).f18279);
        } else if (interfaceC6832 instanceof C6833) {
            interfaceC7165.mo6817(((C6833) interfaceC6832).f18281);
        } else {
            C4210.m8621();
        }
    }
}
