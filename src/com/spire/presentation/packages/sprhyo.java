package com.spire.presentation.packages;

@sprtea
public class sprhyo {
   private spravp spr_u203C_;
   private sprpxo spr_u201D_;
   private sprmzo spr_u2031_;

   public boolean spr_u215B__u251C_/* $VF was: spr⅛├ */() {
      this.spr_u201D_ = sprpxo.spr_u2530__u251A_/* $VF was: spr┰┚ */(this.spr_u2031_);
      if (!this.spr_u2019__u2525_/* $VF was: spr’┥ */().spr_u2046__u2026_/* $VF was: spr⁆… */()) {
         return false;
      }

      this.spr_u203C_ = new spravp();

      int i;
      for (int j = i = 0; j < (this.spr_u2019__u2525_/* $VF was: spr’┥ */().spr_u2031_ & 65535); j = i) {
         sprkto sprkto = com.spire.presentation.packages.sprkto.spr_u2530__u251A_/* $VF was: spr┰┚ */(this.spr_u2031_);
         spravp spravp = this.spr_u257F__u251D_/* $VF was: spr╿┝ */();
         i++;
         spravp.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprkto.spr_u2020_, sprkto);
      }

      return true;
   }

   public spreen spr_u251A__u250B_/* $VF was: spr┚┋ */() {
      return this.spr_u2031_.spr_u251A__u250B_/* $VF was: spr┚┋ */();
   }

   public void spr_u2046__u251D_/* $VF was: spr⁆┝ */(String s) {
      sprkto sprkto;
      if ((sprkto = (sprkto)this.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s)) == null) {
         String s1 = sprlzy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "&[\u000bT\nNE\\\fT\u0001\u001a\u0011[\u0007V\u0000\u001aBAUGB\u001a\fTEN\r_E\\\nT\u0011\u001a\u0003S\t_K"
         );
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = s;
         throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject));
      }

      this.spr_u2031_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(sprkto.spr_u201D_);
   }

   public sprhyo(sprmzo sprmzo) {
      this.spr_u2031_ = sprmzo;
   }

   public void spr_u253F__u2514_/* $VF was: spr┿└ */() {
      if (!this.spr_u215B__u251C_/* $VF was: spr⅛├ */()) {
         throw new IllegalStateException(
            sprmaaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\u0019`Qv\u0017k\u0005%\u0017l\u001d`Ql\u0002%\u001fj\u0005%\u0007d\u001dl\u0015+")
         );
      }
   }

   public byte[] spr_u258A__u251D_/* $VF was: spr▊┝ */(String s) {
      this.spr_u2046__u251D_/* $VF was: spr⁆┝ */(s);
      sprkto sprkto = (sprkto)this.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s);
      return this.spr_u2031_.spr_u2046__u2514_/* $VF was: spr⁆└ */((int)(sprkto.spr_u203C_ & 4294967295L));
   }

   public sprmzo spr_u2513__u251D_/* $VF was: spr┓┝ */() {
      return this.spr_u2031_;
   }

   public spravp spr_u257F__u251D_/* $VF was: spr╿┝ */() {
      return this.spr_u203C_;
   }

   public sprhyo(spreen spreen) {
      this.spr_u2031_ = new sprmzo(spreen);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 1;
      int l1 = 5 << 4 ^ 3 << 2 ^ 3;
      int i2 = 2 << 3 ^ 5;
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

   public sprpxo spr_u2019__u2525_/* $VF was: spr’┥ */() {
      return this.spr_u201D_;
   }
}
