package com.spire.presentation.packages;

import com.spire.presentation.LineDashStyleType;
import com.spire.presentation.LineEndLength;
import com.spire.presentation.LineEndType;
import com.spire.presentation.LineEndWidth;
import com.spire.presentation.TextLineStyle;
import com.spire.presentation.drawing.FillFormatType;
import java.lang.reflect.InvocationTargetException;

public class sprxhz {
   private double spr_u2022_;
   private float[] spr_u00AE_;
   private LineEndLength spr_u00A9_;
   private LineEndLength spr_u2019_;
   private sprimz spr_u00B6_;
   private TextLineStyle spr_u201C_ = TextLineStyle.NONE;
   private sprmqja spr_u2018_;
   private LineDashStyleType spr_u2020_;
   private LineEndType spr_u2026_;
   private LineEndWidth spr_u203C_;
   private LineEndType spr_u201D_;
   private LineEndWidth spr_u2031_;

   public LineEndType spr_u2510__u2539_/* $VF was: spr┐┹ */() {
      return this.spr_u2026_;
   }

   public TextLineStyle spr_u2547__u2594_/* $VF was: spr╇▔ */() {
      return this.spr_u201C_;
   }

   public LineEndLength spr_u253A__u253A_/* $VF was: spr┺┺ */() {
      return this.spr_u2019_;
   }

   public LineDashStyleType spr_u252E__u00A7_/* $VF was: spr┮§ */() {
      return this.spr_u2020_;
   }

   public sprmqja spr_u2509__u2512_/* $VF was: spr┉┒ */() {
      return this.spr_u2018_;
   }

   public LineEndWidth spr_u25A7__u2593_/* $VF was: spr▧▓ */() {
      return this.spr_u2031_;
   }

