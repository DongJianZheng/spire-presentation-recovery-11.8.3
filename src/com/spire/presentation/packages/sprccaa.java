package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbmaa;
import com.spire.presentation.packages.sprcuz;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfyz;
import com.spire.presentation.packages.sprfzo;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprghha;
import com.spire.presentation.packages.sprhhp;
import com.spire.presentation.packages.spridaa;
import com.spire.presentation.packages.sprigp;
import com.spire.presentation.packages.sprleaa;
import com.spire.presentation.packages.sprmbaa;
import com.spire.presentation.packages.sprmkba;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprnrz;
import com.spire.presentation.packages.sprnvz;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprphja;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprthn;
import com.spire.presentation.packages.sprvjn;
import com.spire.presentation.packages.sprwbp;
import com.spire.presentation.packages.sprxaea;
import com.spire.presentation.packages.sprznp;
import com.spire.presentation.drawing.FillFormatType;

@sprtea
public class sprccaa extends sprnvz {
   private boolean spr_u2019_;
   private float spr_u00B6_;
   private float spr_u201C_;
   private boolean spr_u2018_;
   private boolean spr_u2020_;
   private float spr_u2026_;
   private int spr_u203C_;
   private String spr_u201D_;
   private int spr_u2031_;

   @sprtea
   public sprccaa(sprbmaa sprbmaa, String s, sprleaa sprleaa) {
      super(sprbmaa, sprleaa);
      this.spr_u201D_ = s;
      this.spr_u203C_ = sprleaa.spr_u00AE__u25A9_/* $VF was: spr®▩ */();
      this.spr_u2031_ = sprleaa.spr_uFEFF__u2014__u25A8_/* $VF was: spr﻿—▨ */();
      this.spr_u2019_ = sprleaa.spr_u2122__u25A9_/* $VF was: spr™▩ */();
      this.spr_u2018_ = sprleaa.spr_u2247__u25A8_/* $VF was: spr≇▨ */();
      spridaa a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprbmaa.spr_u2500__u253B_/* $VF was: spr─┻ */(), spridaa.class)) != null
         && a.spr_u2545__u25A9_/* $VF was: spr╅▩ */() != null
         && sprleaa.spr_u233B__u25A8_/* $VF was: spr⌻▨ */() != null
         && sprleaa.spr_u233B__u25A8_/* $VF was: spr⌻▨ */().getFill() != null
         && sprleaa.spr_u233B__u25A8_/* $VF was: spr⌻▨ */().getFill().getFillType() == FillFormatType.SOLID) {
         sprodr ax;
         sprmqja axx;
         if ((axx = sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
                  (int)(ax = sprleaa.spr_u233B__u25A8_/* $VF was: spr⌻▨ */()
                        .getFill()
                        .getSolidColor()
                        .spr_u2528__u2557_/* $VF was: spr┨╗ */(a.spr_u2545__u25A9_/* $VF was: spr╅▩ */().getSlide(), new sprodr(255.0F, 0.0F, 0.0F, 0.0F)))
                     .spr_u2020_,
                  (int)ax.spr_u203C_,
                  (int)ax.spr_u2026_,
                  (int)ax.spr_u2031_
               ))
               .spr_u2026__u00A9_/* $VF was: spr…© */()
            == 0) {
            axx = sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, axx.spr_u2557__uFE3C_/* $VF was: spr╗︼ */(), axx.spr_u2584__u2020_/* $VF was: spr▄† */(), axx.spr_u2512__u00AC_/* $VF was: spr┒¬ */());
         }

         sprleaa.spr_u2580__u2591_/* $VF was: spr▀░ */(axx);
      }
   }

   @sprtea
   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u257E__u25D1_/* $VF was: spr╾◑ */() {
      this.spr_u25CF__u25A1_/* $VF was: spr●□ */(this.spr_u250B__u00AC_/* $VF was: spr┋¬ */());
      this.spr_u201C_ = this.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u25A7__u2527_/* $VF was: spr▧┧ */(32);
      StringBuilder stringbuilder = new StringBuilder();

      int a;
      for (int j = a = 0; j < this.spr_u201D_.length(); j = ++a) {
         char ax;
         if (sprfyz.spr_u25A9__u25A1_/* $VF was: spr▩□ */(ax = this.spr_u201D_.charAt(a))) {
            if (stringbuilder.length() > 0) {
               this.spr_u2523__u25D1_/* $VF was: spr┣◑ */(this.spr_u250B__u00AC_/* $VF was: spr┋¬ */(), this.spr_u224C__u00B6_/* $VF was: spr≌¶ */(), stringbuilder.toString());
               stringbuilder = new StringBuilder();
            }

            this.spr_u2594__u25A1_/* $VF was: spr▔□ */(this.spr_u250B__u00AC_/* $VF was: spr┋¬ */(), this.spr_u224C__u00B6_/* $VF was: spr≌¶ */(), Character.toString(ax));
         } else {
            stringbuilder.append(ax);
         }
      }

      this.spr_u2523__u25D1_/* $VF was: spr┣◑ */(this.spr_u250B__u00AC_/* $VF was: spr┋¬ */(), this.spr_u224C__u00B6_/* $VF was: spr≌¶ */(), stringbuilder.toString());
      this.spr_u322F__u20E0__u2513_/* $VF was: spr㈯⃠┓ */(
         new sprgeja(this.spr_u2122__u2013_/* $VF was: spr™– */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), this.spr_u2122__u2013_/* $VF was: spr™– */().spr_u3181_(), this.spr_u00B6_, this.spr_u2026_)
      );
      this.spr_u2156__u25A1_/* $VF was: spr⅖□ */(this.spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u2550__u00AC_/* $VF was: spr═¬ */() / 2.0F);
      this.spr_uFE34__u25D0_/* $VF was: spr︴◐ */();
   }

   @sprtea
   @Override
   public void spr_u233E__u25D1_/* $VF was: spr⌾◑ */(sprnvz sprnvz) {
      throw new UnsupportedOperationException(sprxaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"H\u000eYVH\u001aH\u001bH\u0018YVH\u0004_\u0019_X"));
   }

   private void spr_u2523__u25D1_(com.spire.presentation.packages.sprhhp arg0, com.spire.presentation.packages.sprwbp arg1, java.lang.String arg2) {
      boolean recoveredValue0 = this.spr_u2020_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         this.spr_u2158__u25D1_((com.spire.presentation.packages.sprhhp)(arg0), (com.spire.presentation.packages.sprwbp)(arg1), (java.lang.String)(arg2));
         this.spr_u2020_ = ((0 & 1) != 0);
         return;
      } else {
         float recoveredValue1 = this.spr_u00B6_;
         float recoveredValue2 = this.spr_u201C_;
         float recoveredValue3 = (recoveredValue1 + recoveredValue2);
         this.spr_u00B6_ = recoveredValue3;
         this.spr_u2158__u25D1_((com.spire.presentation.packages.sprhhp)(arg0), (com.spire.presentation.packages.sprwbp)(arg1), (java.lang.String)(arg2));
         this.spr_u2020_ = ((0 & 1) != 0);
         return;
      }
   }

   private void spr_u2594__u25A1_(com.spire.presentation.packages.sprhhp arg0, com.spire.presentation.packages.sprwbp arg1, java.lang.String arg2) {
      boolean recoveredValue0 = this.spr_u2020_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         this.spr_u2158__u25D1_((com.spire.presentation.packages.sprhhp)(arg0), (com.spire.presentation.packages.sprwbp)(arg1), (java.lang.String)(arg2));
         this.spr_u2020_ = ((1 & 1) != 0);
         return;
      } else {
         float recoveredValue1 = this.spr_u00B6_;
         float recoveredValue2 = this.spr_u201C_;
         float recoveredValue3 = (recoveredValue1 + recoveredValue2);
         this.spr_u00B6_ = recoveredValue3;
         this.spr_u2158__u25D1_((com.spire.presentation.packages.sprhhp)(arg0), (com.spire.presentation.packages.sprwbp)(arg1), (java.lang.String)(arg2));
         this.spr_u2020_ = ((1 & 1) != 0);
         return;
      }
   }

   private void spr_u25CF__u25A1_(com.spire.presentation.packages.sprhhp arg0) {
      java.lang.String recoveredValue0 = "Cambria Math";
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprhhp)(arg0)).spr_u2543__u250E_();
      boolean recoveredValue2 = ((java.lang.String)(recoveredValue0)).equals((java.lang.Object)(recoveredValue1));
      if (!((recoveredValue2 ? 1 : 0) != 0)) {
         return;
      }
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u2019_;
      if ((recoveredValue3 ? 1 : 0) != 0) {
         return;
      } else {
         boolean recoveredValue4 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u2018_;
         if (!((recoveredValue4 ? 1 : 0) == 0)) {
            return;
         }
         java.lang.StringBuilder recoveredValue6 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue7 = recoveredValue6;
         int recoveredValue8 = 0;
         int recoveredValue9 = (int)(recoveredValue8);
         int recoveredValue10 = (int)(0);
         looprecoveredValue11: while (true) {
            java.lang.String recoveredValue12 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u201D_;
            int recoveredValue13 = ((java.lang.String)(recoveredValue12)).length();
            if (recoveredValue10 >= recoveredValue13) {
               java.lang.String recoveredValue14 = ((java.lang.StringBuilder)(recoveredValue7)).toString();
               ((com.spire.presentation.packages.sprccaa)(this)).spr_u201D_ = recoveredValue14;
               return;
            } else {
               java.lang.String recoveredValue15 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u201D_;
               char recoveredValue16 = ((java.lang.String)(recoveredValue15)).charAt((int)(recoveredValue9));
               int recoveredValue17 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u203C_;
               int recoveredValue18 = recoveredValue9 + (1);
               int recoveredValue19 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u2031_;
               java.lang.String recoveredValue20 = com.spire.presentation.packages.sprfyz.spr_u252E__u25D1_((char)(recoveredValue16), (int)(recoveredValue17), (int)(recoveredValue19));
               java.lang.StringBuilder recoveredValue21 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue7), (java.lang.String)(recoveredValue20));
               int recoveredValue22 = (int)(recoveredValue18);
               int recoveredValue23 = (int)(recoveredValue18);
               recoveredValue9 = recoveredValue22;
               recoveredValue10 = recoveredValue23;
               continue looprecoveredValue11;
            }
         }
      }
   }

   private void spr_u2158__u25D1_(com.spire.presentation.packages.sprhhp arg0, com.spire.presentation.packages.sprwbp arg1, java.lang.String arg2) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprznp.spr_u2589__u252A_((java.lang.String)(arg2));
      if ((recoveredValue0 ? 1 : 0) == 0) {
         return;
      } else {
         com.spire.presentation.packages.sprnrz recoveredValue2 = new com.spire.presentation.packages.sprnrz((java.lang.String)(arg2), (com.spire.presentation.packages.sprhhp)(arg0));
         com.spire.presentation.packages.sprnrz recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprnrz recoveredValue4 = (com.spire.presentation.packages.sprnrz)(recoveredValue2);
         looprecoveredValue5: while (true) {
            boolean recoveredValue6 = ((com.spire.presentation.packages.sprnrz)(recoveredValue4)).spr_u258A__u00AC_();
            if ((recoveredValue6 ? 1 : 0) == 0) {
               return;
            } else {
               com.spire.presentation.packages.sprhhp recoveredValue7 = arg0;
               boolean recoveredValue8 = ((com.spire.presentation.packages.sprnrz)(recoveredValue3)).spr_u215E__u2515_();
               if ((recoveredValue8 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprhhp recoveredValue9 = com.spire.presentation.packages.sprmkba.spr_u2019__u322B__u20E1_((java.lang.String)(arg2), (com.spire.presentation.packages.sprhhp)(recoveredValue7));
                  com.spire.presentation.packages.sprhhp recoveredValue10 = recoveredValue9;
                  java.lang.String recoveredValue11 = ((com.spire.presentation.packages.sprnrz)(recoveredValue3)).spr_u2523__u00AC_();
                  com.spire.presentation.packages.sprphja recoveredValue12 = ((com.spire.presentation.packages.sprhhp)(recoveredValue9)).spr_u2517__u2527_((java.lang.String)(recoveredValue11));
                  com.spire.presentation.packages.sprphja recoveredValue13 = recoveredValue12;
                  com.spire.presentation.packages.sprsuja recoveredValue17 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprccaa)(this)).spr_u00B6_)), (float)((((com.spire.presentation.packages.sprhhp)(recoveredValue10)).spr_u2550__u00AC_())));
                  com.spire.presentation.packages.sprsuja recoveredValue18 = recoveredValue17;
                  float recoveredValue19 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u00B6_;
                  float recoveredValue20 = ((com.spire.presentation.packages.sprphja)(recoveredValue13)).spr_u222B__u00AC_();
                  float recoveredValue21 = (recoveredValue19 + recoveredValue20);
                  ((com.spire.presentation.packages.sprccaa)(this)).spr_u00B6_ = recoveredValue21;
                  float recoveredValue22 = ((com.spire.presentation.packages.sprphja)(recoveredValue13)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue23 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u2026_;
                  float recoveredValue24 = java.lang.Math.max((float)(recoveredValue22), (float)(recoveredValue23));
                  ((com.spire.presentation.packages.sprccaa)(this)).spr_u2026_ = recoveredValue24;
                  com.spire.presentation.packages.sprleaa recoveredValue25 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u258F__u25D1_();
                  float recoveredValue26 = ((com.spire.presentation.packages.sprleaa)(recoveredValue25)).spr_u252B__u00AC_();
                  int recoveredValue27 = (recoveredValue26 > 0.0F ? 1 : recoveredValue26 == 0.0F ? 0 : -1);
                  if (recoveredValue27 < 0) {
                     float recoveredValue28 = 0.0F;
                     java.lang.String recoveredValue29 = ((com.spire.presentation.packages.sprnrz)(recoveredValue3)).spr_u2523__u00AC_();
                     java.lang.String recoveredValue30 = recoveredValue29;
                     java.lang.String recoveredValue31 = java.lang.Character.toString((char)((char)(0)));
                     boolean recoveredValue32 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue29), (java.lang.String)(recoveredValue31));
                     if ((recoveredValue32 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprthn recoveredValue35 = new com.spire.presentation.packages.sprthn((com.spire.presentation.packages.sprhhp)(recoveredValue10), (com.spire.presentation.packages.sprwbp)(arg1), (com.spire.presentation.packages.sprwbp)((com.spire.presentation.packages.sprwbp.spr_u2508_)), (com.spire.presentation.packages.sprsuja)(recoveredValue18), (java.lang.String)(recoveredValue30), (com.spire.presentation.packages.sprphja)(recoveredValue13), (float)(recoveredValue28));
                        com.spire.presentation.packages.sprthn recoveredValue36 = recoveredValue35;
                        com.spire.presentation.packages.sprmrn recoveredValue37 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u322D__u20DF__u25D1_();
                        int recoveredValue38 = ((com.spire.presentation.packages.sprmrn)(recoveredValue37)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue36));
                        com.spire.presentation.packages.sprnrz recoveredValue39 = (com.spire.presentation.packages.sprnrz)(recoveredValue3);
                        recoveredValue4 = recoveredValue39;
                        continue looprecoveredValue5;
                     } else {
                        java.lang.String recoveredValue40 = " ";
                        java.lang.String recoveredValue41 = recoveredValue40;
                        com.spire.presentation.packages.sprthn recoveredValue44 = new com.spire.presentation.packages.sprthn((com.spire.presentation.packages.sprhhp)(recoveredValue10), (com.spire.presentation.packages.sprwbp)(arg1), (com.spire.presentation.packages.sprwbp)((com.spire.presentation.packages.sprwbp.spr_u2508_)), (com.spire.presentation.packages.sprsuja)(recoveredValue18), (java.lang.String)(recoveredValue41), (com.spire.presentation.packages.sprphja)(recoveredValue13), (float)(recoveredValue28));
                        com.spire.presentation.packages.sprthn recoveredValue45 = recoveredValue44;
                        com.spire.presentation.packages.sprmrn recoveredValue46 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u322D__u20DF__u25D1_();
                        int recoveredValue47 = ((com.spire.presentation.packages.sprmrn)(recoveredValue46)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue45));
                        com.spire.presentation.packages.sprnrz recoveredValue48 = (com.spire.presentation.packages.sprnrz)(recoveredValue3);
                        recoveredValue4 = recoveredValue48;
                        continue looprecoveredValue5;
                     }
                  } else {
                     com.spire.presentation.packages.sprleaa recoveredValue49 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u258F__u25D1_();
                     float recoveredValue50 = ((com.spire.presentation.packages.sprleaa)(recoveredValue49)).spr_u252B__u00AC_();
                     float recoveredValue51 = recoveredValue50;
                     java.lang.String recoveredValue52 = ((com.spire.presentation.packages.sprnrz)(recoveredValue3)).spr_u2523__u00AC_();
                     java.lang.String recoveredValue53 = recoveredValue52;
                     java.lang.String recoveredValue54 = java.lang.Character.toString((char)((char)(0)));
                     boolean recoveredValue55 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue52), (java.lang.String)(recoveredValue54));
                     if ((recoveredValue55 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprthn recoveredValue58 = new com.spire.presentation.packages.sprthn((com.spire.presentation.packages.sprhhp)(recoveredValue10), (com.spire.presentation.packages.sprwbp)(arg1), (com.spire.presentation.packages.sprwbp)((com.spire.presentation.packages.sprwbp.spr_u2508_)), (com.spire.presentation.packages.sprsuja)(recoveredValue18), (java.lang.String)(recoveredValue53), (com.spire.presentation.packages.sprphja)(recoveredValue13), (float)(recoveredValue51));
                        com.spire.presentation.packages.sprthn recoveredValue59 = recoveredValue58;
                        com.spire.presentation.packages.sprmrn recoveredValue60 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u322D__u20DF__u25D1_();
                        int recoveredValue61 = ((com.spire.presentation.packages.sprmrn)(recoveredValue60)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue59));
                        com.spire.presentation.packages.sprnrz recoveredValue62 = (com.spire.presentation.packages.sprnrz)(recoveredValue3);
                        recoveredValue4 = recoveredValue62;
                        continue looprecoveredValue5;
                     } else {
                        java.lang.String recoveredValue63 = " ";
                        java.lang.String recoveredValue64 = recoveredValue63;
                        com.spire.presentation.packages.sprthn recoveredValue67 = new com.spire.presentation.packages.sprthn((com.spire.presentation.packages.sprhhp)(recoveredValue10), (com.spire.presentation.packages.sprwbp)(arg1), (com.spire.presentation.packages.sprwbp)((com.spire.presentation.packages.sprwbp.spr_u2508_)), (com.spire.presentation.packages.sprsuja)(recoveredValue18), (java.lang.String)(recoveredValue64), (com.spire.presentation.packages.sprphja)(recoveredValue13), (float)(recoveredValue51));
                        com.spire.presentation.packages.sprthn recoveredValue68 = recoveredValue67;
                        com.spire.presentation.packages.sprmrn recoveredValue69 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u322D__u20DF__u25D1_();
                        int recoveredValue70 = ((com.spire.presentation.packages.sprmrn)(recoveredValue69)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue68));
                        com.spire.presentation.packages.sprnrz recoveredValue71 = (com.spire.presentation.packages.sprnrz)(recoveredValue3);
                        recoveredValue4 = recoveredValue71;
                        continue looprecoveredValue5;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprigp recoveredValue72 = com.spire.presentation.packages.sprigp.spr_u232C__u2527_();
                  com.spire.presentation.packages.sprfzo recoveredValue73 = ((com.spire.presentation.packages.sprhhp)(arg0)).spr_u251E__u2510_();
                  java.lang.String recoveredValue74 = ((com.spire.presentation.packages.sprnrz)(recoveredValue3)).spr_u2523__u00AC_();
                  char recoveredValue75 = ((java.lang.String)(recoveredValue74)).charAt((int)(0));
                  com.spire.presentation.packages.sprfzo recoveredValue76 = com.spire.presentation.packages.sprcuz.spr_u2541__u25D1_((com.spire.presentation.packages.sprigp)(recoveredValue72), (com.spire.presentation.packages.sprfzo)(recoveredValue73), (int)(recoveredValue75));
                  com.spire.presentation.packages.sprfzo recoveredValue77 = recoveredValue76;
                  if (recoveredValue76 == null) {
                     com.spire.presentation.packages.sprhhp recoveredValue78 = arg0;
                     com.spire.presentation.packages.sprhhp recoveredValue79 = com.spire.presentation.packages.sprmkba.spr_u2019__u322B__u20E1_((java.lang.String)(arg2), (com.spire.presentation.packages.sprhhp)(recoveredValue78));
                     com.spire.presentation.packages.sprhhp recoveredValue80 = recoveredValue79;
                     java.lang.String recoveredValue81 = ((com.spire.presentation.packages.sprnrz)(recoveredValue3)).spr_u2523__u00AC_();
                     com.spire.presentation.packages.sprphja recoveredValue82 = ((com.spire.presentation.packages.sprhhp)(recoveredValue79)).spr_u2517__u2527_((java.lang.String)(recoveredValue81));
                     com.spire.presentation.packages.sprphja recoveredValue83 = recoveredValue82;
                     com.spire.presentation.packages.sprsuja recoveredValue87 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprccaa)(this)).spr_u00B6_)), (float)((((com.spire.presentation.packages.sprhhp)(recoveredValue80)).spr_u2550__u00AC_())));
                     com.spire.presentation.packages.sprsuja recoveredValue88 = recoveredValue87;
                     float recoveredValue89 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u00B6_;
                     float recoveredValue90 = ((com.spire.presentation.packages.sprphja)(recoveredValue83)).spr_u222B__u00AC_();
                     float recoveredValue91 = (recoveredValue89 + recoveredValue90);
                     ((com.spire.presentation.packages.sprccaa)(this)).spr_u00B6_ = recoveredValue91;
                     float recoveredValue92 = ((com.spire.presentation.packages.sprphja)(recoveredValue83)).spr_u2525__uFEFF__u2014_();
                     float recoveredValue93 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u2026_;
                     float recoveredValue94 = java.lang.Math.max((float)(recoveredValue92), (float)(recoveredValue93));
                     ((com.spire.presentation.packages.sprccaa)(this)).spr_u2026_ = recoveredValue94;
                     com.spire.presentation.packages.sprleaa recoveredValue95 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u258F__u25D1_();
                     float recoveredValue96 = ((com.spire.presentation.packages.sprleaa)(recoveredValue95)).spr_u252B__u00AC_();
                     int recoveredValue97 = (recoveredValue96 > 0.0F ? 1 : recoveredValue96 == 0.0F ? 0 : -1);
                     if (recoveredValue97 < 0) {
                        float recoveredValue98 = 0.0F;
                        java.lang.String recoveredValue99 = ((com.spire.presentation.packages.sprnrz)(recoveredValue3)).spr_u2523__u00AC_();
                        java.lang.String recoveredValue100 = recoveredValue99;
                        java.lang.String recoveredValue101 = java.lang.Character.toString((char)((char)(0)));
                        boolean recoveredValue102 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue99), (java.lang.String)(recoveredValue101));
                        if ((recoveredValue102 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprthn recoveredValue105 = new com.spire.presentation.packages.sprthn((com.spire.presentation.packages.sprhhp)(recoveredValue80), (com.spire.presentation.packages.sprwbp)(arg1), (com.spire.presentation.packages.sprwbp)((com.spire.presentation.packages.sprwbp.spr_u2508_)), (com.spire.presentation.packages.sprsuja)(recoveredValue88), (java.lang.String)(recoveredValue100), (com.spire.presentation.packages.sprphja)(recoveredValue83), (float)(recoveredValue98));
                           com.spire.presentation.packages.sprthn recoveredValue106 = recoveredValue105;
                           com.spire.presentation.packages.sprmrn recoveredValue107 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u322D__u20DF__u25D1_();
                           int recoveredValue108 = ((com.spire.presentation.packages.sprmrn)(recoveredValue107)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue106));
                           com.spire.presentation.packages.sprnrz recoveredValue109 = (com.spire.presentation.packages.sprnrz)(recoveredValue3);
                           recoveredValue4 = recoveredValue109;
                           continue looprecoveredValue5;
                        } else {
                           java.lang.String recoveredValue110 = " ";
                           java.lang.String recoveredValue111 = recoveredValue110;
                           com.spire.presentation.packages.sprthn recoveredValue114 = new com.spire.presentation.packages.sprthn((com.spire.presentation.packages.sprhhp)(recoveredValue80), (com.spire.presentation.packages.sprwbp)(arg1), (com.spire.presentation.packages.sprwbp)((com.spire.presentation.packages.sprwbp.spr_u2508_)), (com.spire.presentation.packages.sprsuja)(recoveredValue88), (java.lang.String)(recoveredValue111), (com.spire.presentation.packages.sprphja)(recoveredValue83), (float)(recoveredValue98));
                           com.spire.presentation.packages.sprthn recoveredValue115 = recoveredValue114;
                           com.spire.presentation.packages.sprmrn recoveredValue116 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u322D__u20DF__u25D1_();
                           int recoveredValue117 = ((com.spire.presentation.packages.sprmrn)(recoveredValue116)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue115));
                           com.spire.presentation.packages.sprnrz recoveredValue118 = (com.spire.presentation.packages.sprnrz)(recoveredValue3);
                           recoveredValue4 = recoveredValue118;
                           continue looprecoveredValue5;
                        }
                     } else {
                        com.spire.presentation.packages.sprleaa recoveredValue119 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u258F__u25D1_();
                        float recoveredValue120 = ((com.spire.presentation.packages.sprleaa)(recoveredValue119)).spr_u252B__u00AC_();
                        float recoveredValue121 = recoveredValue120;
                        java.lang.String recoveredValue122 = ((com.spire.presentation.packages.sprnrz)(recoveredValue3)).spr_u2523__u00AC_();
                        java.lang.String recoveredValue123 = recoveredValue122;
                        java.lang.String recoveredValue124 = java.lang.Character.toString((char)((char)(0)));
                        boolean recoveredValue125 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue122), (java.lang.String)(recoveredValue124));
                        if ((recoveredValue125 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprthn recoveredValue128 = new com.spire.presentation.packages.sprthn((com.spire.presentation.packages.sprhhp)(recoveredValue80), (com.spire.presentation.packages.sprwbp)(arg1), (com.spire.presentation.packages.sprwbp)((com.spire.presentation.packages.sprwbp.spr_u2508_)), (com.spire.presentation.packages.sprsuja)(recoveredValue88), (java.lang.String)(recoveredValue123), (com.spire.presentation.packages.sprphja)(recoveredValue83), (float)(recoveredValue121));
                           com.spire.presentation.packages.sprthn recoveredValue129 = recoveredValue128;
                           com.spire.presentation.packages.sprmrn recoveredValue130 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u322D__u20DF__u25D1_();
                           int recoveredValue131 = ((com.spire.presentation.packages.sprmrn)(recoveredValue130)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue129));
                           com.spire.presentation.packages.sprnrz recoveredValue132 = (com.spire.presentation.packages.sprnrz)(recoveredValue3);
                           recoveredValue4 = recoveredValue132;
                           continue looprecoveredValue5;
                        } else {
                           java.lang.String recoveredValue133 = " ";
                           java.lang.String recoveredValue134 = recoveredValue133;
                           com.spire.presentation.packages.sprthn recoveredValue137 = new com.spire.presentation.packages.sprthn((com.spire.presentation.packages.sprhhp)(recoveredValue80), (com.spire.presentation.packages.sprwbp)(arg1), (com.spire.presentation.packages.sprwbp)((com.spire.presentation.packages.sprwbp.spr_u2508_)), (com.spire.presentation.packages.sprsuja)(recoveredValue88), (java.lang.String)(recoveredValue134), (com.spire.presentation.packages.sprphja)(recoveredValue83), (float)(recoveredValue121));
                           com.spire.presentation.packages.sprthn recoveredValue138 = recoveredValue137;
                           com.spire.presentation.packages.sprmrn recoveredValue139 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u322D__u20DF__u25D1_();
                           int recoveredValue140 = ((com.spire.presentation.packages.sprmrn)(recoveredValue139)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue138));
                           com.spire.presentation.packages.sprnrz recoveredValue141 = (com.spire.presentation.packages.sprnrz)(recoveredValue3);
                           recoveredValue4 = recoveredValue141;
                           continue looprecoveredValue5;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprhhp recoveredValue146 = new com.spire.presentation.packages.sprhhp((float)((((com.spire.presentation.packages.sprleaa)((((com.spire.presentation.packages.sprccaa)(this)).spr_u258F__u25D1_()))).spr_u3004__u2013_())), (int)((((com.spire.presentation.packages.sprccaa)(this)).spr_u2155__u00A9_())), (com.spire.presentation.packages.sprfzo)(recoveredValue77));
                     com.spire.presentation.packages.sprhhp recoveredValue147 = recoveredValue146;
                     com.spire.presentation.packages.sprhhp recoveredValue148 = com.spire.presentation.packages.sprmkba.spr_u2019__u322B__u20E1_((java.lang.String)(arg2), (com.spire.presentation.packages.sprhhp)(recoveredValue147));
                     com.spire.presentation.packages.sprhhp recoveredValue149 = recoveredValue148;
                     java.lang.String recoveredValue150 = ((com.spire.presentation.packages.sprnrz)(recoveredValue3)).spr_u2523__u00AC_();
                     com.spire.presentation.packages.sprphja recoveredValue151 = ((com.spire.presentation.packages.sprhhp)(recoveredValue148)).spr_u2517__u2527_((java.lang.String)(recoveredValue150));
                     com.spire.presentation.packages.sprphja recoveredValue152 = recoveredValue151;
                     com.spire.presentation.packages.sprsuja recoveredValue156 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprccaa)(this)).spr_u00B6_)), (float)((((com.spire.presentation.packages.sprhhp)(recoveredValue149)).spr_u2550__u00AC_())));
                     com.spire.presentation.packages.sprsuja recoveredValue157 = recoveredValue156;
                     float recoveredValue158 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u00B6_;
                     float recoveredValue159 = ((com.spire.presentation.packages.sprphja)(recoveredValue152)).spr_u222B__u00AC_();
                     float recoveredValue160 = (recoveredValue158 + recoveredValue159);
                     ((com.spire.presentation.packages.sprccaa)(this)).spr_u00B6_ = recoveredValue160;
                     float recoveredValue161 = ((com.spire.presentation.packages.sprphja)(recoveredValue152)).spr_u2525__uFEFF__u2014_();
                     float recoveredValue162 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u2026_;
                     float recoveredValue163 = java.lang.Math.max((float)(recoveredValue161), (float)(recoveredValue162));
                     ((com.spire.presentation.packages.sprccaa)(this)).spr_u2026_ = recoveredValue163;
                     com.spire.presentation.packages.sprleaa recoveredValue164 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u258F__u25D1_();
                     float recoveredValue165 = ((com.spire.presentation.packages.sprleaa)(recoveredValue164)).spr_u252B__u00AC_();
                     int recoveredValue166 = (recoveredValue165 > 0.0F ? 1 : recoveredValue165 == 0.0F ? 0 : -1);
                     if (recoveredValue166 < 0) {
                        float recoveredValue167 = 0.0F;
                        java.lang.String recoveredValue168 = ((com.spire.presentation.packages.sprnrz)(recoveredValue3)).spr_u2523__u00AC_();
                        java.lang.String recoveredValue169 = recoveredValue168;
                        java.lang.String recoveredValue170 = java.lang.Character.toString((char)((char)(0)));
                        boolean recoveredValue171 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue168), (java.lang.String)(recoveredValue170));
                        if ((recoveredValue171 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprthn recoveredValue174 = new com.spire.presentation.packages.sprthn((com.spire.presentation.packages.sprhhp)(recoveredValue149), (com.spire.presentation.packages.sprwbp)(arg1), (com.spire.presentation.packages.sprwbp)((com.spire.presentation.packages.sprwbp.spr_u2508_)), (com.spire.presentation.packages.sprsuja)(recoveredValue157), (java.lang.String)(recoveredValue169), (com.spire.presentation.packages.sprphja)(recoveredValue152), (float)(recoveredValue167));
                           com.spire.presentation.packages.sprthn recoveredValue175 = recoveredValue174;
                           com.spire.presentation.packages.sprmrn recoveredValue176 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u322D__u20DF__u25D1_();
                           int recoveredValue177 = ((com.spire.presentation.packages.sprmrn)(recoveredValue176)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue175));
                           com.spire.presentation.packages.sprnrz recoveredValue178 = (com.spire.presentation.packages.sprnrz)(recoveredValue3);
                           recoveredValue4 = recoveredValue178;
                           continue looprecoveredValue5;
                        } else {
                           java.lang.String recoveredValue179 = " ";
                           java.lang.String recoveredValue180 = recoveredValue179;
                           com.spire.presentation.packages.sprthn recoveredValue183 = new com.spire.presentation.packages.sprthn((com.spire.presentation.packages.sprhhp)(recoveredValue149), (com.spire.presentation.packages.sprwbp)(arg1), (com.spire.presentation.packages.sprwbp)((com.spire.presentation.packages.sprwbp.spr_u2508_)), (com.spire.presentation.packages.sprsuja)(recoveredValue157), (java.lang.String)(recoveredValue180), (com.spire.presentation.packages.sprphja)(recoveredValue152), (float)(recoveredValue167));
                           com.spire.presentation.packages.sprthn recoveredValue184 = recoveredValue183;
                           com.spire.presentation.packages.sprmrn recoveredValue185 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u322D__u20DF__u25D1_();
                           int recoveredValue186 = ((com.spire.presentation.packages.sprmrn)(recoveredValue185)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue184));
                           com.spire.presentation.packages.sprnrz recoveredValue187 = (com.spire.presentation.packages.sprnrz)(recoveredValue3);
                           recoveredValue4 = recoveredValue187;
                           continue looprecoveredValue5;
                        }
                     } else {
                        com.spire.presentation.packages.sprleaa recoveredValue188 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u258F__u25D1_();
                        float recoveredValue189 = ((com.spire.presentation.packages.sprleaa)(recoveredValue188)).spr_u252B__u00AC_();
                        float recoveredValue190 = recoveredValue189;
                        java.lang.String recoveredValue191 = ((com.spire.presentation.packages.sprnrz)(recoveredValue3)).spr_u2523__u00AC_();
                        java.lang.String recoveredValue192 = recoveredValue191;
                        java.lang.String recoveredValue193 = java.lang.Character.toString((char)((char)(0)));
                        boolean recoveredValue194 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue191), (java.lang.String)(recoveredValue193));
                        if ((recoveredValue194 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprthn recoveredValue197 = new com.spire.presentation.packages.sprthn((com.spire.presentation.packages.sprhhp)(recoveredValue149), (com.spire.presentation.packages.sprwbp)(arg1), (com.spire.presentation.packages.sprwbp)((com.spire.presentation.packages.sprwbp.spr_u2508_)), (com.spire.presentation.packages.sprsuja)(recoveredValue157), (java.lang.String)(recoveredValue192), (com.spire.presentation.packages.sprphja)(recoveredValue152), (float)(recoveredValue190));
                           com.spire.presentation.packages.sprthn recoveredValue198 = recoveredValue197;
                           com.spire.presentation.packages.sprmrn recoveredValue199 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u322D__u20DF__u25D1_();
                           int recoveredValue200 = ((com.spire.presentation.packages.sprmrn)(recoveredValue199)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue198));
                           com.spire.presentation.packages.sprnrz recoveredValue201 = (com.spire.presentation.packages.sprnrz)(recoveredValue3);
                           recoveredValue4 = recoveredValue201;
                           continue looprecoveredValue5;
                        } else {
                           java.lang.String recoveredValue202 = " ";
                           java.lang.String recoveredValue203 = recoveredValue202;
                           com.spire.presentation.packages.sprthn recoveredValue206 = new com.spire.presentation.packages.sprthn((com.spire.presentation.packages.sprhhp)(recoveredValue149), (com.spire.presentation.packages.sprwbp)(arg1), (com.spire.presentation.packages.sprwbp)((com.spire.presentation.packages.sprwbp.spr_u2508_)), (com.spire.presentation.packages.sprsuja)(recoveredValue157), (java.lang.String)(recoveredValue203), (com.spire.presentation.packages.sprphja)(recoveredValue152), (float)(recoveredValue190));
                           com.spire.presentation.packages.sprthn recoveredValue207 = recoveredValue206;
                           com.spire.presentation.packages.sprmrn recoveredValue208 = ((com.spire.presentation.packages.sprccaa)(this)).spr_u322D__u20DF__u25D1_();
                           int recoveredValue209 = ((com.spire.presentation.packages.sprmrn)(recoveredValue208)).spr_u3181__u2509_((com.spire.presentation.packages.sprvjn)(recoveredValue207));
                           com.spire.presentation.packages.sprnrz recoveredValue210 = (com.spire.presentation.packages.sprnrz)(recoveredValue3);
                           recoveredValue4 = recoveredValue210;
                           continue looprecoveredValue5;
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
