package com.spire.presentation.packages;

@sprtea
public class sprtkp extends sprmcp {
   private sprfep spr_u201D_;
   private spreen spr_u2031_;

   @sprtea
   public void spr_u244A__u2122_/* $VF was: spr⑊™ */() {
      sprpdja sprpdja = super.spr_u2523__u2524_/* $VF was: spr┣┤ */();
      sprfgja sprfgja = new sprfgja(this.spr_u2031_, sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */());
      long i = sprvcp.spr_u2500__u251F_/* $VF was: spr─┟ */(this.spr_u2031_.spr_u25A6_/* $VF was: spr▦ */(), true);
      int j;
      int k = spryxp.spr_u25A6__u2523_/* $VF was: spr▦┣ */(j = super.spr_u2593__u00AC_/* $VF was: spr▓¬ */(), 128);
      k = spryxp.spr_u25A6__u2523_/* $VF was: spr▦┣ */(j + k, 128);
      this.spr_u2031_.spr_u215F__u00A9_/* $VF was: spr⅟© */(sprpdja.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(), 0, (int)sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */());

      int l;
      for (int i2 = l = 0; i2 < k; i2 = l) {
         l++;
         sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(4294967293L);
      }

      if ((l = spryxp.spr_u25A6__u2523_/* $VF was: spr▦┣ */(j + k, 128)) > 109) {
         int i1 = spryxp.spr_u25A6__u2523_/* $VF was: spr▦┣ */(l - 109, 127);

         int j1;
         for (int k1 = j1 = 0; k1 < i1; k1 = j1) {
            j1++;
            sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(4294967293L);
         }

         for (int l1 = j1 = 0; l1 < i1; l1 = j1) {
            j1++;
            sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(4294967292L);
         }

         l = spryxp.spr_u25A6__u2523_/* $VF was: spr▦┣ */(j + k + i1, 128);
      }

      this.spr_u201D_.spr_u2046_ = l;
      sprvcp.spr_u2586__u251F_/* $VF was: spr▆┟ */(sprfgja);
      sprnkp.spr_u2155__u2526_/* $VF was: spr⅕┦ */(this.spr_u2031_, i, l, this.spr_u201D_);
   }

   @sprtea
   public sprtkp(spreen spreen, sprfep sprfep) {
      this.spr_u2031_ = spreen;
      this.spr_u201D_ = sprfep;
   }

   @sprtea
   public void spr_u00A7_/* $VF was: spr§ */() {
      sprmcp sprmcp = sprnkp.spr_u2509__u251F_/* $VF was: spr┉┟ */(this.spr_u2031_, this.spr_u201D_.spr_u2046_, this.spr_u201D_.spr_u2122_, this.spr_u201D_.spr_u00A9_);
      byte[] abyte1 = new byte[512];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprujo sprujo = new sprujo(new sprpdja(abyte), sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */());

      long i;
      for (long k = i = 0L; (k & 4294967295L) < this.spr_u201D_.spr_u2046_; k = ++i) {
         this.spr_u2031_.spr_u25CF__u2501_/* $VF was: spr●━ */(sprvcp.spr_u222B__u251F_/* $VF was: spr∫┟ */(sprmcp.spr_u251D__u251E_/* $VF was: spr┝┞ */(i), true));
         this.spr_u2031_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 512);
         sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         int j = 0;

         for (int l = j; l < 128; l = j) {
            j++;
            this.spr_u322B__u20E1__u251F_/* $VF was: spr㈫⃡┟ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
         }
      }
   }
}