   public String spr_u2508__u2594_/* $VF was: spr┈▔ */(sprcjz sprcjz, LineEndType lineendtype, LineEndLength lineendlength, LineEndWidth lineendwidth) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      return lineendtype != LineEndType.UN_DEFINED && lineendtype != LineEndType.NONE
         ? sprcjz.spr_u203C_
            .spr_u00A7__u2593_/* $VF was: spr§▓ */(
               sprxkz.spr_u2542__u2594_/* $VF was: spr╂▔ */(lineendtype, lineendlength, lineendwidth),
               sprxkz.spr_u2042__u2594_/* $VF was: spr⁂▔ */(lineendtype, lineendlength, lineendwidth),
               new StringBuilder().insert(0, sprxkz.spr_u21A0__u2594_/* $VF was: spr↠▔ */(lineendtype)).append(sprcjz.spr_u203B_++).toString()
            )
            .spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
         : null;
   }

   public sprxhz(sprvba[] asprvba) throws Exception {
      this.spr_u2022_ = Double.NaN;
      this.spr_u201D_ = LineEndType.UN_DEFINED;
      this.spr_u2026_ = LineEndType.UN_DEFINED;
      this.spr_u00A9_ = LineEndLength.NONE;
      this.spr_u2019_ = LineEndLength.NONE;
      this.spr_u2031_ = LineEndWidth.NONE;
      this.spr_u203C_ = LineEndWidth.NONE;
      this.spr_u2020_ = LineDashStyleType.NONE;
      this.spr_u00B6_ = new sprimz();
      sprvba[] a = asprvba;
      int i = asprvba.length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         sprvba axx = a[ax];
         ax++;
         this.spr_u2542__u2593_/* $VF was: spr╂▓ */(axx);
      }
   }

   public LineEndLength spr_u3028__u2593_/* $VF was: spr〨▓ */() {
      return this.spr_u00A9_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2444__u2594_/* $VF was: spr⑄▔ */(sprokz sprokz, sprcjz sprcjz) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      if (this.spr_u322E__u20DE__u2593_/* $VF was: spr㈮⃞▓ */().spr_u2586__u00B6_/* $VF was: spr▆¶ */() != FillFormatType.UN_DEFINED
         && this.spr_u322E__u20DE__u2593_/* $VF was: spr㈮⃞▓ */().spr_u2586__u00B6_/* $VF was: spr▆¶ */() != FillFormatType.NONE) {
         sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2013__u252F_/* $VF was: spr–┯ */(Double.isNaN(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) ? 0.0 : this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
         if (this.spr_u322E__u20DE__u2593_/* $VF was: spr㈮⃞▓ */().spr_u2586__u00B6_/* $VF was: spr▆¶ */() == FillFormatType.SOLID) {
            sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2555__u2594_/* $VF was: spr╕▔ */(this.spr_u2509__u2512_/* $VF was: spr┉┒ */());
            if (this.spr_u2509__u2512_/* $VF was: spr┉┒ */().spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() < 255) {
               sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u258E__u2593_/* $VF was: spr▎▓ */(this.spr_u2509__u2512_/* $VF was: spr┉┒ */().spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() / 255.0);
            }
         }

         if (this.spr_u322B__u20E1__u2594_/* $VF was: spr㈫⃡▔ */() != LineEndType.NONE && this.spr_u322B__u20E1__u2594_/* $VF was: spr㈫⃡▔ */() != LineEndType.UN_DEFINED) {
            sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */()
               .spr_u2544__u2593_/* $VF was: spr╄▓ */(
                  this.spr_u2508__u2594_/* $VF was: spr┈▔ */(sprcjz, this.spr_u322B__u20E1__u2594_/* $VF was: spr㈫⃡▔ */(), this.spr_u3028__u2593_/* $VF was: spr〨▓ */(), this.spr_u25A7__u2593_/* $VF was: spr▧▓ */())
               );
            sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */()
               .spr_u2583__u2593_/* $VF was: spr▃▓ */((1 + (1 << Math.abs(this.spr_u25A7__u2593_/* $VF was: spr▧▓ */().getValue()))) * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 1.2);
         }

         if (this.spr_u2510__u2539_/* $VF was: spr┐┹ */() != LineEndType.NONE && this.spr_u2510__u2539_/* $VF was: spr┐┹ */() != LineEndType.UN_DEFINED) {
            sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */()
               .spr_u25A6__u2594_/* $VF was: spr▦▔ */(
                  this.spr_u2508__u2594_/* $VF was: spr┈▔ */(sprcjz, this.spr_u2510__u2539_/* $VF was: spr┐┹ */(), this.spr_u253A__u253A_/* $VF was: spr┺┺ */(), this.spr_u251E__u253A_/* $VF was: spr┞┺ */())
               );
            sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */()
               .spr_u257E__u2594_/* $VF was: spr╾▔ */((1 + (1 << Math.abs(this.spr_u251E__u253A_/* $VF was: spr┞┺ */().getValue()))) * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 1.2F);
         }

         if (this.spr_u252E__u00A7_/* $VF was: spr┮§ */() == LineDashStyleType.SOLID) {
            sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u253F__u2593_/* $VF was: spr┿▓ */(sprjjz.spr_u201D_);
         } else {
            if (this.spr_u252E__u00A7_/* $VF was: spr┮§ */() != LineDashStyleType.NONE) {
               sprvoz sprvoz = sprcjz.spr_u203C_
                  .spr_u2526__u2593_/* $VF was: spr┦▓ */(new StringBuilder().insert(0, sprlya.spr_u2156__u201C_/* $VF was: spr⅖“ */("pgGnQuk")).append(sprcjz.spr_u203B_++).toString());
               sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2520__u2594_/* $VF was: spr┠▔ */(sprvoz.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u253F__u2593_/* $VF was: spr┿▓ */(sprjjz.spr_u2018_);
               switch (sprymz.spr_u2031_[this.spr_u252E__u00A7_/* $VF was: spr┮§ */().ordinal()]) {
                  case 1:

                     sprvoz.spr_u2527__u2592_/* $VF was: spr┧▒ */(4.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253C__u2557_/* $VF was: spr┼╗ */(3.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253F__u2592_/* $VF was: spr┿▒ */(1);
                     return;
                  case 2:
                     sprvoz.spr_u2527__u2592_/* $VF was: spr┧▒ */(4.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u232C__u2592_/* $VF was: spr⌬▒ */(1.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253C__u2557_/* $VF was: spr┼╗ */(3.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253F__u2592_/* $VF was: spr┿▒ */(1);
                     sprvoz.spr_u2503__u2593_/* $VF was: spr┃▓ */(1);
                     return;
                  case 3:
                     sprvoz.spr_u2527__u2592_/* $VF was: spr┧▒ */(1.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253C__u2557_/* $VF was: spr┼╗ */(3.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253F__u2592_/* $VF was: spr┿▒ */(1);
                     return;
                  case 4:
                     sprvoz.spr_u2527__u2592_/* $VF was: spr┧▒ */(8.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253C__u2557_/* $VF was: spr┼╗ */(3.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253F__u2592_/* $VF was: spr┿▒ */(1);
                     return;
                  case 5:
                     sprvoz.spr_u2527__u2592_/* $VF was: spr┧▒ */(8.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u232C__u2592_/* $VF was: spr⌬▒ */(1.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253C__u2557_/* $VF was: spr┼╗ */(3.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253F__u2592_/* $VF was: spr┿▒ */(1);
                     sprvoz.spr_u2503__u2593_/* $VF was: spr┃▓ */(1);
                     return;
                  case 6:
                     sprvoz.spr_u2527__u2592_/* $VF was: spr┧▒ */(8.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u232C__u2592_/* $VF was: spr⌬▒ */(1.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253C__u2557_/* $VF was: spr┼╗ */(3.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253F__u2592_/* $VF was: spr┿▒ */(1);
                     sprvoz.spr_u2503__u2593_/* $VF was: spr┃▓ */(2);
                     return;
                  case 7:
                     sprvoz.spr_u2527__u2592_/* $VF was: spr┧▒ */(3.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253C__u2557_/* $VF was: spr┼╗ */(1.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253F__u2592_/* $VF was: spr┿▒ */(1);
                     return;
                  case 8:
                     sprvoz.spr_u2527__u2592_/* $VF was: spr┧▒ */(3.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u232C__u2592_/* $VF was: spr⌬▒ */(1.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253C__u2557_/* $VF was: spr┼╗ */(1.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253F__u2592_/* $VF was: spr┿▒ */(1);
                     sprvoz.spr_u2503__u2593_/* $VF was: spr┃▓ */(1);
                     return;
                  case 9:
                     sprvoz.spr_u2527__u2592_/* $VF was: spr┧▒ */(3.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u232C__u2592_/* $VF was: spr⌬▒ */(1.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253C__u2557_/* $VF was: spr┼╗ */(1.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253F__u2592_/* $VF was: spr┿▒ */(1);
                     sprvoz.spr_u2503__u2593_/* $VF was: spr┃▓ */(2);
                     return;
                  case 10:
                     sprvoz.spr_u2527__u2592_/* $VF was: spr┧▒ */(1.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253C__u2557_/* $VF was: spr┼╗ */(1.0 * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     sprvoz.spr_u253F__u2592_/* $VF was: spr┿▒ */(1);
                     return;
                  case 11:
                     if (this.spr_u2500__u250F_/* $VF was: spr─┏ */().length >= 2) {
                        sprvoz.spr_u253C__u2557_/* $VF was: spr┼╗ */(this.spr_u2500__u250F_/* $VF was: spr─┏ */()[1]);
                        int i = 0;
                        int a = 1;
                        sprvoz.spr_u253F__u2592_/* $VF was: spr┿▒ */(0);
                        sprvoz.spr_u2503__u2593_/* $VF was: spr┃▓ */(0);
                        sprvoz.spr_u2527__u2592_/* $VF was: spr┧▒ */(this.spr_u2500__u250F_/* $VF was: spr─┏ */()[0] * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                        float f = this.spr_u2500__u250F_/* $VF was: spr─┏ */()[0];
                        int j = i;

                        while (j < this.spr_u2500__u250F_/* $VF was: spr─┏ */().length - 1) {
                           if (this.spr_u2500__u250F_/* $VF was: spr─┏ */()[i] == f && a == 1) {
                              j = i;
                              sprvoz.spr_u253F__u2592_/* $VF was: spr┿▒ */(sprvoz.spr_u258E__u2592_/* $VF was: spr▎▒ */() + 1);
                           } else if (this.spr_u2500__u250F_/* $VF was: spr─┏ */()[i] == f && a == 2) {
                              j = i;
                              sprvoz.spr_u2503__u2593_/* $VF was: spr┃▓ */(sprvoz.spr_u25A5__u2592_/* $VF was: spr▥▒ */() + 1);
                           } else {
                              if (this.spr_u2500__u250F_/* $VF was: spr─┏ */()[i] == f || a != 1) {
                                 break;
                              }

                              a = 2;
                              f = this.spr_u2500__u250F_/* $VF was: spr─┏ */()[i];
                              sprvoz.spr_u232C__u2592_/* $VF was: spr⌬▒ */(this.spr_u2500__u250F_/* $VF was: spr─┏ */()[i] * this.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                              sprvoz.spr_u2503__u2593_/* $VF was: spr┃▓ */(sprvoz.spr_u25A5__u2592_/* $VF was: spr▥▒ */() + 1);
                              j = i;
                           }

                           j = i = j + 2;
                        }
                     }
               }
            }
         }
      } else {
         sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u253F__u2593_/* $VF was: spr┿▓ */(sprjjz.spr_u201C_);
      }
   }

   public sprimz spr_u322E__u20DE__u2593_/* $VF was: spr㈮⃞▓ */() {
      return this.spr_u00B6_;
   }

   public float[] spr_u2500__u250F_/* $VF was: spr─┏ */() {
      return this.spr_u00AE_;
   }

   public LineEndWidth spr_u251E__u253A_/* $VF was: spr┞┺ */() {
      return this.spr_u203C_;
   }

   public LineEndType spr_u322B__u20E1__u2594_/* $VF was: spr㈫⃡▔ */() {
      return this.spr_u201D_;
   }

   public double spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2022_;
   }

   private void spr_u2542__u2593_(com.spire.presentation.packages.sprvba arg0) throws java.lang.Exception {
      if (!(arg0 != null)) {
         return;
      }
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.TextLineFormat);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprwkca);
         joinrecoveredValue2: {
   if ((recoveredValue1 ? 1 : 0) == 0) {
            
            break joinrecoveredValue2;
         } else {
            com.spire.presentation.packages.sprwkca recoveredValue4 = (com.spire.presentation.packages.sprwkca)((java.lang.Object)(arg0));
            com.spire.presentation.packages.sprwkca recoveredValue5 = recoveredValue4;
            com.spire.presentation.TextLineFormat recoveredValue6 = ((com.spire.presentation.packages.sprwkca)(recoveredValue5)).spr_u201D_;
            this.spr_u2542__u2593_((com.spire.presentation.packages.sprvba)(recoveredValue6));
            com.spire.presentation.packages.sprodr recoveredValue7 = ((com.spire.presentation.packages.sprwkca)(recoveredValue5)).spr_u2031_;
            if (recoveredValue7 == null) {
               
               break joinrecoveredValue2;
            } else {
               com.spire.presentation.packages.sprodr recoveredValue9 = ((com.spire.presentation.packages.sprwkca)(recoveredValue5)).spr_u2031_;
               com.spire.presentation.packages.sprmqja recoveredValue10 = ((com.spire.presentation.packages.sprodr)(recoveredValue9)).spr_u224C__u00B6_();
               ((com.spire.presentation.packages.sprxhz)(this)).spr_u2018_ = recoveredValue10;
               
               break joinrecoveredValue2;
            }
         }
         }
         return;
      } else {
         com.spire.presentation.TextLineFormat recoveredValue12 = (com.spire.presentation.TextLineFormat)((java.lang.Object)(arg0));
         com.spire.presentation.TextLineFormat recoveredValue13 = recoveredValue12;
         com.spire.presentation.TextLineStyle recoveredValue14 = ((com.spire.presentation.TextLineFormat)(recoveredValue12)).getStyle();
         com.spire.presentation.TextLineStyle recoveredValue15 = com.spire.presentation.TextLineStyle.NONE;
         joinrecoveredValue16: {
   if (((java.lang.Object)(recoveredValue14)) == ((java.lang.Object)(recoveredValue15))) {
            
            break joinrecoveredValue16;
         } else {
            com.spire.presentation.TextLineStyle recoveredValue18 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getStyle();
            ((com.spire.presentation.packages.sprxhz)(this)).spr_u201C_ = recoveredValue18;
            
            break joinrecoveredValue16;
         }
         }
         com.spire.presentation.LineEndType recoveredValue20 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getLineBeginType();
         com.spire.presentation.LineEndType recoveredValue21 = com.spire.presentation.LineEndType.UN_DEFINED;
         joinrecoveredValue22: {
   if (((java.lang.Object)(recoveredValue20)) == ((java.lang.Object)(recoveredValue21))) {
            
            break joinrecoveredValue22;
         } else {
            com.spire.presentation.LineEndType recoveredValue24 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getLineBeginType();
            ((com.spire.presentation.packages.sprxhz)(this)).spr_u201D_ = recoveredValue24;
            
            break joinrecoveredValue22;
         }
         }
         com.spire.presentation.LineEndLength recoveredValue26 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getLineBeginLength();
         com.spire.presentation.LineEndLength recoveredValue27 = com.spire.presentation.LineEndLength.NONE;
         joinrecoveredValue28: {
   if (((java.lang.Object)(recoveredValue26)) == ((java.lang.Object)(recoveredValue27))) {
            
            break joinrecoveredValue28;
         } else {
            com.spire.presentation.LineEndLength recoveredValue30 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getLineBeginLength();
            ((com.spire.presentation.packages.sprxhz)(this)).spr_u00A9_ = recoveredValue30;
            
            break joinrecoveredValue28;
         }
         }
         com.spire.presentation.LineEndWidth recoveredValue32 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getLineBeginWidth();
         com.spire.presentation.LineEndWidth recoveredValue33 = com.spire.presentation.LineEndWidth.NONE;
         joinrecoveredValue34: {
   if (((java.lang.Object)(recoveredValue32)) == ((java.lang.Object)(recoveredValue33))) {
            
            break joinrecoveredValue34;
         } else {
            com.spire.presentation.LineEndWidth recoveredValue36 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getLineBeginWidth();
            ((com.spire.presentation.packages.sprxhz)(this)).spr_u2031_ = recoveredValue36;
            
            break joinrecoveredValue34;
         }
         }
         com.spire.presentation.LineEndType recoveredValue38 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getLineEndType();
         com.spire.presentation.LineEndType recoveredValue39 = com.spire.presentation.LineEndType.UN_DEFINED;
         joinrecoveredValue40: {
   if (((java.lang.Object)(recoveredValue38)) == ((java.lang.Object)(recoveredValue39))) {
            
            break joinrecoveredValue40;
         } else {
            com.spire.presentation.LineEndType recoveredValue42 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getLineEndType();
            ((com.spire.presentation.packages.sprxhz)(this)).spr_u2026_ = recoveredValue42;
            
            break joinrecoveredValue40;
         }
         }
         com.spire.presentation.LineEndLength recoveredValue44 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getLineEndLength();
         com.spire.presentation.LineEndLength recoveredValue45 = com.spire.presentation.LineEndLength.NONE;
         joinrecoveredValue46: {
   if (((java.lang.Object)(recoveredValue44)) == ((java.lang.Object)(recoveredValue45))) {
            
            break joinrecoveredValue46;
         } else {
            com.spire.presentation.LineEndLength recoveredValue48 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getLineEndLength();
            ((com.spire.presentation.packages.sprxhz)(this)).spr_u2019_ = recoveredValue48;
            
            break joinrecoveredValue46;
         }
         }
         com.spire.presentation.LineEndWidth recoveredValue50 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getLineEndWidth();
         com.spire.presentation.LineEndWidth recoveredValue51 = com.spire.presentation.LineEndWidth.NONE;
         joinrecoveredValue52: {
   if (((java.lang.Object)(recoveredValue50)) == ((java.lang.Object)(recoveredValue51))) {
            
            break joinrecoveredValue52;
         } else {
            com.spire.presentation.LineEndWidth recoveredValue54 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getLineEndWidth();
            ((com.spire.presentation.packages.sprxhz)(this)).spr_u203C_ = recoveredValue54;
            
            break joinrecoveredValue52;
         }
         }
         com.spire.presentation.LineDashStyleType recoveredValue56 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getDashStyle();
         com.spire.presentation.LineDashStyleType recoveredValue57 = com.spire.presentation.LineDashStyleType.NONE;
         joinrecoveredValue58: {
   if (((java.lang.Object)(recoveredValue56)) == ((java.lang.Object)(recoveredValue57))) {
            
            break joinrecoveredValue58;
         } else {
            com.spire.presentation.LineDashStyleType recoveredValue60 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getDashStyle();
            ((com.spire.presentation.packages.sprxhz)(this)).spr_u2020_ = recoveredValue60;
            float[] recoveredValue61 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).spr_u2500__u250F_();
            ((com.spire.presentation.packages.sprxhz)(this)).spr_u00AE_ = recoveredValue61;
            
            break joinrecoveredValue58;
         }
         }
         double recoveredValue63 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).spr_u00A7_;
         boolean recoveredValue64 = java.lang.Double.isNaN((double)(recoveredValue63));
         joinrecoveredValue65: {
   if ((recoveredValue64 ? 1 : 0) != 0) {
            
            break joinrecoveredValue65;
         } else {
            double recoveredValue67 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).spr_u00A7_;
            ((com.spire.presentation.packages.sprxhz)(this)).spr_u2022_ = recoveredValue67;
            
            break joinrecoveredValue65;
         }
         }
         com.spire.presentation.packages.sprimz recoveredValue69 = ((com.spire.presentation.packages.sprxhz)(this)).spr_u00B6_;
         com.spire.presentation.drawing.LineFillFormat recoveredValue70 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getFillFormat();
         ((com.spire.presentation.packages.sprimz)(recoveredValue69)).spr_u25A5__u2593_((com.spire.presentation.packages.sprefa)(recoveredValue70));
         com.spire.presentation.drawing.LineFillFormat recoveredValue71 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getFillFormat();
         com.spire.presentation.drawing.FillFormatType recoveredValue72 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue71)).getFillType();
         com.spire.presentation.drawing.FillFormatType recoveredValue73 = com.spire.presentation.drawing.FillFormatType.SOLID;
         if (!(((java.lang.Object)(recoveredValue72)) != ((java.lang.Object)(recoveredValue73)))) {
            com.spire.presentation.drawing.LineFillFormat recoveredValue74 = ((com.spire.presentation.TextLineFormat)(recoveredValue13)).getFillFormat();
            com.spire.presentation.drawing.ColorFormat recoveredValue75 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue74)).spr_u2019_;
            com.spire.presentation.packages.sprmqja recoveredValue76 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue75)).spr_u2121__u2539_();
            ((com.spire.presentation.packages.sprxhz)(this)).spr_u2018_ = recoveredValue76;
            return;
         }
         return;
      }
   }
}
