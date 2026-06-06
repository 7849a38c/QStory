package p178;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import androidx.collection.C0244;
import androidx.compose.foundation.text.contextmenu.internal.C0807;
import androidx.compose.ui.text.C2035;
import java.util.List;
import kotlin.C5175;
import p052.InterfaceC6554;
import p089.C7176;
import p121.C7381;
import p121.C7383;
import p121.C7386;
import p121.InterfaceC7388;
import p179.C7748;

/* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7747 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C7176 f21041 = new C7176(4);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C0807 f21040 = new C0807(2);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final void m13068(C7748 c7748, Context context, final boolean z, final String str, final long j) {
        if (C2035.m3742(j) || str.length() == 0) {
            return;
        }
        PackageManager packageManager = context.getPackageManager();
        final Context context2 = context;
        List list = (List) f21041.invoke(context2);
        if (list.isEmpty()) {
            return;
        }
        C0244 c0244 = c7748.f21043;
        C0244 c02442 = c7748.f21043;
        C7381 c7381 = C7381.f20028;
        c0244.m774(c7381);
        int size = list.size();
        int i = 0;
        while (i < size) {
            final ResolveInfo resolveInfo = (ResolveInfo) list.get(i);
            c02442.m774(new C7383(new C7386(i), resolveInfo.loadLabel(packageManager).toString(), 0, new InterfaceC6554() { // from class: 飘花落叶言子楪兰哲世苏.飘花落叶言子楪世苏兰哲
                @Override // p052.InterfaceC6554
                public final Object invoke(Object obj) {
                    AbstractC7747.f21040.invoke(context2, resolveInfo, Boolean.valueOf(z), str, new C2035(j));
                    ((InterfaceC7388) obj).close();
                    return C5175.f14739;
                }
            }));
            i++;
            context2 = context;
        }
        c02442.m774(c7381);
    }
}
