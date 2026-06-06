package p116;

import androidx.appcompat.app.C0108;
import androidx.compose.foundation.layout.C0640;
import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.C1324;
import androidx.compose.runtime.C1353;
import androidx.compose.runtime.C1369;
import androidx.compose.runtime.InterfaceC1373;
import com.bumptech.glide.AbstractC3056;
import java.util.Arrays;
import kotlin.C5175;
import kotlin.jvm.internal.AbstractC4387;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.types.C4870;
import p052.InterfaceC6539;
import p052.InterfaceC6550;
import p052.InterfaceC6554;
import p089.C7176;
import top.suzhelan.qstory.ui.components.C5958;

/* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7343 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C4870 f19577;

    static {
        int i = 13;
        f19577 = new C4870(new C5958((byte) 0, 5), i, new C7176(2));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final Object m12512(Object[] objArr, InterfaceC7342 interfaceC7342, InterfaceC6539 interfaceC6539, InterfaceC1373 interfaceC1373, int i) {
        return m12513(Arrays.copyOf(objArr, objArr.length), interfaceC7342, interfaceC6539, interfaceC1373, ((i << 3) & 7168) | 384);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final Object m12513(Object[] objArr, InterfaceC7342 interfaceC7342, InterfaceC6539 interfaceC6539, InterfaceC1373 interfaceC1373, int i) {
        Object[] objArr2;
        InterfaceC7342 interfaceC73422;
        final Object obj;
        Object objMo1473;
        C1324 c1324 = (C1324) interfaceC1373;
        long j = c1324.f3836;
        AbstractC3056.m6677(36);
        final String string = Long.toString(j, 36);
        string.getClass();
        interfaceC7342.getClass();
        final InterfaceC7341 interfaceC7341 = (InterfaceC7341) c1324.m2373(AbstractC7344.f19578);
        Object objM2335 = c1324.m2335();
        C1353 c1353 = C1369.f3973;
        if (objM2335 == c1353) {
            Object objMo3750 = (interfaceC7341 == null || (objMo1473 = interfaceC7341.mo1473(string)) == null) ? null : interfaceC7342.mo3750(objMo1473);
            if (objMo3750 == null) {
                objMo3750 = interfaceC6539.invoke();
            }
            objArr2 = objArr;
            interfaceC73422 = interfaceC7342;
            C7337 c7337 = new C7337(interfaceC73422, interfaceC7341, string, objMo3750, objArr2);
            c1324.m2376(c7337);
            objM2335 = c7337;
        } else {
            objArr2 = objArr;
            interfaceC73422 = interfaceC7342;
        }
        final C7337 c73372 = (C7337) objM2335;
        Object objInvoke = Arrays.equals(objArr2, c73372.f19559) ? c73372.f19560 : null;
        if (objInvoke == null) {
            objInvoke = interfaceC6539.invoke();
        }
        boolean zM2368 = c1324.m2368(c73372) | ((((i & 112) ^ 48) > 32 && c1324.m2368(interfaceC73422)) || (i & 48) == 32) | c1324.m2368(interfaceC7341) | c1324.m2350(string) | c1324.m2368(objInvoke) | c1324.m2368(objArr2);
        Object objM23352 = c1324.m2335();
        if (zM2368 || objM23352 == c1353) {
            final Object[] objArr3 = objArr2;
            obj = objInvoke;
            final InterfaceC7342 interfaceC73423 = interfaceC73422;
            InterfaceC6539 interfaceC65392 = new InterfaceC6539() { // from class: 飘花落叶言子世哲苏兰楪.飘花落叶言子楪世苏哲兰
                @Override // p052.InterfaceC6539
                public final Object invoke() {
                    boolean z;
                    C7337 c73373 = c73372;
                    InterfaceC7341 interfaceC73412 = c73373.f19563;
                    InterfaceC7341 interfaceC73413 = interfaceC7341;
                    boolean z2 = true;
                    if (interfaceC73412 != interfaceC73413) {
                        c73373.f19563 = interfaceC73413;
                        z = true;
                    } else {
                        z = false;
                    }
                    String str = c73373.f19564;
                    String str2 = string;
                    if (AbstractC4394.m8917(str, str2)) {
                        z2 = z;
                    } else {
                        c73373.f19564 = str2;
                    }
                    c73373.f19565 = interfaceC73423;
                    c73373.f19560 = obj;
                    c73373.f19559 = objArr3;
                    InterfaceC7334 interfaceC7334 = c73373.f19561;
                    if (interfaceC7334 != null && z2) {
                        ((C0108) interfaceC7334).m402();
                        c73373.f19561 = null;
                        c73373.m12511();
                    }
                    return C5175.f14739;
                }
            };
            c1324.m2376(interfaceC65392);
            objM23352 = interfaceC65392;
        } else {
            obj = objInvoke;
        }
        AbstractC1367.m2492((InterfaceC6539) objM23352, c1324);
        return obj;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C4870 m12514(InterfaceC6550 interfaceC6550, InterfaceC6554 interfaceC6554) {
        C0640 c0640 = new C0640(interfaceC6550, 15);
        AbstractC4387.m8898(1, interfaceC6554);
        return new C4870(c0640, 13, interfaceC6554);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final String m12515(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }
}
