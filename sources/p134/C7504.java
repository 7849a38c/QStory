package p134;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.WindowManager;
import androidx.window.layout.C2598;
import p147.C7562;

/* JADX INFO: renamed from: 飘花落叶言子兰哲世楪苏.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7504 implements InterfaceC7505, InterfaceC7510 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7504 f20380 = new C7504();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7504 f20379 = new C7504();

    @Override // p134.InterfaceC7505
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public float mo12700(Context context) {
        context.getClass();
        return ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getDensity();
    }

    @Override // p134.InterfaceC7510
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public C2598 mo12701(Context context, InterfaceC7505 interfaceC7505) {
        context.getClass();
        interfaceC7505.getClass();
        WindowManager windowManager = context.isUiContext() ? (WindowManager) context.getSystemService(WindowManager.class) : (WindowManager) context.getApplicationContext().getSystemService(WindowManager.class);
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        bounds.getClass();
        return new C2598(bounds, windowManager.getCurrentWindowMetrics().getDensity());
    }

    @Override // p134.InterfaceC7510
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public C2598 mo12702(Activity activity, InterfaceC7505 interfaceC7505) {
        activity.getClass();
        interfaceC7505.getClass();
        InterfaceC7508.f20389.getClass();
        return new C2598(new C7562(C7509.m12704().mo12703(activity)), interfaceC7505.mo12700(activity));
    }
}
