package p129;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.collection.C0257;
import java.io.IOException;
import java.util.ArrayDeque;
import kotlin.reflect.jvm.internal.AbstractC5061;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p161.AbstractC7637;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲苏楪.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7491 extends AbstractC7493 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public static final PorterDuff.Mode f20329 = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public boolean f20330;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public ColorFilter f20331;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final Matrix f20332;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final Rect f20333;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public boolean f20334;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final float[] f20335;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public C7488 f20336;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public PorterDuffColorFilter f20337;

    public C7491() {
        this.f20334 = true;
        this.f20335 = new float[9];
        this.f20332 = new Matrix();
        this.f20333 = new Rect();
        C7488 c7488 = new C7488();
        c7488.f20303 = null;
        c7488.f20302 = f20329;
        c7488.f20304 = new C7489();
        this.f20336 = c7488;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f20338;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f20338;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f20333;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f20331;
        if (colorFilter == null) {
            colorFilter = this.f20337;
        }
        Matrix matrix = this.f20332;
        canvas.getMatrix(matrix);
        float[] fArr = this.f20335;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, (int) (rect.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        C7488 c7488 = this.f20336;
        Bitmap bitmap = c7488.f20300;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != c7488.f20300.getHeight()) {
            c7488.f20300 = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            c7488.f20308 = true;
        }
        boolean z = this.f20334;
        C7488 c74882 = this.f20336;
        if (!z) {
            c74882.f20300.eraseColor(0);
            Canvas canvas2 = new Canvas(c74882.f20300);
            C7489 c7489 = c74882.f20304;
            c7489.m12690(c7489.f20323, C7489.f20312, canvas2, iMin, iMin2);
        } else if (c74882.f20308 || c74882.f20307 != c74882.f20303 || c74882.f20306 != c74882.f20302 || c74882.f20311 != c74882.f20301 || c74882.f20310 != c74882.f20304.getRootAlpha()) {
            C7488 c74883 = this.f20336;
            c74883.f20300.eraseColor(0);
            Canvas canvas3 = new Canvas(c74883.f20300);
            C7489 c74892 = c74883.f20304;
            c74892.m12690(c74892.f20323, C7489.f20312, canvas3, iMin, iMin2);
            C7488 c74884 = this.f20336;
            c74884.f20307 = c74884.f20303;
            c74884.f20306 = c74884.f20302;
            c74884.f20310 = c74884.f20304.getRootAlpha();
            c74884.f20311 = c74884.f20301;
            c74884.f20308 = false;
        }
        C7488 c74885 = this.f20336;
        if (c74885.f20304.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (c74885.f20309 == null) {
                Paint paint2 = new Paint();
                c74885.f20309 = paint2;
                paint2.setFilterBitmap(true);
            }
            c74885.f20309.setAlpha(c74885.f20304.getRootAlpha());
            c74885.f20309.setColorFilter(colorFilter);
            paint = c74885.f20309;
        }
        canvas.drawBitmap(c74885.f20300, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f20338;
        return drawable != null ? drawable.getAlpha() : this.f20336.f20304.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f20338;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        return this.f20336.getChangingConfigurations() | super.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f20338;
        return drawable != null ? drawable.getColorFilter() : this.f20331;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f20338 != null) {
            return new C7490(this.f20338.getConstantState());
        }
        this.f20336.f20305 = getChangingConfigurations();
        return this.f20336;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f20338;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f20336.f20304.f20326;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f20338;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f20336.f20304.f20322;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f20338;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i;
        int i2;
        int i3;
        int i4;
        Drawable drawable = this.f20338;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        C7488 c7488 = this.f20336;
        c7488.f20304 = new C7489();
        TypedArray typedArrayM12862 = AbstractC7637.m12862(resources, theme, attributeSet, AbstractC7487.f20299);
        C7488 c74882 = this.f20336;
        C7489 c7489 = c74882.f20304;
        int i5 = !AbstractC7637.m12858(xmlPullParser, "tintMode") ? -1 : typedArrayM12862.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i6 = 3;
        if (i5 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i5 != 5) {
            if (i5 != 9) {
                switch (i5) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        c74882.f20302 = mode;
        ColorStateList colorStateListM12860 = AbstractC7637.m12860(typedArrayM12862, xmlPullParser, theme);
        if (colorStateListM12860 != null) {
            c74882.f20303 = colorStateListM12860;
        }
        boolean z = c74882.f20301;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = typedArrayM12862.getBoolean(5, z);
        }
        c74882.f20301 = z;
        float f = c7489.f20327;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = typedArrayM12862.getFloat(7, f);
        }
        c7489.f20327 = f;
        float f2 = c7489.f20324;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = typedArrayM12862.getFloat(8, f2);
        }
        c7489.f20324 = f2;
        if (c7489.f20327 <= 0.0f) {
            throw new XmlPullParserException(typedArrayM12862.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayM12862.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        c7489.f20322 = typedArrayM12862.getDimension(3, c7489.f20322);
        int i7 = 2;
        float dimension = typedArrayM12862.getDimension(2, c7489.f20326);
        c7489.f20326 = dimension;
        if (c7489.f20322 <= 0.0f) {
            throw new XmlPullParserException(typedArrayM12862.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayM12862.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = c7489.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = typedArrayM12862.getFloat(4, alpha);
        }
        c7489.setAlpha(alpha);
        String string = typedArrayM12862.getString(0);
        if (string != null) {
            c7489.f20320 = string;
            c7489.f20321.put(string, c7489);
        }
        typedArrayM12862.recycle();
        c7488.f20305 = getChangingConfigurations();
        int i8 = 1;
        c7488.f20308 = true;
        C7488 c74883 = this.f20336;
        C7489 c74892 = c74883.f20304;
        ArrayDeque arrayDeque = new ArrayDeque();
        C7497 c7497 = c74892.f20323;
        C0257 c0257 = c74892.f20321;
        arrayDeque.push(c7497);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i8 && (xmlPullParser.getDepth() >= depth || eventType != i6)) {
            if (eventType == i7) {
                String name = xmlPullParser.getName();
                C7497 c74972 = (C7497) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    C7496 c7496 = new C7496();
                    c7496.f20343 = 0.0f;
                    c7496.f20348 = 1.0f;
                    c7496.f20347 = 1.0f;
                    c7496.f20351 = 0.0f;
                    c7496.f20352 = 1.0f;
                    c7496.f20349 = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    c7496.f20350 = cap;
                    Paint.Join join = Paint.Join.MITER;
                    c7496.f20346 = join;
                    c7496.f20345 = 4.0f;
                    TypedArray typedArrayM128622 = AbstractC7637.m12862(resources, theme, attributeSet, AbstractC7487.f20297);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = typedArrayM128622.getString(0);
                        if (string2 != null) {
                            c7496.f20340 = string2;
                        }
                        String string3 = typedArrayM128622.getString(2);
                        if (string3 != null) {
                            c7496.f20341 = AbstractC5061.m10044(string3);
                        }
                        c7496.f20342 = AbstractC7637.m12859(typedArrayM128622, xmlPullParser, theme, "fillColor", 1);
                        float f3 = c7496.f20347;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = typedArrayM128622.getFloat(12, f3);
                        }
                        c7496.f20347 = f3;
                        int i9 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayM128622.getInt(8, -1) : -1;
                        c7496.f20350 = i9 != 0 ? i9 != 1 ? i9 != 2 ? c7496.f20350 : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i10 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayM128622.getInt(9, -1) : -1;
                        c7496.f20346 = i10 != 0 ? i10 != 1 ? i10 != 2 ? c7496.f20346 : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = c7496.f20345;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = typedArrayM128622.getFloat(10, f4);
                        }
                        c7496.f20345 = f4;
                        c7496.f20344 = AbstractC7637.m12859(typedArrayM128622, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = c7496.f20348;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = typedArrayM128622.getFloat(11, f5);
                        }
                        c7496.f20348 = f5;
                        float f6 = c7496.f20343;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = typedArrayM128622.getFloat(4, f6);
                        }
                        c7496.f20343 = f6;
                        float f7 = c7496.f20352;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = typedArrayM128622.getFloat(6, f7);
                        }
                        c7496.f20352 = f7;
                        float f8 = c7496.f20349;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = typedArrayM128622.getFloat(7, f8);
                        }
                        c7496.f20349 = f8;
                        float f9 = c7496.f20351;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = typedArrayM128622.getFloat(5, f9);
                        }
                        c7496.f20351 = f9;
                        int i11 = c7496.f20339;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i11 = typedArrayM128622.getInt(13, i11);
                        }
                        c7496.f20339 = i11;
                    }
                    typedArrayM128622.recycle();
                    c74972.f20357.add(c7496);
                    if (c7496.getPathName() != null) {
                        c0257.put(c7496.getPathName(), c7496);
                    }
                    c74883.f20305 = c74883.f20305;
                    i4 = 1;
                    z2 = false;
                } else {
                    if ("clip-path".equals(name)) {
                        C7492 c7492 = new C7492();
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                            TypedArray typedArrayM128623 = AbstractC7637.m12862(resources, theme, attributeSet, AbstractC7487.f20296);
                            String string4 = typedArrayM128623.getString(0);
                            if (string4 != null) {
                                c7492.f20340 = string4;
                            }
                            String string5 = typedArrayM128623.getString(1);
                            if (string5 != null) {
                                c7492.f20341 = AbstractC5061.m10044(string5);
                            }
                            c7492.f20339 = !AbstractC7637.m12858(xmlPullParser, "fillType") ? 0 : typedArrayM128623.getInt(2, 0);
                            typedArrayM128623.recycle();
                        }
                        c74972.f20357.add(c7492);
                        if (c7492.getPathName() != null) {
                            c0257.put(c7492.getPathName(), c7492);
                        }
                        c74883.f20305 = c74883.f20305;
                    } else if ("group".equals(name)) {
                        C7497 c74973 = new C7497();
                        TypedArray typedArrayM128624 = AbstractC7637.m12862(resources, theme, attributeSet, AbstractC7487.f20298);
                        float f10 = c74973.f20356;
                        if (AbstractC7637.m12858(xmlPullParser, "rotation")) {
                            f10 = typedArrayM128624.getFloat(5, f10);
                        }
                        c74973.f20356 = f10;
                        i4 = 1;
                        c74973.f20355 = typedArrayM128624.getFloat(1, c74973.f20355);
                        c74973.f20354 = typedArrayM128624.getFloat(2, c74973.f20354);
                        float f11 = c74973.f20353;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                            f11 = typedArrayM128624.getFloat(3, f11);
                        }
                        c74973.f20353 = f11;
                        float f12 = c74973.f20360;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                            f12 = typedArrayM128624.getFloat(4, f12);
                        }
                        c74973.f20360 = f12;
                        float f13 = c74973.f20359;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                            f13 = typedArrayM128624.getFloat(6, f13);
                        }
                        c74973.f20359 = f13;
                        float f14 = c74973.f20362;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                            f14 = typedArrayM128624.getFloat(7, f14);
                        }
                        c74973.f20362 = f14;
                        String string6 = typedArrayM128624.getString(0);
                        if (string6 != null) {
                            c74973.f20361 = string6;
                        }
                        c74973.m12694();
                        typedArrayM128624.recycle();
                        c74972.f20357.add(c74973);
                        arrayDeque.push(c74973);
                        if (c74973.getGroupName() != null) {
                            c0257.put(c74973.getGroupName(), c74973);
                        }
                        c74883.f20305 = c74883.f20305;
                    }
                    i4 = 1;
                }
                i3 = i4;
                i2 = 3;
            } else {
                i = depth;
                i2 = i6;
                i3 = 1;
                if (eventType == i2 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i6 = i2;
            i8 = i3;
            depth = i;
            i7 = 2;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.f20337 = m12691(c7488.f20303, c7488.f20302);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f20338;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f20338;
        return drawable != null ? drawable.isAutoMirrored() : this.f20336.f20301;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f20338;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        C7488 c7488 = this.f20336;
        if (c7488 == null) {
            return false;
        }
        C7489 c7489 = c7488.f20304;
        if (c7489.f20319 == null) {
            c7489.f20319 = Boolean.valueOf(c7489.f20323.mo12693());
        }
        if (c7489.f20319.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.f20336.f20303;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f20338;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f20330 && super.mutate() == this) {
            C7488 c7488 = this.f20336;
            C7488 c74882 = new C7488();
            c74882.f20303 = null;
            c74882.f20302 = f20329;
            if (c7488 != null) {
                c74882.f20305 = c7488.f20305;
                C7489 c7489 = new C7489(c7488.f20304);
                c74882.f20304 = c7489;
                if (c7488.f20304.f20314 != null) {
                    c7489.f20314 = new Paint(c7488.f20304.f20314);
                }
                if (c7488.f20304.f20315 != null) {
                    c74882.f20304.f20315 = new Paint(c7488.f20304.f20315);
                }
                c74882.f20303 = c7488.f20303;
                c74882.f20302 = c7488.f20302;
                c74882.f20301 = c7488.f20301;
            }
            this.f20336 = c74882;
            this.f20330 = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f20338;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = this.f20338;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        C7488 c7488 = this.f20336;
        ColorStateList colorStateList = c7488.f20303;
        if (colorStateList == null || (mode = c7488.f20302) == null) {
            z = false;
        } else {
            this.f20337 = m12691(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        C7489 c7489 = c7488.f20304;
        if (c7489.f20319 == null) {
            c7489.f20319 = Boolean.valueOf(c7489.f20323.mo12693());
        }
        if (c7489.f20319.booleanValue()) {
            boolean zMo12692 = c7488.f20304.f20323.mo12692(iArr);
            c7488.f20308 |= zMo12692;
            if (zMo12692) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = this.f20338;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.f20338;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.f20336.f20304.getRootAlpha() != i) {
            this.f20336.f20304.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = this.f20338;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.f20336.f20301 = z;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f20338;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f20331 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = this.f20338;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f20338;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        C7488 c7488 = this.f20336;
        if (c7488.f20303 != colorStateList) {
            c7488.f20303 = colorStateList;
            this.f20337 = m12691(colorStateList, c7488.f20302);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f20338;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        C7488 c7488 = this.f20336;
        if (c7488.f20302 != mode) {
            c7488.f20302 = mode;
            this.f20337 = m12691(c7488.f20303, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = this.f20338;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f20338;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final PorterDuffColorFilter m12691(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public C7491(C7488 c7488) {
        this.f20334 = true;
        this.f20335 = new float[9];
        this.f20332 = new Matrix();
        this.f20333 = new Rect();
        this.f20336 = c7488;
        this.f20337 = m12691(c7488.f20303, c7488.f20302);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f20338;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
