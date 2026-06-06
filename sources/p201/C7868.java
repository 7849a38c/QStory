package p201;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.AbstractC0053;
import androidx.collection.C0276;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
import net.bytebuddy.pool.TypePool;
import p198.AbstractC7845;

/* JADX INFO: renamed from: 飘花落叶言子苏兰哲楪世.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7868 extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final int f21653;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int f21654;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f21655;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f21656;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public boolean f21657;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public AbstractC7871 f21658;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public boolean f21659;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public boolean f21660;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final Rect f21661;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public int f21662;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final int f21663;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public View f21664;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public View f21665;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public int f21666;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public int f21667;

    public C7868(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21657 = false;
        this.f21656 = 0;
        this.f21655 = 0;
        this.f21654 = -1;
        this.f21653 = -1;
        this.f21663 = 0;
        this.f21662 = 0;
        this.f21661 = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7845.f21411);
        this.f21656 = typedArrayObtainStyledAttributes.getInteger(0, 0);
        this.f21653 = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.f21655 = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.f21654 = typedArrayObtainStyledAttributes.getInteger(6, -1);
        this.f21663 = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f21662 = typedArrayObtainStyledAttributes.getInt(4, 0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
        this.f21657 = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f6401;
            AbstractC7871 abstractC7871 = null;
            if (!TextUtils.isEmpty(string)) {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f6401;
                    if (!TextUtils.isEmpty(str2)) {
                        string = AbstractC0053.m163(TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH, str2, string);
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f6398;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f6400);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    abstractC7871 = (AbstractC7871) constructor.newInstance(context, attributeSet);
                } catch (Exception e) {
                    C0276.m847("Could not inflate Behavior subclass ".concat(string), e);
                    throw null;
                }
            }
            this.f21658 = abstractC7871;
        }
        typedArrayObtainStyledAttributes.recycle();
        AbstractC7871 abstractC78712 = this.f21658;
        if (abstractC78712 != null) {
            abstractC78712.mo7040(this);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean m13192(int i) {
        if (i == 0) {
            return this.f21660;
        }
        if (i != 1) {
            return false;
        }
        return this.f21659;
    }

    public C7868() {
        super(-2, -2);
        this.f21657 = false;
        this.f21656 = 0;
        this.f21655 = 0;
        this.f21654 = -1;
        this.f21653 = -1;
        this.f21663 = 0;
        this.f21662 = 0;
        this.f21661 = new Rect();
    }

    public C7868(C7868 c7868) {
        super((ViewGroup.MarginLayoutParams) c7868);
        this.f21657 = false;
        this.f21656 = 0;
        this.f21655 = 0;
        this.f21654 = -1;
        this.f21653 = -1;
        this.f21663 = 0;
        this.f21662 = 0;
        this.f21661 = new Rect();
    }

    public C7868(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f21657 = false;
        this.f21656 = 0;
        this.f21655 = 0;
        this.f21654 = -1;
        this.f21653 = -1;
        this.f21663 = 0;
        this.f21662 = 0;
        this.f21661 = new Rect();
    }

    public C7868(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f21657 = false;
        this.f21656 = 0;
        this.f21655 = 0;
        this.f21654 = -1;
        this.f21653 = -1;
        this.f21663 = 0;
        this.f21662 = 0;
        this.f21661 = new Rect();
    }
}
