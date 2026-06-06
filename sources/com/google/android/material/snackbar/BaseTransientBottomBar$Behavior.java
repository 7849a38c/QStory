package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import p075.C6957;
import p124.C7409;
import p306.AbstractC8653;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final C6957 f10575;

    public BaseTransientBottomBar$Behavior() {
        C6957 c6957 = new C6957(21);
        this.f10005 = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.f10004 = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.f10006 = 0;
        this.f10575 = c6957;
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior, p201.AbstractC7871
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final boolean mo7020(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.f10575.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                if (C7409.f20102 == null) {
                    C7409.f20102 = new C7409();
                }
                synchronized (C7409.f20102.f20103) {
                }
            }
        } else if (coordinatorLayout.m3931(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
            if (C7409.f20102 == null) {
                C7409.f20102 = new C7409();
            }
            synchronized (C7409.f20102.f20103) {
            }
        }
        return super.mo7020(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.behavior.SwipeDismissBehavior
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世 */
    public final boolean mo7022(View view) {
        this.f10575.getClass();
        return view instanceof AbstractC8653;
    }
}
