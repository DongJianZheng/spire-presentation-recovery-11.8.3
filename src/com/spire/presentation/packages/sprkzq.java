package com.spire.presentation.packages;

public enum sprkzq {
   spr_u2020_(sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0013[\u000b_"), (byte)0),
   spr_u2031_(sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */("9[\u0018Q\u001cH\u0014O\u0015^"), (byte)1);

   private byte spr_u203C_;
   private String spr_u201D_;

   public static sprkzq spr_u25A1__u2539_/* $VF was: spr□┹ */(long i) {
      sprkzq[] asprkzq = values();

      int a;
      for (int k = a = 0; k < asprkzq.length; k = ++a) {
         if (i == asprkzq[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprkzq[a];
         }
      }

      throw new sprdmia(sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */("5U[R\u001aL\u001e\u001a\u000fR\u0012I[I\u0002W\u0019U\u0017U\u001cC/C\u000b_"));
   }

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   static {
      sprkzq[] asprkzq = new sprkzq[2];
      boolean flag = true;
      asprkzq[0] = spr_u2020_;
      asprkzq[1] = spr_u2031_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   private sprkzq(String name, byte value) {
      this.spr_u201D_ = name;
      this.spr_u203C_ = (byte)value;
   }
}
