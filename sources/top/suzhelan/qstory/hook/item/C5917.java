package top.suzhelan.qstory.hook.item;

import android.os.Environment;
import com.bumptech.glide.AbstractC3056;
import lin.xposed.hook.javaplugin.C5553;
import p026.AbstractC6289;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C5917 extends AbstractC6289 {
    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        m11797(Class.forName(AbstractC3056.m6668(-3540400302679412403L), false, classLoader).getDeclaredMethod(AbstractC3056.m6668(-3540400684931501747L), String.class), new C5553(this));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540400362808954547L).concat(Environment.getExternalStorageDirectory().getAbsolutePath() + AbstractC3056.m6668(-3540399963376996019L));
    }
}
