package com.spire.presentation.packages;

public class sprchm {
   private sprrvm spr_u2031_ = new sprrvm();

   public sprrvm spr_u251F__u21C7_/* $VF was: spr┟⇇ */() {
      return this.spr_u2031_;
   }

   public void spr_uFE34__u2501_/* $VF was: spr︴━ */(sprlem sprlem) {
      this.spr_u2031_.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprcen(sprlem));
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 1;
      int l1 = (2 ^ 5) << 3 ^ 5;
      int i2 = 2 << 3 ^ 4;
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

   public void spr_u251F__u2500_/* $VF was: spr┟─ */(sprlem sprlem, sprco sprco) {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprlem);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprco);
      this.spr_u2031_.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprcen(sprrvm));
   }

   public void spr_u2447__u2501_/* $VF was: spr⑇━ */(sprlem sprlem, int i) {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprlem);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(i));
      this.spr_u2031_.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprcen(sprrvm));
   }
}
