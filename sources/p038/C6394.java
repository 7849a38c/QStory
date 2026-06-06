package p038;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.compose.ui.platform.RunnableC1898;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import io.ktor.client.plugins.AbstractC3932;
import java.io.File;
import lin.xposed.hook.javaplugin.dialog.ViewOnClickListenerC5532;
import p010.AbstractC6151;
import p026.AbstractC6289;
import p035.AbstractC6336;
import p037.C6361;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6394 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static BitmapDrawable f17546;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C6395 f17549 = new C6395(this);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final String f17548 = AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540507663976910515L));

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static final String f17547 = AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540507629617172147L));

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static Drawable m11923() {
        BitmapDrawable bitmapDrawable = f17546;
        if (bitmapDrawable != null) {
            return bitmapDrawable;
        }
        String str = f17547;
        if (new File(str).exists()) {
            f17546 = AbstractC9121.m14663(AbstractC6336.f17458, str);
        } else {
            AbstractC9121.m14675(AbstractC6336.f17458.getDrawable(R.drawable.voice_icon), str, Bitmap.CompressFormat.PNG);
            f17546 = AbstractC9121.m14663(AbstractC6336.f17458, str);
            AbstractC6151.m11561(AbstractC3056.m6668(-3540507255955017395L));
        }
        return f17546;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        new Thread(new RunnableC1898(10)).start();
        C6361.addOnChatShowListener(this.f17549);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540507195825475251L) + f17548 + AbstractC3056.m6668(-3540507187235540659L);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC5532(11);
    }
}
