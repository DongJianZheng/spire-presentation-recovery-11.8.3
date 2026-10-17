package com.spire.presentation.packages;

public class sproxl {
   private sprve spr_u201D_;
   private sprgvm spr_u2031_;

   public sprgvm spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   public sproxl(sprgvm sprgvm, sprve sprve) {
      this.spr_u201D_ = sprve;
      this.spr_u2031_ = sprgvm;
   }

   public sproxl(sprgvm sprgvm) {
      this(sprgvm, new sprcog());
   }

   public static boolean spr_u21C7__u2476_/* $VF was: spr⇇⑶ */(int i) {
      switch (i) {
         case 24:

            return true;
         default:
            return false;
      }
   }

   public static sproxl spr_u25A9__u2476_/* $VF was: spr▩⑶ */(sprdvm sprdvm) {
      return spr_u2518__u2476_/* $VF was: spr┘⑶ */(sprdvm, new sprcog());
   }

   public static sproxl spr_u2518__u2476_/* $VF was: spr┘⑶ */(sprdvm sprdvm, sprve sprve) {
      if (!spr_u21C7__u2476_/* $VF was: spr⇇⑶ */(sprdvm.spr_u2583_/* $VF was: spr▃ */())) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprnkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011k\u001cp\u0017j\u0006$\u001dbRT9M0k\u0016}Rs\u0000k\u001ccRp\u000bt\u0017>R"))
               .append(sprdvm.spr_u2583_/* $VF was: spr▃ */())
               .toString()
         );
      } else {
         return new sproxl(sprgvm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdvm.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()), sprve);
      }
   }

   public spripl[] spr_u25A5__u21A0_/* $VF was: spr▥↠ */() {
      spromm[] aspromm;
      spripl[] aspripl1 = new spripl[(aspromm = this.spr_u2031_.spr_u250A__u222B_/* $VF was: spr┊∫ */()).length];
      boolean flag = true;
      spripl[] aspripl = aspripl1;

      int i;
      for (int j = i = 0; j != aspripl.length; j = i) {
         int k = i;
         spripl spripl = new spripl(this.spr_u201D_, aspromm[i]);
         i++;
         aspripl[k] = spripl;
      }

      return aspripl;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4;
      int k1 = 4 << 3 ^ 2;
      int l1 = (2 ^ 5) << 4 ^ 2 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }
}
