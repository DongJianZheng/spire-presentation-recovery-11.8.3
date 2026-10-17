package com.spire.presentation.packages;

@sprtea
public class sprmzo {
   private sprujo spr_u2031_;

   public long spr_u2019__u2518_/* $VF was: spr’┘ */() {
      return sproup.spr_u250D__u252B_/* $VF was: spr┍┫ */(this.spr_u2031_.spr_u2019__u2518_/* $VF was: spr’┘ */());
   }

   public spreen spr_u251A__u250B_/* $VF was: spr┚┋ */() {
      return this.spr_u2031_.spr_u251A__u250B_/* $VF was: spr┚┋ */();
   }

   public int spr_u232C__u2503_/* $VF was: spr⌬┃ */() {
      return sproup.spr_u2501__u2523_/* $VF was: spr━┣ */(this.spr_u2031_.spr_u232C__u2503_/* $VF was: spr⌬┃ */());
   }

   public byte spr_u2501__u00A9_/* $VF was: spr━© */() {
      return this.spr_u2031_.spr_u2501__u00A9_/* $VF was: spr━© */();
   }

   public byte[] spr_u2046__u2514_/* $VF was: spr⁆└ */(int i) {
      return this.spr_u2031_.spr_u2046__u2514_/* $VF was: spr⁆└ */(i);
   }

   public sprmzo(spreen spreen) {
      this.spr_u2031_ = new sprujo(spreen);
   }

   public long spr_u00AC__u2518_/* $VF was: spr¬┘ */() {
      return sproup.spr_u222D__u252B_/* $VF was: spr∭┫ */(this.spr_u2031_.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
   }

   public int spr_u201C__u2514_/* $VF was: spr“└ */() {
      return sproup.spr_u2555__u252B_/* $VF was: spr╕┫ */(this.spr_u2031_.spr_u201C__u2514_/* $VF was: spr“└ */());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 4;
      int l1 = 4 << 4 ^ 3 << 1;
      int i2 = (2 ^ 5) << 4 ^ 4 << 1;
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

   public boolean spr_u2555__u2517_/* $VF was: spr╕┗ */() {
      return this.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25A6_/* $VF was: spr▦ */() == this.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2031__u2013_/* $VF was: spr‱– */() - 1L;
   }

   public short spr_u2592__u2503_/* $VF was: spr▒┃ */() {
      return sproup.spr_u2122__u252B_/* $VF was: spr™┫ */(this.spr_u2031_.spr_u2592__u2503_/* $VF was: spr▒┃ */());
   }

   public byte spr_u253B__u2514_/* $VF was: spr┻└ */() {
      return this.spr_u2031_.spr_u253B__u2514_/* $VF was: spr┻└ */();
   }

   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      return this.spr_u2031_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
   }

   public int spr_u250C__u2517_/* $VF was: spr┌┗ */() {
      byte[] abyte = this.spr_u2031_.spr_u2046__u2514_/* $VF was: spr⁆└ */(3);
      int i = 0;
      byte b0 = 1;

      int j;
      for (int k = j = 2; k >= 0; k = j) {
         i += (abyte[j] & 255) * b0;
         j--;
         b0 <<= 8;
      }

      return i;
   }

   public char[] spr_u2522__u2517_/* $VF was: spr┢┗ */(int i) {
      char[] achar1 = new char[i];
      char c0 = '\u0001';
      char[] achar = achar1;

      int j;
      for (int k = j = 0; k < achar.length; k = j) {
         int l = j;
         c0 = (char)(this.spr_u2031_.spr_u2501__u00A9_/* $VF was: spr━© */() & 0xFF);
         j++;
         achar[l] = c0;
      }

      return achar;
   }
}
