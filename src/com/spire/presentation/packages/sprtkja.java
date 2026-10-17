package com.spire.presentation.packages;

public class sprtkja extends sprdvja implements sprkq, sprxt {
   private float spr_u2026_;
   private float spr_u203C_;
   private float spr_u201D_;
   private boolean spr_u2031_;

   public void spr_u250F__u233E__uFEFF__u2014_/* $VF was: spr┏⌾﻿— */(float f) {
      this.spr_u2026_ = f;
   }

   public void spr_u2516__u233C__uFEFF__u2014_/* $VF was: spr┖⌼﻿— */() {
      this.spr_u2507__u233E__uFEFF__u2014_/* $VF was: spr┇⌾﻿— */();
      this.spr_u2019_ = 3;
      this.spr_u2018_ = 1.0F;
      this.spr_u00A9_ = 1.0F;
      this.spr_u2031_ = true;
      this.spr_u2026_ = 0.0F;
      this.spr_u201D_ = 0.0F;
      this.spr_u203C_ = 0.0F;
   }

   public boolean spr_u2328__u233E__uFEFF__u2014_/* $VF was: spr⌨⌾﻿— */(sprfrja sprfrja) {
      if (sprfrja == null) {
         return false;
      } else {
         throw new sprrdia();
      }
   }

   public boolean spr_u21C7__u233E__uFEFF__u2014_/* $VF was: spr⇇⌾﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u2522__u233C__uFEFF__u2014_/* $VF was: spr┢⌼﻿— */(sprfrja sprfrja, sprfvja sprfvja, float f, float f1, float f2, float f3) {
      return sprfrja != null && sprfvja != null ? this.spr_u215A__u233C__uFEFF__u2014_/* $VF was: spr⅚⌼﻿— */(sprfrja, sprfvja, f, f1, f2, f3) : false;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprtkja sprtkja = new sprtkja(this.spr_u201D_, this.spr_u203C_, this.spr_u2031_);
      sprdvja.spr_u2553__u233E__uFEFF__u2014_/* $VF was: spr╓⌾﻿— */(this, sprtkja);
      sprtkja.spr_u2026_ = this.spr_u2026_;
      return sprtkja;
   }

   public sprtkja(float f, float f1, boolean i) {
      this.spr_u2516__u233C__uFEFF__u2014_/* $VF was: spr┖⌼﻿— */();
      this.spr_u201D_ = f;
      this.spr_u203C_ = f1;
      this.spr_u2031_ = (boolean)i;
      this.spr_u257B__u233E__uFEFF__u2014_/* $VF was: spr╻⌾﻿— */();
   }

