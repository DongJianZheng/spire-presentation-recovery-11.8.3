package com.spire.presentation.packages;

public final class sprtks {
   private sprsrs spr_u203C_;
   private long spr_u201D_;
   private sprgms spr_u2031_;

   public sprgms spr_u203B__u2122_/* $VF was: spr※™ */() {
      return this.spr_u2031_;
   }

   public long spr_u06E9__u2546_/* $VF was: spr۩╆ */() {
      return this.spr_u201D_;
   }

   public sprsrs spr_u2042_/* $VF was: spr⁂ */() {
      return this.spr_u203C_;
   }

   public sprtks(sprsrs sprsrs, sprgms sprgms, long i) {
      this.spr_u251F__u2545_/* $VF was: spr┟╅ */(sprsrs);
      this.spr_u215B__u2545_/* $VF was: spr⅛╅ */(sprgms);
      this.spr_u3020__u2545_/* $VF was: spr〠╅ */(i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 3 ^ 3;
      int k1 = 2 << 3 ^ 2;
      int l1 = 2 << 3 ^ 5;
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

   public sprtks spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprtks(this.spr_u203C_.spr_u233E__u2544_/* $VF was: spr⌾╄ */(), this.spr_u2031_.spr_u233E__u2544_/* $VF was: spr⌾╄ */(), this.spr_u201D_);
   }

   public void spr_u251F__u2545_/* $VF was: spr┟╅ */(sprsrs sprsrs) {
      if (sprsrs == null) {
         throw new NullPointerException("value");
      }

      this.spr_u203C_ = sprsrs;
   }

   public void spr_u215B__u2545_/* $VF was: spr⅛╅ */(sprgms sprgms) {
      if (sprgms == null) {
         throw new NullPointerException("value");
      }

      this.spr_u2031_ = sprgms;
   }

   public void spr_u3020__u2545_/* $VF was: spr〠╅ */(long i) {
      this.spr_u201D_ = i;
   }
}
