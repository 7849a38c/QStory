package p126;

import androidx.collection.C0236;
import androidx.compose.foundation.text.selection.C0920;
import androidx.compose.runtime.C1389;
import androidx.compose.runtime.InterfaceC1356;
import androidx.compose.runtime.collection.C1224;
import androidx.compose.runtime.composer.gapbuffer.C1235;
import androidx.compose.runtime.internal.C1250;
import androidx.compose.runtime.internal.C1251;
import java.util.ArrayList;
import p070.AbstractC6896;

/* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7448 extends AbstractC6896 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C7448 f20171 = new C7448(0, 1, 1);

    @Override // p070.AbstractC6896
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo12155(C0920 c0920, InterfaceC1356 interfaceC1356, C1235 c1235, C1251 c1251, InterfaceC7426 interfaceC7426) {
        C1224 c1224;
        C1389 c1389 = (C1389) c0920.m1813(0);
        C0236 c0236 = (C0236) c1251.f3635;
        if (c0236 == null || ((C1250) c0236.m756(c1389)) == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) c1251.f3636;
        if (arrayList != null && (c1224 = (C1224) arrayList.remove(arrayList.size() - 1)) != null) {
            c1251.f3628 = c1224;
        }
        c0236.m757(c1389);
    }
}
