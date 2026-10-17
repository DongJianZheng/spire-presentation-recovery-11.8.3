package com.spire.presentation.packages;

public class sprfke {
   public sprdce spr_u00B6_;
   public spruhe spr_u201C_;
   public sprhse spr_u2018_ = new sprhse(true, 0, new sprooe(0L));
   public spruhe spr_u2020_;
   public sprije spr_u2026_;
   public spruzd spr_u203C_;
   public spruzd spr_u201D_;
   public sprooe spr_u2031_;

   public void spr_u25A1__u21AE_/* $VF was: spr□↮ */(sprije sprije) {
      this.spr_u2026_ = sprije;
   }

   public void spr_u250F__u21AE_/* $VF was: spr┏↮ */(spruhe spruhe) {
      this.spr_u201C_ = spruhe;
   }

   public void spr_u250A__u21AE_/* $VF was: spr┊↮ */(sprgpe sprgpe) {
      this.spr_u201D_ = new spruzd(sprgpe);
   }

   public void spr_u2030__u21AE_/* $VF was: spr‰↮ */(sprgpe sprgpe) {
      this.spr_u203C_ = new spruzd(sprgpe);
   }

   /** @deprecated */
   public void spr_u2556__u21AE_/* $VF was: spr╖↮ */(spruib spruib) {
      this.spr_u201C_ = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(spruib.spr_u201C_/* $VF was: spr“ */());
   }

   public void spr_u2158__u21AE_/* $VF was: spr⅘↮ */(sprooe sprooe) {
      this.spr_u2031_ = sprooe;
   }

   /** @deprecated */
   public void spr_u2579__u21AE_/* $VF was: spr╹↮ */(spruib spruib) {
      this.spr_u2020_ = spruhe.spr_u2531__u201C_/* $VF was: spr┱“ */(spruib.spr_u201C_/* $VF was: spr“ */());
   }

   public void spr_u2520__u21AE_/* $VF was: spr┠↮ */(spruzd spruzd) {
      this.spr_u201D_ = spruzd;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 << 2 ^ 3;
      int l1 = (2 ^ 5) << 3;
      int i2 = (2 ^ 5) << 3 ^ 2;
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

   public void spr_u2018__u21C7_/* $VF was: spr‘⇇ */(spruzd spruzd) {
      this.spr_u203C_ = spruzd;
   }

   public void spr_u224C__u21C7_/* $VF was: spr≌⇇ */(sprdce sprdce) {
      this.spr_u00B6_ = sprdce;
   }

   public sprbee spr_u257F__u21AE_/* $VF was: spr╿↮ */() {
      if (this.spr_u2031_ != null && this.spr_u2026_ != null && this.spr_u2020_ != null && this.spr_u203C_ != null && this.spr_u201D_ != null && this.spr_u201C_ != null && this.spr_u00B6_ != null) {
         sprlre sprlrex = new sprlre();
         sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
         sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2026_);
         sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2020_);
         sprlre sprlrexx = new sprlre();
         sprlrexx.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
         sprlrexx.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
         sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprpse(sprlrexx));
         sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201C_);
         sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u00B6_);
         return sprbee.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprpse(sprlrex));
      } else {
         throw new IllegalStateException(
            sprbtm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000b;\u0011t\u00048\tt\b5\u000b0\u0004 \n&\u001ct\u0003=\u00008\u0001'E'\u0000 E=\u000bt3eE\u0000'\u0007\u00061\u0017 \f2\f7\u0004 \u0000t\u00021\u000b1\u00175\u0011;\u0017"
            )
         );
      }
   }

   public void spr_u25A2__u21AE_/* $VF was: spr▢↮ */(spruhe spruhe) {
      this.spr_u2020_ = spruhe;
   }
}
