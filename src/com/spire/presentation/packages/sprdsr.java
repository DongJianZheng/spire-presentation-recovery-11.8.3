package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.AnimationFilterEffect;
import com.spire.presentation.drawing.animation.FilterEffectSubtype;
import com.spire.presentation.drawing.animation.FilterEffectType;
import com.spire.presentation.drawing.animation.FilterRevealType;

public class sprdsr {
   private static sprefka<FilterEffectSubtype, String> spr_u201D_ = new sprefka<>();
   private static sprefka<FilterEffectType, String> spr_u2031_ = new sprefka<>();

   public static void spr_u2447__u2543_/* $VF was: spr⑇╃ */(AnimationFilterEffect animationfiltereffect, sprrxs sprrxs, sprybt[] asprybt) throws Exception {
      sprhwr sprhwr = animationfiltereffect.spr_u252A__u253A_/* $VF was: spr┪┺ */();
      sprppt a = (sprppt)sprrxs.spr_u25A7__u2506_/* $VF was: spr▧┆ */("animEffect").spr_u2514__u2022_/* $VF was: spr└• */();
      asprybt[0] = a.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      a.spr_u2534__u2554_/* $VF was: spr┴╔ */(sprtdr.spr_u2247__u253A_/* $VF was: spr≇┺ */(animationfiltereffect.getReveal().getValue()));
      a.spr_u2530__u2554_/* $VF was: spr┰╔ */(sprhwr.spr_u25A8__u2541_/* $VF was: spr▨╁ */());
      String s = "";
      sprppt sprpptx;
      if (animationfiltereffect.getSubtype() == FilterEffectSubtype.NONE) {
         s = spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(animationfiltereffect.getType());
         sprpptx = a;
      } else {
         s = spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(animationfiltereffect.getType()) + '(' + spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(animationfiltereffect.getSubtype()) + ')';
         sprpptx = a;
      }

      sprpptx.spr_u258E__u250B_/* $VF was: spr▎┋ */(s);
   }

