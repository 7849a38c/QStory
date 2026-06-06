package p040;

import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;

/* JADX INFO: renamed from: 飘花落叶言世哲苏兰楪子.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnTouchListenerC6427 implements View.OnTouchListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public int f17616;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public int f17617;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f17617 = (int) motionEvent.getRawX();
            this.f17616 = (int) motionEvent.getRawY();
            return false;
        }
        if (action != 2) {
            return false;
        }
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        int i = rawX - this.f17617;
        int i2 = rawY - this.f17616;
        this.f17617 = rawX;
        this.f17616 = rawY;
        WindowManager.LayoutParams layoutParams = AbstractC6426.f17613;
        layoutParams.x += i;
        layoutParams.y += i2;
        AbstractC6426.f17612.updateViewLayout(view, AbstractC6426.f17613);
        return false;
    }
}
