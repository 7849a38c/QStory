package p038;

import android.widget.ImageView;
import com.bumptech.glide.AbstractC3056;
import p026.AbstractC6289;
import p032.AbstractC6314;
import p035.C6335;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6410 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Class clsM11833;
        try {
            clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540517005530779315L));
        } catch (Throwable unused) {
            clsM11833 = null;
        }
        if (clsM11833 != null) {
            m11797(clsM11833.getDeclaredMethod(AbstractC3056.m6668(-3540517314768424627L), ImageView.class), new C6335(4));
            m11798(clsM11833.getDeclaredMethod(AbstractC3056.m6668(-3540517271818751667L), Integer.TYPE), new C6335(5));
        }
    }
}
