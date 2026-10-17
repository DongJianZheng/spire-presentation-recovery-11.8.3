package com.spire.presentation.packages;

public class sprjuaa {
   public int spr_u201D_;
   public int spr_u2031_;

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 1 << 1;
      int l1 = 4 << 4 ^ 2 << 2 ^ 1;
      int i2 = (2 ^ 5) << 4 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2031_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u201D_);
   }

   @Override
   public String toString() {
      String s = sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\^~Tv\u001b:S}^~\ra\u0007g\u001b:TiGsSYBh\ra\u0006g");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = this.spr_u2031_;
      aobject[1] = this.spr_u201D_;
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   public sprjuaa(sprujo sprujo) throws Exception {
      this.spr_u2031_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u201D_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
   }

   public sprjuaa(int i, int j) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = j;
   }
}
