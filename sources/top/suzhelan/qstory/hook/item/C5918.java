package top.suzhelan.qstory.hook.item;

import androidx.compose.material.ripple.RunnableC1107;
import com.bumptech.glide.AbstractC3056;
import io.ktor.client.plugins.AbstractC3932;
import java.io.File;
import p026.AbstractC6289;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C5918 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final String[] f16101 = {AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540400590442221235L)), AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540400568967384755L))};

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final String f16102 = AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540400517427777203L));

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        new Thread(new RunnableC1107(this, 11)).start();
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540400976989277875L) + this.f16102 + AbstractC3056.m6668(-3540400891089931955L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final boolean m11254() {
        File file = new File(this.f16102);
        for (String str : this.f16101) {
            File file2 = new File(str);
            if (file2.exists()) {
                file2.delete();
            }
        }
        return file.exists() && file.isFile();
    }
}
