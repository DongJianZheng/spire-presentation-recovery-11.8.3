/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprvsl
 *  com.spire.presentation.packages.spryhs
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprvsl;
import com.spire.presentation.packages.spryhs;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprwjba
extends recovery.build.EnumBase<sprwjba> {
    public static final /* enum */ sprwjba spr_u2021_;
    public static final /* enum */ sprwjba spr_u2022_;
    public static final /* enum */ sprwjba spr_u00AE_;
    public static final /* enum */ sprwjba spr_u00A9_;
    public static final /* enum */ sprwjba spr_u2019_;
    public static final /* enum */ sprwjba spr_u00B6_;
    public static final /* enum */ sprwjba spr_u201C_;
    public static final /* enum */ sprwjba spr_u2018_;
    private int spr_u2020_;
    private String spr_u2026_;
    public static final /* enum */ sprwjba spr_u203C_;
    public static final /* enum */ sprwjba spr_u201D_;
    private static final /* synthetic */ sprwjba[] spr_u2031_;

    public static sprwjba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprwjba.class, name);
    }

    public static sprwjba[] values() {
        return (sprwjba[])spr_u2031_.clone();
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2026_;
    }

    private sprwjba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2026_ = displayName;
        this.spr_u2020_ = value;
    }

    static {
        spr_u201D_ = new sprwjba(sprvsl.spr_u2156__u201C_("m {;`\""), 0, "Bottom", 0);
        spr_u2021_ = new sprwjba(spryhs.spr_u2156__u201C_("LjA{J}"), 1, sprvsl.spr_u2156__u201C_("l\nA\u001bJ\u001d"), 1);
        spr_u2022_ = new sprwjba(spryhs.spr_u2156__u201C_("lJa[j]pNl]`\\|"), 2, sprvsl.spr_u2156__u201C_(",J\u0001[\n]0n\f]\u0000\\\u001c"), 2);
        spr_u00B6_ = new sprwjba(spryhs.spr_u2156__u201C_("kF|[}FmZ{Jk"), 3, sprvsl.spr_u2156__u201C_("+F\u001c[\u001dF\rZ\u001bJ\u000b"), 3);
        spr_u00AE_ = new sprwjba(spryhs.spr_u2156__u201C_("IfCc"), 4, sprvsl.spr_u2156__u201C_("i\u0006C\u0003"), 4);
        spr_u00A9_ = new sprwjba(spryhs.spr_u2156__u201C_("hJaJ}Nc"), 5, "General", 5);
        spr_u2019_ = new sprwjba(sprvsl.spr_u2156__u201C_("%z<{&i6"), 6, spryhs.spr_u2156__u201C_("ez\\{FiV"), 6);
        spr_u203C_ = new sprwjba(sprvsl.spr_u2156__u201C_("c*i;"), 7, "Left", 7);
        spr_u201C_ = new sprwjba(spryhs.spr_u2156__u201C_("}FhG{"), 8, "Right", 8);
        spr_u2018_ = new sprwjba(sprvsl.spr_u2156__u201C_(";`?"), 9, "Top", 9);
        sprwjba[] sprwjbaArray = new sprwjba[10];
        sprwjbaArray[0] = spr_u201D_;
        sprwjbaArray[1] = spr_u2021_;
        sprwjbaArray[2] = spr_u2022_;
        sprwjbaArray[3] = spr_u00B6_;
        sprwjbaArray[4] = spr_u00AE_;
        sprwjbaArray[5] = spr_u00A9_;
        sprwjbaArray[6] = spr_u2019_;
        sprwjbaArray[7] = spr_u203C_;
        sprwjbaArray[8] = spr_u201C_;
        sprwjbaArray[9] = spr_u2018_;
        spr_u2031_ = sprwjbaArray;
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }
}

