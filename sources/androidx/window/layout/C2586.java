package androidx.window.layout;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import p033.AbstractC6321;
import p077.C6967;
import p116.C7338;
import p145.C7556;
import p147.AbstractC7558;

/* JADX INFO: renamed from: androidx.window.layout.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2586 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7556 f7756;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6967 f7757;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ClassLoader f7758;

    public C2586(ClassLoader classLoader, C6967 c6967) {
        this.f7758 = classLoader;
        this.f7757 = c6967;
        this.f7756 = new C7556(classLoader);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final boolean m5064(C2586 c2586) throws NoSuchMethodException, ClassNotFoundException {
        Class<?> clsLoadClass = c2586.f7758.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
        clsLoadClass.getClass();
        Method method = clsLoadClass.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
        Method method2 = clsLoadClass.getMethod("removeWindowLayoutInfoListener", Consumer.class);
        method.getClass();
        if (!Modifier.isPublic(method.getModifiers())) {
            return false;
        }
        method2.getClass();
        return Modifier.isPublic(method2.getModifiers());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean m5065() {
        if (!m5066()) {
            return false;
        }
        StringBuilder sb = new StringBuilder("WindowLayoutComponent#addWindowLayoutInfoListener(");
        sb.append(Context.class.getName());
        sb.append(", androidx.window.extensions.core.util.function.Consumer) is not valid");
        return AbstractC6321.m11835(sb.toString(), new C2587(this, 6));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean m5066() {
        return AbstractC6321.m11835("WindowLayoutComponent#addWindowLayoutInfoListener(" + Activity.class.getName() + ", java.util.function.Consumer) is not valid", new C2587(this, 5));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final WindowLayoutComponent m5067() {
        int iM12750;
        C7556 c7556 = this.f7756;
        c7556.getClass();
        boolean zM5065 = false;
        zM5065 = false;
        zM5065 = false;
        zM5065 = false;
        zM5065 = false;
        zM5065 = false;
        zM5065 = false;
        zM5065 = false;
        zM5065 = false;
        try {
            c7556.f20473.loadClass("androidx.window.extensions.WindowExtensionsProvider").getClass();
            if (AbstractC6321.m11835("WindowExtensionsProvider#getWindowExtensions is not valid", new C7338(c7556, 5)) && AbstractC6321.m11835("WindowExtensions#getWindowLayoutComponent is not valid", new C2587(this, zM5065 ? 1 : 0)) && AbstractC6321.m11835("FoldingFeature class is not valid", new C2587(this, 1)) && (iM12750 = AbstractC7558.m12750()) >= 1) {
                if (iM12750 == 1) {
                    zM5065 = m5066();
                } else if (iM12750 < 5) {
                    zM5065 = m5065();
                } else if (m5065() && AbstractC6321.m11835("DisplayFoldFeature is not valid", new C2587(this, 3)) && AbstractC6321.m11835("SupportedWindowFeatures is not valid", new C2587(this, 2)) && AbstractC6321.m11835("WindowLayoutComponent#getSupportedWindowFeatures is not valid", new C2587(this, 4))) {
                    zM5065 = true;
                }
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        if (!zM5065) {
            return null;
        }
        try {
            return WindowExtensionsProvider.getWindowExtensions().getWindowLayoutComponent();
        } catch (UnsupportedOperationException unused2) {
            return null;
        }
    }
}
