package p035;

import android.view.View;
import androidx.appcompat.app.RunnableC0099;
import com.bumptech.glide.AbstractC3056;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import io.ktor.client.plugins.AbstractC3932;
import java.lang.Thread;
import p026.AbstractC6289;

/* JADX INFO: renamed from: 飘花落叶言世哲楪子兰苏.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6341 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final String f17469 = AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540507410573840051L));

    @Override // p026.AbstractC6292
    public final boolean isLoadedByDefault() {
        return true;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: 飘花落叶言世哲楪子兰苏.飘花落叶言子楪哲苏世兰
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                new Thread(new RunnableC0099(this.f17468, 14, th)).start();
            }
        });
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540505082701565619L) + this.f17469 + AbstractC3056.m6668(-3540505048341827251L);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC3182(this, 14);
    }
}
