package com.spire.presentation.packages;

public class sprqpaa {
   private sprksha spr_u203C_ = new sprksha();
   private sprzea spr_u201D_;
   private sprzea spr_u2031_;

   public void spr_u232B__u25A2_/* $VF was: spr⌫▢ */(byte[] abyte, byte[] abyte1) throws Exception {
      sprpdja sprpdja = new sprpdja(abyte);
      sprpmia a;
      (a = new sprpmia(sprpdja, this.spr_u2031_, 0)).spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte1, 0, abyte.length);
      a.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ (2 ^ 5) << 1;
      int l1 = 2 << 3;
      int i2 = 1 << 3 ^ 4;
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

   public void spr_u251B__u25A2_/* $VF was: spr┛▢ */(int i) {
      this.spr_u203C_.spr_u2243__u2517_/* $VF was: spr≃┗ */(i);
   }

   public void spr_u257F__u25A2_/* $VF was: spr╿▢ */(byte[] abyte, byte[] abyte1) throws Exception {
      sprpdja sprpdja = new sprpdja(abyte1);
      sprpmia a;
      (a = new sprpmia(sprpdja, this.spr_u201D_, 1)).spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
      a.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprqpaa(sprnwaa sprnwaa, byte[] abyte, int i) {
      this.spr_u203C_.spr_u2242__u2592_/* $VF was: spr≂▒ */(1);
      this.spr_u203C_.spr_u2243__u2517_/* $VF was: spr≃┗ */(i);
      int j = 0;
      sprqpaa sprqpaa;
      switch (spraoaa.spr_u2031_[sprnwaa.ordinal()]) {
         case 1:

            j = 16;
            sprqpaa = this;
            break;
         case 2:
            j = 24;
            sprqpaa = this;
            break;
         case 3:
            j = 32;
         default:
            sprqpaa = this;
      }

      byte[] abyte1 = new byte[j];
      boolean flag = true;
      sprqpaa.spr_u2031_ = this.spr_u203C_.spr_u251C__u215F_/* $VF was: spr├⅟ */(abyte, abyte1);
      abyte1 = new byte[j];
      flag = true;
      this.spr_u201D_ = this.spr_u203C_.spr_u2519__u215E_/* $VF was: spr┙⅞ */(abyte, abyte1);
   }
}
