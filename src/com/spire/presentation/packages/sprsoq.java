/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spradda
 *  com.spire.presentation.packages.sprqxz
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spradda;
import com.spire.presentation.packages.sprqxz;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprsoq
extends recovery.build.EnumBase<sprsoq> {
    private String spr_u00A9_;
    public static final /* enum */ sprsoq spr_u2019_ = new sprsoq(spradda.spr_u2156__u201C_("0H)C#X:E8I)B9B3"), 0, sprqxz.spr_u2156__u201C_("\t\u000e\u0010\u0005\u001a\u001e\u0003\u0003\u0001\u000f\u0010\u0004\u0000\u0004\n"), 0);
    public static final /* enum */ sprsoq spr_u00B6_;
    public static final /* enum */ sprsoq spr_u201C_;
    private static final /* synthetic */ sprsoq[] spr_u2018_;
    public static final /* enum */ sprsoq spr_u2020_;
    public static final /* enum */ sprsoq spr_u2026_;
    public static final /* enum */ sprsoq spr_u203C_;
    public static final /* enum */ sprsoq spr_u201D_;
    private int spr_u2031_;

    static {
        spr_u2026_ = new sprsoq(spradda.spr_u2156__u201C_("J2S9Y\"@?B3S9[8I$"), 1, sprqxz.spr_u2156__u201C_("\f\u000b\u0015\u0000\u001f\u001b\u0006\u0006\u0004\n\u0015\u0000\u001d\u0001\u000f\u001d"), 1);
        spr_u2020_ = new sprsoq(spradda.spr_u2156__u201C_("J2S9Y\"@?B3S3Z3B)C2H)J?@:"), 2, sprqxz.spr_u2156__u201C_("\f\u000b\u0015\u0000\u001f\u001b\u0006\u0006\u0004\n\u0015\n\u001c\n\u0004\u0010\u0005\u000b\u000e\u0010\f\u0006\u0006\u0003"), 2);
        spr_u203C_ = new sprsoq(spradda.spr_u2156__u201C_("0H)C#X:E8I)^3Z3^%I)J?@:"), 3, sprqxz.spr_u2156__u201C_("\t\u000e\u0010\u0005\u001a\u001e\u0003\u0003\u0001\u000f\u0010\u0018\n\u001c\n\u0018\u001c\u000f\u0010\f\u0006\u0006\u0003"), 4);
        spr_u00B6_ = new sprsoq(spradda.spr_u2156__u201C_("J2S9Y\"@?B3S?K8C$I)H$C&C#X%"), 4, sprqxz.spr_u2156__u201C_("\f\u000b\u0015\u0000\u001f\u001b\u0006\u0006\u0004\n\u0015\u0006\r\u0001\u0005\u001d\u000f\u0010\u000e\u001d\u0005\u001f\u0005\u001a\u001e\u001c"), 8);
        spr_u201D_ = new sprsoq(spradda.spr_u2156__u201C_("0H)C#X:E8I)D?K>S&^3O?_?C8"), 5, sprqxz.spr_u2156__u201C_("\t\u000e\u0010\u0005\u001a\u001e\u0003\u0003\u0001\u000f\u0010\u0002\u0006\r\u0007\u0015\u001f\u0018\n\t\u0006\u0019\u0006\u0005\u0001"), 256);
        spr_u201C_ = new sprsoq(spradda.spr_u2156__u201C_("J2S9Y\"@?B3S%E8K:I)\\7_%"), 6, sprqxz.spr_u2156__u201C_("\f\u000b\u0015\u0000\u001f\u001b\u0006\u0006\u0004\n\u0015\u001c\u0003\u0001\r\u0003\u000f\u0010\u001a\u000e\u0019\u001c"), 512);
        sprsoq[] sprsoqArray = new sprsoq[7];
        sprsoqArray[0] = spr_u2019_;
        sprsoqArray[1] = spr_u2026_;
        sprsoqArray[2] = spr_u2020_;
        sprsoqArray[3] = spr_u203C_;
        sprsoqArray[4] = spr_u00B6_;
        sprsoqArray[5] = spr_u201D_;
        sprsoqArray[6] = spr_u201C_;
        spr_u2018_ = sprsoqArray;
    }

    public static sprsoq[] values() {
        return (sprsoq[])spr_u2018_.clone();
    }

    public static sprsoq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprsoq.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2031_;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u00A9_;
    }

    private sprsoq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00A9_ = displayName;
        this.spr_u2031_ = value;
    }
}

