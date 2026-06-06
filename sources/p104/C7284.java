package p104;

import androidx.activity.AbstractC0053;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.C4564;

/* JADX INFO: renamed from: 飘花落叶言世苏楪子兰哲.飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7284 extends AbstractC7286 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f19395;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ int f19396 = 1;

    /* JADX WARN: Illegal instructions before constructor call */
    public C7284(int i) {
        StringBuilder sbM148 = AbstractC0053.m148(i, "must have at least ", " value parameter");
        sbM148.append(i > 1 ? "s" : "");
        super(sbM148.toString(), 1);
        this.f19395 = i;
    }

    @Override // p104.InterfaceC7276
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final boolean mo12471(C4564 c4564) {
        int i = this.f19396;
        int i2 = this.f19395;
        switch (i) {
            case 0:
                if (c4564.mo9045().size() >= i2) {
                }
                break;
            default:
                if (c4564.mo9045().size() == i2) {
                }
                break;
        }
        return true;
    }

    public C7284() {
        super("must have exactly 2 value parameters", 1);
        this.f19395 = 2;
    }
}
