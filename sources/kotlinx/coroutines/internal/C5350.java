package kotlinx.coroutines.internal;

import kotlin.coroutines.InterfaceC4359;
import kotlinx.coroutines.InterfaceC5400;

/* JADX INFO: renamed from: kotlinx.coroutines.internal.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C5350 implements InterfaceC5400 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC4359 f14921;

    public C5350(InterfaceC4359 interfaceC4359) {
        this.f14921 = interfaceC4359;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f14921 + ')';
    }

    @Override // kotlinx.coroutines.InterfaceC5400
    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪 */
    public final InterfaceC4359 mo2420() {
        return this.f14921;
    }
}
