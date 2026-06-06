package com.android.dx.cf.attrib;

import bsh.C2632;
import com.android.dx.cf.iface.Attribute;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseAttribute implements Attribute {
    private final String name;

    public BaseAttribute(String str) {
        if (str != null) {
            this.name = str;
        } else {
            C2632.m5298("name == null");
            throw null;
        }
    }

    @Override // com.android.dx.cf.iface.Attribute
    public String getName() {
        return this.name;
    }
}
