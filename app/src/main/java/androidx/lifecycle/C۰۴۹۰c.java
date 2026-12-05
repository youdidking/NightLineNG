package androidx.lifecycle;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۴۹۰c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f۷۴۹۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f۷۴۹۷b;

    public C۰۴۹۰c(int i3, Method method) {
        this.f۷۴۹۶a = i3;
        this.f۷۴۹۷b = method;
        method.setAccessible(true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C۰۴۹۰c)) {
            return false;
        }
        C۰۴۹۰c r5 = (C۰۴۹۰c) obj;
        return this.f۷۴۹۶a == r5.f۷۴۹۶a && this.f۷۴۹۷b.getName().equals(r5.f۷۴۹۷b.getName());
    }

    public final int hashCode() {
        return this.f۷۴۹۷b.getName().hashCode() + (this.f۷۴۹۶a * 31);
    }
}
