package p104;

import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.types.C4912;
import kotlin.sequences.C5125;

/* JADX INFO: renamed from: 飘花落叶言世苏楪子兰哲.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7289 extends AbstractC7279 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final int f19421;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C4912 f19422;

    public C7289(int i, C4912 c4912) {
        this.f19422 = c4912;
        this.f19421 = i;
    }

    @Override // p104.AbstractC7279
    public final Object get(int i) {
        if (i == this.f19421) {
            return this.f19422;
        }
        return null;
    }

    @Override // p104.AbstractC7279, java.lang.Iterable
    public final Iterator iterator() {
        return new C5125(this, 2);
    }

    @Override // p104.AbstractC7279
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo12473(int i, C4912 c4912) {
        throw new IllegalStateException();
    }

    @Override // p104.AbstractC7279
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final int mo12474() {
        return 1;
    }
}