   public static void spr_u2026__u2543_(com.spire.presentation.drawing.animation.AnimationFilterEffect arg0, com.spire.presentation.packages.sprppt arg1) {
      com.spire.presentation.packages.sprhwr recoveredValue0 = ((com.spire.presentation.drawing.animation.AnimationFilterEffect)(arg0)).spr_u252A__u253A_();
      com.spire.presentation.packages.sprhwr recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprtdr recoveredValue2 = ((com.spire.presentation.packages.sprppt)(arg1)).spr_u2546__u2553_();
      byte recoveredValue3 = ((com.spire.presentation.packages.sprtdr)(recoveredValue2)).spr_u2540_();
      long recoveredValue4 = (long)(recoveredValue3);
      com.spire.presentation.drawing.animation.FilterRevealType recoveredValue5 = com.spire.presentation.drawing.animation.FilterRevealType.getFilterRevealTypeFromValue((long)(recoveredValue4));
      ((com.spire.presentation.drawing.animation.AnimationFilterEffect)(arg0)).setReveal((com.spire.presentation.drawing.animation.FilterRevealType)(recoveredValue5));
      java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprppt)(arg1)).spr_u2556__u2554_();
      ((com.spire.presentation.packages.sprhwr)(recoveredValue1)).spr_u2554__u2542_((java.lang.String)(recoveredValue6));
      java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprppt)(arg1)).spr_u2523__u2022_();
      com.spire.presentation.drawing.animation.FilterEffectType recoveredValue8 = com.spire.presentation.packages.sprdsr.spr_u2547__u2539_((java.lang.String)(recoveredValue7));
      ((com.spire.presentation.drawing.animation.AnimationFilterEffect)(arg0)).setType((com.spire.presentation.drawing.animation.FilterEffectType)(recoveredValue8));
      java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprppt)(arg1)).spr_u2523__u2022_();
      com.spire.presentation.drawing.animation.FilterEffectSubtype recoveredValue10 = com.spire.presentation.packages.sprdsr.spr_u251E__u2539_((java.lang.String)(recoveredValue9));
      ((com.spire.presentation.drawing.animation.AnimationFilterEffect)(arg0)).setSubtype((com.spire.presentation.drawing.animation.FilterEffectSubtype)(recoveredValue10));
      return;
   }

   static {
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.NONE, "none");
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.BARN, sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("RiBf"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.BLINDS, "blinds");
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.BOX, sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("IWS"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.CHECKERBOARD, sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("S`Uk[mBj_iBl"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.CIRCLE, "circle");
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.DIAMOND, "diamond");
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.DISSOLVE, "dissolve");
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.FADE, "fade");
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.IMAGE, "image");
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.PIXELATE, sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("HB@NTJLN"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.PLUS, "plus");
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.RANDOM_BAR, sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("zQfTg]jQz"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.SLIDE, sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("XTB\\N"));
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.STRETCH, "stretch");
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.STRIPS, "strips");
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.WEDGE, "wedge");
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.WHEEL, "wheel");
      spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectType.WIPE, "wipe");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.NONE, "none");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.ACROSS, sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("QkBgC{"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.DOWN, "down");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.DOWN_LEFT, sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\DOEtN^_"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.DOWN_RIGHT, sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("l_\u007f^ZYoX|"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.FROM_BOTTOM, sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("^YWFzDL_WF"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.FROM_LEFT, sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vz_e|mV|"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.FROM_RIGHT, sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("MJDUyQLP_"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.FROM_TOP, sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("nBg]\\_x"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.HORIZONTAL, "horizontal");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.IN, "in");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.IN_HORIZONTAL, sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("QEpDJBBDV_YG"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.IN_VERTICAL, sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("YffmB|YkQd"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.LEFT, "left");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.OUT, "out");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.OUT_HORIZONTAL, sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("DM_pDJBBDV_YG"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.OUT_VERTICAL, sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("gE|fmB|YkQd"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.RIGHT, "right");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.SPOKES_1, "1");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.SPOKES_2, sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.SPOKES_3, sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */(";"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.SPOKES_4, sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.SPOKES_8, sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("0"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.UP, "up");
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.UP_LEFT, sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("M[tN^_"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.UP_RIGHT, sprqbg.spr_u2156__u201C_/* $VF was: spr⅖“ */("}@ZYoX|"));
      spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(FilterEffectSubtype.VERTICAL, "vertical");
   }

   private static com.spire.presentation.drawing.animation.FilterEffectType spr_u2547__u2539_(java.lang.String arg0) {
      if (arg0 != null) {
         java.lang.String recoveredValue0 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(arg0));
         java.lang.String recoveredValue1 = recoveredValue0;
         int recoveredValue2 = ((java.lang.String)(recoveredValue0)).indexOf((int)(40));
         int recoveredValue3 = recoveredValue2;
         if (recoveredValue2 != -1) {
            int recoveredValue4 = (0 + recoveredValue3);
            java.lang.String recoveredValue5 = ((java.lang.String)(recoveredValue1)).substring((int)(0), (int)(recoveredValue4));
            java.lang.String recoveredValue6 = recoveredValue5;
            com.spire.presentation.packages.sprefka recoveredValue7 = com.spire.presentation.packages.sprdsr.spr_u2031_;
            com.spire.presentation.packages.sprdz recoveredValue8 = ((com.spire.presentation.packages.sprefka)(recoveredValue7)).spr_u257C__u00AC_();
            com.spire.presentation.packages.sprefka recoveredValue9 = com.spire.presentation.packages.sprdsr.spr_u2031_;
            int recoveredValue10 = ((com.spire.presentation.packages.sprefka)(recoveredValue9)).spr_u3020__u2526_((java.lang.Object)(recoveredValue6));
            java.lang.Object recoveredValue11 = ((com.spire.presentation.packages.sprdz)(recoveredValue8)).spr_u232C__u00A9_((int)(recoveredValue10));
            com.spire.presentation.drawing.animation.FilterEffectType recoveredValue12 = (com.spire.presentation.drawing.animation.FilterEffectType)(recoveredValue11);
            return (com.spire.presentation.drawing.animation.FilterEffectType)(recoveredValue12);
         } else {
            com.spire.presentation.packages.sprefka recoveredValue13 = com.spire.presentation.packages.sprdsr.spr_u2031_;
            com.spire.presentation.packages.sprdz recoveredValue14 = ((com.spire.presentation.packages.sprefka)(recoveredValue13)).spr_u257C__u00AC_();
            com.spire.presentation.packages.sprefka recoveredValue15 = com.spire.presentation.packages.sprdsr.spr_u2031_;
            int recoveredValue16 = ((com.spire.presentation.packages.sprefka)(recoveredValue15)).spr_u3020__u2526_((java.lang.Object)(recoveredValue1));
            java.lang.Object recoveredValue17 = ((com.spire.presentation.packages.sprdz)(recoveredValue14)).spr_u232C__u00A9_((int)(recoveredValue16));
            com.spire.presentation.drawing.animation.FilterEffectType recoveredValue18 = (com.spire.presentation.drawing.animation.FilterEffectType)(recoveredValue17);
            return (com.spire.presentation.drawing.animation.FilterEffectType)(recoveredValue18);
         }
      } else {
         com.spire.presentation.drawing.animation.FilterEffectType recoveredValue19 = com.spire.presentation.drawing.animation.FilterEffectType.NONE;
         return (com.spire.presentation.drawing.animation.FilterEffectType)(recoveredValue19);
      }
   }

   private static com.spire.presentation.drawing.animation.FilterEffectSubtype spr_u251E__u2539_(java.lang.String arg0) {
      if (arg0 != null) {
         java.lang.String recoveredValue0 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(arg0));
         java.lang.String recoveredValue1 = recoveredValue0;
         int recoveredValue2 = ((java.lang.String)(recoveredValue0)).indexOf((int)(40));
         int recoveredValue3 = recoveredValue2;
         if (recoveredValue2 != -1) {
            int recoveredValue4 = ((java.lang.String)(recoveredValue1)).indexOf((int)(41));
            int recoveredValue5 = recoveredValue4;
            int recoveredValue6 = (recoveredValue3 + 1);
            int recoveredValue7 = (recoveredValue3 + 1);
            int recoveredValue8 = (recoveredValue5 - recoveredValue3);
            int recoveredValue9 = (recoveredValue8 - 1);
            int recoveredValue10 = (recoveredValue7 + recoveredValue9);
            java.lang.String recoveredValue11 = ((java.lang.String)(recoveredValue1)).substring((int)(recoveredValue6), (int)(recoveredValue10));
            java.lang.String recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprefka recoveredValue13 = com.spire.presentation.packages.sprdsr.spr_u201D_;
            com.spire.presentation.packages.sprdz recoveredValue14 = ((com.spire.presentation.packages.sprefka)(recoveredValue13)).spr_u257C__u00AC_();
            com.spire.presentation.packages.sprefka recoveredValue15 = com.spire.presentation.packages.sprdsr.spr_u201D_;
            int recoveredValue16 = ((com.spire.presentation.packages.sprefka)(recoveredValue15)).spr_u3020__u2526_((java.lang.Object)(recoveredValue12));
            java.lang.Object recoveredValue17 = ((com.spire.presentation.packages.sprdz)(recoveredValue14)).spr_u232C__u00A9_((int)(recoveredValue16));
            com.spire.presentation.drawing.animation.FilterEffectSubtype recoveredValue18 = (com.spire.presentation.drawing.animation.FilterEffectSubtype)(recoveredValue17);
            return (com.spire.presentation.drawing.animation.FilterEffectSubtype)(recoveredValue18);
         } else {
            com.spire.presentation.drawing.animation.FilterEffectSubtype recoveredValue19 = com.spire.presentation.drawing.animation.FilterEffectSubtype.NONE;
            return (com.spire.presentation.drawing.animation.FilterEffectSubtype)(recoveredValue19);
         }
      } else {
         com.spire.presentation.drawing.animation.FilterEffectSubtype recoveredValue20 = com.spire.presentation.drawing.animation.FilterEffectSubtype.NONE;
         return (com.spire.presentation.drawing.animation.FilterEffectSubtype)(recoveredValue20);
      }
   }
}
