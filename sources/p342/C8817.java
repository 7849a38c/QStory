package p342;

import com.alibaba.fastjson2.InterfaceC2915;
import com.bumptech.glide.AbstractC3056;
import kotlin.reflect.jvm.internal.impl.descriptors.C4484;
import p251.C8179;
import p251.SharedPreferencesC8171;

/* JADX INFO: renamed from: 飘花落叶言苏哲世子楪兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8817 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static String f24808 = AbstractC3056.m6668(-3540498958078201523L);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final SharedPreferencesC8171 f24809;

    public C8817() {
        String strM6668 = AbstractC3056.m6668(-3540716438042201779L);
        AbstractC3056.m6668(-3540469077990723251L);
        C8179 c8179 = new C8179(f24808, strM6668);
        c8179.f22550 = new C4484();
        this.f24809 = c8179.m13648();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m14461(Object obj, String str) {
        AbstractC3056.m6668(-3540535808897601203L);
        AbstractC3056.m6668(-3540425582856916659L);
        boolean z = obj instanceof String;
        SharedPreferencesC8171 sharedPreferencesC8171 = this.f24809;
        if (z) {
            sharedPreferencesC8171.putString(str, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            sharedPreferencesC8171.putInt(str, ((Number) obj).intValue());
            return;
        }
        if (obj instanceof Boolean) {
            sharedPreferencesC8171.putBoolean(str, ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Float) {
            sharedPreferencesC8171.putFloat(str, ((Number) obj).floatValue());
            return;
        }
        if (obj instanceof Long) {
            sharedPreferencesC8171.putLong(str, ((Number) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            sharedPreferencesC8171.m13632(str, ((Number) obj).doubleValue());
        } else if (obj instanceof byte[]) {
            sharedPreferencesC8171.m13628(str, (byte[]) obj);
        } else {
            sharedPreferencesC8171.putString(str, InterfaceC2915.m6317(obj));
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object m14462(Class cls, String str) {
        AbstractC3056.m6668(-3540535808897601203L);
        AbstractC3056.m6668(-3540433554316218035L);
        String string = this.f24809.getString(str, "");
        if (string == null || string.length() == 0) {
            return null;
        }
        return InterfaceC2915.m6311(string, cls);
    }
}
