package p251;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.reflect.jvm.internal.impl.descriptors.C4484;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪兰子苏哲世.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8179 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final ConcurrentHashMap f22549 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public C4484 f22550;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f22551;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f22552;

    public C8179(String str, String str2) {
        if (str == null || str.isEmpty()) {
            C5880.m11230("path is empty");
            throw null;
        }
        if (str2.isEmpty()) {
            C5880.m11230("name is empty");
            throw null;
        }
        this.f22552 = str.endsWith("/") ? str : str.concat("/");
        this.f22551 = str2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final SharedPreferencesC8171 m13648() {
        SharedPreferencesC8171 sharedPreferencesC8171;
        String str = this.f22552 + this.f22551;
        ConcurrentHashMap concurrentHashMap = f22549;
        SharedPreferencesC8171 sharedPreferencesC81712 = (SharedPreferencesC8171) concurrentHashMap.get(str);
        if (sharedPreferencesC81712 != null) {
            return sharedPreferencesC81712;
        }
        synchronized (C8179.class) {
            try {
                sharedPreferencesC8171 = (SharedPreferencesC8171) concurrentHashMap.get(str);
                if (sharedPreferencesC8171 == null) {
                    SharedPreferencesC8171 sharedPreferencesC81713 = new SharedPreferencesC8171(this.f22552, this.f22551, null, this.f22550, 0);
                    concurrentHashMap.put(str, sharedPreferencesC81713);
                    sharedPreferencesC8171 = sharedPreferencesC81713;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sharedPreferencesC8171;
    }
}
