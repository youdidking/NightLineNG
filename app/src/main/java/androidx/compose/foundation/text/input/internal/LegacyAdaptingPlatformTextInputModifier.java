package androidx.compose.foundation.text.input.internal;

import B.Z;
import T.p;
import java.lang.reflect.InvocationTargetException;
import p۰۴۵m2.j;
import p۰۶۲s0.U;
import p۰۷۹x.O;
import p۰۸۷z.f;
import p۰۸۷z.u;

/* JADX INFO: loaded from: classes.dex */
final class LegacyAdaptingPlatformTextInputModifier extends U {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f۷۱۵۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O f۷۱۵۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Z f۷۱۶۰d;

    public LegacyAdaptingPlatformTextInputModifier(f fVar, O o3, Z z3) {
        this.f۷۱۵۸b = fVar;
        this.f۷۱۵۹c = o3;
        this.f۷۱۶۰d = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegacyAdaptingPlatformTextInputModifier)) {
            return false;
        }
        LegacyAdaptingPlatformTextInputModifier legacyAdaptingPlatformTextInputModifier = (LegacyAdaptingPlatformTextInputModifier) obj;
        return j.a(this.f۷۱۵۸b, legacyAdaptingPlatformTextInputModifier.f۷۱۵۸b) && j.a(this.f۷۱۵۹c, legacyAdaptingPlatformTextInputModifier.f۷۱۵۹c) && j.a(this.f۷۱۶۰d, legacyAdaptingPlatformTextInputModifier.f۷۱۶۰d);
    }

    public final int hashCode() {
        return this.f۷۱۶۰d.hashCode() + ((this.f۷۱۵۹c.hashCode() + (this.f۷۱۵۸b.hashCode() * 31)) * 31);
    }

    @Override // p۰۶۲s0.U
    public final p l() {
        return new u(this.f۷۱۵۸b, this.f۷۱۵۹c, this.f۷۱۶۰d);
    }

    @Override // p۰۶۲s0.U
    public final void m(p pVar) throws IllegalAccessException, InvocationTargetException {
        u uVar = (u) pVar;
        if (uVar.f۶۴۸۲t) {
            uVar.f۱۲۳۱۰u.g();
            uVar.f۱۲۳۱۰u.k(uVar);
        }
        f fVar = this.f۷۱۵۸b;
        uVar.f۱۲۳۱۰u = fVar;
        if (uVar.f۶۴۸۲t) {
            if (fVar.f۱۲۲۸۸a != null) {
                throw new IllegalStateException("Expected textInputModifierNode to be null".toString());
            }
            fVar.f۱۲۲۸۸a = uVar;
        }
        uVar.f۱۲۳۱۱v = this.f۷۱۵۹c;
        uVar.f۱۲۳۱۲w = this.f۷۱۶۰d;
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.f۷۱۵۸b + ", legacyTextFieldState=" + this.f۷۱۵۹c + ", textFieldSelectionManager=" + this.f۷۱۶۰d + ')';
    }
}
