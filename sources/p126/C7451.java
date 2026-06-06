package p126;

import androidx.compose.foundation.text.selection.C0920;
import androidx.compose.runtime.InterfaceC1356;
import androidx.compose.runtime.composer.gapbuffer.C1235;
import androidx.compose.runtime.internal.C1241;
import androidx.compose.runtime.internal.C1251;
import java.util.List;
import p070.AbstractC6896;

/* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7451 extends AbstractC6896 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C7451 f20174 = new C7451(0, 2, 1);

    @Override // p070.AbstractC6896
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo12155(C0920 c0920, InterfaceC1356 interfaceC1356, C1235 c1235, C1251 c1251, InterfaceC7426 interfaceC7426) {
        int i = ((C1241) c0920.m1813(0)).f3596;
        List list = (List) c0920.m1813(1);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            int i3 = i + i2;
            interfaceC1356.mo942(i3, obj);
            interfaceC1356.mo949(i3, obj);
        }
    }
}
