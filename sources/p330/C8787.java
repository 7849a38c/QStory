package p330;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import com.alibaba.fastjson2.AbstractC2904;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import com.bumptech.glide.C3061;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.bumptech.glide.ComponentCallbacks2C3063;
import com.davemorrissey.labs.subscaleview.R;
import com.google.protobuf.DescriptorProtos$Edition;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p026.AbstractC6289;
import p035.AbstractC6336;
import p044.C6456;
import p221.AbstractC7973;
import p221.C7971;
import p221.C7974;
import p251.C8173;
import p286.InterfaceC8389;

/* JADX INFO: renamed from: 飘花落叶言苏世哲楪子兰.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C8787 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final HashMap f24739 = new HashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static void m14442(Activity activity, boolean z) {
        PackageInfo packageInfo;
        HashMap map = f24739;
        C6456 c6456 = (C6456) map.get(activity);
        if (c6456 == null) {
            c6456 = new C6456();
            AbstractC3065.m6858(activity);
            map.put(activity, c6456);
        }
        AtomicBoolean atomicBoolean = c6456.f17727;
        if (!z) {
            if (atomicBoolean.getAndSet(false)) {
                c6456.f17726.removeViewImmediate(c6456.f17725);
                return;
            }
            return;
        }
        if (c6456.f17723 == null) {
            c6456.f17723 = activity;
        }
        if (c6456.f17726 == null) {
            c6456.f17726 = activity.getWindowManager();
        }
        if (c6456.f17724 == null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            c6456.f17724 = layoutParams;
            layoutParams.type = DescriptorProtos$Edition.EDITION_2023_VALUE;
            layoutParams.flags = 24;
            layoutParams.format = 1;
            layoutParams.gravity = 49;
            layoutParams.width = -1;
            layoutParams.height = AbstractC2904.m6267(c6456.f17723, 100.0f);
            c6456.f17724 = c6456.f17724;
        }
        if (c6456.f17725 == null) {
            c6456.f17725 = (ViewGroup) LayoutInflater.from(activity).inflate(R.layout.spring_festival_titile_bar, (ViewGroup) null, false);
            for (int i = 0; i < c6456.f17725.getChildCount(); i++) {
                View childAt = c6456.f17725.getChildAt(i);
                if (childAt instanceof ImageView) {
                    ImageView imageView = (ImageView) childAt;
                    ComponentCallbacks2C3063 componentCallbacks2C3063M6720 = ComponentCallbacks2C3057.m6720(AbstractC6336.f17458);
                    Integer numValueOf = Integer.valueOf(R.drawable.chunjie_24);
                    C3061 c3061M6755 = componentCallbacks2C3063M6720.m6755(Drawable.class);
                    C3061 c3061M6741 = c3061M6755.m6741(numValueOf);
                    Context context = c3061M6755.f9780;
                    C3061 c3061 = (C3061) c3061M6741.m6562(context.getTheme());
                    ConcurrentHashMap concurrentHashMap = AbstractC7973.f22052;
                    String packageName = context.getPackageName();
                    ConcurrentHashMap concurrentHashMap2 = AbstractC7973.f22052;
                    InterfaceC8389 interfaceC8389 = (InterfaceC8389) concurrentHashMap2.get(packageName);
                    if (interfaceC8389 == null) {
                        try {
                            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                        } catch (PackageManager.NameNotFoundException e) {
                            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e);
                            packageInfo = null;
                        }
                        C7971 c7971 = new C7971(packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString());
                        InterfaceC8389 interfaceC83892 = (InterfaceC8389) concurrentHashMap2.putIfAbsent(packageName, c7971);
                        interfaceC8389 = interfaceC83892 == null ? c7971 : interfaceC83892;
                    }
                    ((C3061) ((C3061) c3061.m6560(new C7974(context.getResources().getConfiguration().uiMode & 48, interfaceC8389))).m6554()).m6744(imageView);
                }
            }
        }
        if (atomicBoolean.get()) {
            return;
        }
        c6456.f17726.addView(c6456.f17725, c6456.f17724);
        atomicBoolean.set(true);
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        m11797(Activity.class.getDeclaredMethod(AbstractC3056.m6668(-3540411340745363123L), Boolean.TYPE), new C8788(this));
        m11798(Activity.class.getDeclaredMethod(AbstractC3056.m6668(-3540411250551049907L), null), new C8173(this, 26));
        m11798(Activity.class.getDeclaredMethod(AbstractC3056.m6668(-3540470516804767411L), null), new C8173(27));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540411680047779507L);
    }
}
