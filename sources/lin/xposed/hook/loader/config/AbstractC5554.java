package lin.xposed.hook.loader.config;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import bsh.classpath.C2604;
import com.alibaba.fastjson2.InterfaceC2915;
import com.alibaba.fastjson2.JSONReader$Feature;
import com.alibaba.fastjson2.reader.C2699;
import com.bumptech.glide.AbstractC3056;
import io.ktor.client.plugins.AbstractC3932;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import p010.AbstractC6151;
import p010.AbstractC6154;
import p024.AbstractC6287;
import p026.AbstractC6289;
import p026.AbstractC6292;
import p035.AbstractC6336;

/* JADX INFO: renamed from: lin.xposed.hook.loader.config.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static Map f15321;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static void m10832(AbstractC6289 abstractC6289) {
        if (AbstractC6336.m11896()) {
            if (f15321 == null) {
                f15321 = new HashMap();
            }
            for (AbstractC6292 abstractC6292 : AbstractC6287.f17373.values()) {
                if (abstractC6292 instanceof AbstractC6289) {
                    m10834(abstractC6292.getItemPath()).setEnabled(((AbstractC6289) abstractC6292).f17374);
                }
            }
            if (abstractC6289 != null) {
                m10834(abstractC6289.getItemPath()).setBypassDefaultLoad(Boolean.TRUE);
            }
            AbstractC0455.m1145(AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540438781291417267L)), InterfaceC2915.m6317(f15321), false);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m10833() {
        if (!new File(AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540438781291417267L))).exists()) {
            m10832(null);
            AbstractC6151.m11561(AbstractC3056.m6668(-3540439232262983347L));
        }
        try {
            Map map = (Map) InterfaceC2915.m6312(AbstractC0455.m1142(AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540438781291417267L))), new C5555(), new JSONReader$Feature[0]);
            f15321 = map;
            if (map == null || map.isEmpty()) {
                throw new RuntimeException(AbstractC3056.m6668(-3540439197903244979L));
            }
            AbstractC6287.f17373.values().forEach(new C2604(1));
        } catch (Exception e) {
            m10832(null);
            AbstractC6154.m11575(e);
            AbstractC6151.m11561(AbstractC3056.m6668(-3540439137773702835L) + e);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static HookItemConfig m10834(String str) {
        return (HookItemConfig) f15321.computeIfAbsent(str, new C2699(12));
    }
}
