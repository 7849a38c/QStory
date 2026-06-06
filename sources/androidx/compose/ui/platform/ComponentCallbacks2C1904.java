package androidx.compose.ui.platform;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.view.ViewTreeObserver;
import androidx.compose.runtime.AbstractC1347;
import p211.C7932;

/* JADX INFO: renamed from: androidx.compose.ui.platform.飘花落叶言子苏世哲楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C1904 implements ComponentCallbacks2, ViewTreeObserver.OnWindowFocusChangeListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ C1903 f5616;

    public ComponentCallbacks2C1904(C1903 c1903) {
        this.f5616 = c1903;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f5616.m3589(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        C1903 c1903 = this.f5616;
        c1903.f5593.f21972.clear();
        C7932 c7932 = c1903.f5611;
        synchronized (c7932) {
            c7932.f21971.m788();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        C1903 c1903 = this.f5616;
        c1903.f5593.f21972.clear();
        C7932 c7932 = c1903.f5611;
        synchronized (c7932) {
            c7932.f21971.m788();
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        ((AbstractC1347) this.f5616.f5600.f5365).setValue(Boolean.valueOf(z));
    }
}
