package p232;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.collection.C0257;
import androidx.fragment.app.AbstractComponentCallbacksC2338;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.bumptech.glide.ComponentCallbacks2C3063;
import com.bumptech.glide.load.resource.bitmap.C3031;
import java.util.Iterator;
import java.util.List;
import p075.C6954;
import p075.C6957;
import p230.C8048;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪世苏兰哲子.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8067 implements Handler.Callback {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C6954 f22254 = new C6954(17);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC8052 f22256;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public volatile ComponentCallbacks2C3063 f22258;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C0257 f22257 = new C0257(0);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C8048 f22255 = new C8048(f22254);

    public C8067() {
        this.f22256 = (C3031.f9648 && C3031.f9649) ? new C8053() : new C6957(15);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m13513(List list, C0257 c0257) {
        Object obj;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractComponentCallbacksC2338 abstractComponentCallbacksC2338 = (AbstractComponentCallbacksC2338) it.next();
            if (abstractComponentCallbacksC2338 != null && (obj = abstractComponentCallbacksC2338.f6880) != null) {
                c0257.put(obj, abstractComponentCallbacksC2338);
                m13513(abstractComponentCallbacksC2338.m4432().f6783.m963(), c0257);
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static Activity m13514(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return m13514(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final ComponentCallbacks2C3063 m13515(FragmentActivity fragmentActivity) {
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return m13516(fragmentActivity.getApplicationContext());
        }
        if (fragmentActivity.isDestroyed()) {
            C5880.m11230("You cannot start a load for a destroyed activity");
            return null;
        }
        this.f22256.mo12252(fragmentActivity);
        Activity activityM13514 = m13514(fragmentActivity);
        return this.f22255.m13503(fragmentActivity, ComponentCallbacks2C3057.m6722(fragmentActivity.getApplicationContext()), fragmentActivity.getLifecycle(), fragmentActivity.getSupportFragmentManager(), activityM13514 == null || !activityM13514.isFinishing());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ComponentCallbacks2C3063 m13516(Context context) {
        if (context == null) {
            C5880.m11230("You cannot start a load on a null Context");
            return null;
        }
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return m13515((FragmentActivity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return m13516(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.f22258 == null) {
            synchronized (this) {
                try {
                    if (this.f22258 == null) {
                        this.f22258 = new ComponentCallbacks2C3063(ComponentCallbacks2C3057.m6722(context.getApplicationContext()), new C6957(14), new C6954(16), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.f22258;
    }
}
