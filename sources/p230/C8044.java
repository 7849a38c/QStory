package p230;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.LinearLayout;
import androidx.compose.animation.core.C0325;
import androidx.core.view.AbstractC2270;
import androidx.recyclerview.widget.C2492;
import com.alibaba.fastjson2.AbstractC2932;
import com.alibaba.fastjson2.JSONWriter$Feature;
import com.alibaba.fastjson2.annotation.JSONCompiler$CompilerOption;
import com.alibaba.fastjson2.reader.C2769;
import com.alibaba.fastjson2.reader.C2770;
import com.alibaba.fastjson2.reader.C2779;
import com.alibaba.fastjson2.util.AbstractC2853;
import com.alibaba.fastjson2.util.AbstractC2859;
import com.alibaba.fastjson2.util.AbstractC2864;
import com.bumptech.glide.AbstractC3056;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.gson.C3251;
import com.google.gson.C3252;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.DialogXStyle$PopTipSettings$ALIGN;
import com.kongzue.dialogx.interfaces.InterfaceC3744;
import com.kongzue.dialogx.util.views.InterfaceC3756;
import io.github.oshai.kotlinlogging.Level;
import io.ktor.util.C4210;
import io.ktor.util.internal.C4189;
import io.ktor.util.internal.C4190;
import io.ktor.utils.io.C4247;
import io.modelcontextprotocol.kotlin.sdk.server.C4292;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC5186;
import kotlin.jvm.internal.AbstractC4387;
import net.bytebuddy.utility.JavaConstant;
import p033.AbstractC6321;
import p052.InterfaceC6539;
import p052.InterfaceC6554;
import p087.C7064;
import p089.C7176;
import p155.InterfaceC7610;
import p167.C7707;
import p238.AbstractC8126;
import p238.AbstractC8127;
import p240.C8129;
import p240.C8130;
import p242.C8138;
import p249.C8154;
import p249.InterfaceC8155;
import p257.C8196;
import p257.C8204;
import p257.C8205;
import p257.C8208;
import p257.C8229;
import p257.C8235;
import p257.C8236;
import p257.RunnableC8233;
import p261.AbstractC8244;
import p278.C8359;
import p278.C8361;
import p279.InterfaceC8362;
import p279.InterfaceC8363;
import p279.InterfaceC8365;
import p291.C8453;
import p291.C8526;
import p291.C8544;
import p291.InterfaceC8528;
import p348.InterfaceC8857;
import p349.C8861;
import p353.InterfaceC8880;
import p398.C9149;
import p400.InterfaceC9153;
import top.yukonga.miuix.kmp.utils.C6048;

