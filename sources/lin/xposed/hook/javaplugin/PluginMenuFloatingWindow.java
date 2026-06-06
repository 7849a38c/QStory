package lin.xposed.hook.javaplugin;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import com.alibaba.fastjson2.AbstractC2904;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.google.protobuf.DescriptorProtos$Edition;
import java.util.concurrent.atomic.AtomicBoolean;
import lin.xposed.hook.javaplugin.controller.PluginManager;
import lin.xposed.hook.javaplugin.dialog.PluginMenuDialog;
import p026.AbstractC6292;
import p028.C6297;
import p037.C6361;
import p037.InterfaceC6352;
import p053.AbstractC6557;
import p175.AbstractC7734;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class PluginMenuFloatingWindow extends AbstractC6292 {
    private static ImageView floatingButton;
    private static WindowManager.LayoutParams layoutParams;
    private static WindowManager windowManager;
    public InterfaceC6352 onChatShowListener = new AnonymousClass1();
    public static final String TAG = AbstractC3056.m6668(-3540491918626803379L);
    private static final AtomicBoolean isShowing = new AtomicBoolean();

    /* JADX INFO: renamed from: lin.xposed.hook.javaplugin.PluginMenuFloatingWindow$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public class AnonymousClass1 implements InterfaceC6352 {
        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$hide$1() {
            PluginMenuFloatingWindow.this.hidePluginFloatingWindow();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$show$0() {
            PluginMenuFloatingWindow.this.showPluginFloatingWindow();
        }

        @Override // p037.InterfaceC6352
        public void hide() {
            if (PluginMenuFloatingWindow.this.hasPluginRunning()) {
                new Handler(Looper.getMainLooper()).post(new RunnableC5550(this, 0));
            }
        }

        @Override // p037.InterfaceC6352
        public void show() {
            if (PluginMenuFloatingWindow.this.hasPluginRunning()) {
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC5550(this, 1), 300L);
            }
        }
    }

    private ImageView createIcon(final Context context) {
        ImageView imageView = new ImageView(context);
        floatingButton = imageView;
        imageView.setImageResource(R.drawable.plugin_icon);
        floatingButton.setAdjustViewBounds(true);
        floatingButton.setOnTouchListener(new OnTouchListener(0));
        floatingButton.setOnClickListener(new View.OnClickListener() { // from class: lin.xposed.hook.javaplugin.飘花落叶言子楪世哲苏兰
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PluginMenuFloatingWindow.lambda$createIcon$0(context, view);
            }
        });
        return floatingButton;
    }

    private WindowManager.LayoutParams getWindowManagerParams(Context context) {
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
        layoutParams = layoutParams2;
        layoutParams2.type = DescriptorProtos$Edition.EDITION_2023_VALUE;
        layoutParams2.flags = 8;
        layoutParams2.format = 1;
        layoutParams2.width = AbstractC2904.m6267(context, 30.0f);
        layoutParams.height = AbstractC2904.m6267(context, 30.0f);
        C6297 c6297 = new C6297(AbstractC3056.m6668(-3540491918626803379L));
        int iIntValue = ((Integer) c6297.m11807(0, AbstractC3056.m6668(-3540492434022878899L))).intValue();
        int iIntValue2 = ((Integer) c6297.m11807(0, AbstractC3056.m6668(-3540492403958107827L))).intValue();
        WindowManager.LayoutParams layoutParams3 = layoutParams;
        if (iIntValue == 0) {
            iIntValue = 50;
        }
        layoutParams3.x = iIntValue;
        if (iIntValue2 == 0) {
            iIntValue2 = 50;
        }
        layoutParams3.y = iIntValue2;
        return layoutParams3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasPluginRunning() {
        return PluginManager.getAllRunningPluginLoader().size() != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void hidePluginFloatingWindow() {
        AtomicBoolean atomicBoolean = isShowing;
        if (atomicBoolean.get()) {
            atomicBoolean.set(false);
            try {
                windowManager.removeViewImmediate(floatingButton);
                C6297 c6297 = new C6297(AbstractC3056.m6668(-3540491918626803379L));
                c6297.m11803(Integer.valueOf(layoutParams.x), AbstractC3056.m6668(-3540492434022878899L));
                c6297.m11803(Integer.valueOf(layoutParams.y), AbstractC3056.m6668(-3540492403958107827L));
                c6297.mo11802();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createIcon$0(Context context, View view) {
        PluginCallback.onClickFloatingWindow();
        PluginMenuDialog.showDialog(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void showPluginFloatingWindow() {
        AtomicBoolean atomicBoolean = isShowing;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        try {
            Activity activityM13018 = AbstractC7734.m13018();
            WindowManager windowManager2 = activityM13018.getWindowManager();
            windowManager = windowManager2;
            windowManager2.addView(createIcon(activityM13018), getWindowManagerParams(activityM13018));
        } catch (Exception unused) {
        }
    }

    @Override // p026.AbstractC6292
    public boolean isLoadedByDefault() {
        return true;
    }

    @Override // p026.AbstractC6292
    public void loadHook(ClassLoader classLoader) {
        if (AbstractC6557.m12012()) {
            C6361.addOnChatShowListener(this.onChatShowListener);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public static class OnTouchListener implements View.OnTouchListener {
        int x;
        int y;

        public /* synthetic */ OnTouchListener(int i) {
            this();
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.x = (int) motionEvent.getRawX();
                this.y = (int) motionEvent.getRawY();
                return false;
            }
            if (action != 2) {
                return false;
            }
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            int i = rawX - this.x;
            int i2 = rawY - this.y;
            this.x = rawX;
            this.y = rawY;
            PluginMenuFloatingWindow.layoutParams.x += i;
            PluginMenuFloatingWindow.layoutParams.y += i2;
            PluginMenuFloatingWindow.windowManager.updateViewLayout(view, PluginMenuFloatingWindow.layoutParams);
            return false;
        }

        private OnTouchListener() {
        }
    }
}
