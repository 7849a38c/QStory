package p138;

import java.io.Serializable;
import java.security.MessageDigest;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.lang3.time.C5665;
import p175.AbstractC7734;

/* JADX INFO: renamed from: 飘花落叶言子兰哲苏楪世.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7526 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final ConcurrentHashMap f20411 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final ConcurrentHashMap f20410 = new ConcurrentHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static Class m12726(String str, byte[] bArr, ClassLoader classLoader) {
        String strM13029;
        try {
            strM13029 = AbstractC7734.m13029(MessageDigest.getInstance("MD5").digest(bArr));
        } catch (Exception e) {
            System.err.println("[BeanShell] GetMd5ByBytes: " + e);
            strM13029 = null;
        }
        if (strM13029 == null) {
            return null;
        }
        return (Class) f20411.computeIfAbsent(m12727(classLoader, str, strM13029), new C5665(2, (Serializable) bArr, (Object) str, (Object) classLoader));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static String m12727(ClassLoader classLoader, String str, String str2) {
        return str + "#" + str2 + "#" + System.identityHashCode(classLoader);
    }
}