/* JADX INFO: renamed from: 飘花落叶言楪世子苏兰哲.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8044 implements InterfaceC8155, InterfaceC3756, InterfaceC3744, InterfaceC7610, InterfaceC8880 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Object f22219;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22220;

    public C8044(int i) {
        this.f22220 = i;
        switch (i) {
            case 15:
                C8861 c8861 = C8861.f24973;
                C3251 c3251 = new C3251();
                c3251.m7347();
                C3252 c3252M7348 = c3251.m7348();
                C0325 c0325 = new C0325(19);
                c0325.m971(AbstractC3056.m6668(-3540785410922008243L));
                C8861.f24973.getClass();
                c0325.f1095 = C8861.m14507(false);
                ((ArrayList) c0325.f1094).add(new C9149(c3252M7348));
                Object objM547 = c0325.m970().m547(InterfaceC8857.class);
                AbstractC3056.m6668(-3540785840418737843L);
                objM547.getClass();
                this.f22219 = (InterfaceC8857) objM547;
                break;
            default:
                this.f22219 = new C8138();
                break;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static Class m13488(Class cls) {
        String name = cls.getName();
        if (!"com.fasterxml.jackson.databind.JsonSerializer$None".equals(name) && InterfaceC8528.class.isAssignableFrom(cls)) {
            return cls;
        }
        if ("com.fasterxml.jackson.databind.ser.std.ToStringSerializer".equals(name)) {
            return C8453.class;
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static void m13489(C8359 c8359, InterfaceC8363 interfaceC8363) {
        String strName = interfaceC8363.name();
        if (!strName.isEmpty()) {
            c8359.f23048 = strName;
        }
        String strDefaultValue = interfaceC8363.defaultValue();
        if (!strDefaultValue.isEmpty()) {
            c8359.f23058 = strDefaultValue;
        }
        m13490(c8359, interfaceC8363.format());
        String strLabel = interfaceC8363.label();
        if (!strLabel.isEmpty()) {
            c8359.f23046 = strLabel;
        }
        String strLocale = interfaceC8363.locale();
        if (!strLocale.isEmpty()) {
            String[] strArrSplit = strLocale.split(JavaConstant.Dynamic.DEFAULT_NAME);
            if (strArrSplit.length == 2) {
                c8359.f23055 = new Locale(strArrSplit[0], strArrSplit[1]);
            }
        }
        boolean zSerialize = interfaceC8363.serialize();
        boolean z = !zSerialize;
        if (!c8359.f23043) {
            c8359.f23043 = z;
        }
        if (!interfaceC8363.skipTransient()) {
            c8359.f23053 = false;
            if (c8359.f23054 && !c8359.f23057) {
                c8359.f23043 = false;
            }
        }
        if (interfaceC8363.unwrapped()) {
            c8359.f23044 |= 562949953421312L;
        }
        for (JSONWriter$Feature jSONWriter$Feature : interfaceC8363.serializeFeatures()) {
            c8359.f23044 |= jSONWriter$Feature.mask;
            if (c8359.f23043 && !c8359.f23054 && zSerialize && jSONWriter$Feature == JSONWriter$Feature.FieldBased) {
                c8359.f23043 = false;
            }
        }
        int iOrdinal = interfaceC8363.ordinal();
        if (iOrdinal != 0) {
            c8359.f23045 = iOrdinal;
        }
        if (interfaceC8363.value()) {
            c8359.f23044 |= 281474976710656L;
        }
        if (interfaceC8363.jsonDirect()) {
            c8359.f23044 |= 1125899906842624L;
        }
        Class clsSerializeUsing = interfaceC8363.serializeUsing();
        if (InterfaceC8528.class.isAssignableFrom(clsSerializeUsing)) {
            c8359.f23059 = clsSerializeUsing;
        }
        Class clsContentAs = interfaceC8363.contentAs();
        if (clsContentAs != Void.class) {
            c8359.f23052 = clsContentAs;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static void m13490(C8359 c8359, String str) {
        if (str.isEmpty()) {
            return;
        }
        String strTrim = str.trim();
        if (strTrim.indexOf(84) != -1 && !strTrim.contains("'T'")) {
            strTrim = strTrim.replace("T", "'T'");
        }
        if (strTrim.isEmpty()) {
            return;
        }
        c8359.f23047 = strTrim;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static void m13491(C8359 c8359, Enum[] enumArr) {
        for (Enum r0 : enumArr) {
            String strName = r0.name();
            strName.getClass();
            switch (strName) {
                case "DisableCircularReferenceDetect":
                    c8359.f23044 |= 144115188075855872L;
                    break;
                case "WriteNullNumberAsZero":
                    c8359.f23044 |= JSONWriter$Feature.WriteNullNumberAsZero.mask;
                    break;
                case "IgnoreErrorGetter":
                    c8359.f23044 |= JSONWriter$Feature.IgnoreErrorGetter.mask;
                    break;
                case "UseISO8601DateFormat":
                    c8359.f23047 = "iso8601";
                    break;
                case "WriteBigDecimalAsPlain":
                    c8359.f23044 |= JSONWriter$Feature.WriteBigDecimalAsPlain.mask;
                    break;
                case "WriteEnumUsingToString":
                    c8359.f23044 |= JSONWriter$Feature.WriteEnumUsingToString.mask;
                    break;
                case "BrowserCompatible":
                    c8359.f23044 |= JSONWriter$Feature.BrowserCompatible.mask;
                    break;
                case "WriteNullStringAsEmpty":
                    c8359.f23044 |= JSONWriter$Feature.WriteNullStringAsEmpty.mask;
                    break;
                case "NotWriteRootClassName":
                    c8359.f23044 |= JSONWriter$Feature.NotWriteRootClassName.mask;
                    break;
                case "WriteNullListAsEmpty":
                    c8359.f23044 |= JSONWriter$Feature.WriteNullListAsEmpty.mask;
                    break;
                case "WriteNonStringValueAsString":
                    c8359.f23044 |= JSONWriter$Feature.WriteNonStringValueAsString.mask;
                    break;
                case "WriteNullBooleanAsFalse":
                    c8359.f23044 |= JSONWriter$Feature.WriteNullBooleanAsFalse.mask;
                    break;
                case "WriteClassName":
                    c8359.f23044 |= JSONWriter$Feature.WriteClassName.mask;
                    break;
                case "WriteMapNullValue":
                    c8359.f23044 |= JSONWriter$Feature.WriteNulls.mask;
                    break;
            }
        }
    }

    @Override // p249.InterfaceC8155
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public void mo9055(C4292 c4292) {
        m13497(Level.WARN, new C6048(c4292, 7));
    }

    @Override // p249.InterfaceC8155
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public void mo9056(InterfaceC6539 interfaceC6539) {
        m13497(Level.INFO, new C4247(interfaceC6539, 4));
    }

    @Override // p249.InterfaceC8155
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public void mo9057(InterfaceC6539 interfaceC6539) {
        m13497(Level.TRACE, new C4247(interfaceC6539, 2));
    }

    @Override // p249.InterfaceC8155
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public void mo9058(InterfaceC6539 interfaceC6539) {
        m13497(Level.DEBUG, new C4247(interfaceC6539, 5));
    }

    @Override // p155.InterfaceC7610
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public boolean mo340(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.f22219;
        if (!swipeDismissBehavior.mo7022(view)) {
            return false;
        }
        boolean z = view.getLayoutDirection() == 1;
        int i = swipeDismissBehavior.f10006;
        int width = (!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth();
        WeakHashMap weakHashMap = AbstractC2270.f6593;
        view.offsetLeftAndRight(width);
        view.setAlpha(0.0f);
        return true;
    }

    @Override // com.kongzue.dialogx.interfaces.InterfaceC3744
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public void mo8076(Rect rect) {
        C2492 c2492 = (C2492) this.f22219;
        if (((C8208) c2492.f7462).f22654 == DialogXStyle$PopTipSettings$ALIGN.TOP_INSIDE) {
            ((LinearLayout) c2492.f7460).setPadding(0, rect.top, 0, 0);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public void m13492(C8130 c8130, InterfaceC6554 interfaceC6554) {
        ((C4190) ((C8138) this.f22219).m13557(c8130, new C7176(11))).m8572(new C8129(interfaceC6554));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public void m13493(C8130 c8130, Object obj) throws Throwable {
        C4190 c4190 = (C4190) ((C8138) this.f22219).m13556(c8130);
        Throwable th = null;
        if (c4190 != null) {
            Object objM8568 = c4190.m8568();
            objM8568.getClass();
            for (C4189 c4189M8567 = (C4189) objM8568; !c4189M8567.equals(c4190); c4189M8567 = c4189M8567.m8567()) {
                if (c4189M8567 instanceof C8129) {
                    try {
                        InterfaceC6554 interfaceC6554 = ((C8129) c4189M8567).f22444;
                        AbstractC4387.m8898(1, interfaceC6554);
                        interfaceC6554.invoke(obj);
                    } catch (Throwable th2) {
                        if (th != null) {
                            AbstractC5186.m10212(th, th2);
                        } else {
                            th = th2;
                        }
                    }
                }
            }
        }
        if (th != null) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public void m13494(C8361 c8361, C8359 c8359, Class cls, Method method) {
        Field fieldM5769;
        Method declaredMethod;
        C8544 c8544 = ((C8526) this.f22219).f23714;
        Class cls2 = (Class) c8544.f23790.get(cls);
        String name = method.getName();
        if ("getTargetSql".equals(name) && cls != null && cls.getName().startsWith("com.baomidou.mybatisplus.")) {
            c8359.f23044 |= JSONWriter$Feature.IgnoreErrorGetter.mask;
        }
        if (cls2 != null && cls2 != cls) {
            try {
                declaredMethod = cls2.getDeclaredMethod(name, method.getParameterTypes());
            } catch (Exception unused) {
                declaredMethod = null;
            }
            if (declaredMethod != null) {
                m13494(c8361, c8359, cls2, declaredMethod);
            }
        }
        if (((Class) c8544.f23790.get(method.getReturnType())) != null) {
            c8359.f23062 = true;
        }
        Class cls3 = AbstractC2853.f8928;
        int i = 0;
        if (cls3 != null && method.getAnnotation(cls3) != null) {
            c8359.f23043 = true;
            c8359.f23054 = true;
            if (!c8361.f23080) {
                c8359.f23053 = false;
                c8359.f23043 = false;
            }
        }
        if (cls != null) {
            Class superclass = cls.getSuperclass();
            Method methodM5752 = AbstractC2864.m5752(method, superclass);
            boolean z = c8359.f23043;
            if (methodM5752 != null) {
                m13494(c8361, c8359, superclass, methodM5752);
                Field fieldM57692 = AbstractC2864.m5769(method, cls);
                int modifiers = methodM5752.getModifiers();
                if (fieldM57692 != null && z != c8359.f23043 && !Modifier.isAbstract(modifiers) && !methodM5752.equals(method)) {
                    c8359.f23043 = z;
                }
            }
            for (Class<?> cls4 : cls.getInterfaces()) {
                Method methodM57522 = AbstractC2864.m5752(method, cls4);
                if (superclass != null && methodM57522 != null) {
                    m13494(c8361, c8359, superclass, methodM57522);
                }
            }
        }
        c8359.f23057 = false;
        m13496(c8359, AbstractC2864.m5775(method));
        if (!cls.getName().startsWith("java.lang") && !AbstractC2864.m5745(cls) && (fieldM5769 = AbstractC2864.m5769(method, cls)) != null) {
            c8359.f23044 |= 4503599627370496L;
            m13495(c8361, c8359, cls, fieldM5769);
        }
        boolean z2 = c8361.f23092;
        if (!z2 || c8361.f23108 == null || c8361.f23107 == null) {
            return;
        }
        String strM5759 = AbstractC2864.m5759(method, z2, null);
        while (true) {
            String[] strArr = c8361.f23107;
            if (i >= strArr.length) {
                return;
            }
            if (strM5759.equals(strArr[i])) {
                Annotation[][] parameterAnnotations = c8361.f23108.getParameterAnnotations();
                if (i < parameterAnnotations.length) {
                    m13496(c8359, parameterAnnotations[i]);
                    return;
                }
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x01a9 A[EDGE_INSN: B:214:0x01a9->B:111:0x01a9 BREAK  A[LOOP:1: B:105:0x018f->B:110:0x01a6], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e1  */
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m13495(p278.C8361 r18, p278.C8359 r19, java.lang.Class r20, java.lang.reflect.Field r21) {
        /*
            Method dump skipped, instruction units count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p230.C8044.m13495(飘花落叶言楪子世兰哲苏.飘花落叶言子楪世苏哲兰, 飘花落叶言楪子世兰哲苏.飘花落叶言子楪世哲苏兰, java.lang.Class, java.lang.reflect.Field):void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public void m13496(C8359 c8359, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
            InterfaceC8363 interfaceC8363 = (InterfaceC8363) AbstractC2864.m5774(annotation, InterfaceC8363.class);
            if (interfaceC8363 != null) {
                m13489(c8359, interfaceC8363);
            } else {
                if (clsAnnotationType == InterfaceC8365.class && ((InterfaceC8365) annotation).value() == JSONCompiler$CompilerOption.LAMBDA) {
                    c8359.f23044 |= 18014398509481984L;
                }
                boolean z = AbstractC2932.f9286;
                String name = clsAnnotationType.getName();
                if (name.equals("com.fasterxml.jackson.annotation.JsonInclude")) {
                    if (z) {
                        AbstractC2864.m5766(annotation.getClass(), new C2779(annotation, c8359, 5));
                    }
                } else if (name.equals("com.fasterxml.jackson.databind.annotation.JsonSerialize")) {
                    if (z) {
                        AbstractC2864.m5766(annotation.getClass(), new C2779(this, annotation, c8359, 9));
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonFormat")) {
                    if (z) {
                        AbstractC2864.m5743(c8359, annotation);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonIgnore")) {
                    if (z) {
                        AbstractC2864.m5744(c8359, annotation);
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonValue")) {
                    if (z) {
                        c8359.f23044 |= 281474976710656L;
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonAnyGetter")) {
                    if (z) {
                        c8359.f23044 |= 562949953421312L;
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonProperty")) {
                    if (z) {
                        AbstractC2864.m5766(annotation.getClass(), new C2779(annotation, c8359, 11));
                    }
                } else if (name.equals("java.beans.Transient")) {
                    if (c8359.f23053) {
                        c8359.f23043 = true;
                    }
                    c8359.f23054 = true;
                } else if (name.equals("com.alibaba.fastjson.annotation.JSONField")) {
                    AbstractC2864.m5766(annotation.getClass(), new C2779(this, annotation, c8359, 10));
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonRawValue")) {
                    if (z) {
                        c8359.f23044 |= 1125899906842624L;
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonUnwrapped") && z) {
                    AbstractC2864.m5766(annotation.getClass(), new C2779(annotation, c8359, 8));
                }
            }
        }
    }

    @Override // com.kongzue.dialogx.util.views.InterfaceC3756
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public boolean mo8096() {
        int i = 1;
        switch (this.f22220) {
            case 4:
                C8236 c8236 = ((C8235) this.f22219).f22744;
                if (c8236.f11580) {
                    c8236.m13745();
                }
                break;
            case 5:
                C8229 c8229 = (C8229) ((C0325) this.f22219).f1093;
                if (c8229.f11580) {
                    AbstractC3737.m8043(new RunnableC8233(c8229, i));
                }
                break;
            case 6:
                C8204 c8204 = ((C8205) this.f22219).f22640;
                c8204.getClass();
                if (c8204.mo13707()) {
                    c8204.m13712();
                }
                break;
            default:
                if (((C8196) this.f22219).f22592.f22575 == null) {
                    AbstractC6321 abstractC6321 = AbstractC8244.f22822;
                }
                break;
        }
        return true;
    }

    @Override // p249.InterfaceC8155
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public void mo9065(Throwable th, InterfaceC6539 interfaceC6539) {
        m13497(Level.ERROR, new C7064(interfaceC6539, 2, th));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public void m13497(Level level, InterfaceC6554 interfaceC6554) {
        boolean zIsTraceEnabled;
        level.getClass();
        InterfaceC9153 interfaceC9153 = (InterfaceC9153) this.f22219;
        switch (AbstractC8126.f22441[level.ordinal()]) {
            case 1:
                zIsTraceEnabled = interfaceC9153.isTraceEnabled(null);
                break;
            case 2:
                zIsTraceEnabled = interfaceC9153.isDebugEnabled(null);
                break;
            case 3:
                zIsTraceEnabled = interfaceC9153.isInfoEnabled(null);
                break;
            case 4:
                zIsTraceEnabled = interfaceC9153.isWarnEnabled(null);
                break;
            case 5:
                zIsTraceEnabled = interfaceC9153.isErrorEnabled(null);
                break;
            case 6:
                zIsTraceEnabled = false;
                break;
            default:
                C4210.m8621();
        }
        if (zIsTraceEnabled) {
            C8154 c8154 = new C8154();
            interfaceC6554.invoke(c8154);
            String str = c8154.f22499;
            Throwable th = c8154.f22498;
            switch (AbstractC8127.f22442[level.ordinal()]) {
                case 1:
                    interfaceC9153.trace(null, str, th);
                    break;
                case 2:
                    interfaceC9153.debug(null, str, th);
                    break;
                case 3:
                    interfaceC9153.info(null, str, th);
                    break;
                case 4:
                    interfaceC9153.warn(null, str, th);
                    break;
                case 5:
                    interfaceC9153.error(null, str, th);
                    break;
                case 6:
                    break;
                default:
                    C4210.m8621();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public void m13498(Class cls, C8361 c8361) {
        Class cls2;
        String str;
        if (cls != null) {
            Class superclass = cls.getSuperclass();
            if (superclass != Object.class && superclass != null && superclass != Enum.class) {
                m13498(superclass, c8361);
            }
            for (Class<?> cls3 : cls.getInterfaces()) {
                if (cls3 != Serializable.class) {
                    m13498(cls3, c8361);
                }
            }
            if (c8361.f23086 != null && c8361.f23105 != null) {
                int i = 0;
                while (true) {
                    Class[] clsArr = c8361.f23086;
                    if (i >= clsArr.length) {
                        break;
                    }
                    if (clsArr[i] == cls) {
                        String[] strArr = c8361.f23105;
                        if (i < strArr.length && (str = strArr[i]) != null && str.length() != 0) {
                            c8361.f23090 = str;
                            break;
                        }
                    }
                    i++;
                }
            }
        }
        Annotation[] annotationArrM5775 = AbstractC2864.m5775(cls);
        InterfaceC8362 interfaceC8362 = null;
        int i2 = 0;
        Annotation annotation = null;
        while (true) {
            int i3 = 1;
            if (i2 >= annotationArrM5775.length) {
                break;
            }
            Annotation annotation2 = annotationArrM5775[i2];
            Class<? extends Annotation> clsAnnotationType = annotation2.annotationType();
            if (interfaceC8362 == null) {
                interfaceC8362 = (InterfaceC8362) AbstractC2864.m5774(annotation2, InterfaceC8362.class);
            }
            if (interfaceC8362 != annotation2) {
                if (clsAnnotationType == InterfaceC8365.class && ((InterfaceC8365) annotation2).value() == JSONCompiler$CompilerOption.LAMBDA) {
                    c8361.f23098 |= 18014398509481984L;
                }
                boolean z = AbstractC2932.f9286;
                String name = clsAnnotationType.getName();
                if (name.equals("com.fasterxml.jackson.annotation.JsonInclude")) {
                    if (z) {
                        AbstractC2864.m5766(annotation2.getClass(), new C2770(annotation2, c8361, 6));
                    }
                } else if (name.equals("com.fasterxml.jackson.databind.annotation.JsonSerialize")) {
                    if (z) {
                        AbstractC2864.m5766(annotation2.getClass(), new C2770(this, annotation2, c8361));
                        if (c8361.f23096 != null && Enum.class.isAssignableFrom(cls)) {
                            c8361.f23102 = true;
                        }
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonFormat")) {
                    if (z) {
                        AbstractC2864.m5766(annotation2.getClass(), new C2770(annotation2, c8361, 8));
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonSubTypes")) {
                    if (z) {
                        AbstractC2864.m5766(annotation2.getClass(), new C2770(annotation2, c8361, 13));
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonPropertyOrder")) {
                    if (z) {
                        Class<?> cls4 = annotation2.getClass();
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        AbstractC2864.m5766(cls4, new C2769(annotation2, c8361, atomicBoolean, i3));
                        String[] strArr2 = c8361.f23101;
                        if (strArr2 == null || strArr2.length == 0) {
                            c8361.f23083 = atomicBoolean.get();
                        }
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonTypeInfo")) {
                    if (z) {
                        AbstractC2864.m5766(annotation2.getClass(), new C2770(annotation2, c8361, 14));
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonTypeName")) {
                    if (z) {
                        AbstractC2864.m5766(annotation2.getClass(), new C2770(annotation2, c8361, 7));
                    }
                } else if (name.equals("com.fasterxml.jackson.annotation.JsonIgnoreProperties")) {
                    if (z) {
                        AbstractC2864.m5766(annotation2.getClass(), new C2770(annotation2, c8361, 12));
                    }
                } else if (name.equals("kotlin.Metadata")) {
                    c8361.f23092 = true;
                    AbstractC2859.m5731(cls, c8361);
                } else if (name.equals("com.alibaba.fastjson.annotation.JSONType")) {
                    annotation = annotation2;
                }
            }
            i2++;
        }
        if (interfaceC8362 == null && (cls2 = (Class) ((C8526) this.f22219).f23714.f23790.get(cls)) != null) {
            Annotation[] annotationArrM57752 = AbstractC2864.m5775(cls2);
            int i4 = 0;
            while (i4 < annotationArrM57752.length) {
                Annotation annotation3 = annotationArrM57752[i4];
                Class<? extends Annotation> clsAnnotationType2 = annotation3.annotationType();
                InterfaceC8362 interfaceC83622 = (InterfaceC8362) AbstractC2864.m5774(annotation3, InterfaceC8362.class);
                if (interfaceC83622 != annotation3 && "com.alibaba.fastjson.annotation.JSONType".equals(clsAnnotationType2.getName())) {
                    annotation = annotation3;
                }
                i4++;
                interfaceC8362 = interfaceC83622;
            }
        }
        if (interfaceC8362 != null) {
            Class[] clsArrSeeAlso = interfaceC8362.seeAlso();
            if (clsArrSeeAlso.length != 0) {
                c8361.f23086 = clsArrSeeAlso;
            }
            String strTypeKey = interfaceC8362.typeKey();
            if (!strTypeKey.isEmpty()) {
                c8361.f23091 = strTypeKey;
            }
            String strTypeName = interfaceC8362.typeName();
            if (!strTypeName.isEmpty()) {
                c8361.f23090 = strTypeName;
            }
            for (JSONWriter$Feature jSONWriter$Feature : interfaceC8362.serializeFeatures()) {
                c8361.f23098 |= jSONWriter$Feature.mask;
            }
            c8361.f23103 = interfaceC8362.naming().name();
            String[] strArrIgnores = interfaceC8362.ignores();
            if (strArrIgnores.length > 0) {
                c8361.f23100 = strArrIgnores;
            }
            String[] strArrIncludes = interfaceC8362.includes();
            if (strArrIncludes.length > 0) {
                c8361.f23093 = strArrIncludes;
            }
            String[] strArrOrders = interfaceC8362.orders();
            if (strArrOrders.length > 0) {
                c8361.f23101 = strArrOrders;
            }
            Class clsSerializer = interfaceC8362.serializer();
            if (InterfaceC8528.class.isAssignableFrom(clsSerializer)) {
                c8361.f23096 = clsSerializer;
                c8361.f23102 = true;
            }
            Class[] clsArrSerializeFilters = interfaceC8362.serializeFilters();
            if (clsArrSerializeFilters.length != 0) {
                c8361.f23094 = clsArrSerializeFilters;
            }
            String str2 = interfaceC8362.format();
            if (!str2.isEmpty()) {
                c8361.f23085 = str2;
            }
            String strLocale = interfaceC8362.locale();
            if (!strLocale.isEmpty()) {
                String[] strArrSplit = strLocale.split(JavaConstant.Dynamic.DEFAULT_NAME);
                if (strArrSplit.length == 2) {
                    c8361.f23084 = new Locale(strArrSplit[0], strArrSplit[1]);
                }
            }
            if (!interfaceC8362.alphabetic()) {
                c8361.f23083 = false;
            }
            if (interfaceC8362.writeEnumAsJavaBean()) {
                c8361.f23102 = true;
            }
            String strRootName = interfaceC8362.rootName();
            if (!strRootName.isEmpty()) {
                c8361.f23081 = strRootName;
            }
            if (c8361.f23080) {
                c8361.f23080 = interfaceC8362.skipTransient();
            }
        } else if (annotation != null) {
            AbstractC2864.m5766(annotation.annotationType(), new C2770(c8361, annotation, 10));
        }
        Class[] clsArr2 = c8361.f23086;
        if (clsArr2 == null || clsArr2.length == 0) {
            return;
        }
        String str3 = c8361.f23090;
        if (str3 == null || str3.length() == 0) {
            for (Class cls5 : c8361.f23086) {
                if (cls5 == cls) {
                    c8361.f23090 = cls.getSimpleName();
                    return;
                }
            }
        }
    }

    @Override // p249.InterfaceC8155
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public void mo9068(InterfaceC6539 interfaceC6539) {
        m13497(Level.ERROR, new C4247(interfaceC6539, 3));
    }

    public /* synthetic */ C8044(Object obj, int i) {
        this.f22220 = i;
        this.f22219 = obj;
    }

    public /* synthetic */ C8044(int i, boolean z) {
        this.f22220 = i;
    }

    public C8044(Context context) {
        this.f22220 = 0;
        this.f22219 = new C7707(context, 9);
    }
}
