package p134;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.WindowManager;
import androidx.window.layout.C2598;
import p147.C7562;

/* JADX INFO: renamed from: 飘花落叶言子兰哲世楪苏.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7506 implements InterfaceC7508, InterfaceC7510 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7506 f20382 = new C7506();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7506 f20381 = new C7506();

    @Override // p134.InterfaceC7510
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public C2598 mo12701(Context context, InterfaceC7505 interfaceC7505) {
        context.getClass();
        interfaceC7505.getClass();
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        float f = context.getResources().getDisplayMetrics().density;
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        bounds.getClass();
        return new C2598(bounds, f);
    }

    @Override // p134.InterfaceC7510
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public C2598 mo12702(Activity activity, InterfaceC7505 interfaceC7505) {
        activity.getClass();
        interfaceC7505.getClass();
        InterfaceC7508.f20389.getClass();
        return new C2598(new C7562(C7509.m12704().mo12703(activity)), interfaceC7505.mo12700(activity));
    }

    @Override // p134.InterfaceC7508
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public Rect mo12703(Activity activity) {
        activity.getClass();
        Rect bounds = ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
        bounds.getClass();
        return bounds;
    }
}
