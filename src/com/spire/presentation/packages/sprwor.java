package com.spire.presentation.packages;

public class sprwor {
   public int spr_u2020_;
   public String spr_u2026_;
   public int spr_u203C_;
   public static final int spr_u201D_ = 16;
   public int spr_u2031_;

   public void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) {
      int a;
      for (int j = a = 0; j < this.spr_u2026_.length(); j = a) {
         sprfgja.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)this.spr_u2026_.charAt(a++));
      }

      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2031_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2020_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u203C_);
   }

   public void spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo sprruo) {
      int a;
      for (int j = a = 0; j < this.spr_u2026_.length(); j = a) {
         sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)this.spr_u2026_.charAt(a++));
      }

      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2031_);
      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2020_);
      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u203C_);
   }

   public static int spr_u2339__u251D_/* $VF was: spr⌹┝ */(byte[] abyte, int i, int j) {
      int k = 0;
      int k1 = i;
      int l1 = j / 4;

      int i2;
      for (int l3 = i2 = 0; l3 < l1; l3 = i2) {
         int k4 = abyte[k1] & 255;
         k1++;
         int a = k4;
         int j4 = abyte[k1] & 255;
         k1++;
         int ax = j4;
         int i4 = abyte[k1] & 255;
         k1++;
         int axx = i4;
         l3 = abyte[k1] & 255;
         k1++;
         int j2 = l3 | axx << 8 | ax << 16 | a << 24;
         i2++;
         k += j2;
      }

      int k3;
      if (k1 < j) {
         k3 = abyte[k1] & 255;
         k1++;
      } else {
         k3 = 0;
      }

      int j3 = k3;
      if (k1 < j) {
         k3 = abyte[k1] & 255;
         k1++;
      } else {
         k3 = 0;
      }

      int i3 = k3;
      if (k1 < j) {
         k3 = abyte[k1] & 255;
         k1++;
      } else {
         k3 = 0;
      }

      int l2 = k3;
      boolean a = false;
      i2 = 0 | l2 << 8 | i3 << 16 | j3 << 24;
      int k2;
      return k2 = k + i2;
   }

   public sprwor(sprmzo sprmzo) {
      this.spr_u2026_ = new String(sprmzo.spr_u2046__u2514_/* $VF was: spr⁆└ */(4));
      this.spr_u2031_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2020_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u203C_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 3 << 1;
      int l1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int i2 = (2 ^ 5) << 3 ^ 3;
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
