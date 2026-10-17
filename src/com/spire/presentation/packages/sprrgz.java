package com.spire.presentation.packages;

public enum sprrgz {
   spr_u201C_(sprnsc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u000b\u000379\u0014)\u0000/\u0011"), (byte)0),
   spr_u2020_(sprnsc.spr_u2156__u201C_/* $VF was: spr⅖“ */("*2:\u0010\n=\u0001"), (byte)1),
   spr_u2026_(sprnsc.spr_u2156__u201C_/* $VF was: spr⅖“ */("*(\r9\u0017"), (byte)2),
   spr_u2031_(sprnsc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\n2\u0000"), (byte)3);

   private String spr_u203C_;
   private byte spr_u201D_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   public static sprrgz spr_u2326__u2595_/* $VF was: spr⌦▕ */(int i) {
      sprrgz[] asprrgz = values();

      int a;
      for (int k = a = 0; k < asprrgz.length; k = ++a) {
         if (i == asprrgz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprrgz[a];
         }
      }

      throw new sprdmia(sprnsc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\n|\r=\u00139E(\r5\u0016|\u0016(\u00175\u000b;$0\f;\u000b1\u00002\u0011"));
   }

   static {
      sprrgz[] asprrgz = new sprrgz[4];
      boolean flag = true;
      asprrgz[0] = spr_u201C_;
      asprrgz[1] = spr_u2020_;
      asprrgz[2] = spr_u2026_;
      asprrgz[3] = spr_u2031_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }

   private sprrgz(String name, byte value) {
      this.spr_u203C_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
