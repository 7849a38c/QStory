package p129;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import p234.C8077;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲苏楪.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7483 extends Drawable.ConstantState {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object f20286;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f20287;

    public /* synthetic */ C7483(Object obj, int i) {
        this.f20287 = i;
        this.f20286 = obj;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public boolean canApplyTheme() {
        switch (this.f20287) {
            case 0:
                return ((Drawable.ConstantState) this.f20286).canApplyTheme();
            default:
                return super.canApplyTheme();
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        switch (this.f20287) {
            case 0:
                return ((Drawable.ConstantState) this.f20286).getChangingConfigurations();
            default:
                return 0;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        switch (this.f20287) {
            case 0:
                C7482 c7482 = new C7482(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f20286).newDrawable();
                c7482.f20338 = drawableNewDrawable;
                drawableNewDrawable.setCallback(c7482.f20283);
                return c7482;
            default:
                return new C8077(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        switch (this.f20287) {
            case 0:
                C7482 c7482 = new C7482(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f20286).newDrawable(resources);
                c7482.f20338 = drawableNewDrawable;
                drawableNewDrawable.setCallback(c7482.f20283);
                return c7482;
            default:
                return new C8077(this);
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources, Resources.Theme theme) {
        switch (this.f20287) {
            case 0:
                C7482 c7482 = new C7482(null);
                Drawable drawableNewDrawable = ((Drawable.ConstantState) this.f20286).newDrawable(resources, theme);
                c7482.f20338 = drawableNewDrawable;
                drawableNewDrawable.setCallback(c7482.f20283);
                return c7482;
            default:
                return super.newDrawable(resources, theme);
        }
    }
}
