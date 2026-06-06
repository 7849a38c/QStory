package kotlin.reflect.jvm.internal.impl.storage;

import androidx.appcompat.app.C0064;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import net.bytebuddy.description.method.MethodDescription;
import p052.InterfaceC6554;
import p103.AbstractC7271;
import p103.C7273;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.storage.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C4847 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final ConcurrentHashMap f14124;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final InterfaceC6554 f14125;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C4844 f14126;

    public C4847(C4844 c4844, ConcurrentHashMap concurrentHashMap, InterfaceC6554 interfaceC6554) {
        this.f14126 = c4844;
        this.f14124 = concurrentHashMap;
        this.f14125 = interfaceC6554;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static /* synthetic */ void m9591(int i) {
        String str = (i == 3 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 3 || i == 4) ? 2 : 3];
        if (i == 1) {
            objArr[0] = "map";
        } else if (i == 2) {
            objArr[0] = "compute";
        } else if (i == 3 || i == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 3) {
            objArr[1] = "recursionDetected";
        } else if (i != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[1] = "raceCondition";
        }
        if (i != 3 && i != 4) {
            objArr[2] = MethodDescription.CONSTRUCTOR_INTERNAL_NAME;
        }
        String str2 = String.format(str, objArr);
        if (i != 3 && i != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // p052.InterfaceC6554
    public Object invoke(Object obj) throws Throwable {
        Object obj2;
        LockBasedStorageManager$NotValue lockBasedStorageManager$NotValue;
        AssertionError assertionErrorM9592;
        AssertionError assertionErrorM95922;
        C4844 c4844 = this.f14126;
        C4840 c4840 = c4844.f14122;
        InterfaceC4841 interfaceC4841 = c4844.f14123;
        ConcurrentHashMap concurrentHashMap = this.f14124;
        Object obj3 = concurrentHashMap.get(obj);
        Object obj4 = AbstractC7271.f19379;
        AssertionError assertionErrorM9593 = null;
        if (obj3 != null && obj3 != LockBasedStorageManager$NotValue.COMPUTING) {
            AbstractC7271.m12468(obj3);
            if (obj3 == obj4) {
                return null;
            }
            return obj3;
        }
        interfaceC4841.lock();
        try {
            obj2 = concurrentHashMap.get(obj);
            lockBasedStorageManager$NotValue = LockBasedStorageManager$NotValue.COMPUTING;
            if (obj2 == lockBasedStorageManager$NotValue) {
                obj2 = LockBasedStorageManager$NotValue.RECURSION_WAS_DETECTED;
                C0064 c0064Mo9583 = c4844.mo9583(obj, "");
                if (c0064Mo9583 == null) {
                    m9591(3);
                    throw null;
                }
                if (!c0064Mo9583.f138) {
                    return c0064Mo9583.f139;
                }
            }
            if (obj2 == LockBasedStorageManager$NotValue.RECURSION_WAS_DETECTED) {
                C0064 c0064Mo95832 = c4844.mo9583(obj, "");
                if (c0064Mo95832 == null) {
                    m9591(3);
                    throw null;
                }
                if (!c0064Mo95832.f138) {
                    return c0064Mo95832.f139;
                }
            }
        } finally {
        }
        if (obj2 != null) {
            AbstractC7271.m12468(obj2);
            return obj2 != obj4 ? obj2 : null;
        }
        try {
            concurrentHashMap.put(obj, lockBasedStorageManager$NotValue);
            Object objInvoke = this.f14125.invoke(obj);
            if (objInvoke != null) {
                obj4 = objInvoke;
            }
            Object objPut = concurrentHashMap.put(obj, obj4);
            if (objPut == lockBasedStorageManager$NotValue) {
                return objInvoke;
            }
            assertionErrorM9593 = m9593(obj, objPut);
            throw assertionErrorM9593;
        } catch (Throwable th) {
            if (AbstractC7271.m12469(th)) {
                try {
                    Object objRemove = concurrentHashMap.remove(obj);
                    if (objRemove != LockBasedStorageManager$NotValue.COMPUTING) {
                        throw m9595(obj, objRemove);
                    }
                    throw th;
                } finally {
                }
            }
            if (th == assertionErrorM9593) {
                try {
                    concurrentHashMap.remove(obj);
                    c4840.getClass();
                    throw th;
                } finally {
                }
            }
            Object objPut2 = concurrentHashMap.put(obj, new C7273(th));
            if (objPut2 != LockBasedStorageManager$NotValue.COMPUTING) {
                throw m9593(obj, objPut2);
            }
            c4840.getClass();
            throw th;
        }
        interfaceC4841.unlock();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final AssertionError m9592(Object obj, Throwable th) {
        AssertionError assertionError = new AssertionError("Unable to remove " + obj + " under " + this.f14126, th);
        C4844.m9586(assertionError);
        return assertionError;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final AssertionError m9593(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + this.f14126);
        C4844.m9586(assertionError);
        return assertionError;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean m9594(C4686 c4686) {
        Object obj = this.f14124.get(c4686);
        return (obj == null || obj == LockBasedStorageManager$NotValue.COMPUTING) ? false : true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final AssertionError m9595(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Inconsistent key detected. " + LockBasedStorageManager$NotValue.COMPUTING + " is expected, was: " + obj2 + ", most probably race condition detected on input " + obj + " under " + this.f14126);
        C4844.m9586(assertionError);
        return assertionError;
    }
}
