package p167;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import androidx.activity.AbstractC0053;
import androidx.collection.C0276;
import androidx.compose.material.ripple.RunnableC1107;
import bsh.C2632;
import com.google.android.flexbox.C3079;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p053.AbstractC6557;
import p075.C6954;
import p153.AbstractC7595;
import p153.C7594;
import p153.C7597;
import p251.AbstractC8170;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰楪世.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7701 implements InterfaceC7704 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public Handler f20905;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final Object f20906 = new Object();

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public AbstractC8170 f20907;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public ThreadPoolExecutor f20908;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public ThreadPoolExecutor f20909;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C7594 f20910;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C6954 f20911;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Context f20912;

    public C7701(Context context, C7594 c7594) {
        AbstractC6557.m12037(context, "Context cannot be null");
        this.f20912 = context.getApplicationContext();
        this.f20910 = c7594;
        this.f20911 = C7693.f20885;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7597 m12962() {
        try {
            C6954 c6954 = this.f20911;
            Context context = this.f20912;
            C7594 c7594 = this.f20910;
            c6954.getClass();
            ArrayList arrayList = new ArrayList(1);
            Object obj = new Object[]{c7594}[0];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
            C3079 c3079M12785 = AbstractC7595.m12785(context, Collections.unmodifiableList(arrayList));
            int i = c3079M12785.f9898;
            if (i != 0) {
                C2632.m5294(AbstractC0053.m161(i, "fetchFonts failed (", ")"));
                return null;
            }
            C7597[] c7597Arr = (C7597[]) c3079M12785.f9897.get(0);
            if (c7597Arr != null && c7597Arr.length != 0) {
                return c7597Arr[0];
            }
            C2632.m5294("fetchFonts failed (empty result)");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            C0276.m847("provider not found", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m12963() {
        synchronized (this.f20906) {
            try {
                this.f20907 = null;
                Handler handler = this.f20905;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f20905 = null;
                ThreadPoolExecutor threadPoolExecutor = this.f20909;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f20908 = null;
                this.f20909 = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p167.InterfaceC7704
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void mo12964(AbstractC8170 abstractC8170) {
        synchronized (this.f20906) {
            this.f20907 = abstractC8170;
        }
        synchronized (this.f20906) {
            try {
                if (this.f20907 == null) {
                    return;
                }
                if (this.f20908 == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadFactoryC7691("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f20909 = threadPoolExecutor;
                    this.f20908 = threadPoolExecutor;
                }
                this.f20908.execute(new RunnableC1107(this, 23));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
