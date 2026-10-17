package com.spire.presentation.packages;

@sprtea
public class sprxqo {
   @sprtea
   public short[] spr_u201D_;
   @sprtea
   public sprqzo[] spr_u2031_;

   @sprtea
   public sprxqo(sprmzo sprmzo, int i, int j) {
      sprqzo[] asprqzo1 = new sprqzo[i];
      boolean flag = true;
      this.spr_u2031_ = asprqzo1;

      int k;
      for (int l1 = k = 0; l1 < this.spr_u2031_.length; l1 = k) {
         sprqzo[] asprqzo = this.spr_u2031_;
         int j1 = k;
         sprqzo sprqzo = new sprqzo(sprmzo);
         k++;
         asprqzo[j1] = sprqzo;
      }

      if ((k = j - i) > 0) {
         int i1 = 0;
         short[] ashort1 = new short[k];
         boolean flag1 = true;
         this.spr_u201D_ = ashort1;

         for (int l = 0; i1 < this.spr_u201D_.length; i1 = l) {
            short[] ashort = this.spr_u201D_;
            int k1 = l;
            short short1 = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
            l++;
            ashort[k1] = short1;
         }
      }
   }

   @sprtea
   public sprqzo spr_u25CF__u251C_/* $VF was: spr●├ */(int i) {
      if (i < this.spr_u2031_.length) {
         return this.spr_u2031_[i];
      }

      sprqzo sprqzo = this.spr_u2031_[this.spr_u2031_.length - 1];
      short short1 = this.spr_u201D_[i - this.spr_u2031_.length];
      return new sprqzo(sprqzo.spr_u201D_, short1);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int k1 = 4 << 4 ^ 2 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 2 ^ 5;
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
