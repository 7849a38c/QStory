package androidx.window.layout.adapter.extensions;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import androidx.window.layout.C2588;
import androidx.window.layout.C2589;
import androidx.window.layout.C2597;
import androidx.window.layout.C2598;
import java.util.ArrayList;
import java.util.List;
import p134.C7504;
import p134.C7506;
import p134.C7507;
import p134.InterfaceC7505;
import p134.InterfaceC7510;
import p147.C7562;
import p253.AbstractC8186;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: androidx.window.layout.adapter.extensions.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2578 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static C2597 m5058(C2598 c2598, WindowLayoutInfo windowLayoutInfo) {
        c2598.getClass();
        windowLayoutInfo.getClass();
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        displayFeatures.getClass();
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            C2588 c2588M5060 = foldingFeature instanceof FoldingFeature ? m5060(c2598, foldingFeature) : null;
            if (c2588M5060 != null) {
                arrayList.add(c2588M5060);
            }
        }
        return new C2597(arrayList);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static C2597 m5059(Context context, WindowLayoutInfo windowLayoutInfo) {
        InterfaceC7510 interfaceC7510 = C7507.f20387;
        C7506 c7506 = C7506.f20381;
        C7504 c7504 = C7504.f20379;
        context.getClass();
        windowLayoutInfo.getClass();
        int i = Build.VERSION.SDK_INT;
        InterfaceC7505 interfaceC7505 = i >= 34 ? C7504.f20380 : C7507.f20383;
        AbstractC8186.m13669(1, 2, 4, 8, 16, 32, 64, 128);
        if (i >= 30) {
            if (i >= 34) {
                interfaceC7510 = c7504;
            } else if (i >= 30) {
                interfaceC7510 = c7506;
            }
            return m5058(interfaceC7510.mo12701(context, interfaceC7505), windowLayoutInfo);
        }
        if (i < 29 || !(context instanceof Activity)) {
            C5880.m11227("Display Features are only supported after Q. Display features for non-Activity contexts are not expected to be reported on devices running Q.");
            return null;
        }
        Activity activity = (Activity) context;
        if (i >= 34) {
            interfaceC7510 = c7504;
        } else if (i >= 30) {
            interfaceC7510 = c7506;
        }
        return m5058(interfaceC7510.mo12702(activity, interfaceC7505), windowLayoutInfo);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C2588 m5060(C2598 c2598, FoldingFeature foldingFeature) {
        C2589 c2589;
        C2589 c25892;
        c2598.getClass();
        foldingFeature.getClass();
        int type = foldingFeature.getType();
        if (type == 1) {
            c2589 = C2589.f7765;
        } else {
            if (type != 2) {
                return null;
            }
            c2589 = C2589.f7764;
        }
        int state = foldingFeature.getState();
        if (state == 1) {
            c25892 = C2589.f7767;
        } else {
            if (state != 2) {
                return null;
            }
            c25892 = C2589.f7766;
        }
        Rect bounds = foldingFeature.getBounds();
        bounds.getClass();
        C7562 c7562 = new C7562(bounds);
        Rect rectM5068 = c2598.m5068();
        if (c7562.m12752() == 0 && c7562.m12751() == 0) {
            return null;
        }
        if (c7562.m12751() != rectM5068.width() && c7562.m12752() != rectM5068.height()) {
            return null;
        }
        if (c7562.m12751() < rectM5068.width() && c7562.m12752() < rectM5068.height()) {
            return null;
        }
        if (c7562.m12751() == rectM5068.width() && c7562.m12752() == rectM5068.height()) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        bounds2.getClass();
        return new C2588(new C7562(bounds2), c2589, c25892);
    }
}
