package top.suzhelan.qstory.hook.item;

import android.os.Bundle;
import androidx.compose.foundation.C1030;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import java.lang.reflect.Field;
import kotlin.jvm.internal.AbstractC4394;
import p064.C6861;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5908 extends XC_MethodHook {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ Object f16092;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Object f16093;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f16094;

    public C5908(Class cls, C5876 c5876) {
        this.f16094 = 1;
        this.f16093 = cls;
        this.f16092 = c5876;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void afterHookedMethod(de.robv.android.xposed.XC_MethodHook.MethodHookParam r10) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: top.suzhelan.qstory.hook.item.C5908.afterHookedMethod(de.robv.android.xposed.XC_MethodHook$MethodHookParam):void");
    }

    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) throws IllegalAccessException {
        switch (this.f16094) {
            case 2:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                Object obj = ((Field) this.f16092).get(methodHookParam.thisObject);
                Bundle bundle = obj instanceof Bundle ? (Bundle) obj : null;
                if (bundle != null && AbstractC4394.m8917(bundle.getString(AbstractC3056.m6668(-3540636714859253427L)), AbstractC3056.m6668(-3540636663319645875L)) && C5946.f16131 != null) {
                    methodHookParam.setResult(Boolean.FALSE);
                    new C6861(new C1030(bundle, (C5946) this.f16093)).start();
                }
                break;
            default:
                super.beforeHookedMethod(methodHookParam);
                break;
        }
    }

    public /* synthetic */ C5908(Object obj, int i, Object obj2) {
        this.f16094 = i;
        this.f16092 = obj;
        this.f16093 = obj2;
    }

    public C5908(Field field, C5946 c5946, ClassLoader classLoader) {
        this.f16094 = 2;
        this.f16092 = field;
        this.f16093 = c5946;
    }
}
