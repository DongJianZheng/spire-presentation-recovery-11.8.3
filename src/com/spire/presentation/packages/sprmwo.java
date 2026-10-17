package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprmwo {
   public static void spr_u2440__u251D_/* $VF was: spr⑀┝ */(sprfzo sprfzo, sprhso sprhso) {
      sprtpo[] asprtpo1 = new sprtpo[sprfzo.spr_u2440__u2506_/* $VF was: spr⑀┆ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */()];
      boolean flag = true;
      sprtpo[] asprtpo = asprtpo1;
      int i = 0;
      sprpuo sprpuo = sprhso.spr_u2031_;
      i = 0;
      if (sprpuo.spr_u2031_ != null) {
         Iterator iterator;
         Iterator iterator5 = iterator = sprpuo.spr_u2031_.spr_u2546__u2525_/* $VF was: spr╆┥ */().iterator();

         while (iterator5.hasNext()) {
            int j = (Integer)iterator.next();
            iterator5 = iterator;
            spr_u252C__u251D_/* $VF was: spr┬┝ */(asprtpo, j).spr_u3020__u2524_/* $VF was: spr〠┤ */(sprpuo.spr_u201D_[i++]);
         }
      }

      spruzo spruzo = sprhso.spr_u2020_;
      i = 0;
      if (spruzo.spr_u201D_ != null) {
         Iterator iterator2;
         Iterator iterator6 = iterator2 = spruzo.spr_u201D_.spr_u2546__u2525_/* $VF was: spr╆┥ */().iterator();

         while (iterator6.hasNext()) {
            int l = (Integer)iterator2.next();
            iterator6 = iterator2;
            spr_u252C__u251D_/* $VF was: spr┬┝ */(asprtpo, l).spr_u2531__u251D_/* $VF was: spr┱┝ */(spruzo.spr_u2031_[i++]);
         }
      }

      i = 0;
      if (sprhso.spr_u2026_ != null) {
         Iterator iterator1;
         Iterator iterator7 = iterator1 = sprhso.spr_u2026_.spr_u2546__u2525_/* $VF was: spr╆┥ */().iterator();

         while (iterator7.hasNext()) {
            int k = (Integer)iterator1.next();
            iterator7 = iterator1;
            i++;
            spr_u252C__u251D_/* $VF was: spr┬┝ */(asprtpo, k).spr_u2501__u251D_/* $VF was: spr━┝ */(true);
         }
      }

      i = 0;
      if (sprhso.spr_u201C_ != null) {
         spryxo[] aspryxo = sprhso.spr_u00B6_;
         Iterator iterator3;
         Iterator iterator8 = iterator3 = sprhso.spr_u201C_.spr_u2546__u2525_/* $VF was: spr╆┥ */().iterator();

         while (iterator8.hasNext()) {
            int i1 = (Integer)iterator3.next();
            iterator8 = iterator3;
            spr_u252C__u251D_/* $VF was: spr┬┝ */(asprtpo, i1).spr_u2020__u2525_/* $VF was: spr†┥ */(aspryxo[i++]);
         }
      }

      sprqap sprqap = sprhso.spr_u201D_;
      i = 0;
      Iterator iterator4;
      Iterator iterator9 = iterator4 = sprqap.spr_u2031_.spr_u2546__u2525_/* $VF was: spr╆┥ */().iterator();

      while (iterator9.hasNext()) {
         int j1 = (Integer)iterator4.next();
         iterator9 = iterator4;
         spr_u252C__u251D_/* $VF was: spr┬┝ */(asprtpo, j1).spr_u2031_ = sprqap.spr_u201D_[i++];
      }

      i = 0;
      if (sprqap.spr_u2020_ != null) {
         Iterator iterator10 = iterator4 = sprqap.spr_u2020_.spr_u2546__u2525_/* $VF was: spr╆┥ */().iterator();

         while (iterator10.hasNext()) {
            int k1 = (Integer)iterator4.next();
            iterator10 = iterator4;
            spr_u252C__u251D_/* $VF was: spr┬┝ */(asprtpo, k1).spr_u2020_ = sprqap.spr_u203C_[i++];
         }
      }
   }

   public static sprtpo spr_u252C__u251D_/* $VF was: spr┬┝ */(sprtpo[] asprtpo, int i) {
      return asprtpo[i & 65535] != null ? asprtpo[i & 65535] : (asprtpo[i & 65535] = new sprtpo(i));
   }
}
