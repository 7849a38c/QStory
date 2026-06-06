package kotlinx.coroutines.internal;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import kotlin.collections.C4345;
import kotlin.sequences.AbstractC5121;
import kotlin.sequences.C5119;
import p093.AbstractC7196;
import p093.C7197;
import p093.C7200;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: kotlinx.coroutines.internal.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5364 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C7197 f14960;

    static {
        String property;
        int i = AbstractC5358.f14941;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            Iterator it = Arrays.asList(new C7200()).iterator();
            it.getClass();
            Iterator it2 = AbstractC5121.m10106(new C5119(new C4345(it, 3))).iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    ((C7200) next).getClass();
                    do {
                        ((C7200) it2.next()).getClass();
                    } while (it2.hasNext());
                }
            }
            if (((C7200) next) == null) {
                C5880.m11233("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
                return;
            }
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                f14960 = new C7197(AbstractC7196.m12412(mainLooper));
            } else {
                C5880.m11233("The main looper is not available");
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
