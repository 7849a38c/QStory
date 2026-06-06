package p339;

import android.app.Activity;
import android.app.Instrumentation;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.activity.AbstractC0053;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import androidx.compose.foundation.layout.C0640;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import com.kongzue.dialogx.DialogX$IMPL_MODE;
import com.kongzue.dialogx.DialogX$THEME;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import io.ktor.client.plugins.AbstractC3932;
import io.ktor.client.plugins.api.C3885;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.reflect.jvm.internal.AbstractC5061;
import lin.util.ReflectUtils.ReflectException;
import lin.xposed.BuildConfig;
import net.bytebuddy.utility.JavaConstant;
import org.apache.commons.lang3.time.C5662;
import p010.AbstractC6154;
import p010.C6157;
import p024.AbstractC6287;
import p032.AbstractC6314;
import p032.C6315;
import p033.AbstractC6321;
import p035.AbstractC6336;
import p035.C6335;
import p035.C6338;
import p053.AbstractC6557;
import p261.AbstractC8244;
import p342.C8817;
import p349.C8861;
import p380.InstrumentationC8990;
import p381.AbstractC8993;
import p391.C9111;
import p392.AbstractC9118;
import p392.C9119;
import top.suzhelan.qstory.hook.InjectHook;
import top.suzhelan.qstory.hook.item.C5880;
import top.suzhelan.qstory.hook.item.C5906;
import top.suzhelan.qstory.hook.item.C5908;

