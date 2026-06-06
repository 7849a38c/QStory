package kotlin.reflect.jvm.internal.impl.km;

import androidx.activity.AbstractC0053;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.km.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4555 extends AbstractC4547 {
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('(');
        if (this instanceof C4554) {
            string = "\"" + ((Object) ((C4554) this).f13303) + '\"';
        } else {
            string = mo9144().toString();
        }
        return AbstractC0053.m155(sb, string, ')');
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public abstract Object mo9144();
}
