package p020;

import p005.C6096;
import p005.C6098;
import p005.C6113;
import p005.C6119;
import p005.InterfaceC6109;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰苏子哲楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6247 implements InterfaceC6109 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public boolean f17211;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C6249 f17212;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C6119 f17213;

    public C6247(C6249 c6249) {
        this.f17212 = c6249;
        this.f17213 = new C6119(((C6113) c6249.f17221.f318).f16697.mo10877());
    }

    @Override // p005.InterfaceC6109, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f17211) {
            return;
        }
        this.f17211 = true;
        ((C6113) this.f17212.f17221.f318).mo11477("0\r\n\r\n");
        C6119 c6119 = this.f17213;
        C6096 c6096 = c6119.f16703;
        c6119.f16703 = C6096.f16652;
        c6096.mo11461();
        c6096.mo11460();
        this.f17212.f17220 = 3;
    }

    @Override // p005.InterfaceC6109, java.io.Flushable
    public final synchronized void flush() {
        if (this.f17211) {
            return;
        }
        ((C6113) this.f17212.f17221.f318).flush();
    }

    @Override // p005.InterfaceC6109
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲 */
    public final void mo10876(C6098 c6098, long j) {
        if (this.f17211) {
            C5880.m11233("closed");
            return;
        }
        if (j == 0) {
            return;
        }
        C6113 c6113 = (C6113) this.f17212.f17221.f318;
        if (c6113.f16696) {
            C5880.m11233("closed");
            return;
        }
        c6113.f16695.m11466(j);
        c6113.m11515();
        c6113.mo11477("\r\n");
        c6113.mo10876(c6098, j);
        c6113.mo11477("\r\n");
    }

    @Override // p005.InterfaceC6109
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final C6096 mo10877() {
        return this.f17213;
    }
}
