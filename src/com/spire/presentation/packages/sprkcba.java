/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprgep
 *  com.spire.presentation.packages.sprudda
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprgep;
import com.spire.presentation.packages.sprudda;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprkcba
extends recovery.build.EnumBase<sprkcba> {
    public static final /* enum */ sprkcba spr_u2019_;
    public static final /* enum */ sprkcba spr_u00B6_;
    private String spr_u201C_;
    public static final /* enum */ sprkcba spr_u2018_;
    private int spr_u2020_;
    private static final /* synthetic */ sprkcba[] spr_u2026_;
    public static final /* enum */ sprkcba spr_u203C_;
    public static final /* enum */ sprkcba spr_u201D_;
    public static final /* enum */ sprkcba spr_u2031_;

    public static sprkcba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprkcba.class, name);
    }

    static {
        spr_u2031_ = new sprkcba(sprudda.spr_u2156__u201C_("\u001cz\t`"), 0, sprgep.spr_u2156__u201C_("Y\u0019l\u0003"), 0);
        spr_u201D_ = new sprkcba(sprudda.spr_u2156__u201C_("|\rn\u001ej"), 1, "Space", 1);
        spr_u2019_ = new sprkcba(sprgep.spr_u2156__u201C_("/W!U-"), 2, sprudda.spr_u2156__u201C_("l2B0N"), 2);
        spr_u00B6_ = new sprkcba(sprgep.spr_u2156__u201C_("?]!Q/W W\""), 3, sprudda.spr_u2156__u201C_("|8B4L2C2A"), 3);
        spr_u2018_ = new sprkcba(sprgep.spr_u2156__u201C_("H)J%W("), 4, sprudda.spr_u2156__u201C_("\rJ/F2K"), 4);
        spr_u203C_ = new sprkcba(sprgep.spr_u2156__u201C_("\"];T%V)"), 5, sprudda.spr_u2156__u201C_("a8X1F3J"), 5);
        sprkcba[] sprkcbaArray = new sprkcba[6];
        sprkcbaArray[0] = spr_u2031_;
        sprkcbaArray[1] = spr_u201D_;
        sprkcbaArray[2] = spr_u2019_;
        sprkcbaArray[3] = spr_u00B6_;
        sprkcbaArray[4] = spr_u2018_;
        sprkcbaArray[5] = spr_u203C_;
        spr_u2026_ = sprkcbaArray;
    }

    private sprkcba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201C_ = displayName;
        this.spr_u2020_ = value;
    }

    public static sprkcba[] values() {
        return (sprkcba[])spr_u2026_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201C_;
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }
}

