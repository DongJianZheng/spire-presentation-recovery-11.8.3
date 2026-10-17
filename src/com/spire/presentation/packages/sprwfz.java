package com.spire.presentation.packages;

public enum sprwfz {
   spr_u203C_(sprdso.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\u0019z\u0000"), (byte)0),
   spr_u201C_(sprdso.spr_u2156__u201C_/* $VF was: spr⅖“ */("?s\u000fb\u0005y\u0002"), (byte)1),
   spr_u2031_(sprdso.spr_u2156__u201C_/* $VF was: spr⅖“ */("/c\u0018"), (byte)2),
   spr_u2026_(sprdso.spr_u2156__u201C_/* $VF was: spr⅖“ */("-d\u000f"), (byte)3);

   private String spr_u2020_;
   private byte spr_u201D_;

   public static sprwfz spr_u232B__u2594_/* $VF was: spr⌫▔ */(int i) {
      sprwfz[] asprwfz = values();

      int a;
      for (int k = a = 0; k < asprwfz.length; k = ++a) {
         if (i == asprwfz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprwfz[a];
         }
      }

      throw new sprdmia(sprdso.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u00036\u0004w\u001asLb\u0004\u007f\u001f6\u001fb\u001e\u007f\u0002q-z\u0005q\u0002{\tx\u0018"));
   }

   static {
      sprwfz[] asprwfz = new sprwfz[4];
      boolean flag = true;
      asprwfz[0] = spr_u203C_;
      asprwfz[1] = spr_u201C_;
      asprwfz[2] = spr_u2031_;
      asprwfz[3] = spr_u2026_;
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2020_;
   }

   private sprwfz(String name, byte value) {
      this.spr_u2020_ = name;
      this.spr_u201D_ = (byte)value;
   }
}
