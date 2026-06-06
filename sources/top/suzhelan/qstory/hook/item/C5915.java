package top.suzhelan.qstory.hook.item;

import android.content.Context;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.collections.AbstractC4346;
import kotlin.text.AbstractC5138;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p035.AbstractC6336;
import top.suzhelan.qstory.hook.api.C5811;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/飘花落叶言子楪哲兰世苏;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5915 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final String[] f16098 = {AbstractC3056.m6668(-3540616176325643955L), AbstractC3056.m6668(-3540616120491069107L), AbstractC3056.m6668(-3540616038886690483L), AbstractC3056.m6668(-3540616498448191155L)};

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static void m11251(ClassLoader classLoader) {
        String[] strArr = {AbstractC3056.m6668(-3540511898814664371L), AbstractC3056.m6668(-3540615532080549555L), AbstractC3056.m6668(-3540525535335829171L), AbstractC3056.m6668(-3540447422765616819L)};
        String[] strArr2 = {AbstractC3056.m6668(-3540615888562835123L), AbstractC3056.m6668(-3540615845613162163L), AbstractC3056.m6668(-3540615794073554611L), AbstractC3056.m6668(-3540616279404859059L), AbstractC3056.m6668(-3540613023819648691L)};
        for (int i = 0; i < 4; i++) {
            try {
                Method[] declaredMethods = Class.forName(strArr[i], false, classLoader).getDeclaredMethods();
                AbstractC3056.m6668(-3540661110273494707L);
                declaredMethods.getClass();
                for (Method method : declaredMethods) {
                    String name = method.getName();
                    name.getClass();
                    if (AbstractC5138.m10125(name, AbstractC3056.m6668(-3540479746689486515L), false) && AbstractC4346.m8843(name, strArr2)) {
                        XposedBridge.hookMethod(method, new C5906(8));
                    }
                    if (name.equals(AbstractC3056.m6668(-3540613023819648691L))) {
                        XposedBridge.hookMethod(method, new C5906(9));
                    }
                }
            } catch (ClassNotFoundException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final void m11252(C5915 c5915, Object obj, String str) {
        Field declaredField;
        try {
            Class<?> superclass = obj.getClass();
            while (true) {
                if (superclass == null) {
                    declaredField = null;
                    break;
                } else {
                    try {
                        declaredField = superclass.getDeclaredField(str);
                        break;
                    } catch (NoSuchFieldException unused) {
                        superclass = superclass.getSuperclass();
                    }
                }
            }
            if (declaredField == null) {
                return;
            }
            declaredField.setAccessible(true);
            declaredField.set(obj, 0);
        } catch (Exception unused2) {
        }
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        File filesDir;
        AbstractC3056.m6668(-3540495745442664115L);
        classLoader.getClass();
        try {
            Context context = AbstractC6336.f17458;
            if (context != null && (filesDir = context.getFilesDir()) != null) {
                for (String str : f16098) {
                    File file = new File(filesDir.getAbsolutePath() + str);
                    if (file.exists()) {
                        boolean readable = file.setReadable(true, false);
                        boolean writable = file.setWritable(true, false);
                        boolean executable = file.setExecutable(true, false);
                        if (!readable || !writable || !executable) {
                            try {
                                Runtime.getRuntime().exec(AbstractC3056.m6668(-3540616223570284211L) + file.getAbsolutePath());
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
        } catch (Exception unused2) {
        }
        if (this.f17374.booleanValue()) {
            try {
                try {
                    Class.forName(AbstractC3056.m6668(-3540612718876970675L), false, classLoader);
                    m11253(classLoader);
                } catch (Throwable unused3) {
                }
            } catch (ClassNotFoundException unused4) {
                m11251(classLoader);
            }
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540507560897695411L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m11253(ClassLoader classLoader) throws ClassNotFoundException {
        Class<?> cls = Class.forName(AbstractC3056.m6668(-3540612718876970675L), false, classLoader);
        cls.getClass();
        try {
            XposedBridge.hookMethod(cls.getDeclaredMethod(AbstractC3056.m6668(-3540613023819648691L), null), new C5906(10));
        } catch (Exception unused) {
        }
        try {
            XposedBridge.hookMethod(cls.getDeclaredMethod(AbstractC3056.m6668(-3540615721059110579L), null), new C5906(10));
        } catch (Exception unused2) {
        }
        try {
            Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
            AbstractC3056.m6668(-3540615673814470323L);
            declaredConstructors.getClass();
            for (Constructor<?> constructor : declaredConstructors) {
                XposedBridge.hookMethod(constructor, new C5811(this, 2));
            }
        } catch (Exception unused3) {
        }
    }
}