   public float spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u201D_;
   }

   public void spr_u2339__u00AC_/* $VF was: spr⌹¬ */(float f) {
      if (f != this.spr_u201D_) {
         this.spr_u201D_ = f;
         this.spr_u257B__u233E__uFEFF__u2014_/* $VF was: spr╻⌾﻿— */();
      }
   }

   public sprtkja(float f, float f1) {
      this(f, f1, true);
   }

   public float spr_u2583__u233E__uFEFF__u2014_/* $VF was: spr▃⌾﻿— */() {
      return this.spr_u2026_;
   }

   public float spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u2587__u233E__uFEFF__u2014_/* $VF was: spr▇⌾﻿— */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public void spr_u2581__u2539_/* $VF was: spr▁┹ */(float f) {
      if (f != this.spr_u203C_) {
         this.spr_u203C_ = f;
         this.spr_u257B__u233E__uFEFF__u2014_/* $VF was: spr╻⌾﻿— */();
      }
   }

   public sprtkja(sprdvja sprdvja) {
      sprdvja.spr_u2553__u233E__uFEFF__u2014_/* $VF was: spr╓⌾﻿— */(sprdvja, this);
      if (sprdvja instanceof sprtkja) {
         sprtkja sprtkjax;
         sprtkja sprtkjax__local95_18 = sprtkjax = (sprtkja)sprdvja;
         this.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprtkjax__local95_18.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
         this.spr_u2581__u2539_/* $VF was: spr▁┹ */(sprtkjax__local95_18.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         this.spr_u2587__u233E__uFEFF__u2014_/* $VF was: spr▇⌾﻿— */(sprtkjax__local95_18.spr_u21C7__u233E__uFEFF__u2014_/* $VF was: spr⇇⌾﻿— */());
         this.spr_u250F__u233E__uFEFF__u2014_/* $VF was: spr┏⌾﻿— */(sprtkjax__local95_18.spr_u2583__u233E__uFEFF__u2014_/* $VF was: spr▃⌾﻿— */());
      }
   }

   private void spr_u257B__u233E__uFEFF__u2014_() {
      this.spr_u2018_ = this.spr_u203C_ / this.spr_u201D_;
   }

   private boolean spr_u215A__u233C__uFEFF__u2014_(com.spire.presentation.packages.sprfrja arg0, com.spire.presentation.packages.sprfvja arg1, float arg2, float arg3, float arg4, float arg5) {
      if (arg0 != null) {
         float recoveredValue0 = ((com.spire.presentation.packages.sprfvja)(arg1)).spr_u222B__u00AC_();
         float recoveredValue1 = recoveredValue0;
         com.spire.presentation.packages.sprtkja recoveredValue2 = this;
         float recoveredValue3 = ((com.spire.presentation.packages.sprtkja)(recoveredValue2)).spr_u222B__u00AC_();
         float recoveredValue4 = (recoveredValue3 / 2.0F);
         float recoveredValue5 = recoveredValue4;
         float recoveredValue6 = ((com.spire.presentation.packages.sprtkja)(recoveredValue2)).spr_u2525__uFEFF__u2014_();
         float recoveredValue7 = recoveredValue6;
         double recoveredValue8 = com.spire.presentation.packages.sprdvja.spr_u2019__u233E__uFEFF__u2014_((float)(arg2), (float)(arg3), (float)(arg4), (float)(arg5));
         double recoveredValue9 = recoveredValue8;
         com.spire.presentation.packages.sprcuja recoveredValue10 = ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u2513__u00A9_();
         com.spire.presentation.packages.sprcuja recoveredValue11 = recoveredValue10;
         ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u2535__u00B6_((float)(arg2), (float)(arg3));
         double recoveredValue12 = java.lang.Math.toDegrees((double)(recoveredValue9));
         float recoveredValue13 = (float)(recoveredValue12);
         ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u215F__u00A7_((float)(recoveredValue13));
         boolean recoveredValue14 = recoveredValue2.spr_u2031_;
         if ((recoveredValue14 ? 1 : 0) != 0) {
            float recoveredValue15 = ((com.spire.presentation.packages.sprtkja)(this)).spr_u252A__u250B_();
            float recoveredValue16 = (recoveredValue1 * recoveredValue15);
            double recoveredValue17 = (double)(recoveredValue16);
            double recoveredValue18 = java.lang.Math.max((double)(recoveredValue17), (double)(2.0D));
            float recoveredValue19 = (float)(recoveredValue18);
            float recoveredValue20 = recoveredValue19;
            float recoveredValue21 = ((com.spire.presentation.packages.sprtkja)(this)).spr_u2583__u233E__uFEFF__u2014_();
            int recoveredValue22 = (recoveredValue21 > 0.0F ? 1 : recoveredValue21 == 0.0F ? 0 : -1);
            if (recoveredValue22 != 0) {
               com.spire.presentation.packages.spricja recoveredValue23 = ((com.spire.presentation.packages.sprfvja)(arg1)).spr_u2120__u2013_();
               com.spire.presentation.packages.sprsuja[] recoveredValue24 = new com.spire.presentation.packages.sprsuja[5];
               com.spire.presentation.packages.sprsuja recoveredValue26 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
               ((java.lang.Object[])(recoveredValue24))[0] = recoveredValue26;
               com.spire.presentation.packages.sprsuja recoveredValue32 = new com.spire.presentation.packages.sprsuja((float)((((-(recoveredValue5)) * recoveredValue20))), (float)((((-(recoveredValue7)) * recoveredValue20))));
               ((java.lang.Object[])(recoveredValue24))[1] = recoveredValue32;
               com.spire.presentation.packages.sprsuja recoveredValue39 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)((((((-(recoveredValue7)) * recoveredValue20)) + ((recoveredValue20 * (((com.spire.presentation.packages.sprtkja)(this)).spr_u2583__u233E__uFEFF__u2014_())))))));
               ((java.lang.Object[])(recoveredValue24))[2] = recoveredValue39;
               com.spire.presentation.packages.sprsuja recoveredValue44 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue5 * recoveredValue20))), (float)((((-(recoveredValue7)) * recoveredValue20))));
               ((java.lang.Object[])(recoveredValue24))[3] = recoveredValue44;
               com.spire.presentation.packages.sprsuja recoveredValue46 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
               ((java.lang.Object[])(recoveredValue24))[4] = recoveredValue46;
               ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u258B__u00A7_((com.spire.presentation.packages.spricja)(recoveredValue23), (com.spire.presentation.packages.sprsuja[])(recoveredValue24));
               ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u2550__u00B6_((com.spire.presentation.packages.sprcuja)(recoveredValue11));
               return ((1 & 1) != 0);
            } else {
               com.spire.presentation.packages.spricja recoveredValue47 = ((com.spire.presentation.packages.sprfvja)(arg1)).spr_u2120__u2013_();
               com.spire.presentation.packages.sprsuja[] recoveredValue48 = new com.spire.presentation.packages.sprsuja[4];
               com.spire.presentation.packages.sprsuja recoveredValue50 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
               ((java.lang.Object[])(recoveredValue48))[0] = recoveredValue50;
               com.spire.presentation.packages.sprsuja recoveredValue56 = new com.spire.presentation.packages.sprsuja((float)((((-(recoveredValue5)) * recoveredValue20))), (float)((((-(recoveredValue7)) * recoveredValue20))));
               ((java.lang.Object[])(recoveredValue48))[1] = recoveredValue56;
               com.spire.presentation.packages.sprsuja recoveredValue61 = new com.spire.presentation.packages.sprsuja((float)(((recoveredValue5 * recoveredValue20))), (float)((((-(recoveredValue7)) * recoveredValue20))));
               ((java.lang.Object[])(recoveredValue48))[2] = recoveredValue61;
               com.spire.presentation.packages.sprsuja recoveredValue63 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
               ((java.lang.Object[])(recoveredValue48))[3] = recoveredValue63;
               ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u258B__u00A7_((com.spire.presentation.packages.spricja)(recoveredValue47), (com.spire.presentation.packages.sprsuja[])(recoveredValue48));
               ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u2550__u00B6_((com.spire.presentation.packages.sprcuja)(recoveredValue11));
               return ((1 & 1) != 0);
            }
         } else {
            float recoveredValue64 = ((com.spire.presentation.packages.sprtkja)(this)).spr_u252A__u250B_();
            float recoveredValue65 = (recoveredValue1 * recoveredValue64);
            float recoveredValue66 = recoveredValue65;
            com.spire.presentation.packages.sprfvja recoveredValue69 = new com.spire.presentation.packages.sprfvja((com.spire.presentation.packages.spricja)((((com.spire.presentation.packages.sprfvja)(arg1)).spr_u2120__u2013_())), (float)(recoveredValue66));
            com.spire.presentation.packages.sprfvja recoveredValue70 = recoveredValue69;
            float recoveredValue71 = -(recoveredValue5);
            float recoveredValue72 = (recoveredValue71 * recoveredValue66);
            float recoveredValue73 = -(recoveredValue7);
            float recoveredValue74 = (recoveredValue73 * recoveredValue66);
            ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u21C6__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue70), (float)(0.0F), (float)(0.0F), (float)(recoveredValue72), (float)(recoveredValue74));
            float recoveredValue75 = (recoveredValue5 * recoveredValue66);
            float recoveredValue76 = -(recoveredValue7);
            float recoveredValue77 = (recoveredValue76 * recoveredValue66);
            ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u21C6__u00B6_((com.spire.presentation.packages.sprfvja)(recoveredValue70), (float)(recoveredValue75), (float)(recoveredValue77), (float)(0.0F), (float)(0.0F));
            float recoveredValue78 = ((com.spire.presentation.packages.sprfvja)(recoveredValue70)).spr_u222B__u00AC_();
            double recoveredValue79 = (double)(recoveredValue78);
            int recoveredValue80 = (recoveredValue79 > 1.0D ? 1 : recoveredValue79 == 1.0D ? 0 : -1);
            if (recoveredValue80 <= 0) {
               ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u2550__u00B6_((com.spire.presentation.packages.sprcuja)(recoveredValue11));
               return ((1 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprfvja recoveredValue83 = new com.spire.presentation.packages.sprfvja((com.spire.presentation.packages.spricja)((((com.spire.presentation.packages.sprfvja)(arg1)).spr_u2120__u2013_())));
               com.spire.presentation.packages.sprfvja recoveredValue84 = recoveredValue83;
               float recoveredValue85 = (recoveredValue5 * recoveredValue5);
               float recoveredValue86 = (recoveredValue7 * recoveredValue7);
               float recoveredValue87 = (recoveredValue85 + recoveredValue86);
               double recoveredValue88 = (double)(recoveredValue87);
               double recoveredValue89 = java.lang.Math.sqrt((double)(recoveredValue88));
               float recoveredValue90 = (float)(recoveredValue89);
               float recoveredValue91 = recoveredValue90;
               float recoveredValue92 = ((com.spire.presentation.packages.sprfvja)(recoveredValue70)).spr_u222B__u00AC_();
               float recoveredValue93 = (recoveredValue90 * recoveredValue92);
               float recoveredValue94 = (2.0F * recoveredValue5);
               float recoveredValue95 = (recoveredValue93 / recoveredValue94);
               float recoveredValue96 = recoveredValue95;
               com.spire.presentation.packages.spricja recoveredValue97 = ((com.spire.presentation.packages.sprfvja)(arg1)).spr_u2120__u2013_();
               com.spire.presentation.packages.sprsuja[] recoveredValue98 = new com.spire.presentation.packages.sprsuja[5];
               com.spire.presentation.packages.sprsuja recoveredValue100 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
               ((java.lang.Object[])(recoveredValue98))[0] = recoveredValue100;
               com.spire.presentation.packages.sprsuja recoveredValue106 = new com.spire.presentation.packages.sprsuja((float)(((((recoveredValue91 * (((com.spire.presentation.packages.sprfvja)(recoveredValue70)).spr_u222B__u00AC_()))) / ((2.0F * recoveredValue7))))), (float)(0.0F));
               ((java.lang.Object[])(recoveredValue98))[1] = recoveredValue106;
               com.spire.presentation.packages.sprsuja recoveredValue108 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(recoveredValue96));
               ((java.lang.Object[])(recoveredValue98))[2] = recoveredValue108;
               com.spire.presentation.packages.sprsuja recoveredValue115 = new com.spire.presentation.packages.sprsuja((float)((((((-(recoveredValue91)) * (((com.spire.presentation.packages.sprfvja)(recoveredValue70)).spr_u222B__u00AC_()))) / ((2.0F * recoveredValue7))))), (float)(0.0F));
               ((java.lang.Object[])(recoveredValue98))[3] = recoveredValue115;
               com.spire.presentation.packages.sprsuja recoveredValue117 = new com.spire.presentation.packages.sprsuja((float)(0.0F), (float)(0.0F));
               ((java.lang.Object[])(recoveredValue98))[4] = recoveredValue117;
               ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u258B__u00A7_((com.spire.presentation.packages.spricja)(recoveredValue97), (com.spire.presentation.packages.sprsuja[])(recoveredValue98));
               ((com.spire.presentation.packages.sprfrja)(arg0)).spr_u2550__u00B6_((com.spire.presentation.packages.sprcuja)(recoveredValue11));
               return ((1 & 1) != 0);
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }
}
