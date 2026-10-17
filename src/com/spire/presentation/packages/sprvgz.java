package com.spire.presentation.packages;

public class sprvgz {
   public sprhpz spr_u201C_;
   private long spr_u2018_ = Long.MIN_VALUE;
   public String spr_u2020_;
   public sprvzm spr_u2026_;
   public String spr_u203C_ = null;
   public Object spr_u201D_;
   public byte[] spr_u2031_;

   public sprvgz(sprvzm sprvzm) {
      this.spr_u2026_ = null;
      this.spr_u2031_ = null;
      this.spr_u2020_ = null;
      this.spr_u201D_ = null;
      this.spr_u201C_ = null;
      this.spr_u203C_ = sprvzm.spr_u2509__u2021_/* $VF was: spr┉‡ */();
      this.spr_u2026_ = sprvzm;
      this.spr_u2018_ = sprvzm.spr_u21A1__u2505_/* $VF was: spr↡┅ */();
   }

   public long spr_u25CD__u2501_/* $VF was: spr◍━ */() {
      return this.spr_u2018_;
   }

   public sprvgz(String s, byte[] abyte) {
      this.spr_u2026_ = null;
      this.spr_u2031_ = null;
      this.spr_u2020_ = null;
      this.spr_u201D_ = null;
      this.spr_u201C_ = null;
      this.spr_u203C_ = s;
      this.spr_u2031_ = abyte;
      this.spr_u2018_ = sprjvaa.spr_u25CF__u2528_/* $VF was: spr●┨ */(abyte) & 4294967295L;
   }

   public sprvgz(String s) {
      this.spr_u2026_ = null;
      this.spr_u2031_ = null;
      this.spr_u2020_ = null;
      this.spr_u201D_ = null;
      this.spr_u201C_ = null;
      this.spr_u203C_ = s;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 4 << 1;
      int i2 = 5 << 4 ^ 5;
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
