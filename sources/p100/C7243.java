package p100;

import androidx.compose.runtime.AbstractC1332;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4480;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import p079.AbstractC6985;

/* JADX INFO: renamed from: 飘花落叶言世苏子楪兰哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7243 extends AbstractC1332 implements InterfaceC7240 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final Object f19310;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ int f19311 = 1;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C4690 f19312;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7243(InterfaceC4480 interfaceC4480, AbstractC4881 abstractC4881, C4690 c4690) {
        super(abstractC4881);
        interfaceC4480.getClass();
        abstractC4881.getClass();
        this.f19310 = interfaceC4480;
        this.f19312 = c4690;
    }

    public final String toString() {
        int i = this.f19311;
        Object obj = this.f19310;
        switch (i) {
            case 0:
                return getType() + ": Ctx { " + ((AbstractC6985) obj) + " }";
            default:
                return "Cxt { " + ((InterfaceC4480) obj) + " }";
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子哲世苏兰楪, reason: contains not printable characters */
    public final C4690 m12447() {
        switch (this.f19311) {
        }
        return this.f19312;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7243(AbstractC6985 abstractC6985, AbstractC4881 abstractC4881, C4690 c4690) {
        super(abstractC4881);
        abstractC4881.getClass();
        this.f19310 = abstractC6985;
        this.f19312 = c4690;
    }
}
