package p038;

import androidx.compose.runtime.internal.C1245;
import bsh.C2632;
import com.bumptech.glide.AbstractC3056;
import com.google.gson.internal.C3223;
import java.lang.reflect.Method;
import p026.AbstractC6289;
import p032.AbstractC6310;
import p032.AbstractC6314;
import p032.C6312;
import p035.C6335;
import p053.AbstractC6557;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6391 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) throws ClassNotFoundException {
        Method methodM11822;
        boolean zM12012 = AbstractC6557.m12012();
        Class cls = Boolean.TYPE;
        Class cls2 = Void.TYPE;
        if (!zM12012) {
            m11798(AbstractC6310.m11817(AbstractC3056.m6668(-3540512491520151219L), AbstractC3056.m6668(-3540512869477273267L), cls2, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540512757808123571L)), cls, cls}), new C6335(3));
            return;
        }
        Class<?> clsLoadClass = classLoader.loadClass(AbstractC3056.m6668(-3540509506517880499L));
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540509845820296883L));
        Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540509764215918259L));
        Class clsM118333 = AbstractC6314.m11833(AbstractC3056.m6668(-3540512225232178867L));
        C6312 c6312M11821 = C6312.m11821(clsLoadClass);
        C1245 c1245 = c6312M11821.f17407;
        c1245.f3616 = cls2;
        c1245.f3618 = new Class[]{clsM11833, Object.class, clsM118332};
        Method methodM118222 = null;
        try {
            methodM11822 = c6312M11821.m11822();
        } catch (Exception unused) {
            methodM11822 = null;
        }
        if (methodM11822 == null) {
            C6312 c6312M118212 = C6312.m11821(clsLoadClass);
            C1245 c12452 = c6312M118212.f17407;
            c12452.f3616 = cls2;
            c12452.f3618 = new Class[]{clsM11833, Object.class, clsM118332, clsM118333};
            try {
                methodM11822 = c6312M118212.m11822();
            } catch (Exception unused2) {
                methodM11822 = null;
            }
        }
        if (methodM11822 == null) {
            C6312 c6312M118213 = C6312.m11821(clsLoadClass);
            C1245 c12453 = c6312M118213.f17407;
            c12453.f3616 = cls2;
            c12453.f3618 = new Class[]{clsM11833, Object.class, clsM118332, clsM118333, cls};
            try {
                methodM11822 = c6312M118213.m11822();
            } catch (Exception unused3) {
                methodM11822 = null;
            }
        }
        if (methodM11822 == null) {
            C6312 c6312M118214 = C6312.m11821(clsLoadClass);
            C1245 c12454 = c6312M118214.f17407;
            c12454.f3616 = cls2;
            c12454.f3618 = new Class[]{clsM11833, clsM118333, clsM118332, cls};
            try {
                methodM118222 = c6312M118214.m11822();
            } catch (Exception unused4) {
            }
            methodM11822 = methodM118222;
        }
        if (methodM11822 != null) {
            m11798(methodM11822, new C3223(this, clsM118333));
        } else {
            C2632.m5294(AbstractC3056.m6668(-3540512543059758771L));
        }
    }
}
