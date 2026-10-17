package com.spire.presentation.packages;

@sprtea
public final class spriln {
   private sprsuja spr_u2026_;
   private sprsuja spr_u203C_;
   private sprsuja spr_u201D_;
   private sprsuja spr_u2031_;

   public sprsuja spr_u3004__u2509_/* $VF was: spr〄┉ */() {
      return this.spr_u201D_;
   }

   public sprsuja spr_u00B6__u250B_/* $VF was: spr¶┋ */() {
      return this.spr_u2026_;
   }

   public void spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsuja sprsuja) {
      this.spr_u2031_ = sprsuja;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 2 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 3;
      int i2 = (2 ^ 5) << 4;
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

   public void spr_u2551__u250A_/* $VF was: spr║┊ */(sprsuja sprsuja) {
      this.spr_u203C_ = sprsuja;
   }

   public void spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsuja sprsuja) {
      this.spr_u201D_ = sprsuja;
   }

   public void spr_u2529__u250B_/* $VF was: spr┩┋ */(sprsuja sprsuja) {
      this.spr_u2026_ = sprsuja;
   }

   public sprsuja spr_u2525__u250A_/* $VF was: spr┥┊ */() {
      return this.spr_u2031_;
   }

   public sprsuja spr_u215C__u250A_/* $VF was: spr⅜┊ */() {
      return this.spr_u203C_;
   }
}
