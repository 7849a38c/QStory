package kotlin.sequences;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: kotlin.sequences.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5119 implements InterfaceC5126 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AtomicReference f14655;

    public C5119(InterfaceC5126 interfaceC5126) {
        this.f14655 = new AtomicReference(interfaceC5126);
    }

    @Override // kotlin.sequences.InterfaceC5126
    public final Iterator iterator() {
        InterfaceC5126 interfaceC5126 = (InterfaceC5126) this.f14655.getAndSet(null);
        if (interfaceC5126 != null) {
            return interfaceC5126.iterator();
        }
        C5880.m11233("This sequence can be consumed only once.");
        return null;
    }
}
