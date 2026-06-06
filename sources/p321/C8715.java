package p321;

import androidx.compose.material.ripple.RunnableC1107;
import com.bumptech.glide.AbstractC3056;
import io.ktor.client.plugins.AbstractC3932;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import p024.AbstractC6287;
import p036.AbstractC6350;
import p331.C8795;
import p336.AbstractC8801;

/* JADX INFO: renamed from: 飘花落叶言苏世兰子哲楪.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C8715 extends AbstractC8801 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final String[] f24579 = {AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540416078094290611L)), AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540416026554683059L))};

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final String f24580 = AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540415949245271731L));

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static String m14392() {
        List arrayList;
        List arrayList2;
        C8715 c8715 = (C8715) AbstractC6287.f17373.get(C8715.class);
        if (c8715 == null) {
            return AbstractC3056.m6668(-3540415906295598771L);
        }
        try {
            arrayList = Files.readAllLines(Paths.get(c8715.f24580, new String[0]));
        } catch (IOException unused) {
            arrayList = new ArrayList();
        }
        if (arrayList.isEmpty() || !c8715.m14393()) {
            AbstractC6350.m11904(AbstractC3056.m6668(-3540399039959027379L), c8715.f24580);
            try {
                arrayList2 = Files.readAllLines(Paths.get(c8715.f24580, new String[0]));
            } catch (IOException unused2) {
                arrayList2 = new ArrayList();
            }
            arrayList = arrayList2;
        }
        Object obj = arrayList.get((int) (Math.random() * ((double) arrayList.size())));
        while (true) {
            String str = (String) obj;
            if (!str.isEmpty() && !str.startsWith(AbstractC3056.m6668(-3540400972694310579L))) {
                return str;
            }
            obj = arrayList.get((int) (Math.random() * ((double) arrayList.size())));
        }
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        new Thread(new RunnableC1107(this, 28)).start();
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540416417396706995L) + this.f24580 + AbstractC3056.m6668(-3540400891089931955L);
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final boolean mo11255(C8795 c8795) {
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final boolean m14393() {
        File file = new File(this.f24580);
        for (String str : this.f24579) {
            File file2 = new File(str);
            if (file2.exists()) {
                file2.delete();
            }
        }
        return file.exists() && file.isFile();
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final boolean mo11257(C8795 c8795) {
        return c8795.f24756.intValue() > 0;
    }
}
