package E1;

import I1.L;
import p۰۷۸w2.InterfaceC۰۸۸۰w;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c2.a implements InterfaceC۰۸۸۰w {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f۱۸۳۸i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(c2.h hVar, int i3) {
        super(hVar);
        this.f۱۸۳۸i = i3;
    }

    @Override // p۰۷۸w2.InterfaceC۰۸۸۰w
    public final void z(c2.i iVar, Throwable th) {
        switch (this.f۱۸۳۸i) {
            case 0:
                A.k.q("Boot start failed: ", th.getMessage(), L.f۳۵۲۶a, "BOOT");
                break;
            case 1:
                A.k.q("Background failure: ", th.getMessage(), L.f۳۵۲۶a, "APP");
                break;
            case 2:
                break;
            default:
                A.k.q("Service background failure: ", th.getMessage(), L.f۳۵۲۶a, "VPN");
                break;
        }
    }

    private final void R(c2.i iVar, Throwable th) {
    }
}
