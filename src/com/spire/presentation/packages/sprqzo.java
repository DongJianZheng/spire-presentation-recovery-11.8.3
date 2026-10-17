package com.spire.presentation.packages;

@sprtea
public final class sprqzo {
   @sprtea
   public short spr_u201D_;
   @sprtea
   public short spr_u2031_;

   @sprtea
   public void spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo sprruo) {
      sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(this.spr_u201D_);
      sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(this.spr_u2031_);
   }

   @sprtea
   public sprqzo(sprmzo sprmzo) {
      this.spr_u201D_ = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      this.spr_u2031_ = sprmzo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
   }

   public sprqzo() {
   }

   @sprtea
   public sprqzo(short i, short j) {
      this.spr_u201D_ = (short)i;
      this.spr_u2031_ = (short)j;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 << 2 ^ 3;
      int l1 = 3 ^ 5;
      int i2 = 5 << 4;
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
}
