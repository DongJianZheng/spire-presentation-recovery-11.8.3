package com.spire.presentation.packages;

@sprtea
public class sprkto {
   public String spr_u2020_;
   public static final int spr_u2026_ = 16;
   public long spr_u203C_;
   public long spr_u201D_;
   public int spr_u2031_;

   public static int spr_u2547__u2524_/* $VF was: spr╇┤ */(byte[] abyte) {
      return spr_u2339__u251D_/* $VF was: spr⌹┝ */(abyte, 0, abyte.length);
   }

   public static int spr_u2339__u251D_/* $VF was: spr⌹┝ */(byte[] abyte, int i, int j) {
      int k = 0;
      int k1 = i;
      int l1 = j / 4;

      int i2;
      for (int l3 = i2 = 0; l3 < l1; l3 = i2) {
         int k4 = abyte[k1] & 255;
         k1++;
         int j1 = k4;
         int j4 = abyte[k1] & 255;
         k1++;
         int i1 = j4;
         int i4 = abyte[k1] & 255;
         k1++;
         int l = i4;
         l3 = abyte[k1] & 255;
         k1++;
         int j2 = l3 | l << 8 | i1 << 16 | j1 << 24;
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
      int l2 = k1 < j ? abyte[k1] & 0xFF : 0;
      boolean flag = false;
      i2 = 0 | l2 << 8 | i3 << 16 | j3 << 24;
      int k2;
      return k2 = k + i2;
   }

   public void spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo sprruo) {
      int i;
      for (int j = i = 0; j < this.spr_u2020_.length(); j = i) {
         sprruo.spr_u00AE__u2503_/* $VF was: spr®┃ */((byte)this.spr_u2020_.charAt(i++));
      }

      sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2031_);
      sprruo.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u201D_);
      sprruo.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u203C_);
   }

   public static sprkto spr_u2530__u251A_/* $VF was: spr┰┚ */(sprmzo sprmzo) {
      sprkto sprkto = new sprkto();
      sprkto.spr_u2020_ = new String(sprmzo.spr_u2522__u2517_/* $VF was: spr┢┗ */(4));
      sprkto.spr_u2031_ = sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      sprkto.spr_u201D_ = sprmzo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      sprkto.spr_u203C_ = sprmzo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      return sprkto;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 ^ 5;
      int l1 = 1 << 3 ^ 3 ^ 5;
      int i2 = 4 << 4 ^ 5;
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
