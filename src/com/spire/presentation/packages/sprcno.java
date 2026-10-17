package com.spire.presentation.packages;

@sprtea
public class sprcno implements Cloneable {
   private spriy spr_u2020_;
   private int spr_u2026_ = 0;
   private boolean spr_u203C_;
   private int spr_u201D_ = 0;
   private boolean spr_u2031_ = true;

   public spriy spr_u244A__u00A9_/* $VF was: spr⑊© */() {
      return this.spr_u2020_;
   }

   public sprcno() {
      this.spr_u203C_ = true;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 3 ^ 5;
      int l1 = 2 << 3 ^ 3 ^ 5;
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

   public int spr_u3027__u00AC_/* $VF was: spr〧¬ */() {
      return this.spr_u201D_;
   }

   @sprtea
   public boolean spr_u244A__u2519_/* $VF was: spr⑊┙ */() {
      return this.spr_u3027__u00AC_/* $VF was: spr〧¬ */() == 0;
   }

   public void spr_u2538__u00A9_/* $VF was: spr┸© */(int i) {
      this.spr_u201D_ = i;
   }

   @sprtea
   public sprcno spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return (sprcno)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public void spr_u2588__u2515_/* $VF was: spr█┕ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   @sprtea
   public boolean spr_u3028__u2515_/* $VF was: spr〨┕ */() {
      return this.spr_u25A2__u2519_/* $VF was: spr▢┙ */() == 0 || this.spr_u25A2__u2519_/* $VF was: spr▢┙ */() == 1;
   }

   @sprtea
   public boolean spr_u2521__u2519_/* $VF was: spr┡┙ */() {
      return this.spr_u25A2__u2519_/* $VF was: spr▢┙ */() == 0;
   }

   @sprtea
   public boolean spr_u2579__u2519_/* $VF was: spr╹┙ */() {
      return this.spr_u3027__u00AC_/* $VF was: spr〧¬ */() == 0 || this.spr_u3027__u00AC_/* $VF was: spr〧¬ */() == 1;
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public boolean spr_u2157__u2513_/* $VF was: spr⅗┓ */() {
      return this.spr_u203C_;
   }

   public int spr_u25A2__u2519_/* $VF was: spr▢┙ */() {
      return this.spr_u2026_;
   }

   public void spr_u253A__u2519_/* $VF was: spr┺┙ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public sprcno(spriy spriy) {
      this.spr_u203C_ = true;
      this.spr_u2020_ = spriy;
   }

   public void spr_u322E__u20DE__u2519_/* $VF was: spr㈮⃞┙ */(int i) {
      this.spr_u2026_ = i;
   }

   public boolean spr_u2446__u2519_/* $VF was: spr⑆┙ */() {
      return this.spr_u2031_;
   }
}
