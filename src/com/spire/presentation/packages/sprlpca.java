package com.spire.presentation.packages;

public enum sprlpca {
   spr_u2026_(sprpoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("_}\u007fw"), (byte)0),
   spr_u203C_("Normal", (byte)1),
   spr_u2020_(sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u0005\u0001\u0004\u0012\t\b"), (byte)2),
   spr_u201C_(sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u000f\u000b\u000e\u0018\u0003\u00029 \u0003\u001f\u0015"), (byte)3),
   spr_u2018_(sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u0007\u001e\r\t\b"), (byte)4),
   spr_u00B6_(sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\r\u0014\u0007\u0003\u00029 \u0003\u001f\u0015"), (byte)5);

   private byte spr_u2019_;
   private String spr_u2031_;

   static {
      sprlpca[] asprlpca = new sprlpca[6];
      boolean flag = true;
      asprlpca[0] = spr_u2026_;
      asprlpca[1] = spr_u203C_;
      asprlpca[2] = spr_u2020_;
      asprlpca[3] = spr_u201C_;
      asprlpca[4] = spr_u2018_;
      asprlpca[5] = spr_u00B6_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2019_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   public static sprlpca spr_u2102__u2156_/* $VF was: sprℂ⅖ */(int i) {
      sprlpca[] asprlpca = values();

      int a;
      for (int k = a = 0; k < asprlpca.length; k = ++a) {
         if (i == asprlpca[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprlpca[a];
         }
      }

      throw new sprdmia(sprpoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("_}1zpdt2ezxa1ae`x|vS}{v||w\u007ff"));
   }

   private sprlpca(String name, byte value) {
      this.spr_u2031_ = name;
      this.spr_u2019_ = (byte)value;
   }
}
