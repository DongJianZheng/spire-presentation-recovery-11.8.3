/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprqum
 *  com.spire.presentation.packages.sprxfca
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprqum;
import com.spire.presentation.packages.sprxfca;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class spruzq
extends recovery.build.EnumBase<spruzq> {
    private int spr_u2021_;
    public static final /* enum */ spruzq spr_u2022_;
    public static final /* enum */ spruzq spr_u00AE_;
    public static final /* enum */ spruzq spr_u00A9_;
    public static final /* enum */ spruzq spr_u2019_;
    private static final /* synthetic */ spruzq[] spr_u00B6_;
    public static final /* enum */ spruzq spr_u201C_;
    public static final /* enum */ spruzq spr_u2018_;
    public static final /* enum */ spruzq spr_u2020_;
    public static final /* enum */ spruzq spr_u2026_;
    public static final /* enum */ spruzq spr_u203C_;
    private String spr_u201D_;
    public static final /* enum */ spruzq spr_u2031_;

    public static spruzq[] values() {
        return (spruzq[])spr_u00B6_.clone();
    }

    private spruzq(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u201D_ = displayName;
        this.spr_u2021_ = value;
    }

    static {
        spr_u2031_ = new spruzq(sprqum.spr_u2156__u201C_("\u000eT0X,b\u0018T<^ "), 0, sprxfca.spr_u2156__u201C_("d\u0002Z\u000eF4r\u0002V\bJ"), 1);
        spr_u2018_ = new spruzq(sprqum.spr_u2156__u201C_("\u001bX:T."), 1, sprxfca.spr_u2156__u201C_("q\u000eP\u0002D"), 2);
        spr_u2022_ = new spruzq(sprqum.spr_u2156__u201C_("n1P*R$T+"), 2, sprxfca.spr_u2156__u201C_("8[\u0006@\u0004N\u0002A"), 4);
        spr_u201C_ = new spruzq(sprqum.spr_u2156__u201C_("n+O!M<"), 3, sprxfca.spr_u2156__u201C_("8A\u0019K\u001bV"), 8);
        spr_u2026_ = new spruzq(sprqum.spr_u2156__u201C_("\u0006R&N1P*R$T+"), 4, sprxfca.spr_u2156__u201C_("l\u0004L\u0018[\u0006@\u0004N\u0002A"), 32);
        spr_u00A9_ = new spruzq("Italic", 5, "Italic", 64);
        spr_u2019_ = new spruzq(sprqum.spr_u2156__u201C_("\tQ$b\u000b\\8"), 6, sprxfca.spr_u2156__u201C_("c\u0007N4a\nR"), 65536);
        spr_u203C_ = new spruzq(sprqum.spr_u2156__u201C_("\u001bP)Q$b\u000b\\8"), 7, sprxfca.spr_u2156__u201C_("q\u0006C\u0007N4a\nR"), 131072);
        spr_u00AE_ = new spruzq(sprqum.spr_u2156__u201C_("{'O+X\u0017\u007f'Q,"), 8, sprxfca.spr_u2156__u201C_("-M\u0019A\u000e})M\u0007F"), 262144);
        spr_u2020_ = new spruzq(sprqum.spr_u2156__u201C_("\u0006R<b\fX.T&X,"), 9, sprxfca.spr_u2156__u201C_("l\u0004V4f\u000eD\u0002L\u000eF"), Integer.MIN_VALUE);
        spruzq[] spruzqArray = new spruzq[10];
        spruzqArray[0] = spr_u2031_;
        spruzqArray[1] = spr_u2018_;
        spruzqArray[2] = spr_u2022_;
        spruzqArray[3] = spr_u201C_;
        spruzqArray[4] = spr_u2026_;
        spruzqArray[5] = spr_u00A9_;
        spruzqArray[6] = spr_u2019_;
        spruzqArray[7] = spr_u203C_;
        spruzqArray[8] = spr_u00AE_;
        spruzqArray[9] = spr_u2020_;
        spr_u00B6_ = spruzqArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u201D_;
    }

    public static spruzq valueOf(String name) {
        return recovery.build.EnumBase.valueOf(spruzq.class, name);
    }

    public int spr_u2540_() {
        return this.spr_u2021_;
    }
}

