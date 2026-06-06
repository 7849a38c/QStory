package com.esotericsoftware.kryo.util;

import com.esotericsoftware.kryo.KryoException;
import com.esotericsoftware.kryo.serializers.C3073;
import com.esotericsoftware.reflectasm.ConstructorAccess;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import p395.InterfaceC9129;
import p399.InterfaceC9150;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class DefaultInstantiatorStrategy implements InterfaceC9150 {
    private InterfaceC9150 fallbackStrategy;

    public DefaultInstantiatorStrategy(InterfaceC9150 interfaceC9150) {
        this.fallbackStrategy = interfaceC9150;
    }

    public InterfaceC9150 getFallbackInstantiatorStrategy() {
        return this.fallbackStrategy;
    }

    @Override // p399.InterfaceC9150
    public InterfaceC9129 newInstantiatorOf(final Class cls) {
        final Constructor declaredConstructor;
        if (!Util.isAndroid && (cls.getEnclosingClass() == null || !cls.isMemberClass() || Modifier.isStatic(cls.getModifiers()))) {
            try {
                final ConstructorAccess constructorAccess = ConstructorAccess.get(cls);
                return new InterfaceC9129() { // from class: com.esotericsoftware.kryo.util.DefaultInstantiatorStrategy.1
                    @Override // p395.InterfaceC9129
                    public Object newInstance() {
                        try {
                            return constructorAccess.newInstance();
                        } catch (Exception e) {
                            C3073.m6909("Error constructing instance of class: ", Util.className(cls), e);
                            return null;
                        }
                    }
                };
            } catch (Exception unused) {
            }
        }
        try {
            try {
                declaredConstructor = cls.getConstructor(null);
            } catch (Exception unused2) {
                declaredConstructor = cls.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
            }
            return new InterfaceC9129() { // from class: com.esotericsoftware.kryo.util.DefaultInstantiatorStrategy.2
                @Override // p395.InterfaceC9129
                public Object newInstance() {
                    try {
                        return declaredConstructor.newInstance(null);
                    } catch (Exception e) {
                        C3073.m6909("Error constructing instance of class: ", Util.className(cls), e);
                        return null;
                    }
                }
            };
        } catch (Exception unused3) {
            InterfaceC9150 interfaceC9150 = this.fallbackStrategy;
            if (interfaceC9150 != null) {
                return interfaceC9150.newInstantiatorOf(cls);
            }
            if (cls.isMemberClass() && !Modifier.isStatic(cls.getModifiers())) {
                throw new KryoException("Class cannot be created (non-static member class): " + Util.className(cls));
            }
            StringBuilder sb = new StringBuilder("Class cannot be created (missing no-arg constructor): " + Util.className(cls));
            if (cls.getSimpleName().equals("")) {
                sb.append("\nNote: This is an anonymous class, which is not serializable by default in Kryo. Possible solutions:\n1. Remove uses of anonymous classes, including double brace initialization, from the containing\nclass. This is the safest solution, as anonymous classes don't have predictable names for serialization.\n2. Register a FieldSerializer for the containing class and call FieldSerializer\nsetIgnoreSyntheticFields(false) on it. This is not safe but may be sufficient temporarily.");
            }
            throw new KryoException(sb.toString());
        }
    }

    public void setFallbackInstantiatorStrategy(InterfaceC9150 interfaceC9150) {
        this.fallbackStrategy = interfaceC9150;
    }

    public DefaultInstantiatorStrategy() {
    }
}
