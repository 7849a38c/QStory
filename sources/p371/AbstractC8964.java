package p371;

import java.io.StringWriter;

/* JADX INFO: renamed from: 飘花落叶言苏子哲兰世楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8964 extends AbstractC8965 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public abstract boolean mo14544(int i, StringWriter stringWriter);

    @Override // p371.AbstractC8965
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final int mo11002(CharSequence charSequence, int i, StringWriter stringWriter) {
        return mo14544(Character.codePointAt(charSequence, i), stringWriter) ? 1 : 0;
    }
}
