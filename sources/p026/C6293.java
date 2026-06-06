package p026;

import android.util.Log;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.util.ArrayList;
import p010.AbstractC6154;

/* JADX INFO: renamed from: 飘花落叶言世哲兰苏楪子.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6293 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ AbstractC6292 f17378;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public ArrayList f17379;

    public C6293(AbstractC6292 abstractC6292) {
        this.f17378 = abstractC6292;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m11799(Throwable th) {
        if (this.f17379 == null) {
            this.f17379 = new ArrayList();
        }
        this.f17379.add(th);
        AbstractC6292 abstractC6292 = this.f17378;
        String strSubstring = abstractC6292.getItemPath().substring(abstractC6292.getItemPath().lastIndexOf(AbstractC3056.m6668(-3540499374690029235L)) + 1);
        Log.e(AbstractC3056.m6668(-3540438605197758131L), strSubstring, th);
        String str = AbstractC6154.f16778;
        AbstractC6154.m11574(strSubstring, th.toString(), th, true);
        XposedBridge.log(th);
    }
}
