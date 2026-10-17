package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprswz extends sprnvz {
   private float spr_u2018_;
   private float[] spr_u2020_;
   private float spr_u2026_;
   private float[] spr_u203C_;
   private float[] spr_u201D_;
   private int spr_u2031_;

   @sprtea
   public sprswz(spridaa spridaa, int i) {
      super(spridaa);
      this.spr_u2031_ = i;
      float[] afloat2 = new float[this.spr_u2031_];
      boolean flag2 = true;
      this.spr_u2020_ = afloat2;
      float[] afloat1 = new float[this.spr_u2031_];
      boolean flag1 = true;
      this.spr_u203C_ = afloat1;
      float[] afloat = new float[this.spr_u2031_];
      boolean flag = true;
      this.spr_u201D_ = afloat;
      this.spr_u2026_ = spr_u25A7__u25A1_/* $VF was: spr▧□ */(spridaa);
      this.spr_u2018_ = spr_u2026__u25D0_/* $VF was: spr…◐ */(spridaa);
   }

   @sprtea
   public float spr_u251D__u25D1_/* $VF was: spr┝◑ */(int i) {
      return this.spr_u2020_[i];
   }

   @sprtea
   public void spr_u3181__u25A1_/* $VF was: sprㆁ□ */(sprnvz sprnvz, int i) {
      sprswz sprswz;
      if (Float.isNaN(sprnvz.spr_u2581__u25D1_/* $VF was: spr▁◑ */())) {
         this.spr_u201D_[i] = Math.max(this.spr_u201D_[i], sprnvz.spr_u2122__u2013_/* $VF was: spr™– */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F);
         sprswz = this;
         this.spr_u203C_[i] = Math.max(this.spr_u203C_[i], sprnvz.spr_u2122__u2013_/* $VF was: spr™– */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F);
      } else {
         sprswz = this;
         this.spr_u201D_[i] = Math.max(this.spr_u201D_[i], sprnvz.spr_u2581__u25D1_/* $VF was: spr▁◑ */());
         this.spr_u203C_[i] = Math.max(this.spr_u203C_[i], sprnvz.spr_u2122__u2013_/* $VF was: spr™– */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() - sprnvz.spr_u2581__u25D1_/* $VF was: spr▁◑ */());
      }

      sprswz.spr_u2020_[i] = Math.max(this.spr_u2020_[i], this.spr_u201D_[i] + this.spr_u203C_[i]);
   }

   @sprtea
   public float spr_u258B__u25D1_/* $VF was: spr▋◑ */() {
      return this.spr_u2026_;
   }

   @sprtea
   public int spr_u246B__u25D1_/* $VF was: spr⑫◑ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public float spr_u258C__u25A1_/* $VF was: spr▌□ */(int i) {
      return this.spr_u201D_[i];
   }

   @sprtea
   public void spr_u2447__u25D1_/* $VF was: spr⑇◑ */(float f) {
      this.spr_u2026_ = f;
   }

   @sprtea
   public sprswz(spridaa spridaa) {
      this(spridaa, ((sprcsz)spridaa.spr_u21AE__u25A9_/* $VF was: spr↮▩ */()).spr_u2159__u25D0_/* $VF was: spr⅙◐ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */());
   }

   @sprtea
   public void spr_u2546__u25D1_/* $VF was: spr╆◑ */(float f) {
      this.spr_u2018_ = f;
   }

   @Override
   public void spr_u257E__u25D1_() {
      ((com.spire.presentation.packages.sprswz)(this)).spr_uFE3C__u25D0_();
      com.spire.presentation.packages.sprgeja recoveredValue0 = ((com.spire.presentation.packages.sprswz)(this)).spr_u2122__u2013_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprgeja)(recoveredValue0)).spr_u222B__u00AC_();
      float recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprgeja recoveredValue3 = ((com.spire.presentation.packages.sprswz)(this)).spr_u2122__u2013_();
      float recoveredValue4 = ((com.spire.presentation.packages.sprgeja)(recoveredValue3)).spr_u2525__uFEFF__u2014_();
      float recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      float recoveredValue7 = (float)(recoveredValue2);
      float recoveredValue8 = (float)(recoveredValue5);
      int recoveredValue9 = (int)(recoveredValue6);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         com.spire.presentation.packages.sprwvn recoveredValue12 = ((com.spire.presentation.packages.sprswz)(this)).spr_u21C7__u2018_();
         int recoveredValue13 = ((com.spire.presentation.packages.sprwvn)(recoveredValue12)).size();
         if (recoveredValue10 >= recoveredValue13) {
            com.spire.presentation.packages.sprgeja recoveredValue19 = new com.spire.presentation.packages.sprgeja((float)((((com.spire.presentation.packages.sprgeja)((((com.spire.presentation.packages.sprswz)(this)).spr_u2122__u2013_()))).spr_u2546__uFEFF__u2014_())), (float)((((com.spire.presentation.packages.sprgeja)((((com.spire.presentation.packages.sprswz)(this)).spr_u2122__u2013_()))).spr_u3181_())), (float)(recoveredValue7), (float)(recoveredValue8));
            ((com.spire.presentation.packages.sprswz)(this)).spr_u322F__u20E0__u2513_((com.spire.presentation.packages.sprgeja)(recoveredValue19));
            ((com.spire.presentation.packages.sprswz)(this)).spr_uFE34__u25D0_();
            this.spr_u2589__u25A1_();
            return;
         } else {
            com.spire.presentation.packages.sprwvn recoveredValue20 = ((com.spire.presentation.packages.sprswz)(this)).spr_u21C7__u2018_();
            java.lang.Object recoveredValue21 = ((com.spire.presentation.packages.sprwvn)(recoveredValue20)).get((int)(recoveredValue9));
            com.spire.presentation.packages.sprnvz recoveredValue22 = (com.spire.presentation.packages.sprnvz)((java.lang.Object)(recoveredValue21));
            com.spire.presentation.packages.sprnvz recoveredValue23 = recoveredValue22;
            com.spire.presentation.packages.sprmrn recoveredValue24 = ((com.spire.presentation.packages.sprswz)(this)).spr_u322D__u20DF__u25D1_();
            com.spire.presentation.packages.sprmrn recoveredValue25 = ((com.spire.presentation.packages.sprnvz)(recoveredValue23)).spr_u322D__u20DF__u25D1_();
            int recoveredValue26 = ((com.spire.presentation.packages.sprmrn)(recoveredValue24)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue25));
            com.spire.presentation.packages.sprmrn recoveredValue27 = ((com.spire.presentation.packages.sprnvz)(recoveredValue23)).spr_u322D__u20DF__u25D1_();
            com.spire.presentation.packages.sprqgp recoveredValue28 = ((com.spire.presentation.packages.sprmrn)(recoveredValue27)).spr_u322B__u20E1__u00AC_();
            if (recoveredValue28 != null) {
               if (recoveredValue9 <= 0) {
                  float recoveredValue29 = (recoveredValue8 + 0.0F);
                  float recoveredValue30 = recoveredValue29;
                  com.spire.presentation.packages.sprmrn recoveredValue31 = ((com.spire.presentation.packages.sprnvz)(recoveredValue23)).spr_u322D__u20DF__u25D1_();
                  com.spire.presentation.packages.sprqgp recoveredValue32 = ((com.spire.presentation.packages.sprmrn)(recoveredValue31)).spr_u322B__u20E1__u00AC_();
                  ((com.spire.presentation.packages.sprqgp)(recoveredValue32)).spr_u2444__u2520_((float)(0.0F), (float)(recoveredValue30), (int)(1));
                  com.spire.presentation.packages.sprgeja recoveredValue33 = ((com.spire.presentation.packages.sprnvz)(recoveredValue23)).spr_u2122__u2013_();
                  float recoveredValue34 = ((com.spire.presentation.packages.sprgeja)(recoveredValue33)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue35 = (recoveredValue30 + recoveredValue34);
                  float recoveredValue36 = recoveredValue35;
                  int recoveredValue37 = recoveredValue9 + (1);
                  com.spire.presentation.packages.sprgeja recoveredValue38 = ((com.spire.presentation.packages.sprnvz)(recoveredValue23)).spr_u2122__u2013_();
                  float recoveredValue39 = ((com.spire.presentation.packages.sprgeja)(recoveredValue38)).spr_u222B__u00AC_();
                  float recoveredValue40 = recoveredValue39;
                  float recoveredValue41 = (float)(recoveredValue40);
                  float recoveredValue42 = (float)(recoveredValue36);
                  int recoveredValue43 = (int)(recoveredValue37);
                  int recoveredValue44 = (int)(recoveredValue37);
                  recoveredValue7 = recoveredValue41;
                  recoveredValue8 = recoveredValue42;
                  recoveredValue9 = recoveredValue43;
                  recoveredValue10 = recoveredValue44;
                  continue looprecoveredValue11;
               } else {
                  float recoveredValue45 = ((com.spire.presentation.packages.sprswz)(this)).spr_u2018_;
                  float recoveredValue46 = (recoveredValue8 + recoveredValue45);
                  float recoveredValue47 = recoveredValue46;
                  com.spire.presentation.packages.sprmrn recoveredValue48 = ((com.spire.presentation.packages.sprnvz)(recoveredValue23)).spr_u322D__u20DF__u25D1_();
                  com.spire.presentation.packages.sprqgp recoveredValue49 = ((com.spire.presentation.packages.sprmrn)(recoveredValue48)).spr_u322B__u20E1__u00AC_();
                  ((com.spire.presentation.packages.sprqgp)(recoveredValue49)).spr_u2444__u2520_((float)(0.0F), (float)(recoveredValue47), (int)(1));
                  com.spire.presentation.packages.sprgeja recoveredValue50 = ((com.spire.presentation.packages.sprnvz)(recoveredValue23)).spr_u2122__u2013_();
                  float recoveredValue51 = ((com.spire.presentation.packages.sprgeja)(recoveredValue50)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue52 = (recoveredValue47 + recoveredValue51);
                  float recoveredValue53 = recoveredValue52;
                  int recoveredValue54 = recoveredValue9 + (1);
                  com.spire.presentation.packages.sprgeja recoveredValue55 = ((com.spire.presentation.packages.sprnvz)(recoveredValue23)).spr_u2122__u2013_();
                  float recoveredValue56 = ((com.spire.presentation.packages.sprgeja)(recoveredValue55)).spr_u222B__u00AC_();
                  float recoveredValue57 = recoveredValue56;
                  float recoveredValue58 = (float)(recoveredValue57);
                  float recoveredValue59 = (float)(recoveredValue53);
                  int recoveredValue60 = (int)(recoveredValue54);
                  int recoveredValue61 = (int)(recoveredValue54);
                  recoveredValue7 = recoveredValue58;
                  recoveredValue8 = recoveredValue59;
                  recoveredValue9 = recoveredValue60;
                  recoveredValue10 = recoveredValue61;
                  continue looprecoveredValue11;
               }
            } else {
               com.spire.presentation.packages.sprmrn recoveredValue62 = ((com.spire.presentation.packages.sprnvz)(recoveredValue23)).spr_u322D__u20DF__u25D1_();
               com.spire.presentation.packages.sprqgp recoveredValue64 = new com.spire.presentation.packages.sprqgp();
               ((com.spire.presentation.packages.sprmrn)(recoveredValue62)).spr_u2595__u2508_((com.spire.presentation.packages.sprqgp)(recoveredValue64));
               if (recoveredValue9 <= 0) {
                  float recoveredValue65 = (recoveredValue8 + 0.0F);
                  float recoveredValue66 = recoveredValue65;
                  com.spire.presentation.packages.sprmrn recoveredValue67 = ((com.spire.presentation.packages.sprnvz)(recoveredValue23)).spr_u322D__u20DF__u25D1_();
                  com.spire.presentation.packages.sprqgp recoveredValue68 = ((com.spire.presentation.packages.sprmrn)(recoveredValue67)).spr_u322B__u20E1__u00AC_();
                  ((com.spire.presentation.packages.sprqgp)(recoveredValue68)).spr_u2444__u2520_((float)(0.0F), (float)(recoveredValue66), (int)(1));
                  com.spire.presentation.packages.sprgeja recoveredValue69 = ((com.spire.presentation.packages.sprnvz)(recoveredValue23)).spr_u2122__u2013_();
                  float recoveredValue70 = ((com.spire.presentation.packages.sprgeja)(recoveredValue69)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue71 = (recoveredValue66 + recoveredValue70);
                  float recoveredValue72 = recoveredValue71;
                  int recoveredValue73 = recoveredValue9 + (1);
                  com.spire.presentation.packages.sprgeja recoveredValue74 = ((com.spire.presentation.packages.sprnvz)(recoveredValue23)).spr_u2122__u2013_();
                  float recoveredValue75 = ((com.spire.presentation.packages.sprgeja)(recoveredValue74)).spr_u222B__u00AC_();
                  float recoveredValue76 = recoveredValue75;
                  float recoveredValue77 = (float)(recoveredValue76);
                  float recoveredValue78 = (float)(recoveredValue72);
                  int recoveredValue79 = (int)(recoveredValue73);
                  int recoveredValue80 = (int)(recoveredValue73);
                  recoveredValue7 = recoveredValue77;
                  recoveredValue8 = recoveredValue78;
                  recoveredValue9 = recoveredValue79;
                  recoveredValue10 = recoveredValue80;
                  continue looprecoveredValue11;
               } else {
                  float recoveredValue81 = ((com.spire.presentation.packages.sprswz)(this)).spr_u2018_;
                  float recoveredValue82 = (recoveredValue8 + recoveredValue81);
                  float recoveredValue83 = recoveredValue82;
                  com.spire.presentation.packages.sprmrn recoveredValue84 = ((com.spire.presentation.packages.sprnvz)(recoveredValue23)).spr_u322D__u20DF__u25D1_();
                  com.spire.presentation.packages.sprqgp recoveredValue85 = ((com.spire.presentation.packages.sprmrn)(recoveredValue84)).spr_u322B__u20E1__u00AC_();
                  ((com.spire.presentation.packages.sprqgp)(recoveredValue85)).spr_u2444__u2520_((float)(0.0F), (float)(recoveredValue83), (int)(1));
                  com.spire.presentation.packages.sprgeja recoveredValue86 = ((com.spire.presentation.packages.sprnvz)(recoveredValue23)).spr_u2122__u2013_();
                  float recoveredValue87 = ((com.spire.presentation.packages.sprgeja)(recoveredValue86)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue88 = (recoveredValue83 + recoveredValue87);
                  float recoveredValue89 = recoveredValue88;
                  int recoveredValue90 = recoveredValue9 + (1);
                  com.spire.presentation.packages.sprgeja recoveredValue91 = ((com.spire.presentation.packages.sprnvz)(recoveredValue23)).spr_u2122__u2013_();
                  float recoveredValue92 = ((com.spire.presentation.packages.sprgeja)(recoveredValue91)).spr_u222B__u00AC_();
                  float recoveredValue93 = recoveredValue92;
                  float recoveredValue94 = (float)(recoveredValue93);
                  float recoveredValue95 = (float)(recoveredValue89);
                  int recoveredValue96 = (int)(recoveredValue90);
                  int recoveredValue97 = (int)(recoveredValue90);
                  recoveredValue7 = recoveredValue94;
                  recoveredValue8 = recoveredValue95;
                  recoveredValue9 = recoveredValue96;
                  recoveredValue10 = recoveredValue97;
                  continue looprecoveredValue11;
               }
            }
         }
      }
   }

   @sprtea
   public float spr_u25A4__u25D1_/* $VF was: spr▤◑ */() {
      return this.spr_u2018_;
   }

   @sprtea
   @Override
   public void spr_uFE3C__u25D0_/* $VF was: spr︼◐ */() {
      Iterator a;
      Iterator iterator1 = a = this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();

      while (iterator1.hasNext()) {
         sprctz ax = (sprctz)a.next();
         iterator1 = a;
         ax.spr_uFE3C__u25D0_/* $VF was: spr︼◐ */();
      }

      iterator1 = a = this.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();

      while (iterator1.hasNext()) {
         sprctz sprctz = (sprctz)a.next();
         iterator1 = a;
         sprctz.spr_u2157__u25A1_/* $VF was: spr⅗□ */();
      }
   }

   private void spr_u2589__u25A1_() {
      com.spire.presentation.packages.spridaa recoveredValue0 = ((com.spire.presentation.packages.sprswz)(this)).spr_u201C__u25D0_();
      com.spire.presentation.packages.sprftz recoveredValue1 = ((com.spire.presentation.packages.spridaa)(recoveredValue0)).spr_u21AE__u25A9_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprftz)(recoveredValue1)).spr_u3181__u25D0_();
      if (recoveredValue2 == 19) {
         com.spire.presentation.packages.spridaa recoveredValue3 = ((com.spire.presentation.packages.sprswz)(this)).spr_u201C__u25D0_();
         com.spire.presentation.packages.sprftz recoveredValue4 = ((com.spire.presentation.packages.spridaa)(recoveredValue3)).spr_u21AE__u25A9_();
         java.lang.Object recoveredValue5 = ((com.spire.presentation.packages.sprftz)(recoveredValue4)).spr_u257E__u25D0_((int)(15230));
         java.lang.Integer recoveredValue6 = (java.lang.Integer)((java.lang.Object)(recoveredValue5));
         int recoveredValue7 = ((java.lang.Integer)(recoveredValue6)).intValue();
         switch (recoveredValue7) {
            case 0: {
            com.spire.presentation.packages.sprswz recoveredValue8 = (com.spire.presentation.packages.sprswz)(this);
            looprecoveredValue9: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprswz recoveredValue10 = (com.spire.presentation.packages.sprswz)(recoveredValue8);
                  recoveredValue8 = recoveredValue10;
                  continue looprecoveredValue9;
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue11 = ((com.spire.presentation.packages.sprswz)(recoveredValue8)).spr_u21C7__u2018_();
                  java.lang.Object recoveredValue12 = ((com.spire.presentation.packages.sprwvn)(recoveredValue11)).get((int)(0));
                  com.spire.presentation.packages.sprnvz recoveredValue13 = (com.spire.presentation.packages.sprnvz)((java.lang.Object)(recoveredValue12));
                  com.spire.presentation.packages.sprnvz recoveredValue14 = recoveredValue13;
                  float recoveredValue15 = ((com.spire.presentation.packages.sprnvz)(recoveredValue14)).spr_u25A7__u25D1_();
                  ((com.spire.presentation.packages.sprswz)(this)).spr_u2156__u25A1_((float)(recoveredValue15));
                  return;
               }
            }
            }
            case 1: {
            com.spire.presentation.packages.sprwvn recoveredValue16 = ((com.spire.presentation.packages.sprswz)(this)).spr_u21C7__u2018_();
            com.spire.presentation.packages.sprwvn recoveredValue17 = ((com.spire.presentation.packages.sprswz)(this)).spr_u21C7__u2018_();
            int recoveredValue18 = ((com.spire.presentation.packages.sprwvn)(recoveredValue17)).size();
            int recoveredValue19 = (recoveredValue18 - 1);
            java.lang.Object recoveredValue20 = ((com.spire.presentation.packages.sprwvn)(recoveredValue16)).get((int)(recoveredValue19));
            com.spire.presentation.packages.sprnvz recoveredValue21 = (com.spire.presentation.packages.sprnvz)((java.lang.Object)(recoveredValue20));
            com.spire.presentation.packages.sprnvz recoveredValue22 = recoveredValue21;
            com.spire.presentation.packages.sprgeja recoveredValue23 = ((com.spire.presentation.packages.sprswz)(this)).spr_u2122__u2013_();
            float recoveredValue24 = ((com.spire.presentation.packages.sprgeja)(recoveredValue23)).spr_u2525__uFEFF__u2014_();
            com.spire.presentation.packages.sprgeja recoveredValue25 = ((com.spire.presentation.packages.sprnvz)(recoveredValue22)).spr_u2122__u2013_();
            float recoveredValue26 = ((com.spire.presentation.packages.sprgeja)(recoveredValue25)).spr_u2525__uFEFF__u2014_();
            float recoveredValue27 = ((com.spire.presentation.packages.sprnvz)(recoveredValue22)).spr_u25A7__u25D1_();
            float recoveredValue28 = (recoveredValue26 - recoveredValue27);
            float recoveredValue29 = (recoveredValue24 - recoveredValue28);
            ((com.spire.presentation.packages.sprswz)(this)).spr_u2156__u25A1_((float)(recoveredValue29));
            return;
            }
            case 2: default: {
            return;
            }
         }
      } else {
         com.spire.presentation.packages.spridaa recoveredValue30 = ((com.spire.presentation.packages.sprswz)(this)).spr_u201C__u25D0_();
         com.spire.presentation.packages.sprftz recoveredValue31 = ((com.spire.presentation.packages.spridaa)(recoveredValue30)).spr_u21AE__u25A9_();
         int recoveredValue32 = ((com.spire.presentation.packages.sprftz)(recoveredValue31)).spr_u3181__u25D0_();
         if (recoveredValue32 != 9) {
            return;
         } else {
            com.spire.presentation.packages.spridaa recoveredValue33 = ((com.spire.presentation.packages.sprswz)(this)).spr_u201C__u25D0_();
            com.spire.presentation.packages.sprftz recoveredValue34 = ((com.spire.presentation.packages.spridaa)(recoveredValue33)).spr_u21AE__u25A9_();
            java.lang.Object recoveredValue35 = ((com.spire.presentation.packages.sprftz)(recoveredValue34)).spr_u257E__u25D0_((int)(15230));
            java.lang.Integer recoveredValue36 = (java.lang.Integer)((java.lang.Object)(recoveredValue35));
            int recoveredValue37 = ((java.lang.Integer)(recoveredValue36)).intValue();
            switch (recoveredValue37) {
               case 0: {
               com.spire.presentation.packages.sprswz recoveredValue38 = (com.spire.presentation.packages.sprswz)(this);
               looprecoveredValue39: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.sprswz recoveredValue40 = (com.spire.presentation.packages.sprswz)(recoveredValue38);
                     recoveredValue38 = recoveredValue40;
                     continue looprecoveredValue39;
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue41 = ((com.spire.presentation.packages.sprswz)(recoveredValue38)).spr_u21C7__u2018_();
                     java.lang.Object recoveredValue42 = ((com.spire.presentation.packages.sprwvn)(recoveredValue41)).get((int)(0));
                     com.spire.presentation.packages.sprnvz recoveredValue43 = (com.spire.presentation.packages.sprnvz)((java.lang.Object)(recoveredValue42));
                     com.spire.presentation.packages.sprnvz recoveredValue44 = recoveredValue43;
                     float recoveredValue45 = ((com.spire.presentation.packages.sprnvz)(recoveredValue44)).spr_u25A7__u25D1_();
                     ((com.spire.presentation.packages.sprswz)(this)).spr_u2156__u25A1_((float)(recoveredValue45));
                     return;
                  }
               }
               }
               case 1: {
               com.spire.presentation.packages.sprwvn recoveredValue46 = ((com.spire.presentation.packages.sprswz)(this)).spr_u21C7__u2018_();
               com.spire.presentation.packages.sprwvn recoveredValue47 = ((com.spire.presentation.packages.sprswz)(this)).spr_u21C7__u2018_();
               int recoveredValue48 = ((com.spire.presentation.packages.sprwvn)(recoveredValue47)).size();
               int recoveredValue49 = (recoveredValue48 - 1);
               java.lang.Object recoveredValue50 = ((com.spire.presentation.packages.sprwvn)(recoveredValue46)).get((int)(recoveredValue49));
               com.spire.presentation.packages.sprnvz recoveredValue51 = (com.spire.presentation.packages.sprnvz)((java.lang.Object)(recoveredValue50));
               com.spire.presentation.packages.sprnvz recoveredValue52 = recoveredValue51;
               com.spire.presentation.packages.sprgeja recoveredValue53 = ((com.spire.presentation.packages.sprswz)(this)).spr_u2122__u2013_();
               float recoveredValue54 = ((com.spire.presentation.packages.sprgeja)(recoveredValue53)).spr_u2525__uFEFF__u2014_();
               com.spire.presentation.packages.sprgeja recoveredValue55 = ((com.spire.presentation.packages.sprnvz)(recoveredValue52)).spr_u2122__u2013_();
               float recoveredValue56 = ((com.spire.presentation.packages.sprgeja)(recoveredValue55)).spr_u2525__uFEFF__u2014_();
               float recoveredValue57 = ((com.spire.presentation.packages.sprnvz)(recoveredValue52)).spr_u25A7__u25D1_();
               float recoveredValue58 = (recoveredValue56 - recoveredValue57);
               float recoveredValue59 = (recoveredValue54 - recoveredValue58);
               ((com.spire.presentation.packages.sprswz)(this)).spr_u2156__u25A1_((float)(recoveredValue59));
               return;
               }
               case 2: default: {
               return;
               }
            }
         }
      }
   }

   private static float spr_u2026__u25D0_(com.spire.presentation.packages.spridaa arg0) {
      int recoveredValue0 = 0;
      float recoveredValue1 = 0.0F;
      com.spire.presentation.packages.sprftz recoveredValue2 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u21AE__u25A9_();
      int recoveredValue3 = ((com.spire.presentation.packages.sprftz)(recoveredValue2)).spr_u3181__u25D0_();
      switch (recoveredValue3) {
         case 1: {
         if (0 != 0) {
            int recoveredValue4 = (int)(1);
            looprecoveredValue5: while (true) {
               if (0 != 0) {
                  int recoveredValue6 = (int)(recoveredValue4);
                  recoveredValue4 = recoveredValue6;
                  continue looprecoveredValue5;
               } else {
                  int recoveredValue7 = recoveredValue4;
                  switch (recoveredValue4) {
                     case 0: default: {
                     return (float)(0.0F);
                     }
                     case 1: {
                     com.spire.presentation.packages.spridaa recoveredValue8 = (com.spire.presentation.packages.spridaa)(arg0);
                     looprecoveredValue9: while (true) {
                        if (0 != 0) {
                           com.spire.presentation.packages.spridaa recoveredValue10 = (com.spire.presentation.packages.spridaa)(recoveredValue8);
                           recoveredValue8 = recoveredValue10;
                           continue looprecoveredValue9;
                        } else {
                           com.spire.presentation.packages.sprleaa recoveredValue11 = ((com.spire.presentation.packages.spridaa)(recoveredValue8)).spr_u2508__u2122_();
                           float recoveredValue12 = ((com.spire.presentation.packages.sprleaa)(recoveredValue11)).spr_u3004__u2013_();
                           float recoveredValue13 = (recoveredValue12 * 0.5F);
                           return (float)(recoveredValue13);
                        }
                     }
                     }
                     case 2: {
                     com.spire.presentation.packages.sprleaa recoveredValue14 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
                     float recoveredValue15 = ((com.spire.presentation.packages.sprleaa)(recoveredValue14)).spr_u3004__u2013_();
                     return (float)(recoveredValue15);
                     }
                     case 3: {
                     double recoveredValue16 = (double)(recoveredValue1);
                     double recoveredValue17 = com.spire.presentation.packages.sprnmp.spr_u250F__u252B_((double)(recoveredValue16));
                     float recoveredValue18 = (float)(recoveredValue17);
                     return (float)(recoveredValue18);
                     }
                     case 4: {
                     com.spire.presentation.packages.sprleaa recoveredValue19 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
                     float recoveredValue20 = ((com.spire.presentation.packages.sprleaa)(recoveredValue19)).spr_u3004__u2013_();
                     float recoveredValue21 = (recoveredValue1 / 2.0F);
                     float recoveredValue22 = (recoveredValue21 - 1.0F);
                     float recoveredValue23 = (recoveredValue20 * recoveredValue22);
                     return (float)(recoveredValue23);
                     }
                  }
               }
            }
         } else {
            int recoveredValue24 = 1;
            switch (1) {
               case 0: default: {
               return (float)(0.0F);
               }
               case 1: {
               com.spire.presentation.packages.spridaa recoveredValue25 = (com.spire.presentation.packages.spridaa)(arg0);
               looprecoveredValue26: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.spridaa recoveredValue27 = (com.spire.presentation.packages.spridaa)(recoveredValue25);
                     recoveredValue25 = recoveredValue27;
                     continue looprecoveredValue26;
                  } else {
                     com.spire.presentation.packages.sprleaa recoveredValue28 = ((com.spire.presentation.packages.spridaa)(recoveredValue25)).spr_u2508__u2122_();
                     float recoveredValue29 = ((com.spire.presentation.packages.sprleaa)(recoveredValue28)).spr_u3004__u2013_();
                     float recoveredValue30 = (recoveredValue29 * 0.5F);
                     return (float)(recoveredValue30);
                  }
               }
               }
               case 2: {
               com.spire.presentation.packages.sprleaa recoveredValue31 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
               float recoveredValue32 = ((com.spire.presentation.packages.sprleaa)(recoveredValue31)).spr_u3004__u2013_();
               return (float)(recoveredValue32);
               }
               case 3: {
               double recoveredValue33 = (double)(recoveredValue1);
               double recoveredValue34 = com.spire.presentation.packages.sprnmp.spr_u250F__u252B_((double)(recoveredValue33));
               float recoveredValue35 = (float)(recoveredValue34);
               return (float)(recoveredValue35);
               }
               case 4: {
               com.spire.presentation.packages.sprleaa recoveredValue36 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
               float recoveredValue37 = ((com.spire.presentation.packages.sprleaa)(recoveredValue36)).spr_u3004__u2013_();
               float recoveredValue38 = (recoveredValue1 / 2.0F);
               float recoveredValue39 = (recoveredValue38 - 1.0F);
               float recoveredValue40 = (recoveredValue37 * recoveredValue39);
               return (float)(recoveredValue40);
               }
            }
         }
         }
         case 9: {
         com.spire.presentation.packages.sprftz recoveredValue41 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u21AE__u25A9_();
         com.spire.presentation.packages.sprxrz recoveredValue42 = (com.spire.presentation.packages.sprxrz)((java.lang.Object)(recoveredValue41));
         com.spire.presentation.packages.sprxrz recoveredValue43 = recoveredValue42;
         int recoveredValue44 = ((com.spire.presentation.packages.sprxrz)(recoveredValue42)).spr_u252F__u25CF_();
         int recoveredValue45 = recoveredValue44;
         int recoveredValue46 = ((com.spire.presentation.packages.sprxrz)(recoveredValue42)).spr_u25A4__u25D1_();
         float recoveredValue47 = (float)(recoveredValue46);
         float recoveredValue48 = recoveredValue47;
         switch (recoveredValue45) {
            case 0: default: {
            return (float)(0.0F);
            }
            case 1: {
            com.spire.presentation.packages.spridaa recoveredValue49 = (com.spire.presentation.packages.spridaa)(arg0);
            looprecoveredValue50: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.spridaa recoveredValue51 = (com.spire.presentation.packages.spridaa)(recoveredValue49);
                  recoveredValue49 = recoveredValue51;
                  continue looprecoveredValue50;
               } else {
                  com.spire.presentation.packages.sprleaa recoveredValue52 = ((com.spire.presentation.packages.spridaa)(recoveredValue49)).spr_u2508__u2122_();
                  float recoveredValue53 = ((com.spire.presentation.packages.sprleaa)(recoveredValue52)).spr_u3004__u2013_();
                  float recoveredValue54 = (recoveredValue53 * 0.5F);
                  return (float)(recoveredValue54);
               }
            }
            }
            case 2: {
            com.spire.presentation.packages.sprleaa recoveredValue55 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
            float recoveredValue56 = ((com.spire.presentation.packages.sprleaa)(recoveredValue55)).spr_u3004__u2013_();
            return (float)(recoveredValue56);
            }
            case 3: {
            double recoveredValue57 = (double)(recoveredValue48);
            double recoveredValue58 = com.spire.presentation.packages.sprnmp.spr_u250F__u252B_((double)(recoveredValue57));
            float recoveredValue59 = (float)(recoveredValue58);
            return (float)(recoveredValue59);
            }
            case 4: {
            com.spire.presentation.packages.sprleaa recoveredValue60 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
            float recoveredValue61 = ((com.spire.presentation.packages.sprleaa)(recoveredValue60)).spr_u3004__u2013_();
            float recoveredValue62 = (recoveredValue48 / 2.0F);
            float recoveredValue63 = (recoveredValue62 - 1.0F);
            float recoveredValue64 = (recoveredValue61 * recoveredValue63);
            return (float)(recoveredValue64);
            }
         }
         }
         case 10: {
         com.spire.presentation.packages.sprftz recoveredValue65 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u21AE__u25A9_();
         com.spire.presentation.packages.spruuz recoveredValue66 = (com.spire.presentation.packages.spruuz)((java.lang.Object)(recoveredValue65));
         com.spire.presentation.packages.spruuz recoveredValue67 = recoveredValue66;
         int recoveredValue68 = ((com.spire.presentation.packages.spruuz)(recoveredValue66)).spr_u2515__u25D0_();
         if (recoveredValue68 == 0) {
            int recoveredValue69 = 1;
            switch (1) {
               case 0: default: {
               return (float)(0.0F);
               }
               case 1: {
               com.spire.presentation.packages.spridaa recoveredValue70 = (com.spire.presentation.packages.spridaa)(arg0);
               looprecoveredValue71: while (true) {
                  if (0 != 0) {
                     com.spire.presentation.packages.spridaa recoveredValue72 = (com.spire.presentation.packages.spridaa)(recoveredValue70);
                     recoveredValue70 = recoveredValue72;
                     continue looprecoveredValue71;
                  } else {
                     com.spire.presentation.packages.sprleaa recoveredValue73 = ((com.spire.presentation.packages.spridaa)(recoveredValue70)).spr_u2508__u2122_();
                     float recoveredValue74 = ((com.spire.presentation.packages.sprleaa)(recoveredValue73)).spr_u3004__u2013_();
                     float recoveredValue75 = (recoveredValue74 * 0.5F);
                     return (float)(recoveredValue75);
                  }
               }
               }
               case 2: {
               com.spire.presentation.packages.sprleaa recoveredValue76 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
               float recoveredValue77 = ((com.spire.presentation.packages.sprleaa)(recoveredValue76)).spr_u3004__u2013_();
               return (float)(recoveredValue77);
               }
               case 3: {
               double recoveredValue78 = (double)(recoveredValue1);
               double recoveredValue79 = com.spire.presentation.packages.sprnmp.spr_u250F__u252B_((double)(recoveredValue78));
               float recoveredValue80 = (float)(recoveredValue79);
               return (float)(recoveredValue80);
               }
               case 4: {
               com.spire.presentation.packages.sprleaa recoveredValue81 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
               float recoveredValue82 = ((com.spire.presentation.packages.sprleaa)(recoveredValue81)).spr_u3004__u2013_();
               float recoveredValue83 = (recoveredValue1 / 2.0F);
               float recoveredValue84 = (recoveredValue83 - 1.0F);
               float recoveredValue85 = (recoveredValue82 * recoveredValue84);
               return (float)(recoveredValue85);
               }
            }
         } else {
            int recoveredValue86 = ((com.spire.presentation.packages.spruuz)(recoveredValue67)).spr_u2515__u25D0_();
            if (recoveredValue86 != 2) {
               switch (recoveredValue0) {
                  case 0: default: {
                  return (float)(0.0F);
                  }
                  case 1: {
                  com.spire.presentation.packages.spridaa recoveredValue87 = (com.spire.presentation.packages.spridaa)(arg0);
                  looprecoveredValue88: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.spridaa recoveredValue89 = (com.spire.presentation.packages.spridaa)(recoveredValue87);
                        recoveredValue87 = recoveredValue89;
                        continue looprecoveredValue88;
                     } else {
                        com.spire.presentation.packages.sprleaa recoveredValue90 = ((com.spire.presentation.packages.spridaa)(recoveredValue87)).spr_u2508__u2122_();
                        float recoveredValue91 = ((com.spire.presentation.packages.sprleaa)(recoveredValue90)).spr_u3004__u2013_();
                        float recoveredValue92 = (recoveredValue91 * 0.5F);
                        return (float)(recoveredValue92);
                     }
                  }
                  }
                  case 2: {
                  com.spire.presentation.packages.sprleaa recoveredValue93 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
                  float recoveredValue94 = ((com.spire.presentation.packages.sprleaa)(recoveredValue93)).spr_u3004__u2013_();
                  return (float)(recoveredValue94);
                  }
                  case 3: {
                  double recoveredValue95 = (double)(recoveredValue1);
                  double recoveredValue96 = com.spire.presentation.packages.sprnmp.spr_u250F__u252B_((double)(recoveredValue95));
                  float recoveredValue97 = (float)(recoveredValue96);
                  return (float)(recoveredValue97);
                  }
                  case 4: {
                  com.spire.presentation.packages.sprleaa recoveredValue98 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
                  float recoveredValue99 = ((com.spire.presentation.packages.sprleaa)(recoveredValue98)).spr_u3004__u2013_();
                  float recoveredValue100 = (recoveredValue1 / 2.0F);
                  float recoveredValue101 = (recoveredValue100 - 1.0F);
                  float recoveredValue102 = (recoveredValue99 * recoveredValue101);
                  return (float)(recoveredValue102);
                  }
               }
            } else {
               int recoveredValue103 = 1;
               switch (1) {
                  case 0: default: {
                  return (float)(0.0F);
                  }
                  case 1: {
                  com.spire.presentation.packages.spridaa recoveredValue104 = (com.spire.presentation.packages.spridaa)(arg0);
                  looprecoveredValue105: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.spridaa recoveredValue106 = (com.spire.presentation.packages.spridaa)(recoveredValue104);
                        recoveredValue104 = recoveredValue106;
                        continue looprecoveredValue105;
                     } else {
                        com.spire.presentation.packages.sprleaa recoveredValue107 = ((com.spire.presentation.packages.spridaa)(recoveredValue104)).spr_u2508__u2122_();
                        float recoveredValue108 = ((com.spire.presentation.packages.sprleaa)(recoveredValue107)).spr_u3004__u2013_();
                        float recoveredValue109 = (recoveredValue108 * 0.5F);
                        return (float)(recoveredValue109);
                     }
                  }
                  }
                  case 2: {
                  com.spire.presentation.packages.sprleaa recoveredValue110 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
                  float recoveredValue111 = ((com.spire.presentation.packages.sprleaa)(recoveredValue110)).spr_u3004__u2013_();
                  return (float)(recoveredValue111);
                  }
                  case 3: {
                  double recoveredValue112 = (double)(recoveredValue1);
                  double recoveredValue113 = com.spire.presentation.packages.sprnmp.spr_u250F__u252B_((double)(recoveredValue112));
                  float recoveredValue114 = (float)(recoveredValue113);
                  return (float)(recoveredValue114);
                  }
                  case 4: {
                  com.spire.presentation.packages.sprleaa recoveredValue115 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
                  float recoveredValue116 = ((com.spire.presentation.packages.sprleaa)(recoveredValue115)).spr_u3004__u2013_();
                  float recoveredValue117 = (recoveredValue1 / 2.0F);
                  float recoveredValue118 = (recoveredValue117 - 1.0F);
                  float recoveredValue119 = (recoveredValue116 * recoveredValue118);
                  return (float)(recoveredValue119);
                  }
               }
            }
         }
         }
         case 19: {
         com.spire.presentation.packages.sprftz recoveredValue120 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u21AE__u25A9_();
         com.spire.presentation.packages.sprcsz recoveredValue121 = (com.spire.presentation.packages.sprcsz)((java.lang.Object)(recoveredValue120));
         com.spire.presentation.packages.sprcsz recoveredValue122 = recoveredValue121;
         int recoveredValue123 = ((com.spire.presentation.packages.sprcsz)(recoveredValue121)).spr_u252F__u25CF_();
         int recoveredValue124 = recoveredValue123;
         int recoveredValue125 = ((com.spire.presentation.packages.sprcsz)(recoveredValue121)).spr_u25A4__u25D1_();
         float recoveredValue126 = (float)(recoveredValue125);
         float recoveredValue127 = recoveredValue126;
         switch (recoveredValue124) {
            case 0: default: {
            return (float)(0.0F);
            }
            case 1: {
            com.spire.presentation.packages.spridaa recoveredValue128 = (com.spire.presentation.packages.spridaa)(arg0);
            looprecoveredValue129: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.spridaa recoveredValue130 = (com.spire.presentation.packages.spridaa)(recoveredValue128);
                  recoveredValue128 = recoveredValue130;
                  continue looprecoveredValue129;
               } else {
                  com.spire.presentation.packages.sprleaa recoveredValue131 = ((com.spire.presentation.packages.spridaa)(recoveredValue128)).spr_u2508__u2122_();
                  float recoveredValue132 = ((com.spire.presentation.packages.sprleaa)(recoveredValue131)).spr_u3004__u2013_();
                  float recoveredValue133 = (recoveredValue132 * 0.5F);
                  return (float)(recoveredValue133);
               }
            }
            }
            case 2: {
            com.spire.presentation.packages.sprleaa recoveredValue134 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
            float recoveredValue135 = ((com.spire.presentation.packages.sprleaa)(recoveredValue134)).spr_u3004__u2013_();
            return (float)(recoveredValue135);
            }
            case 3: {
            double recoveredValue136 = (double)(recoveredValue127);
            double recoveredValue137 = com.spire.presentation.packages.sprnmp.spr_u250F__u252B_((double)(recoveredValue136));
            float recoveredValue138 = (float)(recoveredValue137);
            return (float)(recoveredValue138);
            }
            case 4: {
            com.spire.presentation.packages.sprleaa recoveredValue139 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
            float recoveredValue140 = ((com.spire.presentation.packages.sprleaa)(recoveredValue139)).spr_u3004__u2013_();
            float recoveredValue141 = (recoveredValue127 / 2.0F);
            float recoveredValue142 = (recoveredValue141 - 1.0F);
            float recoveredValue143 = (recoveredValue140 * recoveredValue142);
            return (float)(recoveredValue143);
            }
         }
         }
         default: {
         int recoveredValue144 = 0;
         float recoveredValue145 = 0.0F;
         switch (recoveredValue144) {
            case 0: default: {
            return (float)(0.0F);
            }
            case 1: {
            com.spire.presentation.packages.spridaa recoveredValue146 = (com.spire.presentation.packages.spridaa)(arg0);
            looprecoveredValue147: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.spridaa recoveredValue148 = (com.spire.presentation.packages.spridaa)(recoveredValue146);
                  recoveredValue146 = recoveredValue148;
                  continue looprecoveredValue147;
               } else {
                  com.spire.presentation.packages.sprleaa recoveredValue149 = ((com.spire.presentation.packages.spridaa)(recoveredValue146)).spr_u2508__u2122_();
                  float recoveredValue150 = ((com.spire.presentation.packages.sprleaa)(recoveredValue149)).spr_u3004__u2013_();
                  float recoveredValue151 = (recoveredValue150 * 0.5F);
                  return (float)(recoveredValue151);
               }
            }
            }
            case 2: {
            com.spire.presentation.packages.sprleaa recoveredValue152 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
            float recoveredValue153 = ((com.spire.presentation.packages.sprleaa)(recoveredValue152)).spr_u3004__u2013_();
            return (float)(recoveredValue153);
            }
            case 3: {
            double recoveredValue154 = (double)(recoveredValue145);
            double recoveredValue155 = com.spire.presentation.packages.sprnmp.spr_u250F__u252B_((double)(recoveredValue154));
            float recoveredValue156 = (float)(recoveredValue155);
            return (float)(recoveredValue156);
            }
            case 4: {
            com.spire.presentation.packages.sprleaa recoveredValue157 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
            float recoveredValue158 = ((com.spire.presentation.packages.sprleaa)(recoveredValue157)).spr_u3004__u2013_();
            float recoveredValue159 = (recoveredValue145 / 2.0F);
            float recoveredValue160 = (recoveredValue159 - 1.0F);
            float recoveredValue161 = (recoveredValue158 * recoveredValue160);
            return (float)(recoveredValue161);
            }
         }
         }
      }
   }

   private static float spr_u25A7__u25A1_(com.spire.presentation.packages.spridaa arg0) {
      com.spire.presentation.packages.sprftz recoveredValue0 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u21AE__u25A9_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprftz)(recoveredValue0)).spr_u3181__u25D0_();
      if (recoveredValue1 == 19) {
         com.spire.presentation.packages.sprftz recoveredValue2 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u21AE__u25A9_();
         com.spire.presentation.packages.sprcsz recoveredValue3 = (com.spire.presentation.packages.sprcsz)((java.lang.Object)(recoveredValue2));
         com.spire.presentation.packages.sprcsz recoveredValue4 = recoveredValue3;
         int recoveredValue5 = ((com.spire.presentation.packages.sprcsz)(recoveredValue3)).spr_u2581__u25D0_();
         switch (recoveredValue5) {
            case 0: default: {
            com.spire.presentation.packages.sprleaa recoveredValue6 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
            float recoveredValue7 = ((com.spire.presentation.packages.sprleaa)(recoveredValue6)).spr_u3004__u2013_();
            return (float)(recoveredValue7);
            }
            case 1: {
            com.spire.presentation.packages.spridaa recoveredValue8 = (com.spire.presentation.packages.spridaa)(arg0);
            looprecoveredValue9: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.spridaa recoveredValue10 = (com.spire.presentation.packages.spridaa)(recoveredValue8);
                  recoveredValue8 = recoveredValue10;
                  continue looprecoveredValue9;
               } else {
                  com.spire.presentation.packages.sprleaa recoveredValue11 = ((com.spire.presentation.packages.spridaa)(recoveredValue8)).spr_u2508__u2122_();
                  float recoveredValue12 = ((com.spire.presentation.packages.sprleaa)(recoveredValue11)).spr_u3004__u2013_();
                  float recoveredValue13 = (recoveredValue12 * 1.5F);
                  return (float)(recoveredValue13);
               }
            }
            }
            case 2: {
            com.spire.presentation.packages.sprleaa recoveredValue14 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
            float recoveredValue15 = ((com.spire.presentation.packages.sprleaa)(recoveredValue14)).spr_u3004__u2013_();
            float recoveredValue16 = (recoveredValue15 * 2.0F);
            return (float)(recoveredValue16);
            }
            case 3: {
            int recoveredValue17 = ((com.spire.presentation.packages.sprcsz)(recoveredValue4)).spr_u2515__u2595_();
            double recoveredValue18 = com.spire.presentation.packages.sprnmp.spr_u25A5__u2523_((int)(recoveredValue17));
            float recoveredValue19 = (float)(recoveredValue18);
            return (float)(recoveredValue19);
            }
            case 4: {
            com.spire.presentation.packages.sprleaa recoveredValue20 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
            float recoveredValue21 = ((com.spire.presentation.packages.sprleaa)(recoveredValue20)).spr_u3004__u2013_();
            int recoveredValue22 = ((com.spire.presentation.packages.sprcsz)(recoveredValue4)).spr_u2515__u2595_();
            float recoveredValue23 = (float)(recoveredValue22);
            float recoveredValue24 = (recoveredValue21 * recoveredValue23);
            float recoveredValue25 = (recoveredValue24 / 2.0F);
            return (float)(recoveredValue25);
            }
         }
      } else {
         com.spire.presentation.packages.sprleaa recoveredValue26 = ((com.spire.presentation.packages.spridaa)(arg0)).spr_u2508__u2122_();
         float recoveredValue27 = ((com.spire.presentation.packages.sprleaa)(recoveredValue26)).spr_u3004__u2013_();
         return (float)(recoveredValue27);
      }
   }
}
