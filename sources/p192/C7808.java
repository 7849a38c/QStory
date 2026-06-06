package p192;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;
import p007.AbstractC6133;
import p163.InterfaceMenuItemC7656;
import p190.ActionProviderVisibilityListenerC7787;
import p190.C7795;
import p190.MenuItemC7788;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7808 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public CharSequence f21295;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public CharSequence f21296;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public ActionProviderVisibilityListenerC7787 f21297;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public String f21298;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public final /* synthetic */ C7812 f21299;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Menu f21305;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public boolean f21306;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public boolean f21307;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public int f21308;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public String f21309;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public boolean f21310;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public int f21311;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public char f21312;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public int f21313;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public int f21314;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public int f21315;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public int f21316;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public char f21317;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public boolean f21318;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public CharSequence f21320;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public CharSequence f21321;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public int f21322;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public int f21323;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public ColorStateList f21294 = null;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public PorterDuff.Mode f21293 = null;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f21304 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f21303 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public int f21302 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f21301 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public boolean f21300 = true;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public boolean f21319 = true;

    public C7808(C7812 c7812, Menu menu) {
        this.f21299 = c7812;
        this.f21305 = menu;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m13132(MenuItem menuItem) {
        C7812 c7812 = this.f21299;
        Context context = c7812.f21330;
        boolean z = false;
        menuItem.setChecked(this.f21307).setVisible(this.f21306).setEnabled(this.f21310).setCheckable(this.f21315 >= 1).setTitleCondensed(this.f21321).setIcon(this.f21313);
        int i = this.f21311;
        if (i >= 0) {
            menuItem.setShowAsAction(i);
        }
        if (this.f21298 != null) {
            if (context.isRestricted()) {
                C5880.m11233("The android:onClick attribute cannot be used within a restricted context");
                return;
            }
            if (c7812.f21329 == null) {
                c7812.f21329 = C7812.m13137(context);
            }
            Object obj = c7812.f21329;
            String str = this.f21298;
            MenuItemOnMenuItemClickListenerC7809 menuItemOnMenuItemClickListenerC7809 = new MenuItemOnMenuItemClickListenerC7809();
            menuItemOnMenuItemClickListenerC7809.f21326 = obj;
            Class<?> cls = obj.getClass();
            try {
                menuItemOnMenuItemClickListenerC7809.f21325 = cls.getMethod(str, MenuItemOnMenuItemClickListenerC7809.f21324);
                menuItem.setOnMenuItemClickListener(menuItemOnMenuItemClickListenerC7809);
            } catch (Exception e) {
                InflateException inflateException = new InflateException(AbstractC6133.m11549(cls, AbstractC6133.m11550("Couldn't resolve menu item onClick handler ", str, " in class ")));
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.f21315 >= 2) {
            if (menuItem instanceof C7795) {
                C7795 c7795 = (C7795) menuItem;
                c7795.f21224 = (c7795.f21224 & (-5)) | 4;
            } else if (menuItem instanceof MenuItemC7788) {
                MenuItemC7788 menuItemC7788 = (MenuItemC7788) menuItem;
                InterfaceMenuItemC7656 interfaceMenuItemC7656 = menuItemC7788.f21202;
                try {
                    if (menuItemC7788.f21201 == null) {
                        menuItemC7788.f21201 = interfaceMenuItemC7656.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    menuItemC7788.f21201.invoke(interfaceMenuItemC7656, Boolean.TRUE);
                } catch (Exception e2) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e2);
                }
            }
        }
        String str2 = this.f21309;
        if (str2 != null) {
            menuItem.setActionView((View) m13133(str2, C7812.f21328, c7812.f21332));
            z = true;
        }
        int i2 = this.f21308;
        if (i2 > 0) {
            if (z) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i2);
            }
        }
        ActionProviderVisibilityListenerC7787 actionProviderVisibilityListenerC7787 = this.f21297;
        if (actionProviderVisibilityListenerC7787 != null) {
            if (menuItem instanceof InterfaceMenuItemC7656) {
                ((InterfaceMenuItemC7656) menuItem).mo12882(actionProviderVisibilityListenerC7787);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.f21296;
        boolean z2 = menuItem instanceof InterfaceMenuItemC7656;
        if (z2) {
            ((InterfaceMenuItemC7656) menuItem).setContentDescription(charSequence);
        } else {
            menuItem.setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f21295;
        if (z2) {
            ((InterfaceMenuItemC7656) menuItem).setTooltipText(charSequence2);
        } else {
            menuItem.setTooltipText(charSequence2);
        }
        char c = this.f21312;
        int i3 = this.f21316;
        if (z2) {
            ((InterfaceMenuItemC7656) menuItem).setAlphabeticShortcut(c, i3);
        } else {
            menuItem.setAlphabeticShortcut(c, i3);
        }
        char c2 = this.f21317;
        int i4 = this.f21314;
        if (z2) {
            ((InterfaceMenuItemC7656) menuItem).setNumericShortcut(c2, i4);
        } else {
            menuItem.setNumericShortcut(c2, i4);
        }
        PorterDuff.Mode mode = this.f21293;
        if (mode != null) {
            if (z2) {
                ((InterfaceMenuItemC7656) menuItem).setIconTintMode(mode);
            } else {
                menuItem.setIconTintMode(mode);
            }
        }
        ColorStateList colorStateList = this.f21294;
        if (colorStateList != null) {
            if (z2) {
                ((InterfaceMenuItemC7656) menuItem).setIconTintList(colorStateList);
            } else {
                menuItem.setIconTintList(colorStateList);
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object m13133(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.f21299.f21330.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
            return null;
        }
    }
}
