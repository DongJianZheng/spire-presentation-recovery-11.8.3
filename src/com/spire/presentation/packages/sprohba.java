/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprcrh
 *  com.spire.presentation.packages.sproxfa
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprcrh;
import com.spire.presentation.packages.sproxfa;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprohba
extends recovery.build.EnumBase<sprohba> {
    public static final /* enum */ sprohba spr_u2022_;
    private static final /* synthetic */ sprohba[] spr_u00AE_;
    public static final /* enum */ sprohba spr_u00A9_;
    public static final /* enum */ sprohba spr_u2019_;
    public static final /* enum */ sprohba spr_u00B6_;
    private int spr_u201C_;
    private String spr_u2018_;
    public static final /* enum */ sprohba spr_u2020_;
    public static final /* enum */ sprohba spr_u2026_;
    public static final /* enum */ sprohba spr_u203C_;
    public static final /* enum */ sprohba spr_u201D_;
    public static final /* enum */ sprohba spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2018_;
    }

    static {
        spr_u201D_ = new sprohba(sproxfa.spr_u2156__u201C_("A(W3L*"), 0, "Bottom", 0);
        spr_u2019_ = new sprohba(sprcrh.spr_u2156__u201C_("9\u0001/\u001a4\u0003$\u0002>\b/"), 1, sproxfa.spr_u2156__u201C_("%l\u0013w\bn8O\u0002e\u0013"), 1);
        spr_u203C_ = new sprohba(sprcrh.spr_u2156__u201C_("\f4\u001a/\u00016\u0011)\u0007<\u0006/"), 2, sproxfa.spr_u2156__u201C_("A\bw\u0013l\n\\5j\u0000k\u0013"), 2);
        spr_u2022_ = new sprohba(sprcrh.spr_u2156__u201C_("\r>\u0000/\u000b)"), 3, sproxfa.spr_u2156__u201C_("@\u0002m\u0013f\u0015"), 3);
        spr_u00A9_ = new sprohba(sprcrh.spr_u2156__u201C_("\u0002>\b/"), 4, "Left", 4);
        spr_u2020_ = new sprohba(sproxfa.spr_u2156__u201C_("5J K3"), 5, "Right", 5);
        spr_u00B6_ = new sprohba(sprcrh.spr_u2156__u201C_("/\u0001+"), 6, "Top", 6);
        spr_u2026_ = new sprohba(sproxfa.spr_u2156__u201C_("W(S8O\"E3"), 7, sprcrh.spr_u2156__u201C_("\u001a\u0014>$\u0002\u001e(\u000f"), 7);
        spr_u2031_ = new sprohba(sproxfa.spr_u2156__u201C_("3L7\\5J K3"), 8, sprcrh.spr_u2156__u201C_("/!\u000b\u0011)'\u001c&\u000f"), 8);
        sprohba[] sprohbaArray = new sprohba[9];
        sprohbaArray[0] = spr_u201D_;
        sprohbaArray[1] = spr_u2019_;
        sprohbaArray[2] = spr_u203C_;
        sprohbaArray[3] = spr_u2022_;
        sprohbaArray[4] = spr_u00A9_;
        sprohbaArray[5] = spr_u2020_;
        sprohbaArray[6] = spr_u00B6_;
        sprohbaArray[7] = spr_u2026_;
        sprohbaArray[8] = spr_u2031_;
        spr_u00AE_ = sprohbaArray;
    }

    private sprohba(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2018_ = displayName;
        this.spr_u201C_ = value;
    }

    public static sprohba valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprohba.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u201C_;
    }

    public static sprohba[] values() {
        return (sprohba[])spr_u00AE_.clone();
    }
}

