package p193;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.LocaleList;
import android.os.Looper;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.C0107;
import androidx.core.util.C2184;
import androidx.core.util.InterfaceC2186;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3061;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.bumptech.glide.load.engine.InterfaceC2988;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC2978;
import com.bumptech.glide.load.resource.bitmap.C3025;
import com.davemorrissey.labs.subscaleview.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import p075.C6957;
import p194.C7827;
import p194.C7828;
import p218.InterfaceC7967;
import p218.InterfaceC7968;
import p233.C8070;
import p233.InterfaceC8072;
import p234.C8077;
import p283.C8375;
import p286.C8393;
import p343.C8828;
import p356.C8904;

/* JADX INFO: renamed from: 飘花落叶言子苏世兰楪哲.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7823 implements InterfaceC2186, InterfaceC8072 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Object f21367;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public Object f21368;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public Object f21369;

    public C7823(int i) {
        switch (i) {
            case 1:
                this.f21368 = new C6957(9);
                break;
            case 7:
                this.f21369 = new C8904();
                this.f21368 = new Handler(Looper.getMainLooper());
                break;
            default:
                this.f21369 = new WeakHashMap();
                this.f21367 = new WeakHashMap();
                this.f21368 = new WeakHashMap();
                break;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static C7823 m13148(C7823 c7823, C8375 c8375, C8375 c83752) {
        if (c7823 == null) {
            return null;
        }
        C8375 c83753 = (C8375) c7823.f21369;
        C7823 c7823M13148 = m13148((C7823) c7823.f21368, c8375, c83752);
        c7823.f21368 = c7823M13148;
        int i = c83753.f23168;
        C8375 c83754 = (C8375) c7823.f21367;
        int i2 = c83754.f23168;
        int i3 = c8375.f23168;
        int i4 = c83752 == null ? Integer.MAX_VALUE : c83752.f23168;
        if (i3 >= i2 || i4 <= i) {
            return c7823;
        }
        if (i3 <= i) {
            return i4 >= i2 ? c7823M13148 : new C7823(c7823, c83752, c83754);
        }
        if (i4 >= i2) {
            return new C7823(c7823, c83753, c8375);
        }
        c7823.f21368 = new C7823(c7823, c83752, c83754);
        return new C7823(c7823, c83753, c8375);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static void m13149(ImageView imageView, ProgressBar progressBar, String str) {
        progressBar.setVisibility(0);
        ((C3061) ((C3061) ComponentCallbacks2C3057.m6719(imageView).m6751(str).m6565(R.drawable.ic_sticker_default)).m6555(R.drawable.ic_sticker_default)).m6742(new C8828(progressBar)).m6744(imageView);
    }

    @Override // androidx.core.util.InterfaceC2186
    public Object acquire() {
        Object objAcquire = ((C2184) this.f21368).acquire();
        if (objAcquire == null) {
            objAcquire = ((InterfaceC7968) this.f21369).create();
            if (Log.isLoggable("FactoryPools", 2)) {
                Log.v("FactoryPools", "Created new " + objAcquire.getClass());
            }
        }
        if (objAcquire instanceof InterfaceC7967) {
            ((InterfaceC7967) objAcquire).mo6415().f22046 = false;
        }
        return objAcquire;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public void m13150(TextView textView, Button button) {
        int i;
        LinkedHashMap linkedHashMap = ((C8904) this.f21369).f25089;
        if (linkedHashMap.isEmpty()) {
            i = 0;
        } else {
            Iterator it = linkedHashMap.entrySet().iterator();
            i = 0;
            while (it.hasNext()) {
                if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                    i++;
                }
            }
        }
        textView.setText(AbstractC3056.m6668(-3540764795078987443L) + i);
        button.setText(AbstractC3056.m6668(-3540768012009492147L) + i + ')');
        button.setEnabled(i > 0);
        button.setAlpha(i > 0 ? 1.0f : 0.5f);
    }

    @Override // p233.InterfaceC8072
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public InterfaceC2988 mo339(InterfaceC2988 interfaceC2988, C8393 c8393) {
        Drawable drawable = (Drawable) interfaceC2988.get();
        if (drawable instanceof BitmapDrawable) {
            return ((C0107) this.f21367).mo339(C3025.m6476(((BitmapDrawable) drawable).getBitmap(), (InterfaceC2978) this.f21369), c8393);
        }
        if (drawable instanceof C8077) {
            return ((C8070) this.f21368).mo339(interfaceC2988, c8393);
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public C7827 m13151() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((C6957) this.f21368)) {
            try {
                C7827 c7827 = (C7827) this.f21367;
                if (c7827 != null && localeList == ((LocaleList) this.f21369)) {
                    return c7827;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(new C7828(localeList.get(i)));
                }
                C7827 c78272 = new C7827(arrayList);
                this.f21369 = localeList;
                this.f21367 = c78272;
                return c78272;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.core.util.InterfaceC2186
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public boolean mo3979(Object obj) {
        if (obj instanceof InterfaceC7967) {
            ((InterfaceC7967) obj).mo6415().f22046 = true;
        }
        switch (((C6957) this.f21367).f18646) {
            case 10:
                break;
            default:
                ((List) obj).clear();
                break;
        }
        return ((C2184) this.f21368).mo3979(obj);
    }

    public C7823(C7823 c7823, C8375 c8375, C8375 c83752) {
        c7823.getClass();
        this.f21369 = c8375;
        this.f21367 = c83752;
        this.f21368 = (C7823) c7823.f21368;
    }

    public C7823(C2184 c2184, InterfaceC7968 interfaceC7968, C6957 c6957) {
        this.f21368 = c2184;
        this.f21369 = interfaceC7968;
        this.f21367 = c6957;
    }
}
