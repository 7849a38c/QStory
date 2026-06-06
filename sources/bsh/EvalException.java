package bsh;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class EvalException extends EvalError {
    public EvalException(String str, InterfaceC2618 interfaceC2618, CallStack callStack, Throwable th) {
        super(str, interfaceC2618, callStack, th);
    }

    public EvalException(String str, InterfaceC2618 interfaceC2618, CallStack callStack) {
        super(str, interfaceC2618, callStack);
    }

    @Override // bsh.EvalError
    public EvalException reThrow(String str) {
        prependMessage(str);
        return this;
    }
}
