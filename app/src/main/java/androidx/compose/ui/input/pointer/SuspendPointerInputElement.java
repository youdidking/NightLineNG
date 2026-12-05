package androidx.compose.ui.input.pointer;

import T.p;
import java.util.Arrays;
import p۰۴۱l2.e;
import p۰۴۳m0.C;
import p۰۴۵m2.j;
import p۰۶۲s0.U;

/* JADX INFO: loaded from: classes.dex */
public final class SuspendPointerInputElement extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f۷۲۳۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f۷۲۳۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f۷۲۳۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f۷۲۴۰e;

    public SuspendPointerInputElement(Object obj, Object obj2, e eVar, int i3) {
        obj2 = (i3 & 2) != 0 ? null : obj2;
        this.f۷۲۳۷b = obj;
        this.f۷۲۳۸c = obj2;
        this.f۷۲۳۹d = null;
        this.f۷۲۴۰e = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        if (!j.a(this.f۷۲۳۷b, suspendPointerInputElement.f۷۲۳۷b) || !j.a(this.f۷۲۳۸c, suspendPointerInputElement.f۷۲۳۸c)) {
            return false;
        }
        Object[] objArr = this.f۷۲۳۹d;
        if (objArr != null) {
            Object[] objArr2 = suspendPointerInputElement.f۷۲۳۹d;
            if (objArr2 == null || !Arrays.equals(objArr, objArr2)) {
                return false;
            }
        } else if (suspendPointerInputElement.f۷۲۳۹d != null) {
            return false;
        }
        return this.f۷۲۴۰e == suspendPointerInputElement.f۷۲۴۰e;
    }

    public final int hashCode() {
        Object obj = this.f۷۲۳۷b;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f۷۲۳۸c;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.f۷۲۳۹d;
        return this.f۷۲۴۰e.hashCode() + ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        return new C(this.f۷۲۳۷b, this.f۷۲۳۸c, this.f۷۲۳۹d, this.f۷۲۴۰e);
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) {
        C c3 = (C) pVar;
        Object obj = c3.f۹۲۰۸u;
        Object obj2 = this.f۷۲۳۷b;
        boolean z3 = !j.a(obj, obj2);
        c3.f۹۲۰۸u = obj2;
        Object obj3 = c3.f۹۲۰۹v;
        Object obj4 = this.f۷۲۳۸c;
        if (!j.a(obj3, obj4)) {
            z3 = true;
        }
        c3.f۹۲۰۹v = obj4;
        Object[] objArr = c3.f۹۲۱۰w;
        Object[] objArr2 = this.f۷۲۳۹d;
        if (objArr != null && objArr2 == null) {
            z3 = true;
        }
        if (objArr == null && objArr2 != null) {
            z3 = true;
        }
        boolean z4 = (objArr == null || objArr2 == null || Arrays.equals(objArr2, objArr)) ? z3 : true;
        c3.f۹۲۱۰w = objArr2;
        if (z4) {
            c3.K0();
        }
        c3.f۹۲۱۱x = this.f۷۲۴۰e;
    }
}
