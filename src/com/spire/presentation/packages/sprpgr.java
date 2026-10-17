/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprndda
 *  com.spire.presentation.packages.sprvih
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprndda;
import com.spire.presentation.packages.sprvih;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprpgr
extends recovery.build.EnumBase<sprpgr> {
    private int spr_u2018_;
    public static final /* enum */ sprpgr spr_u2020_;
    public static final /* enum */ sprpgr spr_u2026_;
    private String spr_u203C_;
    private static final /* synthetic */ sprpgr[] spr_u201D_;
    public static final /* enum */ sprpgr spr_u2031_;

    private sprpgr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u203C_ = displayName;
        this.spr_u2018_ = value;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u203C_;
    }

    public static sprpgr[] values() {
        return (sprpgr[])spr_u201D_.clone();
    }

    public static sprpgr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprpgr.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2018_;
    }

    static {
        spr_u2031_ = new sprpgr(sprvih.spr_u2156__u201C_("*A(E;H:"), 0, "Default", 0);
        spr_u2020_ = new sprpgr(sprndda.spr_u2156__u201C_("UgPkYl^lP"), 1, sprvih.spr_u2156__u201C_(",a\tm\u0000j\u0007j\t"), 1);
        spr_u2026_ = new sprpgr(sprndda.spr_u2156__u201C_("RlS"), 2, "End", 2);
        sprpgr[] sprpgrArray = new sprpgr[3];
        sprpgrArray[0] = spr_u2031_;
        sprpgrArray[1] = spr_u2020_;
        sprpgrArray[2] = spr_u2026_;
        spr_u201D_ = sprpgrArray;
    }
}

