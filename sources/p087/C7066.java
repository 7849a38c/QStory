package p087;

import java.util.Map;
import kotlin.Pair;
import kotlin.collections.AbstractC4346;
import kotlin.reflect.jvm.internal.AbstractC5061;
import kotlin.text.AbstractC5143;
import p089.InterfaceC7180;
import p091.C7186;
import p091.C7191;
import p091.C7194;
import p091.InterfaceC7187;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7066 extends AbstractC7069 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C7186 f18976;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final /* synthetic */ int f18977;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7066(InterfaceC7180 interfaceC7180, InterfaceC7180 interfaceC71802, int i) {
        super(interfaceC7180, interfaceC71802);
        this.f18977 = i;
        int i2 = 0;
        interfaceC7180.getClass();
        interfaceC71802.getClass();
        switch (i) {
            case 1:
                super(interfaceC7180, interfaceC71802);
                InterfaceC7187[] interfaceC7187Arr = new InterfaceC7187[0];
                if (AbstractC5143.m10164("kotlin.Pair")) {
                    C5880.m11230("Blank serial names are prohibited");
                    throw null;
                }
                C7191 c7191 = new C7191("kotlin.Pair");
                C7191.m12411(c7191, "first", interfaceC7180.getDescriptor());
                C7191.m12411(c7191, "second", interfaceC71802.getDescriptor());
                this.f18976 = new C7186("kotlin.Pair", C7194.f19212, c7191.f19205.size(), AbstractC4346.m8850(interfaceC7187Arr), c7191);
                return;
            default:
                this.f18976 = AbstractC5061.m10033("kotlin.collections.Map.Entry", C7194.f19214, new InterfaceC7187[0], new C7064(interfaceC7180, i2, interfaceC71802));
                return;
        }
    }

    @Override // p087.AbstractC7069, p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        switch (this.f18977) {
        }
        return this.f18976;
    }

    @Override // p087.AbstractC7069
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Object mo12360(Object obj, Object obj2) {
        switch (this.f18977) {
            case 0:
                return new C7063(obj, obj2);
            default:
                return new Pair(obj, obj2);
        }
    }

    @Override // p087.AbstractC7069
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object mo12361(Object obj) {
        switch (this.f18977) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return entry.getValue();
            default:
                Pair pair = (Pair) obj;
                pair.getClass();
                return pair.getSecond();
        }
    }

    @Override // p087.AbstractC7069
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object mo12362(Object obj) {
        switch (this.f18977) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return entry.getKey();
            default:
                Pair pair = (Pair) obj;
                pair.getClass();
                return pair.getFirst();
        }
    }
}
