package p228;

import com.bumptech.glide.Registry$NoModelLoaderAvailableException;
import java.util.ArrayList;
import java.util.HashSet;
import p193.C7823;

/* JADX INFO: renamed from: 飘花落叶言楪世子哲兰苏.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8022 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7823 f22165;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C8013 f22164 = new C8013(10);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final C8012 f22163 = new C8012(2);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ArrayList f22168 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final HashSet f22166 = new HashSet();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8013 f22167 = f22164;

    public C8022(C7823 c7823) {
        this.f22165 = c7823;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final synchronized ArrayList m13470(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (C8025 c8025 : this.f22168) {
            if (!arrayList.contains(c8025.f22179) && c8025.f22180.isAssignableFrom(cls)) {
                arrayList.add(c8025.f22179);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final synchronized InterfaceC8028 m13471(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (C8025 c8025 : this.f22168) {
                if (this.f22166.contains(c8025)) {
                    z = true;
                } else if (c8025.f22180.isAssignableFrom(cls) && c8025.f22179.isAssignableFrom(cls2)) {
                    this.f22166.add(c8025);
                    arrayList.add(c8025.f22178.mo316(this));
                    this.f22166.remove(c8025);
                }
            }
            if (arrayList.size() > 1) {
                C8013 c8013 = this.f22167;
                C7823 c7823 = this.f22165;
                c8013.getClass();
                return new C8018(arrayList, 2, c7823);
            }
            if (arrayList.size() == 1) {
                return (InterfaceC8028) arrayList.get(0);
            }
            if (!z) {
                throw new Registry$NoModelLoaderAvailableException((Class<?>) cls, (Class<?>) cls2);
            }
            return f22163;
        } catch (Throwable th) {
            this.f22166.clear();
            throw th;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final synchronized ArrayList m13472(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (C8025 c8025 : this.f22168) {
                if (!this.f22166.contains(c8025) && c8025.f22180.isAssignableFrom(cls)) {
                    this.f22166.add(c8025);
                    arrayList.add(c8025.f22178.mo316(this));
                    this.f22166.remove(c8025);
                }
            }
        } finally {
        }
        return arrayList;
    }
}
