package com.spire.presentation.packages;

@sprtea
public class sprxqn {
   public sprwvn spr_u2031_ = new sprwvn();

   public void spr_u2536__u2506_/* $VF was: spr┶┆ */(sprkmn sprkmn, float f, int i) {
      sprmrn sprmrn = new sprmrn();

      int j;
      for (int k1 = j = 0; k1 < this.spr_u2031_.size() / 2; k1 = j) {
         sprxln sprxln;
         (sprxln = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_.get(j * 2), sprxln.class))
            .spr_u2502__u2013_/* $VF was: spr│– */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2031_.get(j * 2 + 1), sprpln.class));
         sprgdp sprgdp = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprxln.spr_u2120__u2013_/* $VF was: spr℠– */(), sprgdp.class);
         if (f < 1.0F) {
            int k = (int)(f * 255.0F);
            if (sprgdp != null) {
               sprfmp[] asprfmp;
               int i1 = (asprfmp = sprgdp.spr_u2026__u250B_/* $VF was: spr…┋ */()).length;

               int l;
               for (int j1 = l = 0; j1 < i1; j1 = l) {
                  sprfmp sprfmp = asprfmp[l];
                  sprwbp sprwbp = asprfmp[l].spr_u224C__u00B6_/* $VF was: spr≌¶ */();
                  int l1 = sprwbp.spr_u2557__uFE3C_/* $VF was: spr╗︼ */();
                  int i2 = sprwbp.spr_u2584__u2020_/* $VF was: spr▄† */();
                  l++;
                  sprfmp.spr_u2532__u2509_/* $VF was: spr┲┉ */(sprwbp.spr_u2579__u2527_/* $VF was: spr╹┧ */(k, l1, i2, sprwbp.spr_u2512__u00AC_/* $VF was: spr┒¬ */()));
               }
            } else {
               sprghp sprghp;
               if ((sprghp = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprxln.spr_u2120__u2013_/* $VF was: spr℠– */(), sprghp.class)) != null) {
                  sprwbp sprwbpx = sprghp.spr_u224C__u00B6_/* $VF was: spr≌¶ */();
                  sprghp.spr_u2532__u2509_/* $VF was: spr┲┉ */(
                     sprwbp.spr_u2579__u2527_/* $VF was: spr╹┧ */(
                        k, sprwbpx.spr_u2557__uFE3C_/* $VF was: spr╗︼ */(), sprwbpx.spr_u2584__u2020_/* $VF was: spr▄† */(), sprwbpx.spr_u2512__u00AC_/* $VF was: spr┒¬ */()
                     )
                  );
               }
            }
         }

         j++;
         sprmrn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprxln);
      }

      sprkmn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprmrn);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }
}
