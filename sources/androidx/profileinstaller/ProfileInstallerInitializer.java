package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import io.ktor.client.plugins.api.C3885;
import java.util.Collections;
import java.util.List;
import p133.InterfaceC7502;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC7502 {
    @Override // p133.InterfaceC7502
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo4314(Context context) {
        Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC2446(this, context.getApplicationContext()));
        return new C3885(12);
    }

    @Override // p133.InterfaceC7502
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final List mo4315() {
        return Collections.EMPTY_LIST;
    }
}
