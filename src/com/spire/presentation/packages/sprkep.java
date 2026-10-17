package com.spire.presentation.packages;

@sprtea
public class sprkep {
   public byte spr_u201D_;
   public byte spr_u2031_;

   public static sprkep spr_u2530__u251A_/* $VF was: spr┰┚ */(sprmzo sprmzo) {
      sprkep sprkep = new sprkep();
      sprkep.spr_u2031_ = sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */();
      sprkep.spr_u201D_ = sprmzo.spr_u2501__u00A9_/* $VF was: spr━© */();
      return sprkep;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 5;
      int l1 = (3 ^ 5) << 3;
      int i2 = 5 << 4 ^ 3;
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

   public void spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo sprruo) {
      sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u2031_);
      sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u201D_);
   }
}
