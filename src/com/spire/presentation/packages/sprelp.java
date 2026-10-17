package com.spire.presentation.packages;

@sprtea
public class sprelp {
   private static final int spr_u203C_ = 20;
   private sprwvn spr_u201D_;
   private sprlzia spr_u2031_ = sprlzia.spr_u2026_;

   public sprwvn spr_u2019__u2527_/* $VF was: spr’┧ */() {
      return this.spr_u201D_;
   }

   public void spr_uFE34__u00AC_/* $VF was: spr︴¬ */(spreen spreen) {
      sprfgja sprfgja = new sprfgja(spreen, sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */());
      sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(65534);
      sprfgja.spr_u251B__u2517_/* $VF was: spr┛┗ */(0);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(131333L);
      sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2031_.spr_u21C7_/* $VF was: spr⇇ */());
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u201D_.size());
      int i = (int)spreen.spr_u25A6_/* $VF was: spr▦ */() + 20 * this.spr_u201D_.size();
      sprpdja sprpdja = new sprpdja();

      int j;
      for (int k = j = 0; k < this.spr_u201D_.size(); k = j) {
         sprkfp sprkfpx;
         sprkfp sprkfpx__local26_17 = sprkfpx = (sprkfp)this.spr_u201D_.get(j);
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(sprkfpx__local26_17.spr_u252E__u251F_/* $VF was: spr┮┟ */().spr_u21C7_/* $VF was: spr⇇ */());
         sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(i + (int)sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */());
         byte[] abyte = sprkfpx__local26_17.spr_u21C7_/* $VF was: spr⇇ */();
         j++;
         sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
      }

      spreen.spr_u215F__u00A9_/* $VF was: spr⅟© */(sprpdja.spr_u2157__uFE3B_/* $VF was: spr⅗︻ */(), 0, (int)sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */());
   }

   public sprelp(spreen spreen) {
      this(spreen, 2);
   }

   public sprelp(spreen spreen, int i) {
      this.spr_u201D_ = new sprwvn();
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      sprujo sprujox;
      sprujo sprujox__local45_14 = sprujox = new sprujo(spreen, sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */());
      sprujox__local45_14.spr_u201C__u2514_/* $VF was: spr“└ */();
      if ((sprujox__local45_14.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535) != 0) {
         throw new UnsupportedOperationException(
            sprtkfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "1e\u001cj\u001dpRv\u0017e\u0016$\u0002v\u001dt\u0017v\u0006}Rw\u0017pRm\u001c$\u0006l\u001bwRb\u001dv\u001fe\u0006*"
            )
         );
      }

      sprujox__local45_14.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      this.spr_u2031_ = new sprlzia(sprujox__local45_14.spr_u2046__u2514_/* $VF was: spr⁆└ */(16));
      int j = sprujox__local45_14.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      if (j >= 0 && j <= i) {
         sprlzia[] asprlzia1 = new sprlzia[j];
         int k1 = 1;
         sprlzia[] asprlzia = asprlzia1;
         int[] aint1 = new int[j];
         k1 = 1;
         int[] aint = aint1;

         int k;
         for (int l = k = 0; l < j; l = k) {
            int j1 = k;
            asprlzia[k] = new sprlzia(sprujox__local45_14.spr_u2046__u2514_/* $VF was: spr⁆└ */(16));
            k1 = sprujox__local45_14.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
            k++;
            aint[j1] = k1;
         }

         for (int i1 = k = 0; i1 < j; i1 = k) {
            sprujox__local45_14.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(aint[k]);
            sprlzia sprlzia = asprlzia[k];
            k++;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, new sprkfp(sprlzia, sprujox__local45_14));
         }
      }
   }

   public sprelp() {
      this.spr_u201D_ = new sprwvn();
   }
}
