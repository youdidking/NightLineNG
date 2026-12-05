package com.youdidking.nightlineng.engine.mihomo;

import p۰۴۱l2.c;
import p۰۷۸w2.C۰۸۷۲n;
import p۰۷۸w2.InterfaceC۰۸۷۱m;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۷۹۲۹h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۷۱m f۷۹۳۰i;

    public /* synthetic */ a(C۰۸۷۲n r3, int i3) {
        this.f۷۹۲۹h = i3;
        this.f۷۹۳۰i = r3;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        String str = (String) obj;
        switch (this.f۷۹۲۹h) {
            case 0:
                return ClashEngine.reload$lambda$11((C۰۸۷۲n) this.f۷۹۳۰i, str);
            default:
                return ClashEngine.runQuickSetup$lambda$10((C۰۸۷۲n) this.f۷۹۳۰i, str);
        }
    }
}
