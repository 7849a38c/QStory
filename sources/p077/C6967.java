package p077;

import android.app.Activity;
import androidx.core.view.C2242;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import kotlin.reflect.InterfaceC5092;
import kotlin.reflect.jvm.internal.AbstractC5061;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.name.C4687;
import kotlin.text.AbstractC5138;
import net.bytebuddy.pool.TypePool;
import p052.InterfaceC6554;
import p070.C6894;
import p147.C7559;
import p147.C7560;

/* JADX INFO: renamed from: 飘花落叶言世楪子哲兰苏.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6967 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ClassLoader f18666;

    public C6967(ClassLoader classLoader) {
        classLoader.getClass();
        this.f18666 = classLoader;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public C2242 m12260(C4687 c4687, C6894 c6894) {
        Class<?> cls;
        C6966 c6966M10042;
        c4687.getClass();
        c6894.getClass();
        String strM10129 = AbstractC5138.m10129(c4687.f13694.f13692.f13689, TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH, '$');
        C4686 c4686 = c4687.f13695;
        if (!c4686.f13692.m9324()) {
            strM10129 = c4686 + TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH + strM10129;
        }
        try {
            cls = Class.forName(strM10129, false, this.f18666);
        } catch (ClassNotFoundException unused) {
            cls = null;
        }
        if (cls == null || (c6966M10042 = AbstractC5061.m10042(cls)) == null) {
            return null;
        }
        return new C2242(c6966M10042, 19);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public C7559 m12261(Object obj, InterfaceC5092 interfaceC5092, Activity activity, InterfaceC6554 interfaceC6554) throws IllegalAccessException, ClassNotFoundException, InvocationTargetException {
        interfaceC5092.getClass();
        activity.getClass();
        C7560 c7560 = new C7560(interfaceC5092, interfaceC6554);
        ClassLoader classLoader = this.f18666;
        Class<?> clsLoadClass = classLoader.loadClass("java.util.function.Consumer");
        clsLoadClass.getClass();
        Object objNewProxyInstance = Proxy.newProxyInstance(classLoader, new Class[]{clsLoadClass}, c7560);
        objNewProxyInstance.getClass();
        Class<?> cls = obj.getClass();
        Class<?> clsLoadClass2 = classLoader.loadClass("java.util.function.Consumer");
        clsLoadClass2.getClass();
        cls.getMethod("addWindowLayoutInfoListener", Activity.class, clsLoadClass2).invoke(obj, activity, objNewProxyInstance);
        Class<?> cls2 = obj.getClass();
        Class<?> clsLoadClass3 = classLoader.loadClass("java.util.function.Consumer");
        clsLoadClass3.getClass();
        return new C7559(cls2.getMethod("removeWindowLayoutInfoListener", clsLoadClass3), obj, objNewProxyInstance);
    }
}
