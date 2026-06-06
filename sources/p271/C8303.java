package p271;

import com.google.gson.AbstractC3250;
import com.google.gson.C3252;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import p259.C8240;
import p259.C8241;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8303 extends AbstractC3250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C8304 f22918 = new C8304();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8315 f22919;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Class f22920;

    public C8303(C3252 c3252, AbstractC3250 abstractC3250, Class cls) {
        this.f22919 = new C8315(c3252, abstractC3250, cls);
        this.f22920 = cls;
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) throws IOException {
        if (obj == null) {
            c8240.m13760();
            return;
        }
        c8240.m13754();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f22919.mo7335(c8240, Array.get(obj, i));
        }
        c8240.m13762();
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) throws IOException {
        if (c8241.m13768() == JsonToken.NULL) {
            c8241.m13773();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        c8241.m13777();
        while (c8241.m13782()) {
            arrayList.add(this.f22919.f22945.mo7336(c8241));
        }
        c8241.m13784();
        int size = arrayList.size();
        Class cls = this.f22920;
        if (!cls.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
        }
        Object objNewInstance = Array.newInstance((Class<?>) cls, size);
        for (int i = 0; i < size; i++) {
            Array.set(objNewInstance, i, arrayList.get(i));
        }
        return objNewInstance;
    }
}
