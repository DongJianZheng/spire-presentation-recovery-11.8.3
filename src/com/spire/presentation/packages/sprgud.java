package com.spire.presentation.packages;

public class sprgud {
   private sprmee spr_u2026_;
   private sprrre spr_u203C_;
   private sprmoe spr_u201D_;
   private sprdce spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 2;
      int k1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int l1 = 3 << 3 ^ 3;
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

   public sprgud spr_u00AE__u21C7_/* $VF was: spr®⇇ */(spruwd spruwd, char[] achar) throws sprzod {
      this.spr_u201D_ = spruwd.spr_u2122__u21C7_/* $VF was: spr™⇇ */(achar, this.spr_u2031_);
      return this;
   }

   public sprsqe spr_u25CD__u2042_/* $VF was: spr◍⁂ */(sprqa sprqa) {
      if (this.spr_u2026_ != null && this.spr_u201D_ != null) {
         throw new IllegalStateException(spryxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("2n1j|n2k|\u007f)m0f?D9v\u0011N\u001f/?n2a3{|m3{4/>j||9{r"));
      }

      sprawe sprawe;
      if (this.spr_u203C_ != null) {
         sprawe = null;
         sprwyd.spr_u322C__u20DD__u21AE_/* $VF was: spr㈬⃝↮ */(this.spr_u203C_, sprqa.spr_u233C_/* $VF was: spr⌼ */());
      } else if (this.spr_u2026_ != null) {
         sprwyd.spr_u322C__u20DD__u21AE_/* $VF was: spr㈬⃝↮ */(sprawe = new sprawe(this.spr_u2026_, this.spr_u2031_), sprqa.spr_u233C_/* $VF was: spr⌼ */());
      } else {
         sprwyd.spr_u322C__u20DD__u21AE_/* $VF was: spr㈬⃝↮ */(sprawe = new sprawe(this.spr_u201D_, this.spr_u2031_), sprqa.spr_u233C_/* $VF was: spr⌼ */());
      }

      return new sprsqe(sprawe, sprqa.spr_u250C_/* $VF was: spr┌ */(), new sprmra(sprqa.spr_u2046_/* $VF was: spr⁆ */()));
   }

   public sprgud(sprrre sprrre) {
      this.spr_u203C_ = sprrre;
   }

   public sprgud spr_u2476__u21AE_/* $VF was: spr⑶↮ */(sprmee sprmee) {
      this.spr_u2026_ = sprmee;
      return this;
   }

   public sprgud(sprdce sprdce) {
      this.spr_u2031_ = sprdce;
   }
}
