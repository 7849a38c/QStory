package p126;

import androidx.compose.animation.core.C0318;
import androidx.compose.foundation.text.selection.C0920;
import androidx.compose.runtime.InterfaceC1356;
import androidx.compose.runtime.composer.gapbuffer.C1235;
import androidx.compose.runtime.internal.C1241;
import androidx.compose.runtime.internal.C1251;
import kotlin.reflect.jvm.internal.impl.types.C4870;
import p070.AbstractC6896;

/* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7432 extends AbstractC6896 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C7432 f20139 = new C7432(0, 2, 1);

    @Override // p070.AbstractC6896
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo12155(C0920 c0920, InterfaceC1356 interfaceC1356, C1235 c1235, C1251 c1251, InterfaceC7426 interfaceC7426) {
        C1241 c1241 = (C1241) c0920.m1813(1);
        int i = c1241 != null ? c1241.f3596 : 0;
        C7437 c7437 = (C7437) c0920.m1813(0);
        if (i > 0) {
            C0318 c0318 = new C0318();
            c0318.f1071 = interfaceC1356;
            c0318.f1072 = i;
            interfaceC1356 = c0318;
        }
        c7437.m12633(interfaceC1356, c1235, c1251, interfaceC7426 != null ? new C4870(interfaceC7426, 14, c1235) : null);
    }
}
