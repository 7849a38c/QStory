package p258;

import android.app.Activity;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import java.util.Iterator;
import p257.C8208;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰苏子.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnTouchListenerC8238 implements View.OnTouchListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8237 f22778;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ Activity f22779;

    public ViewOnTouchListenerC8238(C8237 c8237, Activity activity) {
        this.f22778 = c8237;
        this.f22779 = activity;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        AbstractC3737 abstractC3737 = this.f22778.f22777;
        Iterator it = AbstractC3737.m8046().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Activity activity = this.f22779;
            if (!zHasNext) {
                if (abstractC3737 instanceof C8208) {
                    return activity.dispatchTouchEvent(motionEvent);
                }
                return false;
            }
            AbstractC3737 abstractC37372 = (AbstractC3737) it.next();
            if (abstractC37372.m8071() == activity && abstractC37372 != abstractC3737 && abstractC37372.f11588 == abstractC3737.f11588 && !(abstractC37372 instanceof C8208) && abstractC37372.m8068() != null) {
                Log.e(">>>", "onTouch: dialog=" + abstractC37372 + "  baseDialog=" + abstractC3737);
                abstractC37372.m8068().dispatchTouchEvent(motionEvent);
                return true;
            }
        }
    }
}
