package top.suzhelan.qstory.hook.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.AbstractC0053;
import androidx.compose.ui.semantics.C1934;
import androidx.fragment.app.RunnableC2346;
import androidx.profileinstaller.AbstractC2442;
import com.alibaba.fastjson2.AbstractC2904;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.reader.C2699;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import com.davemorrissey.labs.subscaleview.R;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.AbstractC4343;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5138;
import kotlin.text.AbstractC5143;
import lin.util.ReflectUtils.ReflectException;
import lin.xposed.hook.javaplugin.controller.PluginLoader;
import lin.xposed.hook.javaplugin.controller.PluginManager;
import lin.xposed.hook.util.qq.QQEnvTool;
import p000.AbstractC6084;
import p010.AbstractC6151;
import p010.C6155;
import p026.AbstractC6292;
import p028.C6297;
import p032.AbstractC6310;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;
import p035.C6339;
import p035.C6345;
import p037.C6353;
import p037.C6355;
import p037.C6363;
import p305.C8628;
import p321.C8720;
import p328.C8779;
import top.suzhelan.qstory.hook.item.C5878;
import top.suzhelan.qstory.hook.item.C5885;
import top.suzhelan.qstory.hook.item.C5895;
import top.suzhelan.qstory.hook.item.C5896;
import top.suzhelan.qstory.hook.item.C5899;
import top.suzhelan.qstory.hook.item.C5910;
import top.suzhelan.qstory.hook.item.C5915;
import top.suzhelan.qstory.hook.item.C5923;
import top.suzhelan.qstory.hook.item.C5937;
import top.suzhelan.qstory.hook.item.C5938;
import top.suzhelan.qstory.hook.item.C5940;
import top.suzhelan.qstory.hook.item.C5945;
import top.suzhelan.qstory.hook.item.chat.C5824;
import top.suzhelan.qstory.hook.item.chat.C5825;
import top.suzhelan.qstory.hook.item.chat.C5837;
import top.suzhelan.qstory.hook.item.chat.C5843;
import top.suzhelan.qstory.hook.item.chat.C5848;
import top.suzhelan.qstory.hook.item.chat.C5852;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.api.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5811 extends XC_MethodHook {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ AbstractC6292 f15934;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f15935;

    public /* synthetic */ C5811(AbstractC6292 abstractC6292, int i) {
        this.f15935 = i;
        this.f15934 = abstractC6292;
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws IllegalAccessException {
        Object tag;
        Bitmap bitmapM11189;
        List list;
        Class<?>[] interfaces;
        int i = this.f15935;
        Class cls = Integer.TYPE;
        int i2 = 2;
        int i3 = 0;
        AbstractC6292 abstractC6292 = this.f15934;
        switch (i) {
            case 0:
                C5810 c5810 = (C5810) abstractC6292;
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                try {
                    String str = c5810.f15933;
                    if (str == null || str.equals(QQEnvTool.getCurrentUin())) {
                        return;
                    }
                    c5810.f15933 = QQEnvTool.getCurrentUin();
                    Collection<PluginLoader> allRunningPluginLoader = PluginManager.getAllRunningPluginLoader();
                    AbstractC3056.m6668(-3540660848280489651L);
                    allRunningPluginLoader.getClass();
                    if (allRunningPluginLoader.isEmpty()) {
                        return;
                    }
                    AbstractC6151.m11561(AbstractC3056.m6668(-3540661264892317363L));
                    PluginManager.stopAllPlugin();
                    return;
                } catch (Exception e) {
                    c5810.getExceptionCollectionToolInstance().m11799(e);
                    return;
                }
            case 2:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                Object obj = methodHookParam.thisObject;
                C5915 c5915 = (C5915) abstractC6292;
                obj.getClass();
                C5915.m11252(c5915, obj, AbstractC3056.m6668(-3540612809071283891L));
                C5915.m11252(c5915, obj, AbstractC3056.m6668(-3540612770416578227L));
                return;
            case 7:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C5938) abstractC6292).f17374.booleanValue()) {
                    try {
                        Object result = methodHookParam.getResult();
                        LinearLayout linearLayout = result instanceof LinearLayout ? (LinearLayout) result : null;
                        if (linearLayout != null && linearLayout.getChildCount() > 0 && (linearLayout.getChildAt(0) instanceof ImageView)) {
                            linearLayout.removeViewAt(0);
                            linearLayout.setGravity(17);
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 10:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C5896) abstractC6292).f17374.booleanValue()) {
                    Object obj2 = methodHookParam.thisObject;
                    BaseAdapter baseAdapter = obj2 instanceof BaseAdapter ? (BaseAdapter) obj2 : null;
                    if (baseAdapter == null) {
                        return;
                    }
                    Object obj3 = methodHookParam.args[0];
                    AbstractC3056.m6668(-3540621987416395443L);
                    obj3.getClass();
                    Object item = baseAdapter.getItem(((Integer) obj3).intValue());
                    if (item == null) {
                        return;
                    }
                    String string = item.toString();
                    Matcher matcher = Pattern.compile(AbstractC3056.m6668(-3540578110030499507L)).matcher(string);
                    String strGroup = matcher.find() ? matcher.group(1) : null;
                    Matcher matcher2 = Pattern.compile(AbstractC3056.m6668(-3540578556707098291L)).matcher(string);
                    String strGroup2 = matcher2.find() ? matcher2.group(1) : null;
                    if (strGroup == null || strGroup2 == null || strGroup2.equals(AbstractC3056.m6668(-3540499731172314803L))) {
                        return;
                    }
                    Object result2 = methodHookParam.getResult();
                    View view = result2 instanceof View ? (View) result2 : null;
                    if (view == null || (tag = view.getTag()) == null) {
                        return;
                    }
                    Field[] declaredFields = tag.getClass().getDeclaredFields();
                    AbstractC3056.m6668(-3540638097838722739L);
                    declaredFields.getClass();
                    for (Field field : declaredFields) {
                        field.setAccessible(true);
                        Object obj4 = field.get(tag);
                        if (obj4 instanceof TextView) {
                            TextView textView = (TextView) obj4;
                            if (strGroup.equals(textView.getText().toString())) {
                                StringBuilder sbM149 = AbstractC0053.m149(strGroup);
                                sbM149.append(AbstractC3056.m6668(-3540578436448014003L));
                                sbM149.append(strGroup2);
                                sbM149.append(')');
                                textView.setText(sbM149.toString());
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            case 15:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C5852) abstractC6292).f17374.booleanValue()) {
                    Object obj5 = methodHookParam.args[2];
                    ViewGroup viewGroup = obj5 instanceof ViewGroup ? (ViewGroup) obj5 : null;
                    if (viewGroup == null) {
                        return;
                    }
                    viewGroup.setVisibility(8);
                    return;
                }
                return;
            case 16:
                final C5837 c5837 = (C5837) abstractC6292;
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                try {
                    Object obj6 = methodHookParam.thisObject;
                    final Object obj7 = methodHookParam.args[1];
                    if (obj7 == null) {
                        return;
                    }
                    obj6.getClass();
                    ImageView imageViewM11191 = C5837.m11191(c5837, obj6);
                    if (imageViewM11191 == null) {
                        return;
                    }
                    String name = imageViewM11191.getContext().getClass().getName();
                    AbstractC3056.m6668(-3540617894312562355L);
                    if (!AbstractC5143.m10171(name, AbstractC3056.m6668(-3540594383661584051L), false) && (bitmapM11189 = C5837.m11189(c5837)) != null) {
                        int iM6267 = c5837.f15986;
                        if (iM6267 == 0) {
                            Context context = AbstractC6336.f17458;
                            C6297 c6297 = c5837.f15985;
                            c6297.getClass();
                            Object objM11807 = c6297.m11807(50, AbstractC3056.m6668(-3540593988524592819L));
                            AbstractC3056.m6668(-3540621987416395443L);
                            objM11807.getClass();
                            iM6267 = AbstractC2904.m6267(context, ((Integer) objM11807).intValue());
                            c5837.f15986 = iM6267;
                        }
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapM11189, iM6267, iM6267, true);
                        AbstractC3056.m6668(-3540594293467270835L);
                        bitmapCreateScaledBitmap.getClass();
                        imageViewM11191.setImageBitmap(bitmapCreateScaledBitmap);
                        Object tag2 = imageViewM11191.getTag(37327667);
                        Boolean bool = Boolean.TRUE;
                        if (!AbstractC4394.m8917(tag2, bool)) {
                            imageViewM11191.setOnClickListener(new View.OnClickListener() { // from class: top.suzhelan.qstory.hook.item.chat.飘花落叶言子世苏哲兰楪
                                /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
                                @Override // android.view.View.OnClickListener
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void onClick(android.view.View r9) {
                                    /*
                                        r8 = this;
                                        java.lang.Object r9 = r2
                                        top.suzhelan.qstory.hook.item.chat.飘花落叶言子世苏兰楪哲 r8 = r1
                                        飘花落叶言世哲子兰苏楪.飘花落叶言子楪世苏兰哲 r0 = r8.f15985
                                        r1 = 0
                                        if (r0 == 0) goto L21
                                        r2 = -3540591106601537203(0xcedd4b25bc1bb14d, double:-8.087064559798754E71)
                                        java.lang.String r2 = com.bumptech.glide.AbstractC3056.m6668(r2)
                                        java.lang.Boolean r3 = java.lang.Boolean.FALSE
                                        java.lang.Object r0 = r0.m11807(r3, r2)
                                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                                        if (r0 == 0) goto L21
                                        boolean r0 = r0.booleanValue()
                                        goto L22
                                    L21:
                                        r0 = r1
                                    L22:
                                        if (r0 == 0) goto L35
                                        long r2 = java.lang.System.currentTimeMillis()
                                        long r4 = r8.f15984
                                        long r4 = r2 - r4
                                        long r6 = r8.f15983
                                        int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                                        if (r0 <= 0) goto L35
                                        r8.f15984 = r2
                                        return
                                    L35:
                                        long r2 = java.lang.System.currentTimeMillis()
                                        r8.f15984 = r2
                                        java.lang.Class r0 = r9.getClass()     // Catch: java.lang.Exception -> L52
                                        r2 = -3540515309018697395(0xcedd9015bc1bb14d, double:-8.161406612733422E71)
                                        java.lang.String r2 = com.bumptech.glide.AbstractC3056.m6668(r2)     // Catch: java.lang.Exception -> L52
                                        r3 = 0
                                        java.lang.reflect.Method r0 = r0.getMethod(r2, r3)     // Catch: java.lang.Exception -> L52
                                        java.lang.Object r0 = r0.invoke(r9, r3)     // Catch: java.lang.Exception -> L52
                                        goto L61
                                    L52:
                                        r2 = -3540629615278313139(0xcedd281fbc1bb14d, double:-8.049295359514742E71)
                                        java.lang.String r0 = com.bumptech.glide.AbstractC3056.m6668(r2)     // Catch: java.lang.Exception -> L83
                                        java.lang.Class<java.lang.Object> r2 = java.lang.Object.class
                                        java.lang.Object r0 = p032.AbstractC6313.m11826(r2, r0, r9)     // Catch: java.lang.Exception -> L83
                                    L61:
                                        if (r0 != 0) goto L64
                                        goto L83
                                    L64:
                                        r2 = -3540651184604073651(0xcedd1481bc1bb14d, double:-8.028140226364363E71)
                                        java.lang.String r2 = com.bumptech.glide.AbstractC3056.m6668(r2)     // Catch: java.lang.Exception -> L83
                                        java.lang.Class r3 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L83
                                        java.lang.Object r0 = p032.AbstractC6313.m11826(r3, r2, r0)     // Catch: java.lang.Exception -> L83
                                        java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Exception -> L83
                                        if (r0 == 0) goto L7b
                                        int r1 = r0.intValue()     // Catch: java.lang.Exception -> L83
                                    L7b:
                                        r0 = 1
                                        if (r1 != r0) goto L7f
                                        goto L83
                                    L7f:
                                        top.suzhelan.qstory.hook.item.chat.C5837.m11190(r8, r9)     // Catch: java.lang.Exception -> L90
                                        goto L94
                                    L83:
                                        r8 = -3540592541120614067(0xcedd49d7bc1bb14d, double:-8.085657587582062E71)
                                        java.lang.String r8 = com.bumptech.glide.AbstractC3056.m6668(r8)     // Catch: java.lang.Exception -> L90
                                        p010.AbstractC6151.m11561(r8)     // Catch: java.lang.Exception -> L90
                                        goto L94
                                    L90:
                                        r8 = move-exception
                                        r8.printStackTrace()
                                    L94:
                                        return
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: top.suzhelan.qstory.hook.item.chat.ViewOnClickListenerC5838.onClick(android.view.View):void");
                                }
                            });
                            imageViewM11191.setTag(37327667, bool);
                        }
                        imageViewM11191.setVisibility(0);
                        return;
                    }
                    return;
                } catch (Exception unused2) {
                    return;
                }
            case 17:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C5824) abstractC6292).f17374.booleanValue() && AbstractC4394.m8917(methodHookParam.getResult(), AbstractC3056.m6668(-3540498958078201523L))) {
                    methodHookParam.setResult(AbstractC3056.m6668(-3540594787388509875L));
                    return;
                }
                return;
            case 18:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                Object result3 = methodHookParam.getResult();
                List list2 = result3 instanceof List ? (List) result3 : null;
                if (list2 == null) {
                    return;
                }
                methodHookParam.setResult(AbstractC4343.m8817(list2, new C1934((C5825) abstractC6292, i2)));
                return;
            case 19:
                Integer numValueOf = Integer.valueOf(R.mipmap.ic_launcher_round);
                C6339 c6339 = (C6339) abstractC6292;
                Context context2 = (Context) methodHookParam.args[0];
                AbstractC3065.m6858(context2);
                List list3 = (List) methodHookParam.getResult();
                Class<?> cls2 = list3.get(0).getClass();
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    try {
                        list = (List) AbstractC6313.m11825(List.class, it.next());
                    } catch (Exception e2) {
                        e = e2;
                    }
                    if (list == null || list.isEmpty()) {
                        i3 = 0;
                    } else if (list.get(i3).getClass().getName().startsWith(AbstractC3056.m6668(-3540505314629799603L))) {
                        Class<?> cls3 = list.get(i3).getClass();
                        Object objM11389 = AbstractC6336.f17459 >= 10290 ? AbstractC6084.m11389(new Object[]{context2, 21002, context2.getString(R.string.app_name), numValueOf, context2.getString(R.string.app_name)}, new Class[]{Context.class, cls, CharSequence.class, cls, String.class}, cls3) : AbstractC6084.m11389(new Object[]{context2, 21002, context2.getString(R.string.app_name), numValueOf}, new Class[]{Context.class, cls, CharSequence.class, cls}, cls3);
                        ArrayList arrayList = new ArrayList(Arrays.asList(AbstractC6310.m11818(cls3, new C8628(26))));
                        arrayList.sort(Comparator.comparing(new C2699(27)));
                        ((Method) arrayList.get(i3)).invoke(objM11389, Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540505447773785779L))}, new C6345(context2)));
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(objM11389);
                        arrayList2.add(C6339.m11899(context2, cls3));
                        arrayList2.add(C6339.m11898(context2, cls3));
                        Constructor<?>[] declaredConstructors = cls2.getDeclaredConstructors();
                        int length = declaredConstructors.length;
                        for (int i4 = i3; i4 < length; i4++) {
                            Constructor<?> constructor = declaredConstructors[i4];
                            if (constructor.getParameterTypes().length == 5) {
                                constructor.setAccessible(true);
                                list3.add(1, constructor.newInstance(arrayList2, null, null, 6, null));
                                return;
                            }
                            try {
                            } catch (Exception e3) {
                                e = e3;
                            }
                        }
                        throw new ReflectException(AbstractC0053.m156("查找不到指定长度的构造方法 : ", cls2.getName(), " 想要查找的长度 : 5"));
                    }
                    c6339.getExceptionCollectionToolInstance().m11799(e);
                    i3 = 0;
                }
                return;
            case 21:
                C6363 c6363 = (C6363) abstractC6292;
                try {
                    Object obj8 = methodHookParam.thisObject;
                    C6312 c6312M11821 = C6312.m11821(obj8.getClass());
                    c6312M11821.f17407.f3617 = AbstractC3056.m6668(-3540465843880349363L);
                    View view2 = (View) c6312M11821.m11823(obj8, new Object[0]);
                    Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540511898814664371L));
                    HashMap map = AbstractC6313.f17408;
                    Object obj9 = AbstractC6313.m11828(obj8.getClass(), clsM11833).get(obj8);
                    if (obj9 != null && view2 != null) {
                        C6312 c6312M118212 = C6312.m11821(obj9.getClass());
                        c6312M118212.f17407.f3617 = AbstractC3056.m6668(-3540515309018697395L);
                        Iterator it2 = ((ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), c6312M118212.m11823(obj9, new Object[0]))).iterator();
                        while (it2.hasNext()) {
                            if (((Integer) AbstractC6313.m11826(cls, AbstractC3056.m6668(-3540515197349547699L), it2.next())).intValue() <= 2) {
                                c6363.m11915((ViewGroup) view2);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    c6363.getExceptionCollectionToolInstance().m11799(e4);
                    return;
                }
            case 23:
                Class cls4 = (Class) methodHookParam.getResult();
                if (cls4 == null) {
                    return;
                }
                String name2 = cls4.getName();
                Object[][] objArr = AbstractC6314.f17411;
                if (name2.startsWith("androidx.") || name2.startsWith("android.") || name2.startsWith("kotlin.") || name2.startsWith("kotlinx.") || name2.startsWith("com.tencent.mmkv.") || name2.startsWith("com.android.tools.r8.") || name2.startsWith("com.google.android.") || name2.startsWith("com.google.gson.") || name2.startsWith("com.google.common.") || name2.startsWith("com.microsoft.appcenter.") || name2.startsWith("org.intellij.lang.annotations.") || name2.startsWith("org.jetbrains.annotations.") || (interfaces = cls4.getInterfaces()) == null) {
                    return;
                }
                int length2 = interfaces.length;
                while (i3 < length2) {
                    if (interfaces[i3] == SensorEventListener.class) {
                        ((C8779) abstractC6292).f24731.add(XposedBridge.hookMethod(AbstractC6310.m11816(cls4, AbstractC3056.m6668(-3540407917656428211L), new Class[]{SensorEvent.class}), new C6353(12)));
                    }
                    i3++;
                }
                return;
            default:
                super.afterHookedMethod(methodHookParam);
                return;
        }
    }

    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        Intent intent;
        String stringExtra;
        String strSubstring;
        String strM6668;
        ComponentName component;
        String shortClassName;
        Object tag;
        int i = this.f15935;
        int i2 = 0;
        AbstractC6292 abstractC6292 = this.f15934;
        switch (i) {
            case 1:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C5923) abstractC6292).f17374.booleanValue()) {
                    methodHookParam.setResult((Object) null);
                }
                break;
            case 2:
            case 10:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 21:
            default:
                super.beforeHookedMethod(methodHookParam);
                break;
            case 3:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C5910) abstractC6292).f17374.booleanValue()) {
                    methodHookParam.setResult(new ArrayList());
                }
                break;
            case 4:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C5885) abstractC6292).f17374.booleanValue()) {
                    methodHookParam.setResult((Object) null);
                }
                break;
            case 5:
                C5878 c5878 = (C5878) abstractC6292;
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                Object[] objArr = methodHookParam.args;
                Object obj = objArr[0];
                if (obj instanceof Intent) {
                    AbstractC3056.m6668(-3540628640320736947L);
                    intent = (Intent) obj;
                } else {
                    Object obj2 = objArr[1];
                    AbstractC3056.m6668(-3540628640320736947L);
                    obj2.getClass();
                    intent = (Intent) obj2;
                }
                if (c5878.f17374.booleanValue() && !intent.getBooleanExtra(c5878.f16049, false) && (stringExtra = intent.getStringExtra(AbstractC3056.m6668(-3540486133305855667L))) != null && !AbstractC5143.m10164(stringExtra)) {
                    Pattern patternCompile = Pattern.compile(c5878.f16050);
                    String lowerCase = stringExtra.toLowerCase(Locale.ROOT);
                    AbstractC3056.m6668(-3540423362358824627L);
                    lowerCase.getClass();
                    if (patternCompile.matcher(lowerCase).matches()) {
                        if (AbstractC5143.m10171(stringExtra, AbstractC3056.m6668(-3540631681157582515L), false)) {
                            strSubstring = stringExtra.substring(AbstractC5143.m10167(stringExtra, AbstractC3056.m6668(-3540631681157582515L), 0, false, 6) + 3);
                            AbstractC3056.m6668(-3540629009687924403L);
                        } else {
                            strSubstring = stringExtra;
                        }
                        int length = strSubstring.length();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                strM6668 = AbstractC3056.m6668(-3540498958078201523L);
                            } else if (strSubstring.charAt(i3) == '/') {
                                i3++;
                            } else {
                                strM6668 = strSubstring.substring(i3);
                                AbstractC3056.m6668(-3540629009687924403L);
                            }
                        }
                        if (AbstractC5143.m10171(strM6668, AbstractC3056.m6668(-3540499374690029235L), false)) {
                            strM6668 = strM6668.substring(0, AbstractC5143.m10167(strM6668, AbstractC3056.m6668(-3540499374690029235L), 0, false, 6));
                            AbstractC3056.m6668(-3540629009687924403L);
                        }
                        String strM4563 = AbstractC2442.m4563(strM6668, Locale.ROOT, -3540423362358824627L);
                        if (!strM4563.endsWith(AbstractC3056.m6668(-3540630014710271667L)) && !strM4563.endsWith(AbstractC3056.m6668(-3540474489649516211L)) && !strM4563.endsWith(AbstractC3056.m6668(-3540630001825369779L)) && !strM4563.equals(AbstractC3056.m6668(-3540629915926023859L)) && (component = intent.getComponent()) != null && (shortClassName = component.getShortClassName()) != null && AbstractC5143.m10171(shortClassName, AbstractC3056.m6668(-3540631797121699507L), false)) {
                            if (!AbstractC5138.m10125(stringExtra, AbstractC3056.m6668(-3540450712710565555L), false) && !AbstractC5138.m10125(stringExtra, AbstractC3056.m6668(-3540450678350827187L), false)) {
                                stringExtra = AbstractC3056.m6668(-3540450712710565555L).concat(stringExtra);
                            }
                            try {
                                Object obj3 = methodHookParam.thisObject;
                                Intent intent2 = new Intent(AbstractC3056.m6668(-3540523744334466739L), Uri.parse(stringExtra));
                                intent2.addFlags(268435456);
                                intent2.putExtra(AbstractC3056.m6668(-3540631736992157363L), true);
                                obj3.getClass().getMethod(AbstractC3056.m6668(-3540631513653857971L), Intent.class).invoke(obj3, intent2);
                                break;
                            } catch (Exception unused) {
                            }
                            methodHookParam.setResult((Object) null);
                            break;
                        }
                    }
                }
                break;
            case 6:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C5945) abstractC6292).f17374.booleanValue()) {
                    while (i2 < 19) {
                        try {
                            XposedBridge.invokeOriginalMethod(methodHookParam.method, methodHookParam.thisObject, methodHookParam.args);
                            i2++;
                        } catch (Exception unused2) {
                            return;
                        }
                    }
                    break;
                }
                break;
            case 7:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C5938) abstractC6292).f17374.booleanValue()) {
                    try {
                        Class<?> cls = methodHookParam.thisObject.getClass();
                        Field[] declaredFields = cls.getDeclaredFields();
                        AbstractC3056.m6668(-3540638097838722739L);
                        declaredFields.getClass();
                        int length2 = declaredFields.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 < length2) {
                                if (AbstractC4394.m8917(declaredFields[i4].getName(), AbstractC3056.m6668(-3540450012630896307L))) {
                                    i2 = 1;
                                } else {
                                    i4++;
                                }
                            }
                        }
                        float f = i2 != 0 ? 71.0f : 76.0f;
                        String strM66682 = i2 != 0 ? AbstractC3056.m6668(-3540450012630896307L) : AbstractC3056.m6668(-3540518169466916531L);
                        Object obj4 = methodHookParam.thisObject;
                        AbstractC3056.m6668(-3540661913432379059L);
                        obj4.getClass();
                        int i5 = (int) (((f / 1.5f) * ((View) obj4).getResources().getDisplayMetrics().density) + 0.5f);
                        Field declaredField = cls.getDeclaredField(strM66682);
                        declaredField.setAccessible(true);
                        declaredField.set(methodHookParam.thisObject, Integer.valueOf(i5));
                    } catch (Exception unused3) {
                        return;
                    }
                    break;
                }
                break;
            case 8:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C5937) abstractC6292).f17374.booleanValue()) {
                    Object[] objArr2 = methodHookParam.args;
                    AbstractC3056.m6668(-3540608187686473395L);
                    objArr2.getClass();
                    int length3 = objArr2.length;
                    int i6 = 0;
                    while (i2 < length3) {
                        int i7 = i6 + 1;
                        if (objArr2[i2] instanceof Boolean) {
                            methodHookParam.args[i6] = Boolean.FALSE;
                        }
                        i2++;
                        i6 = i7;
                    }
                }
                break;
            case 9:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C5940) abstractC6292).f17374.booleanValue()) {
                    methodHookParam.setResult(Boolean.TRUE);
                }
                break;
            case 11:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C5895) abstractC6292).f17374.booleanValue()) {
                    Object obj5 = methodHookParam.args[1];
                    TextView textView = obj5 instanceof TextView ? (TextView) obj5 : null;
                    if (textView != null && (tag = textView.getTag()) != null) {
                        Object obj6 = methodHookParam.args[4];
                        String str = obj6 instanceof String ? (String) obj6 : null;
                        if (str != null && str.length() > 0) {
                            try {
                                long longField = XposedHelpers.getLongField(tag, AbstractC3056.m6668(-3540462708554223283L));
                                int intField = XposedHelpers.getIntField(tag, AbstractC3056.m6668(-3540530259799854771L));
                                Object[] objArr3 = methodHookParam.args;
                                StringBuilder sb = new StringBuilder();
                                sb.append(methodHookParam.args[3]);
                                sb.append('(');
                                sb.append(longField);
                                sb.append(')');
                                objArr3[3] = sb.toString();
                                methodHookParam.args[4] = str + AbstractC3056.m6668(-3540577405655862963L) + intField;
                            } catch (Exception unused4) {
                                return;
                            }
                        }
                    }
                    break;
                }
                break;
            case 12:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C5899) abstractC6292).f17374.booleanValue()) {
                    try {
                        try {
                            XposedHelpers.setObjectField(methodHookParam.thisObject, AbstractC3056.m6668(-3540578032721088179L), 1);
                            break;
                        } catch (Exception unused5) {
                        }
                    } catch (Exception unused6) {
                        XposedHelpers.setIntField(methodHookParam.thisObject, AbstractC3056.m6668(-3540578032721088179L), 1);
                        break;
                    }
                    methodHookParam.setResult((Object) null);
                }
                break;
            case 13:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C5843) abstractC6292).f17374.booleanValue()) {
                    methodHookParam.setResult(Boolean.TRUE);
                }
                break;
            case 14:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C5848) abstractC6292).f17374.booleanValue()) {
                    methodHookParam.args[1] = Boolean.TRUE;
                    break;
                }
                break;
            case 20:
                Object obj7 = methodHookParam.args[0];
                if (AbstractC3056.m6668(-3540462927597555379L).equals((String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540462957662326451L), obj7))) {
                    C6155 c6155 = new C6155();
                    c6155.m11582(C6155.m11577((byte[]) AbstractC6313.m11826(byte[].class, AbstractC3056.m6668(-3540463296964742835L), obj7)));
                    JSONObject jSONObjectM11583 = c6155.m11583();
                    int intValue = jSONObjectM11583.getJSONObject(AbstractC3056.m6668(-3540463271194939059L)).getJSONObject(AbstractC3056.m6668(-3540463245425135283L)).getIntValue(AbstractC3056.m6668(-3540463271194939059L));
                    JSONObject jSONObject = jSONObjectM11583.getJSONObject(AbstractC3056.m6668(-3540463271194939059L)).getJSONObject(AbstractC3056.m6668(-3540463254015069875L));
                    if (intValue == 33 && jSONObject.containsKey(AbstractC3056.m6668(-3540463245425135283L))) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject(AbstractC3056.m6668(-3540463245425135283L));
                        if (jSONObject2.containsKey(AbstractC3056.m6668(-3540463254015069875L)) && (jSONObject2.get(AbstractC3056.m6668(-3540463236835200691L)) instanceof String)) {
                            int intValue2 = jSONObject2.getIntValue(AbstractC3056.m6668(-3540463228245266099L));
                            if (intValue2 == 130 || intValue2 == 131) {
                                ((C6355) abstractC6292).f17483.execute(new RunnableC2346(jSONObject2.getString(AbstractC3056.m6668(-3540463254015069875L)), jSONObject2.getString(AbstractC3056.m6668(-3540463236835200691L)), String.valueOf(jSONObject2.getLong(AbstractC3056.m6668(-3540463271194939059L))), 7));
                            }
                            break;
                        }
                    }
                }
                break;
            case 22:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                if (((C8720) abstractC6292).f17374.booleanValue()) {
                    methodHookParam.setResult(Boolean.TRUE);
                }
                break;
        }
    }
}
