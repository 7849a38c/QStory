package p177;

import androidx.compose.foundation.C1060;
import androidx.compose.runtime.C1324;
import androidx.compose.runtime.C1389;
import androidx.compose.runtime.InterfaceC1373;
import androidx.compose.runtime.internal.C1242;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.C2125;
import kotlin.C5175;
import kotlin.text.AbstractC5143;
import p052.InterfaceC6539;
import p052.InterfaceC6547;
import p052.InterfaceC6550;
import p176.AbstractC7736;

/* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7739 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final SnapshotStateList f21015 = new SnapshotStateList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m13062(final C7739 c7739, final InterfaceC6550 interfaceC6550, final C1242 c1242, final InterfaceC6539 interfaceC6539, int i) {
        if ((i & 8) != 0) {
            c1242 = null;
        }
        c7739.f21015.add(new C1242(-1789283891, true, new InterfaceC6547() { // from class: 飘花落叶言子楪兰世苏哲.飘花落叶言子楪世哲兰苏
            @Override // p052.InterfaceC6547
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                C7741 c7741 = (C7741) obj;
                InterfaceC1373 interfaceC1373 = (InterfaceC1373) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((C1324) interfaceC1373).m2350(c7741) ? 4 : 2;
                }
                C1324 c1324 = (C1324) interfaceC1373;
                if (c1324.m2333(iIntValue & 1, (iIntValue & 19) != 18)) {
                    String str = (String) interfaceC6550.invoke(c1324, 0);
                    if (AbstractC5143.m10164(str)) {
                        AbstractC7736.m13054("Label must not be blank");
                    }
                    c7739.getClass();
                    AbstractC7742.f21026.invoke(C2125.f6275, str, Boolean.TRUE, c7741, c1242, interfaceC6539, c1324, Integer.valueOf((iIntValue << 9) & 7168));
                } else {
                    c1324.m2329();
                }
                return C5175.f14739;
            }
        }));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13063(C7741 c7741, InterfaceC1373 interfaceC1373, int i) {
        C1324 c1324 = (C1324) interfaceC1373;
        c1324.m2381(-798501095);
        int i2 = (c1324.m2350(c7741) ? 4 : 2) | i | (c1324.m2350(this) ? 32 : 16);
        if (c1324.m2333(i2 & 1, (i2 & 19) != 18)) {
            SnapshotStateList snapshotStateList = this.f21015;
            int size = snapshotStateList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((InterfaceC6547) snapshotStateList.get(i3)).invoke(c7741, c1324, Integer.valueOf(i2 & 14));
            }
        } else {
            c1324.m2329();
        }
        C1389 c1389M2365 = c1324.m2365();
        if (c1389M2365 != null) {
            c1389M2365.f4033 = new C1060(i, 11, this, c7741);
        }
    }
}
