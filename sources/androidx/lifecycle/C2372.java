package androidx.lifecycle;

import java.util.ArrayDeque;
import kotlin.coroutines.InterfaceC4359;
import kotlinx.coroutines.AbstractC5394;
import kotlinx.coroutines.AbstractC5431;
import kotlinx.coroutines.internal.AbstractC5364;
import p093.C7197;
import p095.C7203;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: androidx.lifecycle.飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2372 extends AbstractC5431 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C2411 f6996 = new C2411(0);

    @Override // kotlinx.coroutines.AbstractC5431
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final void mo3448(InterfaceC4359 interfaceC4359, final Runnable runnable) {
        interfaceC4359.getClass();
        runnable.getClass();
        final C2411 c2411 = this.f6996;
        c2411.getClass();
        C7203 c7203 = AbstractC5394.f15030;
        C7197 c7197 = AbstractC5364.f14960.f19217;
        if (c7197.mo4481(interfaceC4359) || c2411.f7048 || !c2411.f7050) {
            c7197.mo3448(interfaceC4359, new Runnable() { // from class: androidx.lifecycle.飘花落叶言子楪苏哲兰世
                @Override // java.lang.Runnable
                public final void run() {
                    C2411 c24112 = c2411;
                    if (((ArrayDeque) c24112.f7047).offer(runnable)) {
                        c24112.m4505();
                    } else {
                        C5880.m11233("cannot enqueue any more runnables");
                    }
                }
            });
        } else if (((ArrayDeque) c2411.f7047).offer(runnable)) {
            c2411.m4505();
        } else {
            C5880.m11233("cannot enqueue any more runnables");
        }
    }

    @Override // kotlinx.coroutines.AbstractC5431
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final boolean mo4481(InterfaceC4359 interfaceC4359) {
        interfaceC4359.getClass();
        C7203 c7203 = AbstractC5394.f15030;
        if (AbstractC5364.f14960.f19217.mo4481(interfaceC4359)) {
            return true;
        }
        C2411 c2411 = this.f6996;
        return !(c2411.f7048 || !c2411.f7050);
    }
}
