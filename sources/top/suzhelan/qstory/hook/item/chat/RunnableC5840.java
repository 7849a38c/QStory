package top.suzhelan.qstory.hook.item.chat;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.AbstractC3056;
import io.ktor.client.plugins.AbstractC3932;
import java.io.File;
import p010.AbstractC6151;
import p035.AbstractC6336;
import p392.AbstractC9121;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC5840 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Drawable drawableM11188;
        File file = new File(AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540594478150864563L)));
        if (!file.exists() && (drawableM11188 = C5837.m11188()) != null) {
            AbstractC9121.m14675(drawableM11188, file.getAbsolutePath(), Bitmap.CompressFormat.PNG);
            AbstractC6151.m11561(AbstractC3056.m6668(-3540594443791126195L));
        }
        AbstractC9121.m14663(AbstractC6336.f17458, file.getAbsolutePath());
    }
}
