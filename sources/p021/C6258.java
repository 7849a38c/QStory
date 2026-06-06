package p021;

import kotlin.text.Regex;
import p005.C6105;
import p005.InterfaceC6116;
import p015.AbstractC6198;
import p015.C6214;
import p253.AbstractC8186;

/* JADX INFO: renamed from: 飘花落叶言世兰苏子楪哲.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6258 extends AbstractC6198 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final C6105 f17237;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final long f17238;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final String f17239;

    public C6258(String str, long j, C6105 c6105) {
        this.f17239 = str;
        this.f17238 = j;
        this.f17237 = c6105;
    }

    @Override // p015.AbstractC6198
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final C6214 mo11107() {
        String str = this.f17239;
        if (str != null) {
            Regex regex = C6214.f17097;
            try {
                return AbstractC8186.m13678(str);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    @Override // p015.AbstractC6198
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final long mo11108() {
        return this.f17238;
    }

    @Override // p015.AbstractC6198
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final InterfaceC6116 mo11109() {
        return this.f17237;
    }
}
