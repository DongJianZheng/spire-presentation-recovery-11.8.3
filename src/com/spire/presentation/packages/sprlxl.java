package com.spire.presentation.packages;

public class sprlxl {
   private final sprbvm[] spr_u2031_;

   public sprbul[] spr_u201D__u2500_/* $VF was: spr”─ */() {
      sprbul[] asprbul1 = new sprbul[this.spr_u2031_.length];
      boolean flag = true;
      sprbul[] asprbul = asprbul1;

      int i;
      for (int j = i = 0; j != asprbul.length; j = i) {
         int k = i;
         sprbul sprbul = new sprbul(this.spr_u2031_[i]);
         i++;
         asprbul[k] = sprbul;
      }

      return asprbul;
   }

   public sprkvm spr_u2509__u201D_/* $VF was: spr┉” */() {
      return new sprkvm(this.spr_u2031_);
   }

   public static sprlxl spr_u25A9__u2476_/* $VF was: spr▩⑶ */(sprdvm sprdvm) {
      if (!spr_u253A__u2476_/* $VF was: spr┺⑶ */(sprdvm.spr_u2583_/* $VF was: spr▃ */())) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprmrg.spr_u2156__u201C_/* $VF was: spr⅖“ */("+`&{-a</'ih_\u0003F\n`,vhx:`&hh{1\u007f-5h"))
               .append(sprdvm.spr_u2583_/* $VF was: spr▃ */())
               .toString()
         );
      } else {
         return new sprlxl(sprkvm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdvm.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()));
      }
   }

   public static boolean spr_u253A__u2476_/* $VF was: spr┺⑶ */(int i) {
      switch (i) {
         case 0:
         case 2:
         case 7:
         case 9:
         case 13:

            return true;
         case 1:
         case 3:
         case 4:
         case 5:
         case 6:
         case 8:
         case 10:
         case 11:
         case 12:
         default:
            return false;
      }
   }

   public sprlxl(sprkvm sprkvm) {
      this.spr_u2031_ = sprkvm.spr_u2523__u222B_/* $VF was: spr┣∫ */();
   }
}
