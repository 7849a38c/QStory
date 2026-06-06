package androidx.lifecycle;

import kotlin.reflect.InterfaceC5092;
import p053.AbstractC6557;
import p160.C7630;

/* JADX INFO: renamed from: androidx.lifecycle.飘花落叶言子苏哲兰楪世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2427 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    default AbstractC2425 mo4511(Class cls, C7630 c7630) {
        return mo4347(cls);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    default AbstractC2425 mo4507(InterfaceC5092 interfaceC5092, C7630 c7630) {
        interfaceC5092.getClass();
        return mo4511(AbstractC6557.m12030(interfaceC5092), c7630);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    default AbstractC2425 mo4347(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
