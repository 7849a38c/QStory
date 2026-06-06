package p145;

import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.WindowExtensionsProvider;
import p033.AbstractC6321;
import p116.C7338;

/* JADX INFO: renamed from: 飘花落叶言子兰苏世哲楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7556 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ClassLoader f20473;

    public C7556(ClassLoader classLoader) {
        this.f20473 = classLoader;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final WindowExtensions m12749() {
        boolean z;
        ClassLoader classLoader = this.f20473;
        boolean z2 = true;
        try {
            try {
                classLoader.loadClass("androidx.window.extensions.WindowExtensionsProvider").getClass();
                z = true;
            } catch (Exception unused) {
                return null;
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused2) {
            z = false;
        }
        if (!z) {
            return null;
        }
        try {
            classLoader.loadClass("androidx.window.extensions.WindowExtensionsProvider").getClass();
        } catch (ClassNotFoundException | NoClassDefFoundError unused3) {
        }
        if (!AbstractC6321.m11835("WindowExtensionsProvider#getWindowExtensions is not valid", new C7338(this, 5))) {
            z2 = false;
        }
        if (z2) {
            return WindowExtensionsProvider.getWindowExtensions();
        }
        return null;
    }
}
