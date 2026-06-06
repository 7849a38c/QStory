package p373;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Parcelable;
import androidx.core.util.C2187;
import com.bumptech.glide.AbstractC3065;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import org.apache.commons.lang3.event.EventListenerSupport;
import p381.AbstractC8993;

/* JADX INFO: renamed from: 飘花落叶言苏子哲楪世兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8970 implements InvocationHandler {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Object f25212;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f25213;

    public /* synthetic */ C8970(Object obj, int i) {
        this.f25213 = i;
        this.f25212 = obj;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        int i = this.f25213;
        C2187 c2187 = null;
        Object obj2 = this.f25212;
        switch (i) {
            case 0:
                Iterator it = ((EventListenerSupport) obj2).listeners.iterator();
                while (it.hasNext()) {
                    method.invoke(it.next(), objArr);
                }
                return null;
            default:
                try {
                    if (objArr == null) {
                        return method.invoke(obj2, null);
                    }
                    if (method.getName().equals("startActivity")) {
                        int i2 = 0;
                        while (true) {
                            if (i2 < objArr.length) {
                                if (objArr[i2] instanceof Intent) {
                                    c2187 = new C2187(Integer.valueOf(i2), (Intent) objArr[i2]);
                                } else {
                                    i2++;
                                }
                            }
                        }
                        if (c2187 != null) {
                            Object obj3 = c2187.f6458;
                            Intent intent = (Intent) obj3;
                            ComponentName component = intent.getComponent();
                            if (component != null) {
                                String packageName = component.getPackageName();
                                String className = component.getClassName();
                                if (packageName.equals(AbstractC3065.f9795.getPackageName()) && AbstractC8993.m14586(className)) {
                                    Intent intent2 = new Intent();
                                    intent2.setClassName(component.getPackageName(), AbstractC8993.f25282);
                                    String stringExtra = intent.getStringExtra("proxy_target_activity");
                                    if (stringExtra != null) {
                                        intent2.setClassName(component.getPackageName(), stringExtra);
                                    }
                                    intent2.putExtra(AbstractC8993.f25281, (Parcelable) obj3);
                                    objArr[((Integer) c2187.f6459).intValue()] = intent2;
                                }
                            }
                        }
                    }
                    return method.invoke(obj2, objArr);
                } catch (InvocationTargetException e) {
                    throw e.getTargetException();
                }
        }
    }
}
