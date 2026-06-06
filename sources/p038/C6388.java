package p038;

import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import p026.AbstractC6289;
import p035.C6335;
import p053.AbstractC6557;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6388 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        m11798(XposedHelpers.findMethodBestMatch(classLoader.loadClass(AbstractC3056.m6668(-3540522262570749619L)), AbstractC3056.m6668(-3540522069297221299L), new Class[]{Boolean.TYPE}), new C6335(14));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540524032097275571L).concat(AbstractC3056.m6668(AbstractC6557.m12012() ? -3540523941902962355L : -3540523924723093171L));
    }
}
