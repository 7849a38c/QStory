package p381;

import android.content.Context;
import p392.AbstractC9118;

/* JADX INFO: renamed from: 飘花落叶言苏楪世兰子哲.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8992 extends ClassLoader {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ClassLoader f25279 = AbstractC9118.f25492;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ClassLoader f25280;

    public C8992(ClassLoader classLoader) {
        this.f25280 = classLoader;
    }

    @Override // java.lang.ClassLoader
    public final Class loadClass(String str, boolean z) {
        ClassLoader classLoader = this.f25280;
        try {
            try {
                if (!str.startsWith("androidx.compose") && !str.startsWith("androidx.navigation") && !str.startsWith("androidx.activity")) {
                    return Context.class.getClassLoader().loadClass(str);
                }
                return classLoader.loadClass(str);
            } catch (ClassNotFoundException unused) {
                return classLoader.loadClass(str);
            }
        } catch (ClassNotFoundException unused2) {
            if (str.equals("androidx.lifecycle.LifecycleOwner") || str.equals("androidx.lifecycle.ReportFragment") || str.equals("androidx.lifecycle.ViewModelStoreOwner") || str.equals("androidx.savedstate.SavedStateRegistryOwner")) {
                return this.f25279.loadClass(str);
            }
            return classLoader.loadClass(str);
        }
    }
}
