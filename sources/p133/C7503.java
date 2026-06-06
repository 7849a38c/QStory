package p133;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import androidx.startup.StartupException;
import com.davemorrissey.labs.subscaleview.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p000.AbstractC6084;

/* JADX INFO: renamed from: 飘花落叶言子兰世苏楪哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7503 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final Object f20374 = new Object();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static volatile C7503 f20375;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Context f20376;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final HashSet f20377 = new HashSet();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final HashMap f20378 = new HashMap();

    public C7503(Context context) {
        this.f20376 = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static C7503 m12697(Context context) {
        if (f20375 == null) {
            synchronized (f20374) {
                try {
                    if (f20375 == null) {
                        f20375 = new C7503(context);
                    }
                } finally {
                }
            }
        }
        return f20375;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object m12698(Class cls, HashSet hashSet) {
        Object objMo4314;
        HashMap map = this.f20378;
        if (AbstractC6084.m11396()) {
            try {
                AbstractC6084.m11401(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objMo4314 = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                InterfaceC7502 interfaceC7502 = (InterfaceC7502) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listMo4315 = interfaceC7502.mo4315();
                if (!listMo4315.isEmpty()) {
                    for (Class cls2 : listMo4315) {
                        if (!map.containsKey(cls2)) {
                            m12698(cls2, hashSet);
                        }
                    }
                }
                objMo4314 = interfaceC7502.mo4314(this.f20376);
                hashSet.remove(cls);
                map.put(cls, objMo4314);
            } catch (Throwable th) {
                throw new StartupException(th);
            }
        }
        return objMo4314;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12699(Bundle bundle) {
        HashSet hashSet;
        String string = this.f20376.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    hashSet = this.f20377;
                    if (!zHasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (InterfaceC7502.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    m12698((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new StartupException(e);
            }
        }
    }
}
