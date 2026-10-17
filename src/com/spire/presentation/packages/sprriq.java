package com.spire.presentation.packages;

public final class sprriq {
   private final String spr_u201D_;
   private final String spr_u2031_;

   @Override
   public int hashCode() {
      int i = 29;
      i = 31 * i + (this.spr_u2031_ != null ? this.spr_u2031_.hashCode() : 0);
      return 31 * i + (this.spr_u201D_ != null ? this.spr_u201D_.hashCode() : 0);
   }

   public String spr_u258A__u2533_/* $VF was: spr▊┳ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      return object instanceof sprriq
         && sprtpp.spr_u2524__u2534_/* $VF was: spr┤┴ */(this.spr_u201D_, ((sprriq)object).spr_u201D_)
         && sprtpp.spr_u2524__u2534_/* $VF was: spr┤┴ */(this.spr_u2031_, ((sprriq)object).spr_u2031_);
   }

   public sprriq(String s, String s1) {
      this.spr_u201D_ = s;
      this.spr_u2031_ = s1;
   }

   public String spr_u222C__u2533_/* $VF was: spr∬┳ */() {
      return this.spr_u201D_;
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, this.spr_u201D_)
         .append(sprefd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006xCkJg\u001b("))
         .append(this.spr_u2031_)
         .append(sprebb.spr_u2156__u201C_/* $VF was: spr⅖“ */("V"))
         .toString();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 4 << 1;
      int i2 = (3 ^ 5) << 3 ^ 3 ^ 5;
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
