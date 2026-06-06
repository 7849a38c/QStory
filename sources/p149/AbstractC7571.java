package p149;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.C0257;
import androidx.collection.C0276;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: 飘花落叶言子兰苏楪世哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7571 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C0257 f20509;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C0257 f20510;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C0257 f20511;

    public AbstractC7571(C0257 c0257, C0257 c02572, C0257 c02573) {
        this.f20511 = c0257;
        this.f20510 = c02572;
        this.f20509 = c02573;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final Parcelable m12759(Parcelable parcelable, int i) {
        if (!mo12756(i)) {
            return parcelable;
        }
        return ((C7570) this).f20502.readParcelable(C7570.class.getClassLoader());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public abstract boolean mo12756(int i);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Method m12760(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        C0257 c0257 = this.f20510;
        Method method = (Method) c0257.get(name);
        if (method != null) {
            return method;
        }
        Class clsM12762 = m12762(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM12762.getDeclaredMethod("write", cls, AbstractC7571.class);
        c0257.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Method m12761(String str) throws NoSuchMethodException {
        C0257 c0257 = this.f20511;
        Method method = (Method) c0257.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, AbstractC7571.class.getClassLoader()).getDeclaredMethod("read", AbstractC7571.class);
        c0257.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Class m12762(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        C0257 c0257 = this.f20509;
        Class cls2 = (Class) c0257.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        c0257.put(cls.getName(), cls3);
        return cls3;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public abstract C7570 mo12757();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public abstract void mo12758(int i);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final InterfaceC7569 m12763() {
        String string = ((C7570) this).f20502.readString();
        if (string == null) {
            return null;
        }
        try {
            return (InterfaceC7569) m12761(string).invoke(null, mo12757());
        } catch (ClassNotFoundException e) {
            C0276.m847("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            C0276.m847("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            C0276.m847("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            C0276.m847("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void m12764(InterfaceC7569 interfaceC7569) {
        if (interfaceC7569 == null) {
            ((C7570) this).f20502.writeString(null);
            return;
        }
        try {
            ((C7570) this).f20502.writeString(m12762(interfaceC7569.getClass()).getName());
            C7570 c7570Mo12757 = mo12757();
            try {
                m12760(interfaceC7569.getClass()).invoke(null, interfaceC7569, c7570Mo12757);
                Parcel parcel = c7570Mo12757.f20502;
                int i = c7570Mo12757.f20507;
                if (i >= 0) {
                    int i2 = c7570Mo12757.f20503.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                C0276.m847("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                C0276.m847("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                C0276.m847("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                C0276.m847("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            C0276.m847(interfaceC7569.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
