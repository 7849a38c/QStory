package p020;

import p005.C6096;
import p005.C6098;
import p005.C6113;
import p005.C6119;
import p005.InterfaceC6109;
import p017.AbstractC6230;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰苏子哲楪.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6244 implements InterfaceC6109 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public boolean f17203;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C6249 f17204;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C6119 f17205;

    public C6244(C6249 c6249) {
        this.f17204 = c6249;
        this.f17205 = new C6119(((C6113) c6249.f17221.f318).f16697.mo10877());
    }

    @Override // p005.InterfaceC6109, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f17203) {
            return;
        }
        this.f17203 = true;
        C6119 c6119 = this.f17205;
        C6096 c6096 = c6119.f16703;
        c6119.f16703 = C6096.f16652;
        c6096.mo11461();
        c6096.mo11460();
        this.f17204.f17220 = 3;
    }

    @Override // p005.InterfaceC6109, java.io.Flushable
    public final void flush() {
        if (this.f17203) {
            return;
        }
        ((C6113) this.f17204.f17221.f318).flush();
    }

    @Override // p005.InterfaceC6109
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲 */
    public final void mo10876(C6098 c6098, long j) {
        if (this.f17203) {
            C5880.m11233("closed");
        } else {
            AbstractC6230.m11691(c6098.f16656, 0L, j);
            ((C6113) this.f17204.f17221.f318).mo10876(c6098, j);
        }
    }

    @Override // p005.InterfaceC6109
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final C6096 mo10877() {
        return this.f17205;
    }
}
