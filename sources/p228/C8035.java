package p228;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: 飘花落叶言楪世子哲兰苏.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8035 implements InterfaceC8036 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public volatile Map f22202;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Map f22203;

    public C8035(Map map) {
        this.f22203 = Collections.unmodifiableMap(map);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8035) {
            return this.f22203.equals(((C8035) obj).f22203);
        }
        return false;
    }

    public final int hashCode() {
        return this.f22203.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f22203 + '}';
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final HashMap m13486() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f22203.entrySet()) {
            List list = (List) entry.getValue();
            StringBuilder sb = new StringBuilder();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                String str = ((C8034) list.get(i)).f22201;
                if (!TextUtils.isEmpty(str)) {
                    sb.append(str);
                    if (i != list.size() - 1) {
                        sb.append(',');
                    }
                }
            }
            String string = sb.toString();
            if (!TextUtils.isEmpty(string)) {
                map.put((String) entry.getKey(), string);
            }
        }
        return map;
    }

    @Override // p228.InterfaceC8036
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Map mo13487() {
        if (this.f22202 == null) {
            synchronized (this) {
                try {
                    if (this.f22202 == null) {
                        this.f22202 = Collections.unmodifiableMap(m13486());
                    }
                } finally {
                }
            }
        }
        return this.f22202;
    }
}
