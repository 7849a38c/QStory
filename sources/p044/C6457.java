package p044;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.alibaba.fastjson2.AbstractC2904;
import com.google.protobuf.DescriptorProtos$Edition;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: 飘花落叶言世哲苏楪子兰.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6457 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public C6452 f17728;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public WindowManager f17729;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public ViewTreeObserverOnGlobalLayoutListenerC6451 f17730;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f17731;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6450 f17733;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public Activity f17734;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public WindowManager.LayoutParams f17735;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final AtomicBoolean f17732 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final int f17736 = 50;

    public C6457(InterfaceC6450 interfaceC6450, int i) {
        this.f17733 = interfaceC6450;
        this.f17731 = i;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [飘花落叶言世哲苏楪子兰.飘花落叶言子楪世兰苏哲] */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m11946(Activity activity) {
        if (this.f17734 == null) {
            this.f17734 = activity;
        }
        if (this.f17729 == null) {
            this.f17729 = activity.getWindowManager();
        }
        if (this.f17735 == null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.type = DescriptorProtos$Edition.EDITION_2023_VALUE;
            layoutParams.flags = 24;
            layoutParams.format = 1;
            layoutParams.gravity = 49;
            layoutParams.width = -1;
            layoutParams.height = -1;
            this.f17735 = layoutParams;
        }
        if (this.f17728 == null) {
            C6452 c6452 = new C6452(activity);
            this.f17728 = c6452;
            c6452.setClickable(false);
            Drawable drawable = activity.getDrawable(this.f17731);
            C6455 c6455 = new C6455();
            c6455.f17722 = 10.0f;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            drawable.draw(canvas);
            c6455.f17721 = bitmapCreateBitmap;
            int iM6267 = AbstractC2904.m6267(activity, 40.0f);
            c6455.f17722 = 8.0f;
            c6455.f17720 = true;
            c6455.f17721 = C6454.m11944(c6455.f17721, iM6267, iM6267);
            c6455.f17719 = true;
            c6455.f17718 = 5;
            c6455.f17717 = true;
            C6454 c6454 = new C6454(c6455);
            C6452 c64522 = this.f17728;
            c64522.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC6453(c64522, this.f17736, c6454));
        }
        AtomicBoolean atomicBoolean = this.f17732;
        if (atomicBoolean.get()) {
            return;
        }
        this.f17729.addView(this.f17728, this.f17735);
        atomicBoolean.set(true);
        final View decorView = activity.getWindow().getDecorView();
        this.f17730 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: 飘花落叶言世哲苏楪子兰.飘花落叶言子楪世兰苏哲
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                WindowManager.LayoutParams layoutParams2;
                Rect rect = new Rect();
                View view = decorView;
                view.getWindowVisibleDisplayFrame(rect);
                DisplayMetrics displayMetrics = view.getResources().getDisplayMetrics();
                C6457 c6457 = this.f17695;
                InterfaceC6450 interfaceC6450 = c6457.f17733;
                interfaceC6450.mo11942(view.getHeight() - rect.bottom);
                view.getBottom();
                float f = displayMetrics.density;
                Context context = view.getContext();
                int iMo11943 = interfaceC6450.mo11943();
                if (iMo11943 != 0 && (layoutParams2 = c6457.f17735) != null) {
                    layoutParams2.height = context.getResources().getDisplayMetrics().heightPixels - iMo11943;
                    c6457.f17729.updateViewLayout(c6457.f17728, c6457.f17735);
                    return;
                }
                WindowManager.LayoutParams layoutParams3 = c6457.f17735;
                if (layoutParams3 != null) {
                    layoutParams3.height = -1;
                    c6457.f17729.updateViewLayout(c6457.f17728, layoutParams3);
                }
            }
        };
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(this.f17730);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m11947() {
        if (this.f17732.getAndSet(false)) {
            this.f17734.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this.f17730);
            this.f17729.removeViewImmediate(this.f17728);
        }
    }
}
