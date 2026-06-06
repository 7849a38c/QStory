package bsh;

import p007.AbstractC6133;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class UtilTargetError extends UtilEvalError {
    public UtilTargetError(Throwable th) {
        this(th.getMessage(), th);
    }

    @Override // bsh.UtilEvalError
    public EvalError toEvalError(String str, InterfaceC2618 interfaceC2618, CallStack callStack) {
        String string;
        if (str == null) {
            string = getMessage();
        } else {
            StringBuilder sbM11553 = AbstractC6133.m11553(str, ": ");
            sbM11553.append(getMessage());
            string = sbM11553.toString();
        }
        return new TargetError(string, getCause(), interfaceC2618, callStack, false);
    }

    public UtilTargetError(String str, Throwable th) {
        super(str);
        initCause(th);
    }
}
