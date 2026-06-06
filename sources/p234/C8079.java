package p234;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.bumptech.glide.C3061;
import com.bumptech.glide.C3068;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.bumptech.glide.ComponentCallbacks2C3063;
import com.bumptech.glide.load.engine.C3012;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC2978;
import com.bumptech.glide.request.C3048;
import java.util.ArrayList;
import p221.C7971;
import p222.AbstractC7984;
import p226.C7999;
import p285.C8383;
import p285.C8385;
import p285.C8386;
import p286.InterfaceC8395;

/* JADX INFO: renamed from: 飘花落叶言楪世苏哲兰子.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8079 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public boolean f22292;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final InterfaceC2978 f22293;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final ComponentCallbacks2C3063 f22294;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ArrayList f22295;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Handler f22296;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8383 f22297;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public int f22298;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public C8074 f22299;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public int f22300;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public int f22301;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public C3061 f22302;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public boolean f22303;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public C8074 f22304;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public Bitmap f22305;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public C8074 f22306;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public boolean f22307;

    public C8079(ComponentCallbacks2C3057 componentCallbacks2C3057, C8383 c8383, int i, int i2, Bitmap bitmap) {
        InterfaceC2978 interfaceC2978 = componentCallbacks2C3057.f9765;
        C3068 c3068 = componentCallbacks2C3057.f9764;
        ComponentCallbacks2C3063 componentCallbacks2C3063M6720 = ComponentCallbacks2C3057.m6720(c3068.getBaseContext());
        C3061 c3061M6739 = ComponentCallbacks2C3057.m6720(c3068.getBaseContext()).m6755(Bitmap.class).mo6559(ComponentCallbacks2C3063.f9783).mo6559(((C3048) ((C3048) ((C3048) new C3048().m6556(C3012.f9580)).m6551()).m6564()).m6566(i, i2));
        this.f22295 = new ArrayList();
        this.f22294 = componentCallbacks2C3063M6720;
        Handler handler = new Handler(Looper.getMainLooper(), new C8073(this, 0));
        this.f22293 = interfaceC2978;
        this.f22296 = handler;
        this.f22302 = c3061M6739;
        this.f22297 = c8383;
        m13522(C7999.f22106, bitmap);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m13522(InterfaceC8395 interfaceC8395, Bitmap bitmap) {
        AbstractC7984.m13429(interfaceC8395, "Argument must not be null");
        AbstractC7984.m13429(bitmap, "Argument must not be null");
        this.f22305 = bitmap;
        this.f22302 = this.f22302.mo6559(new C3048().m6552(interfaceC8395, true));
        this.f22298 = AbstractC7984.m13428(bitmap);
        this.f22300 = bitmap.getWidth();
        this.f22301 = bitmap.getHeight();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m13523(C8074 c8074) {
        this.f22303 = false;
        boolean z = this.f22307;
        Handler handler = this.f22296;
        if (z) {
            handler.obtainMessage(2, c8074).sendToTarget();
            return;
        }
        if (!this.f22292) {
            this.f22299 = c8074;
            return;
        }
        if (c8074.f22271 != null) {
            Bitmap bitmap = this.f22305;
            if (bitmap != null) {
                this.f22293.mo6397(bitmap);
                this.f22305 = null;
            }
            C8074 c80742 = this.f22306;
            this.f22306 = c8074;
            ArrayList arrayList = this.f22295;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                C8077 c8077 = (C8077) arrayList.get(size);
                Object callback = c8077.getCallback();
                while (callback instanceof Drawable) {
                    callback = ((Drawable) callback).getCallback();
                }
                if (callback == null) {
                    c8077.stop();
                    c8077.invalidateSelf();
                } else {
                    c8077.invalidateSelf();
                    C8074 c80743 = ((C8079) c8077.f22284.f20286).f22306;
                    if ((c80743 != null ? c80743.f22268 : -1) == r5.f22297.f23239.f23249 - 1) {
                        c8077.f22280++;
                    }
                    int i = c8077.f22281;
                    if (i != -1 && c8077.f22280 >= i) {
                        c8077.stop();
                    }
                }
            }
            if (c80742 != null) {
                handler.obtainMessage(2, c80742).sendToTarget();
            }
        }
        m13524();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13524() {
        int i;
        if (!this.f22292 || this.f22303) {
            return;
        }
        C8074 c8074 = this.f22299;
        if (c8074 != null) {
            this.f22299 = null;
            m13523(c8074);
            return;
        }
        this.f22303 = true;
        C8383 c8383 = this.f22297;
        C8385 c8385 = c8383.f23239;
        int i2 = c8385.f23249;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) ((i2 <= 0 || (i = c8383.f23238) < 0) ? 0 : (i < 0 || i >= i2) ? -1 : ((C8386) c8385.f23247.get(i)).f23266));
        int i3 = (c8383.f23238 + 1) % c8383.f23239.f23249;
        c8383.f23238 = i3;
        this.f22304 = new C8074(this.f22296, i3, jUptimeMillis);
        C3061 c3061M6741 = this.f22302.mo6559((C3048) new C3048().m6560(new C7971(Double.valueOf(Math.random())))).m6741(c8383);
        c3061M6741.m6743(this.f22304, c3061M6741);
    }

    public void setOnEveryFrameReadyListener(InterfaceC8080 interfaceC8080) {
    }
}
