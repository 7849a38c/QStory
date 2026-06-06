package p175;

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.view.animation.PathInterpolator;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationResponse;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import androidx.activity.AbstractC0053;
import androidx.appcompat.widget.C0194;
import androidx.appcompat.widget.ViewOnTouchListenerC0179;
import androidx.collection.C0276;
import androidx.compose.foundation.AbstractC1072;
import androidx.compose.foundation.AbstractC1081;
import androidx.compose.foundation.AbstractC1092;
import androidx.compose.foundation.text.selection.AbstractC0921;
import androidx.compose.runtime.AbstractC1347;
import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.C1324;
import androidx.compose.runtime.C1334;
import androidx.compose.runtime.C1353;
import androidx.compose.runtime.C1369;
import androidx.compose.runtime.C1389;
import androidx.compose.runtime.InterfaceC1373;
import androidx.compose.runtime.InterfaceC1395;
import androidx.compose.runtime.internal.AbstractC1254;
import androidx.compose.ui.contentcapture.ViewOnAttachStateChangeListenerC1421;
import androidx.compose.ui.graphics.C1599;
import androidx.compose.ui.graphics.vector.C1543;
import androidx.compose.ui.semantics.AbstractC1957;
import androidx.compose.ui.semantics.AbstractC1959;
import androidx.compose.ui.semantics.C1941;
import androidx.compose.ui.semantics.C1945;
import androidx.compose.ui.semantics.C1950;
import androidx.compose.ui.semantics.C1953;
import androidx.compose.ui.text.C2031;
import androidx.core.widget.AbstractC2294;
import com.alibaba.fastjson2.C2941;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import com.bumptech.glide.load.engine.C3004;
import com.davemorrissey.labs.subscaleview.R;
import com.esotericsoftware.kryo.util.C3075;
import com.esotericsoftware.kryo.util.DefaultClassResolver;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import io.ktor.http.cio.C3957;
import io.ktor.util.C4210;
import io.ktor.utils.io.jvm.javaio.C4221;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import kotlin.collections.C4337;
import kotlin.collections.C4340;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.AbstractC5061;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4462;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4495;
import kotlin.reflect.jvm.internal.impl.km.InconsistentKotlinMetadataException;
import kotlin.reflect.jvm.internal.impl.name.AbstractC4683;
import kotlin.reflect.jvm.internal.impl.name.C4687;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4869;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4877;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4892;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4895;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4913;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4916;
import kotlin.reflect.jvm.internal.impl.types.C4884;
import kotlin.reflect.jvm.internal.impl.types.InterfaceC4872;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.InterfaceC4850;
import kotlin.text.AbstractC5138;
import kotlin.text.AbstractC5143;
import kotlinx.coroutines.AbstractC5394;
import kotlinx.io.C5475;
import net.bytebuddy.description.type.TypeDescription;
import okhttp3.TlsVersion;
import org.luckypray.dexkit.DexKitBridge;
import org.luckypray.dexkit.result.C5723;
import p015.C6189;
import p015.C6216;
import p015.C6220;
import p015.C6223;
import p017.AbstractC6235;
import p032.AbstractC6313;
import p033.AbstractC6321;
import p046.InterfaceC6477;
import p049.AbstractC6526;
import p052.InterfaceC6550;
import p052.InterfaceC6554;
import p053.AbstractC6557;
import p057.AbstractC6850;
import p057.InterfaceC6847;
import p070.InterfaceC6904;
import p075.C6954;
import p079.AbstractC6985;
import p089.C7176;
import p095.C7203;
import p095.ExecutorC7204;
import p153.C7594;
import p164.C7659;
import p165.C7672;
import p167.C7689;
import p167.C7693;
import p167.C7701;
import p175.AbstractC7734;
import p236.AbstractC8095;
import p236.C8096;
import p236.C8100;
import p251.AbstractC8170;
import p253.AbstractC8186;
import p261.AbstractC8244;
import p314.AbstractC8666;
import p325.C8759;
import p345.AbstractC8834;
import p345.AbstractC8836;
import p345.AbstractC8838;
import p345.AbstractC8840;
import p345.AbstractC8841;
import p345.C8835;
import p345.C8843;
import p396.C9132;
import top.suzhelan.qstory.hook.item.C5880;
import top.yukonga.miuix.kmp.theme.ColorSchemeMode;
import top.yukonga.miuix.kmp.utils.C6051;
import top.yukonga.miuix.kmp.utils.C6070;

/* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7734 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C1543 f21001;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public static C4221 m13006(InputStream inputStream, InterfaceC6847 interfaceC6847) {
        C7203 c7203 = AbstractC5394.f15030;
        ExecutorC7204 executorC7204 = ExecutorC7204.f19229;
        executorC7204.getClass();
        interfaceC6847.getClass();
        return new C4221(new C5475(inputStream), executorC7204);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public static void m13007(Activity activity, View view, boolean z) {
        AbstractC6321 abstractC6321 = AbstractC8244.f22822;
        FrameLayout frameLayout = new FrameLayout(activity);
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
        WindowManager windowManager = (WindowManager) activity.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 16;
        layoutParams.format = -2;
        layoutParams.type = 1003;
        layoutParams.flags = 201327872;
        layoutParams.softInputMode = 16;
        if (!z) {
            view.setOnTouchListener(new ViewOnTouchListenerC0179(activity, 3));
        }
        if (Build.VERSION.SDK_INT >= 28) {
            layoutParams.layoutInDisplayCutoutMode = 1;
        }
        windowManager.addView(frameLayout, layoutParams);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public static C4221 m13008(InputStream inputStream) {
        C7203 c7203 = AbstractC5394.f15030;
        ExecutorC7204 executorC7204 = ExecutorC7204.f19229;
        C3957 c3957 = AbstractC6850.f18299;
        inputStream.getClass();
        executorC7204.getClass();
        c3957.getClass();
        return new C4221(new C5475(inputStream), executorC7204);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public static final long m13009(long j) {
        int iRound = Math.round(Float.intBitsToFloat((int) (j >> 32)));
        return (((long) Math.round(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (((long) iRound) << 32);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public static final void m13010(C8096 c8096, String str) {
        c8096.getClass();
        str.getClass();
        c8096.m13530(AbstractC5143.m10164(str) ? EmptyList.INSTANCE : str.equals("/") ? AbstractC8095.f22375 : new ArrayList(AbstractC5143.m10147(str, new char[]{'/'})));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
    public static int m13011(Context context, int i, int i2) {
        TypedValue typedValueM13585 = AbstractC8170.m13585(context.getTheme(), i);
        return (typedValueM13585 == null || typedValueM13585.type != 16) ? i2 : typedValueM13585.data;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public static final String[] m13012(Metadata metadata) {
        String[] strArrD1 = metadata.d1();
        if (strArrD1.length == 0) {
            strArrD1 = null;
        }
        if (strArrD1 != null) {
            return strArrD1;
        }
        throw new InconsistentKotlinMetadataException("Metadata is missing: kotlin.Metadata.data1 must not be an empty array", null, 2, null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public static C7672 m13013(Context context) {
        TypedValue typedValueM13585 = AbstractC8170.m13585(context.getTheme(), R.attr.motionSpringFastSpatial);
        int[] iArr = AbstractC8666.f24439;
        TypedArray typedArrayObtainStyledAttributes = typedValueM13585 == null ? context.obtainStyledAttributes(null, iArr, 0, R.style.Motion_Material3_Spring_Standard_Fast_Spatial) : context.obtainStyledAttributes(typedValueM13585.resourceId, iArr);
        C7672 c7672 = new C7672();
        try {
            float f = typedArrayObtainStyledAttributes.getFloat(1, Float.MIN_VALUE);
            if (f == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have stiffness value.");
            }
            float f2 = typedArrayObtainStyledAttributes.getFloat(0, Float.MIN_VALUE);
            if (f2 == Float.MIN_VALUE) {
                throw new IllegalArgumentException("A MaterialSpring style must have a damping value.");
            }
            if (f <= 0.0f) {
                throw new IllegalArgumentException("Spring stiffness constant must be positive.");
            }
            c7672.f20847 = Math.sqrt(f);
            c7672.f20845 = false;
            if (f2 < 0.0f) {
                throw new IllegalArgumentException("Damping ratio must be non-negative");
            }
            c7672.f20846 = f2;
            c7672.f20845 = false;
            typedArrayObtainStyledAttributes.recycle();
            return c7672;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public static TimeInterpolator m13014(Context context, int i, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            C5880.m11230("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
            return null;
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!m13016(strValueOf, "cubic-bezier") && !m13016(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (m13016(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return new PathInterpolator(m13035(strArrSplit, 0), m13035(strArrSplit, 1), m13035(strArrSplit, 2), m13035(strArrSplit, 3));
            }
            C2941.m6334(strArrSplit.length, "Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ");
            return null;
        }
        if (!m13016(strValueOf, "path")) {
            C5880.m11230("Invalid motion easing type: ".concat(strValueOf));
            return null;
        }
        String strM160 = AbstractC0053.m160(1, 5, strValueOf);
        Path path = new Path();
        try {
            C7659.m12894(AbstractC5061.m10044(strM160), path);
            return new PathInterpolator(path);
        } catch (RuntimeException e) {
            C0276.m847("Error in parsing ".concat(strM160), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public static final boolean m13015(AbstractC4881 abstractC4881, AbstractC4881 abstractC48812) {
        abstractC4881.getClass();
        abstractC48812.getClass();
        return InterfaceC4850.f14129.m9608(abstractC4881, abstractC48812);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public static boolean m13016(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public static final boolean m13017(InterfaceC4462 interfaceC4462, InterfaceC4872 interfaceC4872, Set set) {
        interfaceC4462.getClass();
        List<AbstractC4881> upperBounds = interfaceC4462.getUpperBounds();
        upperBounds.getClass();
        if (upperBounds.isEmpty()) {
            return false;
        }
        for (AbstractC4881 abstractC4881 : upperBounds) {
            abstractC4881.getClass();
            if (m13026(abstractC4881, interfaceC4462.mo9035().mo9732(), set) && (interfaceC4872 == null || AbstractC4394.m8917(abstractC4881.mo9732(), interfaceC4872))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public static Activity m13018() {
        try {
        } catch (Exception unused) {
        }
        for (Object obj : ((Map) AbstractC6313.m11831(AbstractC6313.m11827(Class.forName(AbstractC3056.m6668(-3540499688222641843L)), AbstractC3056.m6668(-3540499589438394035L)).get(null), AbstractC3056.m6668(-3540499490654146227L))).values()) {
            if (!((Boolean) AbstractC6313.m11826(Boolean.TYPE, AbstractC3056.m6668(-3540499988870352563L), obj)).booleanValue()) {
                Activity activity = (Activity) AbstractC6313.m11827(obj.getClass(), AbstractC3056.m6668(-3540499941625712307L)).get(obj);
                AbstractC3065.m6858(activity);
                return activity;
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public static final AbstractC4881 m13019(InterfaceC4462 interfaceC4462) {
        Object obj;
        interfaceC4462.getClass();
        List upperBounds = interfaceC4462.getUpperBounds();
        upperBounds.getClass();
        upperBounds.isEmpty();
        List upperBounds2 = interfaceC4462.getUpperBounds();
        upperBounds2.getClass();
        Iterator it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC4476 interfaceC4476Mo9221 = ((AbstractC4881) next).mo9732().mo9221();
            AbstractC6985 abstractC6985 = interfaceC4476Mo9221 instanceof AbstractC6985 ? (AbstractC6985) interfaceC4476Mo9221 : null;
            if (abstractC6985 != null && abstractC6985.mo9020() != ClassKind.INTERFACE && abstractC6985.mo9020() != ClassKind.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        AbstractC4881 abstractC4881 = (AbstractC4881) obj;
        if (abstractC4881 != null) {
            return abstractC4881;
        }
        List upperBounds3 = interfaceC4462.getUpperBounds();
        upperBounds3.getClass();
        Object objM8827 = AbstractC4343.m8827(upperBounds3);
        objM8827.getClass();
        return (AbstractC4881) objM8827;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public static final AbstractC4913 m13020(AbstractC4881 abstractC4881) {
        AbstractC4913 abstractC4913M9828;
        abstractC4881.getClass();
        AbstractC4913 abstractC4913Mo9778 = abstractC4881.mo9778();
        if (abstractC4913Mo9778 instanceof AbstractC4895) {
            AbstractC4895 abstractC4895 = (AbstractC4895) abstractC4913Mo9778;
            AbstractC4877 abstractC4877M9828 = abstractC4895.f14212;
            if (!abstractC4877M9828.mo9732().getParameters().isEmpty() && abstractC4877M9828.mo9732().mo9221() != null) {
                List parameters = abstractC4877M9828.mo9732().getParameters();
                parameters.getClass();
                ArrayList arrayList = new ArrayList(AbstractC4344.m8832(parameters, 10));
                Iterator it = parameters.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C4884((InterfaceC4462) it.next()));
                }
                abstractC4877M9828 = AbstractC4892.m9828(abstractC4877M9828, arrayList, null, 2);
            }
            AbstractC4877 abstractC4877M98282 = abstractC4895.f14213;
            if (!abstractC4877M98282.mo9732().getParameters().isEmpty() && abstractC4877M98282.mo9732().mo9221() != null) {
                List parameters2 = abstractC4877M98282.mo9732().getParameters();
                parameters2.getClass();
                ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(parameters2, 10));
                Iterator it2 = parameters2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new C4884((InterfaceC4462) it2.next()));
                }
                abstractC4877M98282 = AbstractC4892.m9828(abstractC4877M98282, arrayList2, null, 2);
            }
            abstractC4913M9828 = AbstractC4892.m9815(abstractC4877M9828, abstractC4877M98282);
        } else {
            if (!(abstractC4913Mo9778 instanceof AbstractC4877)) {
                C4210.m8621();
                return null;
            }
            AbstractC4877 abstractC4877 = (AbstractC4877) abstractC4913Mo9778;
            boolean zIsEmpty = abstractC4877.mo9732().getParameters().isEmpty();
            abstractC4913M9828 = abstractC4877;
            if (!zIsEmpty) {
                InterfaceC4476 interfaceC4476Mo9221 = abstractC4877.mo9732().mo9221();
                abstractC4913M9828 = abstractC4877;
                if (interfaceC4476Mo9221 != null) {
                    List parameters3 = abstractC4877.mo9732().getParameters();
                    parameters3.getClass();
                    ArrayList arrayList3 = new ArrayList(AbstractC4344.m8832(parameters3, 10));
                    Iterator it3 = parameters3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(new C4884((InterfaceC4462) it3.next()));
                    }
                    abstractC4913M9828 = AbstractC4892.m9828(abstractC4877, arrayList3, null, 2);
                }
            }
        }
        return AbstractC4892.m9830(abstractC4913M9828, abstractC4913Mo9778);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public static final AbstractC4881 m13021(AbstractC4881 abstractC4881, InterfaceC6477 interfaceC6477) {
        return (abstractC4881.getAnnotations().isEmpty() && interfaceC6477.isEmpty()) ? abstractC4881 : abstractC4881.mo9778().mo9776(AbstractC4892.m9821(abstractC4881.mo9733(), interfaceC6477));
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public static final long m13022(long j, long j2) {
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) + ((int) (j2 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)))) & 4294967295L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public static float m13023(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC2294.m4301(edgeEffect, f, f2);
        }
        edgeEffect.onPull(f, f2);
        return f;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public static final AbstractC4913 m13024(AbstractC4881 abstractC4881) {
        abstractC4881.getClass();
        AbstractC4913 abstractC4913M9856 = AbstractC4916.m9856(abstractC4881, true);
        abstractC4913M9856.getClass();
        return abstractC4913M9856;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public static void m13025(Context context) {
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService(AbstractC3056.m6668(-3540499941625712307L))).getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid != Process.myPid()) {
                Process.killProcess(runningAppProcessInfo.pid);
            }
        }
        Process.killProcess(Process.myPid());
        System.exit(0);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final boolean m13026(AbstractC4881 abstractC4881, InterfaceC4872 interfaceC4872, Set set) {
        boolean zM13026;
        if (AbstractC4394.m8917(abstractC4881.mo9732(), interfaceC4872)) {
            return true;
        }
        InterfaceC4476 interfaceC4476Mo9221 = abstractC4881.mo9732().mo9221();
        InterfaceC4495 interfaceC4495 = interfaceC4476Mo9221 instanceof InterfaceC4495 ? (InterfaceC4495) interfaceC4476Mo9221 : null;
        List listMo9025 = interfaceC4495 != null ? interfaceC4495.mo9025() : null;
        Iterable iterableM8796 = AbstractC4343.m8796(abstractC4881.mo9736());
        if (!(iterableM8796 instanceof Collection) || !((Collection) iterableM8796).isEmpty()) {
            Iterator it = iterableM8796.iterator();
            do {
                C4337 c4337 = (C4337) it;
                if (c4337.f12915.hasNext()) {
                    C4340 c4340 = (C4340) c4337.next();
                    int i = c4340.f12920;
                    AbstractC4869 abstractC4869 = (AbstractC4869) c4340.f12919;
                    InterfaceC4462 interfaceC4462 = listMo9025 != null ? (InterfaceC4462) AbstractC4343.m8831(i, listMo9025) : null;
                    if ((interfaceC4462 == null || set == null || !set.contains(interfaceC4462)) && !abstractC4869.mo9750()) {
                        AbstractC4881 abstractC4881Mo9751 = abstractC4869.mo9751();
                        abstractC4881Mo9751.getClass();
                        zM13026 = m13026(abstractC4881Mo9751, interfaceC4872, set);
                    } else {
                        zM13026 = false;
                    }
                }
            } while (!zM13026);
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static int m13027(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static C1945 m13028(InterfaceC6554... interfaceC6554Arr) {
        if (interfaceC6554Arr.length > 0) {
            return new C1945(interfaceC6554Arr, 2);
        }
        C5880.m11230("Failed requirement.");
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static String m13029(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & DefaultClassResolver.NAME);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString().toUpperCase();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final void m13030(C8096 c8096, StringBuilder sb) throws IOException {
        int i;
        List listM13659;
        sb.append(c8096.m13531().f22322);
        String str = c8096.m13531().f22322;
        int iHashCode = str.hashCode();
        if (iHashCode != -1081572750) {
            if (iHashCode != 3143036) {
                if (iHashCode == 92611469 && str.equals("about")) {
                    CharSequence charSequence = c8096.f22382;
                    sb.append(":");
                    sb.append(charSequence);
                    return;
                }
            } else if (str.equals("file")) {
                CharSequence charSequence2 = c8096.f22382;
                String strM13032 = m13032(c8096);
                sb.append("://");
                sb.append(charSequence2);
                if (!AbstractC5143.m10146(strM13032, '/')) {
                    sb.append('/');
                }
                sb.append((CharSequence) strM13032);
                return;
            }
        } else if (str.equals("mailto")) {
            StringBuilder sb2 = new StringBuilder();
            String str2 = c8096.f22378;
            String str3 = c8096.f22377;
            if (str2 != null) {
                sb2.append(str2);
                if (str3 != null) {
                    sb2.append(':');
                    sb2.append(str3);
                }
                sb2.append("@");
            }
            CharSequence string = sb2.toString();
            CharSequence charSequence3 = c8096.f22382;
            sb.append(":");
            sb.append(string);
            sb.append(charSequence3);
            return;
        }
        sb.append("://");
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        String str4 = c8096.f22378;
        String str5 = c8096.f22377;
        if (str4 != null) {
            sb4.append(str4);
            if (str5 != null) {
                sb4.append(':');
                sb4.append(str5);
            }
            sb4.append("@");
        }
        sb3.append(sb4.toString());
        sb3.append(c8096.f22382);
        int i2 = c8096.f22380;
        if (i2 != 0 && i2 != c8096.m13531().f22321) {
            sb3.append(":");
            sb3.append(String.valueOf(c8096.f22380));
        }
        sb.append(sb3.toString());
        String strM130322 = m13032(c8096);
        C8100 c8100 = c8096.f22385;
        boolean z = c8096.f22381;
        strM130322.getClass();
        c8100.getClass();
        if (!AbstractC5143.m10164(strM130322) && !AbstractC5138.m10125(strM130322, "/", false)) {
            sb.append('/');
        }
        sb.append((CharSequence) strM130322);
        if (!((Map) c8100.f3894).isEmpty() || z) {
            sb.append(TypeDescription.Generic.OfWildcardType.SYMBOL);
        }
        Set setMo2408 = c8100.mo2408();
        ArrayList arrayList = new ArrayList();
        Iterator it = setMo2408.iterator();
        while (true) {
            i = 10;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str6 = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.isEmpty()) {
                listM13659 = AbstractC8186.m13659(new Pair(str6, null));
            } else {
                ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new Pair(str6, (String) it2.next()));
                }
                listM13659 = arrayList2;
            }
            AbstractC4343.m8794(listM13659, arrayList);
        }
        AbstractC4343.m8829(arrayList, sb, "&", null, null, new C7176(i), 60);
        if (c8096.f22384.length() > 0) {
            sb.append('#');
            sb.append(c8096.f22384);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final void m13031(final C3004 c3004, C8843 c8843, boolean z, InterfaceC1373 interfaceC1373, final int i) {
        final C8843 c88432;
        final boolean z2;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        InterfaceC1395 interfaceC1395 = (InterfaceC1395) c3004.f9535;
        InterfaceC1395 interfaceC13952 = (InterfaceC1395) c3004.f9536;
        InterfaceC1395 interfaceC13953 = (InterfaceC1395) c3004.f9534;
        InterfaceC1395 interfaceC13954 = (InterfaceC1395) c3004.f9537;
        C1324 c1324 = (C1324) interfaceC1373;
        c1324.m2381(-1319431875);
        int i2 = (c1324.m2350(c3004) ? 4 : 2) | i | 400;
        if (c1324.m2333(i2 & 1, (i2 & 1171) != 1170)) {
            c1324.m2331();
            if ((i & 1) == 0 || c1324.m2343()) {
                c88432 = (C8843) c1324.m2373(AbstractC8840.f24930);
                z2 = true;
            } else {
                c1324.m2329();
                c88432 = c8843;
                z2 = z;
            }
            c1324.m2364();
            int i3 = AbstractC8841.f24931[((ColorSchemeMode) ((AbstractC1347) interfaceC13954).getValue()).ordinal()];
            C8835 c8835M12008 = null;
            C1353 c1353 = C1369.f3973;
            switch (i3) {
                case 1:
                    c1324.m2382(-472105063);
                    Boolean bool = (Boolean) ((AbstractC1347) interfaceC13953).getValue();
                    if (bool == null) {
                        c1324.m2382(677508490);
                        zBooleanValue = AbstractC1072.m1979(c1324);
                        c1324.m2367(false);
                    } else {
                        c1324.m2382(677508180);
                        c1324.m2367(false);
                        zBooleanValue = bool.booleanValue();
                    }
                    c8835M12008 = zBooleanValue ? (C8835) ((AbstractC1347) interfaceC13952).getValue() : (C8835) ((AbstractC1347) interfaceC1395).getValue();
                    c1324.m2367(false);
                    break;
                case 2:
                    c1324.m2382(677512192);
                    c1324.m2367(false);
                    c8835M12008 = (C8835) ((AbstractC1347) interfaceC1395).getValue();
                    break;
                case 3:
                    c1324.m2382(677513631);
                    c1324.m2367(false);
                    c8835M12008 = (C8835) ((AbstractC1347) interfaceC13952).getValue();
                    break;
                case 4:
                    c1324.m2382(-471854118);
                    Boolean bool2 = (Boolean) ((AbstractC1347) interfaceC13953).getValue();
                    if (bool2 == null) {
                        c1324.m2382(677516394);
                        zBooleanValue2 = AbstractC1072.m1979(c1324);
                        c1324.m2367(false);
                    } else {
                        c1324.m2382(677516084);
                        c1324.m2367(false);
                        zBooleanValue2 = bool2.booleanValue();
                    }
                    C1599 c1599M6431 = c3004.m6431();
                    if (c1599M6431 == null) {
                        c1324.m2382(-471779688);
                        c1324.m2367(false);
                    } else {
                        c1324.m2382(-471779687);
                        long j = c1599M6431.f4699;
                        boolean zM2350 = c1324.m2350(c3004.m6431()) | c1324.m2369(zBooleanValue2) | c1324.m2352(c3004.m6432().ordinal()) | c1324.m2352(c3004.m6433().ordinal());
                        Object objM2335 = c1324.m2335();
                        if (zM2350 || objM2335 == c1353) {
                            objM2335 = AbstractC8836.m14472(j, c3004.m6432(), c3004.m6433(), zBooleanValue2);
                            c1324.m2376(objM2335);
                        }
                        c8835M12008 = (C8835) objM2335;
                        c1324.m2367(false);
                    }
                    if (c8835M12008 == null) {
                        c1324.m2382(677523703);
                        C8835 c8835M120082 = AbstractC6557.m12008(zBooleanValue2, c1324);
                        c1324.m2367(false);
                        c8835M12008 = c8835M120082;
                    } else {
                        c1324.m2382(677517689);
                        c1324.m2367(false);
                    }
                    c1324.m2367(false);
                    break;
                case 5:
                    c1324.m2382(-471498579);
                    C1599 c1599M64312 = c3004.m6431();
                    if (c1599M64312 == null) {
                        c1324.m2382(-471490179);
                        c1324.m2367(false);
                    } else {
                        c1324.m2382(-471490178);
                        long j2 = c1599M64312.f4699;
                        boolean zM23502 = c1324.m2350(c3004.m6431()) | c1324.m2352(c3004.m6432().ordinal()) | c1324.m2352(c3004.m6433().ordinal());
                        Object objM23352 = c1324.m2335();
                        if (zM23502 || objM23352 == c1353) {
                            objM23352 = AbstractC8836.m14472(j2, c3004.m6432(), c3004.m6433(), false);
                            c1324.m2376(objM23352);
                        }
                        c8835M12008 = (C8835) objM23352;
                        c1324.m2367(false);
                    }
                    if (c8835M12008 == null) {
                        c1324.m2382(677532888);
                        C8835 c8835M120083 = AbstractC6557.m12008(false, c1324);
                        c1324.m2367(false);
                        c8835M12008 = c8835M120083;
                    } else {
                        c1324.m2382(677527029);
                        c1324.m2367(false);
                    }
                    c1324.m2367(false);
                    break;
                case 6:
                    c1324.m2382(-471213937);
                    C1599 c1599M64313 = c3004.m6431();
                    if (c1599M64313 == null) {
                        c1324.m2382(-471205506);
                        c1324.m2367(false);
                    } else {
                        c1324.m2382(-471205505);
                        long j3 = c1599M64313.f4699;
                        boolean zM23503 = c1324.m2350(c3004.m6431()) | c1324.m2352(c3004.m6432().ordinal()) | c1324.m2352(c3004.m6433().ordinal());
                        Object objM23353 = c1324.m2335();
                        if (zM23503 || objM23353 == c1353) {
                            objM23353 = AbstractC8836.m14472(j3, c3004.m6432(), c3004.m6433(), true);
                            c1324.m2376(objM23353);
                        }
                        c8835M12008 = (C8835) objM23353;
                        c1324.m2367(false);
                    }
                    if (c8835M12008 == null) {
                        c1324.m2382(677542039);
                        c8835M12008 = AbstractC6557.m12008(true, c1324);
                    } else {
                        c1324.m2382(677536211);
                    }
                    c1324.m2367(false);
                    c1324.m2367(false);
                    break;
                default:
                    c1324.m2382(677506653);
                    c1324.m2367(false);
                    C4210.m8621();
                    return;
            }
            Object objM23354 = c1324.m2335();
            if (objM23354 == c1353) {
                C8835 c8835 = new C8835(((C1599) ((AbstractC1347) c8835M12008.f24876).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24875).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24874).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24873).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24872).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24871).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24890).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24889).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24893).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24894).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24891).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24892).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24884).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24883).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24887).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24888).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24885).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24886).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24878).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24877).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24881).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24882).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24879).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24880).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24864).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24863).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24862).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24861).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24860).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24859).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24870).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24869).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24868).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24867).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24866).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24865).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24856).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24855).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24858).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24857).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24853).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24854).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24850).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24849).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24852).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24851).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24847).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24848).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24896).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24895).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24898).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24899).getValue()).f4699, ((C1599) ((AbstractC1347) c8835M12008.f24897).getValue()).f4699);
                c1324.m2376(c8835);
                objM23354 = c8835;
            }
            C8835 c88352 = (C8835) objM23354;
            C1334 c1334 = AbstractC8834.f24846;
            c88352.getClass();
            InterfaceC1395 interfaceC13955 = c88352.f24869;
            c8835M12008.getClass();
            ((AbstractC1347) c88352.f24876).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24876).getValue()).f4699));
            ((AbstractC1347) c88352.f24875).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24875).getValue()).f4699));
            ((AbstractC1347) c88352.f24874).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24874).getValue()).f4699));
            ((AbstractC1347) c88352.f24873).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24873).getValue()).f4699));
            ((AbstractC1347) c88352.f24872).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24872).getValue()).f4699));
            ((AbstractC1347) c88352.f24871).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24871).getValue()).f4699));
            ((AbstractC1347) c88352.f24890).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24890).getValue()).f4699));
            ((AbstractC1347) c88352.f24889).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24889).getValue()).f4699));
            ((AbstractC1347) c88352.f24893).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24893).getValue()).f4699));
            ((AbstractC1347) c88352.f24894).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24894).getValue()).f4699));
            ((AbstractC1347) c88352.f24891).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24891).getValue()).f4699));
            ((AbstractC1347) c88352.f24892).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24892).getValue()).f4699));
            ((AbstractC1347) c88352.f24884).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24884).getValue()).f4699));
            ((AbstractC1347) c88352.f24883).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24883).getValue()).f4699));
            ((AbstractC1347) c88352.f24887).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24887).getValue()).f4699));
            ((AbstractC1347) c88352.f24888).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24888).getValue()).f4699));
            ((AbstractC1347) c88352.f24885).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24885).getValue()).f4699));
            ((AbstractC1347) c88352.f24886).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24886).getValue()).f4699));
            ((AbstractC1347) c88352.f24878).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24878).getValue()).f4699));
            ((AbstractC1347) c88352.f24877).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24877).getValue()).f4699));
            ((AbstractC1347) c88352.f24881).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24881).getValue()).f4699));
            ((AbstractC1347) c88352.f24882).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24882).getValue()).f4699));
            ((AbstractC1347) c88352.f24879).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24879).getValue()).f4699));
            ((AbstractC1347) c88352.f24880).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24880).getValue()).f4699));
            ((AbstractC1347) c88352.f24864).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24864).getValue()).f4699));
            ((AbstractC1347) c88352.f24863).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24863).getValue()).f4699));
            ((AbstractC1347) c88352.f24862).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24862).getValue()).f4699));
            ((AbstractC1347) c88352.f24861).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24861).getValue()).f4699));
            ((AbstractC1347) c88352.f24860).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24860).getValue()).f4699));
            ((AbstractC1347) c88352.f24859).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24859).getValue()).f4699));
            ((AbstractC1347) c88352.f24870).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24870).getValue()).f4699));
            ((AbstractC1347) interfaceC13955).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24869).getValue()).f4699));
            ((AbstractC1347) c88352.f24868).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24868).getValue()).f4699));
            ((AbstractC1347) c88352.f24867).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24867).getValue()).f4699));
            ((AbstractC1347) c88352.f24866).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24866).getValue()).f4699));
            ((AbstractC1347) c88352.f24865).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24865).getValue()).f4699));
            ((AbstractC1347) c88352.f24856).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24856).getValue()).f4699));
            ((AbstractC1347) c88352.f24855).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24855).getValue()).f4699));
            ((AbstractC1347) c88352.f24858).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24858).getValue()).f4699));
            ((AbstractC1347) c88352.f24857).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24857).getValue()).f4699));
            ((AbstractC1347) c88352.f24853).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24853).getValue()).f4699));
            ((AbstractC1347) c88352.f24854).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24854).getValue()).f4699));
            ((AbstractC1347) c88352.f24850).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24850).getValue()).f4699));
            ((AbstractC1347) c88352.f24849).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24849).getValue()).f4699));
            ((AbstractC1347) c88352.f24852).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24852).getValue()).f4699));
            ((AbstractC1347) c88352.f24851).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24851).getValue()).f4699));
            ((AbstractC1347) c88352.f24847).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24847).getValue()).f4699));
            ((AbstractC1347) c88352.f24848).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24848).getValue()).f4699));
            ((AbstractC1347) c88352.f24896).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24896).getValue()).f4699));
            ((AbstractC1347) c88352.f24895).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24895).getValue()).f4699));
            ((AbstractC1347) c88352.f24898).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24898).getValue()).f4699));
            ((AbstractC1347) c88352.f24899).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24899).getValue()).f4699));
            ((AbstractC1347) c88352.f24897).setValue(new C1599(((C1599) ((AbstractC1347) c8835M12008.f24897).getValue()).f4699));
            Object objM23355 = c1324.m2335();
            if (objM23355 == c1353) {
                C2031 c2031 = (C2031) ((AbstractC1347) c88432.f24940).getValue();
                C2031 c20312 = (C2031) ((AbstractC1347) c88432.f24939).getValue();
                C2031 c20313 = (C2031) ((AbstractC1347) c88432.f24938).getValue();
                C2031 c20314 = (C2031) ((AbstractC1347) c88432.f24937).getValue();
                C2031 c20315 = (C2031) ((AbstractC1347) c88432.f24936).getValue();
                C2031 c20316 = (C2031) ((AbstractC1347) c88432.f24935).getValue();
                C2031 c20317 = (C2031) ((AbstractC1347) c88432.f24944).getValue();
                C2031 c20318 = (C2031) ((AbstractC1347) c88432.f24943).getValue();
                C2031 c20319 = (C2031) ((AbstractC1347) c88432.f24947).getValue();
                C2031 c203110 = (C2031) ((AbstractC1347) c88432.f24948).getValue();
                C2031 c203111 = (C2031) ((AbstractC1347) c88432.f24945).getValue();
                C2031 c203112 = (C2031) ((AbstractC1347) c88432.f24946).getValue();
                C2031 c203113 = (C2031) ((AbstractC1347) c88432.f24942).getValue();
                C2031 c203114 = (C2031) ((AbstractC1347) c88432.f24941).getValue();
                c2031.getClass();
                c20312.getClass();
                c20313.getClass();
                c20314.getClass();
                c20315.getClass();
                c20316.getClass();
                c20317.getClass();
                c20318.getClass();
                c20319.getClass();
                c203110.getClass();
                c203111.getClass();
                c203112.getClass();
                c203113.getClass();
                c203114.getClass();
                C8843 c88433 = new C8843(c2031, c20312, c20313, c20314, c20315, c20316, c20317, c20318, c20319, c203110, c203111, c203112, c203113, c203114);
                c1324.m2376(c88433);
                objM23355 = c88433;
            }
            C8843 c88434 = (C8843) objM23355;
            C1334 c13342 = AbstractC8840.f24930;
            c88434.getClass();
            c88432.getClass();
            C2031 c203115 = (C2031) ((AbstractC1347) c88432.f24940).getValue();
            c203115.getClass();
            ((AbstractC1347) c88434.f24940).setValue(c203115);
            C2031 c203116 = (C2031) ((AbstractC1347) c88432.f24939).getValue();
            c203116.getClass();
            ((AbstractC1347) c88434.f24939).setValue(c203116);
            C2031 c203117 = (C2031) ((AbstractC1347) c88432.f24938).getValue();
            c203117.getClass();
            ((AbstractC1347) c88434.f24938).setValue(c203117);
            C2031 c203118 = (C2031) ((AbstractC1347) c88432.f24937).getValue();
            c203118.getClass();
            ((AbstractC1347) c88434.f24937).setValue(c203118);
            C2031 c203119 = (C2031) ((AbstractC1347) c88432.f24936).getValue();
            c203119.getClass();
            ((AbstractC1347) c88434.f24936).setValue(c203119);
            C2031 c203120 = (C2031) ((AbstractC1347) c88432.f24935).getValue();
            c203120.getClass();
            ((AbstractC1347) c88434.f24935).setValue(c203120);
            C2031 c203121 = (C2031) ((AbstractC1347) c88432.f24944).getValue();
            c203121.getClass();
            ((AbstractC1347) c88434.f24944).setValue(c203121);
            C2031 c203122 = (C2031) ((AbstractC1347) c88432.f24943).getValue();
            c203122.getClass();
            ((AbstractC1347) c88434.f24943).setValue(c203122);
            C2031 c203123 = (C2031) ((AbstractC1347) c88432.f24947).getValue();
            c203123.getClass();
            ((AbstractC1347) c88434.f24947).setValue(c203123);
            C2031 c203124 = (C2031) ((AbstractC1347) c88432.f24948).getValue();
            c203124.getClass();
            ((AbstractC1347) c88434.f24948).setValue(c203124);
            C2031 c203125 = (C2031) ((AbstractC1347) c88432.f24945).getValue();
            c203125.getClass();
            ((AbstractC1347) c88434.f24945).setValue(c203125);
            C2031 c203126 = (C2031) ((AbstractC1347) c88432.f24946).getValue();
            c203126.getClass();
            ((AbstractC1347) c88434.f24946).setValue(c203126);
            C2031 c203127 = (C2031) ((AbstractC1347) c88432.f24942).getValue();
            c203127.getClass();
            ((AbstractC1347) c88434.f24942).setValue(c203127);
            C2031 c203128 = (C2031) ((AbstractC1347) c88432.f24941).getValue();
            c203128.getClass();
            ((AbstractC1347) c88434.f24941).setValue(c203128);
            boolean zM2351 = c1324.m2351(((C1599) ((AbstractC1347) interfaceC13955).getValue()).f4699);
            Object objM23356 = c1324.m2335();
            if (zM2351 || objM23356 == c1353) {
                objM23356 = new C6051(((C1599) ((AbstractC1347) interfaceC13955).getValue()).f4699);
                c1324.m2376(objM23356);
            }
            AbstractC1367.m2477(new C0194[]{AbstractC8834.f24846.mo2418(c88352), AbstractC8840.f24930.mo2418(c88434), AbstractC1092.f3220.mo2418((C6051) objM23356), AbstractC8836.f24900.mo2418((ColorSchemeMode) ((AbstractC1347) interfaceC13954).getValue()), AbstractC1081.f3210.mo2418(C6070.f16617), AbstractC8838.f24902.mo2418(Boolean.valueOf(z2))}, AbstractC1254.m2179(797156861, new C8759(8), c1324), c1324, 56);
        } else {
            c1324.m2329();
            c88432 = c8843;
            z2 = z;
        }
        C1389 c1389M2365 = c1324.m2365();
        if (c1389M2365 != null) {
            c1389M2365.f4033 = new InterfaceC6550(c88432, z2, i) { // from class: 飘花落叶言苏哲兰楪子世.飘花落叶言子楪世兰哲苏

                /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                public final /* synthetic */ C8843 f24839;

                /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
                public final /* synthetic */ boolean f24840;

                @Override // p052.InterfaceC6550
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM2460 = AbstractC1367.m2460(3073);
                    AbstractC7734.m13031(this.f24841, this.f24839, this.f24840, (InterfaceC1373) obj, iM2460);
                    return C5175.f14739;
                }
            };
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static final String m13032(C8096 c8096) {
        List list = c8096.f22383;
        return list.isEmpty() ? "" : list.size() == 1 ? ((CharSequence) AbstractC4343.m8827(list)).length() == 0 ? "/" : (String) AbstractC4343.m8827(list) : AbstractC4343.m8813(list, "/", null, null, null, 62);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static float m13033(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AbstractC2294.m4302(edgeEffect);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public static final C4690 m13034(InterfaceC6904 interfaceC6904, int i) {
        interfaceC6904.getClass();
        return C4690.m9341(interfaceC6904.getString(i));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public static float m13035(String[] strArr, int i) {
        float f = Float.parseFloat(strArr[i]);
        if (f >= 0.0f && f <= 1.0f) {
            return f;
        }
        C3075.m6914("Motion easing control point value must be between 0 and 1; instead got: ", f);
        return 0.0f;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public static String m13036(String str) {
        FileInputStream fileInputStream;
        MessageDigest messageDigest;
        byte[] bArr;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                messageDigest = MessageDigest.getInstance("MD5");
                bArr = new byte[8192];
            } finally {
            }
        } catch (Exception e) {
            System.err.println("[BeanShell] GetMd5ByFilePath: " + e);
            return null;
        }
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i == -1) {
                String strM13029 = m13029(messageDigest.digest());
                fileInputStream.close();
                return strM13029;
            }
            messageDigest.update(bArr, 0, i);
            System.err.println("[BeanShell] GetMd5ByFilePath: " + e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static C6220 m13037(SSLSession sSLSession) throws IOException {
        List listM11709;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            C5880.m11233("cipherSuite == null");
            return null;
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") || cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            C5880.m11229("cipherSuite == ".concat(cipherSuite));
            return null;
        }
        C6223 c6223M11655 = C6223.f17144.m11655(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            C5880.m11233("tlsVersion == null");
            return null;
        }
        if ("NONE".equals(protocol)) {
            C5880.m11229("tlsVersion == NONE");
            return null;
        }
        TlsVersion.Companion.getClass();
        TlsVersion tlsVersionM11643 = C6189.m11643(protocol);
        try {
            listM11709 = AbstractC6235.m11709(sSLSession.getPeerCertificates());
        } catch (SSLPeerUnverifiedException unused) {
            listM11709 = EmptyList.INSTANCE;
        }
        return new C6220(tlsVersionM11643, c6223M11655, AbstractC6235.m11709(sSLSession.getLocalCertificates()), new C6216(0, listM11709));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final C4687 m13038(InterfaceC6904 interfaceC6904, int i) {
        interfaceC6904.getClass();
        return AbstractC4683.m9315(interfaceC6904.mo12138(i), interfaceC6904.mo12137(i));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static ArrayList m13039(View view) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                arrayList.add(childAt);
                arrayList.addAll(m13039(childAt));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static final AbstractC6526 m13040(AbstractC4881 abstractC4881) {
        abstractC4881.getClass();
        AbstractC6526 abstractC6526Mo9503 = abstractC4881.mo9732().mo9503();
        abstractC6526Mo9503.getClass();
        return abstractC6526Mo9503;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final C4884 m13041(AbstractC4881 abstractC4881, Variance variance, InterfaceC4462 interfaceC4462) {
        abstractC4881.getClass();
        variance.getClass();
        if ((interfaceC4462 != null ? interfaceC4462.mo9013() : null) == variance) {
            variance = Variance.INVARIANT;
        }
        return new C4884(abstractC4881, variance);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static C7693 m13042(Context context) {
        ProviderInfo providerInfo;
        C7594 c7594;
        ApplicationInfo applicationInfo;
        int i = 6;
        C6954 c7689 = Build.VERSION.SDK_INT >= 28 ? new C7689(i) : new C6954(i);
        PackageManager packageManager = context.getPackageManager();
        AbstractC6557.m12037(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            c7594 = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrMo12239 = c7689.mo12239(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrMo12239) {
                    arrayList.add(signature.toByteArray());
                }
                c7594 = new C7594(str, str2, "emojicompat-emoji-font", null, null, Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e);
                c7594 = null;
            }
        }
        if (c7594 == null) {
            return null;
        }
        return new C7693(new C7701(context, c7594));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final void m13043(AbstractC4881 abstractC4881, AbstractC4877 abstractC4877, LinkedHashSet linkedHashSet, Set set) {
        InterfaceC4476 interfaceC4476Mo9221 = abstractC4881.mo9732().mo9221();
        if (interfaceC4476Mo9221 instanceof InterfaceC4462) {
            if (!AbstractC4394.m8917(abstractC4881.mo9732(), abstractC4877.mo9732())) {
                linkedHashSet.add(interfaceC4476Mo9221);
                return;
            }
            for (AbstractC4881 abstractC48812 : ((InterfaceC4462) interfaceC4476Mo9221).getUpperBounds()) {
                abstractC48812.getClass();
                m13043(abstractC48812, abstractC4877, linkedHashSet, set);
            }
            return;
        }
        InterfaceC4476 interfaceC4476Mo92212 = abstractC4881.mo9732().mo9221();
        InterfaceC4495 interfaceC4495 = interfaceC4476Mo92212 instanceof InterfaceC4495 ? (InterfaceC4495) interfaceC4476Mo92212 : null;
        List listMo9025 = interfaceC4495 != null ? interfaceC4495.mo9025() : null;
        int i = 0;
        for (AbstractC4869 abstractC4869 : abstractC4881.mo9736()) {
            int i2 = i + 1;
            InterfaceC4462 interfaceC4462 = listMo9025 != null ? (InterfaceC4462) AbstractC4343.m8831(i, listMo9025) : null;
            if ((interfaceC4462 == null || set == null || !set.contains(interfaceC4462)) && !abstractC4869.mo9750() && !AbstractC4343.m8789(linkedHashSet, abstractC4869.mo9751().mo9732().mo9221()) && !AbstractC4394.m8917(abstractC4869.mo9751().mo9732(), abstractC4877.mo9732())) {
                AbstractC4881 abstractC4881Mo9751 = abstractC4869.mo9751();
                abstractC4881Mo9751.getClass();
                m13043(abstractC4881Mo9751, abstractC4877, linkedHashSet, set);
            }
            i = i2;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static C5723 m13044(DexKitBridge dexKitBridge, C9132 c9132) {
        dexKitBridge.getClass();
        int iM7302 = c9132.m7302(4);
        int i = iM7302 != 0 ? c9132.f10849.getInt(iM7302 + c9132.f10850) : 0;
        int iM73022 = c9132.m7302(6);
        int i2 = iM73022 != 0 ? c9132.f10849.getInt(iM73022 + c9132.f10850) : 0;
        int iM73023 = c9132.m7302(8);
        if (iM73023 != 0) {
            c9132.m7300(iM73023 + c9132.f10850);
        }
        int iM73024 = c9132.m7302(10);
        int i3 = iM73024 != 0 ? c9132.f10849.getInt(iM73024 + c9132.f10850) : 0;
        int iM73025 = c9132.m7302(12);
        String strM7300 = iM73025 != 0 ? c9132.m7300(iM73025 + c9132.f10850) : null;
        if (strM7300 == null) {
            strM7300 = "";
        }
        String str = strM7300;
        int iM73026 = c9132.m7302(14);
        int i4 = iM73026 != 0 ? c9132.f10849.getInt(iM73026 + c9132.f10850) : 0;
        Integer numValueOf = i4 != -1 ? Integer.valueOf(i4) : null;
        ArrayList arrayList = new ArrayList();
        int iM73027 = c9132.m7302(16);
        int iM7298 = iM73027 != 0 ? c9132.m7298(iM73027) : 0;
        for (int i5 = 0; i5 < iM7298; i5++) {
            int iM73028 = c9132.m7302(16);
            arrayList.add(Integer.valueOf(iM73028 != 0 ? c9132.f10849.getInt((i5 * 4) + c9132.m7299(iM73028)) : 0));
        }
        ArrayList arrayList2 = new ArrayList();
        int iM73029 = c9132.m7302(18);
        int iM72982 = iM73029 != 0 ? c9132.m7298(iM73029) : 0;
        for (int i6 = 0; i6 < iM72982; i6++) {
            int iM730210 = c9132.m7302(18);
            arrayList2.add(Integer.valueOf(iM730210 != 0 ? c9132.f10849.getInt((i6 * 4) + c9132.m7299(iM730210)) : 0));
        }
        ArrayList arrayList3 = new ArrayList();
        int iM730211 = c9132.m7302(20);
        int iM72983 = iM730211 != 0 ? c9132.m7298(iM730211) : 0;
        for (int i7 = 0; i7 < iM72983; i7++) {
            int iM730212 = c9132.m7302(20);
            arrayList3.add(Integer.valueOf(iM730212 != 0 ? c9132.f10849.getInt((i7 * 4) + c9132.m7299(iM730212)) : 0));
        }
        return new C5723(dexKitBridge, i, i2, i3, str, numValueOf, arrayList, arrayList2, arrayList3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static void m13045(View view) {
        AbstractC3737 abstractC3737 = (AbstractC3737) view.getTag();
        if (abstractC3737 == null || abstractC3737.m8071() == null) {
            return;
        }
        ((WindowManager) abstractC3737.m8071().getSystemService("window")).removeViewImmediate((View) view.getParent());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static void m13046(ViewOnAttachStateChangeListenerC1421 viewOnAttachStateChangeListenerC1421, LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        C1950 c1950;
        C1953 c1953;
        C1941 c1941;
        InterfaceC6554 interfaceC6554;
        int size = longSparseArray.size();
        for (int i = 0; i < size; i++) {
            long jKeyAt = longSparseArray.keyAt(i);
            ViewTranslationResponse viewTranslationResponseM1842 = AbstractC0921.m1842(longSparseArray.get(jKeyAt));
            if (viewTranslationResponseM1842 != null && (value = viewTranslationResponseM1842.getValue("android:text")) != null && (text = value.getText()) != null && (c1950 = (C1950) viewOnAttachStateChangeListenerC1421.m2537().m832((int) jKeyAt)) != null && (c1953 = c1950.f5760) != null && (c1941 = (C1941) AbstractC1957.m3663(c1953.f5768, AbstractC1959.f5808)) != null && (interfaceC6554 = (InterfaceC6554) c1941.f5705) != null) {
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public abstract boolean mo13047(Class cls);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public abstract String[] mo13048(Class cls);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public abstract Method mo13049(Class cls, Field field);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public abstract Constructor mo13050(Class cls);
}
