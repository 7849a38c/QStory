package p131;

import androidx.activity.AbstractC0053;
import androidx.compose.runtime.AbstractC1390;
import androidx.compose.runtime.C1334;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import kotlin.InterfaceC5168;
import kotlin.Result;
import p088.C7163;
import p142.InterfaceC7533;

/* JADX INFO: renamed from: 飘花落叶言子兰世楪苏哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7500 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final AbstractC1390 f20373;

    static {
        Object objM162;
        AbstractC1390 abstractC1390;
        try {
            ClassLoader classLoader = InterfaceC7533.class.getClassLoader();
            classLoader.getClass();
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            annotations.getClass();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof AbstractC1390) {
                        abstractC1390 = (AbstractC1390) objInvoke;
                    }
                } else if (annotations[i] instanceof InterfaceC5168) {
                    break;
                } else {
                    i++;
                }
            }
            abstractC1390 = null;
            objM162 = Result.m8755constructorimpl(abstractC1390);
        } catch (Throwable th) {
            objM162 = AbstractC0053.m162(th);
        }
        AbstractC1390 c1334 = (AbstractC1390) (Result.m8761isFailureimpl(objM162) ? null : objM162);
        if (c1334 == null) {
            c1334 = new C1334(new C7163(8));
        }
        f20373 = c1334;
    }
}