/* JADX INFO: renamed from: 飘花落叶言苏世楪子哲兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8810 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m14455(Context context) {
        AbstractC3056.m6668(-3540658666437103283L);
        AbstractC6336.f17458 = context;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            AbstractC6336.f17459 = packageInfo.versionCode;
            AbstractC6336.f17460 = packageInfo.versionName;
            AbstractC6336.f17463 = context.getPackageName();
            String str = context.getApplicationInfo().sourceDir;
            ClassLoader classLoader = context.getClassLoader();
            Object[][] objArr = AbstractC6314.f17411;
            if (classLoader == null) {
                throw new ReflectException("类加载器为Null 无法设置");
            }
            if (classLoader instanceof C6315) {
                AbstractC6314.f17409 = (C6315) classLoader;
            } else {
                AbstractC6314.f17409 = new C6315(classLoader);
            }
            AbstractC6314.f17410 = InjectHook.class.getClassLoader();
            AbstractC3065.m6858(context);
            String str2 = C8817.f24808;
            String str3 = context.getDataDir().getAbsolutePath() + AbstractC3056.m6668(-3540504541535686323L);
            AbstractC3056.m6668(-3540540224123981491L);
            C8817.f24808 = str3;
            AbstractC3065.f9795 = context;
            ClassLoader classLoader2 = context.getClassLoader();
            Object[][] objArr2 = AbstractC9118.f25493;
            if (classLoader2 == null) {
                throw new top.sacz.xphelper.exception.ReflectException("类加载器为Null 无法设置");
            }
            if (classLoader2 instanceof C9119) {
                AbstractC9118.f25492 = (C9119) classLoader2;
            } else {
                AbstractC9118.f25492 = new C9119(classLoader2);
            }
            C9111.f25479 = AbstractC0053.m136(context.getFilesDir().getAbsolutePath(), "/XpHelper");
            AtomicBoolean atomicBoolean = AbstractC8993.f25283;
            try {
                AbstractC8993.f25282 = context.getPackageManager().getPackageInfo(context.getPackageName(), 1).activities[0].name;
                if (!AbstractC8993.f25283.getAndSet(true)) {
                    try {
                        Field declaredField = Class.forName("android.app.ActivityThread").getDeclaredField("sCurrentActivityThread");
                        declaredField.setAccessible(true);
                        Object obj = declaredField.get(null);
                        Field declaredField2 = obj.getClass().getDeclaredField("mInstrumentation");
                        declaredField2.setAccessible(true);
                        declaredField2.set(obj, new InstrumentationC8990((Instrumentation) declaredField2.get(obj)));
                        AbstractC8993.m14585(obj);
                        AbstractC8993.m14584();
                        try {
                            AbstractC8993.m14583();
                        } catch (Exception unused) {
                        }
                    } catch (Exception e) {
                        C5880.m11235(e);
                        return;
                    }
                }
                C9111 c9111 = new C9111("DexKitCache", 0);
                try {
                    PackageInfo packageInfo2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    String str4 = packageInfo2.versionName + JavaConstant.Dynamic.DEFAULT_NAME + (Build.VERSION.SDK_INT >= 28 ? packageInfo2.getLongVersionCode() : packageInfo2.versionCode);
                    String strM14639 = c9111.m14639("version", "");
                    if (!strM14639.equals(str4)) {
                        c9111.f25480.clear();
                        c9111.m14638(str4, "version");
                        Log.d("DexKitCacheProxy", "checkCacheExpired: Host version updated Cache cleaned old:" + strM14639 + " new:" + str4);
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.d("DexKitCacheProxy", "checkCacheExpired: " + Log.getStackTraceString(e2));
                }
                C9111.f25479 = AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540504477111176883L));
                AbstractC6321 abstractC6321 = AbstractC8244.f22822;
                AbstractC3737.m8047(context);
                AbstractC8244.f22821 = DialogX$THEME.AUTO;
                AbstractC8244.f22820 = DialogX$IMPL_MODE.WINDOW;
                C6338 c6338 = C6338.f17467;
                C8861.m14504().m14493(BuildConfig.VERSION_CODE).mo11105(new C3885(28));
                C9111 c91112 = C6338.f17466;
                String strM6668 = AbstractC3056.m6668(-3540417280685133491L);
                c91112.getClass();
                if (c91112.f25480.getBoolean(strM6668, false)) {
                    return;
                }
                System.loadLibrary(AbstractC3056.m6668(-3540659134588538547L));
                if (!AbstractC6287.m11796()) {
                    if (AbstractC6336.m11896()) {
                        String strConcat = AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540505881565482675L));
                        AbstractC0455.m1161(new File(AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540505834320842419L))));
                        AbstractC0455.m1161(new File(strConcat));
                        XposedHelpers.findAndHookMethod(Activity.class, AbstractC3056.m6668(-3540505830025875123L), new Object[]{new C5906(26)});
                        return;
                    }
                    return;
                }
                XposedHelpers.findAndHookMethod(Activity.class, AbstractC3056.m6668(-3540505830025875123L), new Object[]{new C5906(27)});
                try {
                    File file = new File(AbstractC3932.m8313(), AbstractC3056.m6668(-3540506366896787123L));
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                } catch (IOException unused2) {
                }
                if (AbstractC6557.m12012()) {
                    try {
                        XposedBridge.hookMethod(XposedHelpers.findMethodBestMatch(AbstractC6314.m11833(AbstractC3056.m6668(-3540506298177310387L)), AbstractC3056.m6668(-3540506074839010995L), new Class[0]), new C6157(new C5880(29), 1));
                    } catch (Exception e3) {
                        String strM66682 = AbstractC3056.m6668(-3540506594530053811L);
                        String str5 = AbstractC6154.f16778;
                        AbstractC6154.m11574(strM66682, e3.toString(), e3, true);
                    }
                } else {
                    try {
                        Method methodFindMethodBestMatch = XposedHelpers.findMethodBestMatch(AbstractC6314.m11833(AbstractC3056.m6668(-3540506568760250035L)), AbstractC3056.m6668(-3540506074839010995L), new Class[0]);
                        C6335 c6335 = new C6335(0);
                        AtomicReference atomicReference = new AtomicReference();
                        atomicReference.set(XposedBridge.hookMethod(methodFindMethodBestMatch, new C5908(atomicReference, 5, c6335)));
                    } catch (Exception e4) {
                        String strM66683 = AbstractC3056.m6668(-3540506594530053811L);
                        String str6 = AbstractC6154.f16778;
                        AbstractC6154.m11574(strM66683, e4.toString(), e4, true);
                    }
                }
                if (AbstractC6336.m11896()) {
                    StringBuilder sb = new StringBuilder();
                    AbstractC5061.m10039().forEach(new C5662(new C0640(sb, 18), 1));
                    sb.deleteCharAt(sb.length() - 1);
                    String string = sb.toString();
                    AbstractC3056.m6668(-3540421163335569075L);
                    AbstractC6154.m11573(string, AbstractC3056.m6668(-3540505791371169459L));
                }
            } catch (PackageManager.NameNotFoundException e5) {
                C5880.m11235(e5);
            }
        } catch (Exception e6) {
            C5880.m11235(e6);
        }
    }
}
