package p183;

import java.util.HashMap;

/* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7762 extends C7757 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final HashMap f21066 = new HashMap();

    @Override // p183.C7757
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo13074(Object obj) {
        Object objMo13074 = super.mo13074(obj);
        this.f21066.remove(obj);
        return objMo13074;
    }

    @Override // p183.C7757
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final C7760 mo13075(Object obj) {
        return (C7760) this.f21066.get(obj);
    }
}
