package androidx.compose.ui.platform;

import android.view.View;
import androidx.collection.AbstractC0290;
import androidx.collection.C0236;
import androidx.compose.runtime.AbstractC1372;
import com.davemorrissey.labs.subscaleview.R;

/* JADX INFO: renamed from: androidx.compose.ui.platform.飘花落叶言子兰世哲楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1838 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C0236 f5339;

    static {
        long[] jArr = AbstractC0290.f1007;
        f5339 = new C0236();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final AbstractC1372 m3463(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_composition_context);
        if (tag instanceof AbstractC1372) {
            return (AbstractC1372) tag;
        }
        return null;
    }
}
