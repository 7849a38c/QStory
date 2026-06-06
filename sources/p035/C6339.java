package p035;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.C1245;
import com.alibaba.fastjson2.reader.C2699;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import io.ktor.client.plugins.api.C3885;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import p000.AbstractC6084;
import p026.AbstractC6292;
import p032.AbstractC6310;
import p032.AbstractC6314;
import p032.C6312;
import p305.C8628;
import top.suzhelan.qstory.hook.api.C5811;
import top.suzhelan.qstory.hook.item.C5906;

/* JADX INFO: renamed from: 飘花落叶言世哲楪子兰苏.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6339 extends AbstractC6292 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static Object m11898(Context context, Class cls) throws IllegalAccessException, InvocationTargetException {
        Object objM11389;
        Integer numValueOf = Integer.valueOf(R.drawable.ic_cloud);
        int i = AbstractC6336.f17459;
        Class cls2 = Integer.TYPE;
        if (i >= 10290) {
            objM11389 = AbstractC6084.m11389(new Object[]{context, 21004, AbstractC3056.m6668(-3540507414868807347L), numValueOf, AbstractC3056.m6668(-3540507414868807347L)}, new Class[]{Context.class, cls2, CharSequence.class, cls2, String.class}, cls);
        } else {
            objM11389 = AbstractC6084.m11389(new Object[]{context, 21004, AbstractC3056.m6668(-3540507414868807347L), numValueOf}, new Class[]{Context.class, cls2, CharSequence.class, cls2}, cls);
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(AbstractC6310.m11818(cls, new C8628(27))));
        arrayList.sort(Comparator.comparing(new C2699(27)));
        ((Method) arrayList.get(0)).invoke(objM11389, Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540505447773785779L))}, new C6342(context)));
        return objM11389;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static Object m11899(Context context, Class cls) throws IllegalAccessException, InvocationTargetException {
        Object objM11389;
        Integer numValueOf = Integer.valueOf(R.drawable.plugin_icon);
        int i = AbstractC6336.f17459;
        Class cls2 = Integer.TYPE;
        if (i >= 10290) {
            objM11389 = AbstractC6084.m11389(new Object[]{context, 21003, AbstractC3056.m6668(-3540506912357633715L), numValueOf, AbstractC3056.m6668(-3540506912357633715L)}, new Class[]{Context.class, cls2, CharSequence.class, cls2, String.class}, cls);
        } else {
            objM11389 = AbstractC6084.m11389(new Object[]{context, 21003, AbstractC3056.m6668(-3540506912357633715L), numValueOf}, new Class[]{Context.class, cls2, CharSequence.class, cls2}, cls);
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(AbstractC6310.m11818(cls, new C3885(27))));
        arrayList.sort(Comparator.comparing(new C2699(27)));
        ((Method) arrayList.get(0)).invoke(objM11389, Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540505447773785779L))}, new C6347(context)));
        return objM11389;
    }

    @Override // p026.AbstractC6292
    public final boolean isLoadedByDefault() {
        return true;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        try {
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540506693314301619L));
            C5906 c5906 = new C5906(28);
            XposedHelpers.findAndHookMethod(clsM11833, AbstractC3056.m6668(-3540507006846914227L), new Object[]{Bundle.class, c5906});
            try {
                XposedHelpers.findAndHookMethod(clsM11833, AbstractC3056.m6668(-3540506976782143155L), new Object[]{LayoutInflater.class, ViewGroup.class, Bundle.class, c5906});
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            try {
                XposedBridge.hookMethod(AbstractC6310.m11817(AbstractC3056.m6668(-3540508600279781043L), null, List.class, new Class[]{Context.class}), new C5811(this, 19));
            } catch (Exception unused3) {
            }
            int i = AbstractC6336.f17459;
            if (i >= 12290) {
                C6312 c6312M11821 = C6312.m11821(AbstractC6314.m11833(AbstractC3056.m6668(-3540508754898603699L)));
                C1245 c1245 = c6312M11821.f17407;
                c1245.f3616 = List.class;
                c1245.f3618 = new Class[]{Context.class};
                XposedBridge.hookMethod(c6312M11821.m11822(), new C5811(this, 19));
                return;
            }
            if (i >= 8156) {
                C6312 c6312M118212 = C6312.m11821(AbstractC6314.m11833(AbstractC3056.m6668(-3540508475725729459L)));
                C1245 c12452 = c6312M118212.f17407;
                c12452.f3616 = List.class;
                c12452.f3618 = new Class[]{Context.class};
                XposedBridge.hookMethod(c6312M118212.m11822(), new C5811(this, 19));
            }
        }
    }
}
