package p214;

import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.compose.ui.contentcapture.InterfaceC1419;
import androidx.core.os.AbstractC2175;
import p164.AbstractC7661;

/* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7949 implements InterfaceC1419 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final View f22021;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object f22022;

    public C7949(ContentCaptureSession contentCaptureSession, View view) {
        this.f22022 = contentCaptureSession;
        this.f22021 = view;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AutofillId m13408(long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            return AbstractC2175.m3956(AbstractC7661.m12930(this.f22022), this.f22021.getAutofillId(), j);
        }
        return null;
    }
}
