package p028;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import io.ktor.client.plugins.AbstractC3932;

/* JADX INFO: renamed from: 飘花落叶言世哲子兰苏楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6297 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public JSONObject f17380;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f17381;

    public C6297(String str) {
        this.f17381 = str;
        mo11804();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public void mo11802() {
        try {
            AbstractC0455.m1145(mo11805(), this.f17380.toString(), false);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m11803(Object obj, String str) {
        this.f17380.put(str, obj);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public void mo11804() {
        try {
            this.f17380 = JSONObject.parseObject(AbstractC0455.m1142(mo11805()));
        } catch (Exception unused) {
            this.f17380 = new JSONObject();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public String mo11805() {
        return AbstractC3932.m8313() + AbstractC3056.m6668(-3540499331740356275L) + this.f17381;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object m11806(String str) {
        try {
            return this.f17380.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object m11807(Object obj, String str) {
        try {
            if (!this.f17380.containsKey(str)) {
                m11803(obj, str);
            }
            return this.f17380.get(str);
        } catch (Exception unused) {
            return obj;
        }
    }
}
