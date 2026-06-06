package p305;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.android.dx.io.Opcodes;
import p312.C8664;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8646 extends Drawable.ConstantState {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public PorterDuff.Mode f24285;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public ColorStateList f24286;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public ColorStateList f24287;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public ColorStateList f24288;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public C8664 f24289;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public InterfaceC8640 f24290;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public int f24291;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public float f24292;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public int f24293;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Paint.Style f24294;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final float f24295;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public Rect f24296;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public int f24297;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public float f24298;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public float f24299;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public float f24300;

    public C8646(C8646 c8646) {
        this.f24288 = null;
        this.f24287 = null;
        this.f24286 = null;
        this.f24285 = PorterDuff.Mode.SRC_IN;
        this.f24296 = null;
        this.f24295 = 1.0f;
        this.f24299 = 1.0f;
        this.f24297 = Opcodes.CONST_METHOD_TYPE;
        this.f24298 = 0.0f;
        this.f24292 = 0.0f;
        this.f24291 = 0;
        this.f24293 = 0;
        this.f24294 = Paint.Style.FILL_AND_STROKE;
        this.f24290 = c8646.f24290;
        this.f24289 = c8646.f24289;
        this.f24300 = c8646.f24300;
        this.f24288 = c8646.f24288;
        this.f24287 = c8646.f24287;
        this.f24285 = c8646.f24285;
        this.f24286 = c8646.f24286;
        this.f24297 = c8646.f24297;
        this.f24295 = c8646.f24295;
        this.f24293 = c8646.f24293;
        this.f24299 = c8646.f24299;
        this.f24298 = c8646.f24298;
        this.f24292 = c8646.f24292;
        this.f24291 = c8646.f24291;
        this.f24294 = c8646.f24294;
        if (c8646.f24296 != null) {
            this.f24296 = new Rect(c8646.f24296);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        C8648 c8648 = new C8648(this);
        c8648.f24329 = true;
        c8648.f24330 = true;
        return c8648;
    }

    public C8646(InterfaceC8640 interfaceC8640) {
        this.f24288 = null;
        this.f24287 = null;
        this.f24286 = null;
        this.f24285 = PorterDuff.Mode.SRC_IN;
        this.f24296 = null;
        this.f24295 = 1.0f;
        this.f24299 = 1.0f;
        this.f24297 = Opcodes.CONST_METHOD_TYPE;
        this.f24298 = 0.0f;
        this.f24292 = 0.0f;
        this.f24291 = 0;
        this.f24293 = 0;
        this.f24294 = Paint.Style.FILL_AND_STROKE;
        this.f24290 = interfaceC8640;
        this.f24289 = null;
    }
}
