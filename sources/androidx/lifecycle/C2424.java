package androidx.lifecycle;

import android.app.Application;
import androidx.collection.C0276;
import java.lang.reflect.InvocationTargetException;
import p160.C7630;
import p251.AbstractC8170;
import p305.C8628;
import p383.AbstractC9029;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: androidx.lifecycle.飘花落叶言子苏哲世兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2424 extends C2426 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C8628 f7067 = new C8628(9);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static C2424 f7068;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Application f7069;

    public C2424(Application application) {
        this.f7069 = application;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final AbstractC2425 m4510(Class cls, Application application) {
        if (!AbstractC2396.class.isAssignableFrom(cls)) {
            return AbstractC8170.m13609(cls);
        }
        try {
            AbstractC2425 abstractC2425 = (AbstractC2425) cls.getConstructor(Application.class).newInstance(application);
            abstractC2425.getClass();
            return abstractC2425;
        } catch (IllegalAccessException e) {
            C0276.m847(AbstractC9029.m14588(cls, "Cannot create an instance of "), e);
            return null;
        } catch (InstantiationException e2) {
            C0276.m847(AbstractC9029.m14588(cls, "Cannot create an instance of "), e2);
            return null;
        } catch (NoSuchMethodException e3) {
            C0276.m847(AbstractC9029.m14588(cls, "Cannot create an instance of "), e3);
            return null;
        } catch (InvocationTargetException e4) {
            C0276.m847(AbstractC9029.m14588(cls, "Cannot create an instance of "), e4);
            return null;
        }
    }

    @Override // androidx.lifecycle.C2426, androidx.lifecycle.InterfaceC2427
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final AbstractC2425 mo4511(Class cls, C7630 c7630) {
        if (this.f7069 != null) {
            return mo4347(cls);
        }
        Application application = (Application) c7630.f20727.get(f7067);
        if (application != null) {
            return m4510(cls, application);
        }
        if (!AbstractC2396.class.isAssignableFrom(cls)) {
            return AbstractC8170.m13609(cls);
        }
        C5880.m11230("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }

    @Override // androidx.lifecycle.C2426, androidx.lifecycle.InterfaceC2427
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final AbstractC2425 mo4347(Class cls) {
        Application application = this.f7069;
        if (application != null) {
            return m4510(cls, application);
        }
        C5880.m11227("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }
}
