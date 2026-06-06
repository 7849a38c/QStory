package kotlinx.coroutines;

import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: kotlinx.coroutines.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5437 extends C5459 implements InterfaceC5440 {
    public C5437(InterfaceC5451 interfaceC5451) {
        super(true);
        m10577(interfaceC5451);
    }

    /* JADX INFO: renamed from: 飘花落叶言子哲世楪苏兰, reason: contains not printable characters */
    public final boolean m10525(Throwable th) {
        return m10585(new C5429(th, false));
    }

    @Override // kotlinx.coroutines.InterfaceC5407
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public final Object mo10506() throws Throwable {
        Object objM10578 = m10578();
        if (objM10578 instanceof InterfaceC5469) {
            C5880.m11233("This job has not completed yet");
            return null;
        }
        if (objM10578 instanceof C5429) {
            throw ((C5429) objM10578).f15075;
        }
        return AbstractC5398.m10476(objM10578);
    }
}
