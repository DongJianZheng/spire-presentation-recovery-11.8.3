package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.transition.SlideShowTransition;
import com.spire.presentation.drawing.transition.TransitionType;

@sprtea
public class sprnky {
   private static int[] spr_u2031_;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u2545__u258D_/* $VF was: spr╅▍ */(sprxmy sprxmy) throws Exception {
      ActiveSlide a = sprxmy.spr_u2511__u258E_/* $VF was: spr┑▎ */();
      spruzx spruzx = (spruzx)sprxmy.spr_u222F__u258E_/* $VF was: spr∯▎ */();
      sprjoy sprjoy = sprxmy.spr_u322F__u20E0__u258E_/* $VF was: spr㈯⃠▎ */();
      SlideShowTransition slideshowtransition = a.getSlideShowTransition();
      spruzx.spr_u2587__u2584_/* $VF was: spr▇▄ */(true);
      if (a instanceof sprnwba && ((sprnwba)a).getHidden()) {
         spr_u257A__u258D_/* $VF was: spr╺▍ */(spruzx.spr_u25A2__u2587_/* $VF was: spr▢▇ */(), 'C', true);
      }

      if (slideshowtransition.getType() != TransitionType.NONE || slideshowtransition.getWavData() != null) {
         sprfzx ax = spruzx.spr_u25A2__u2587_/* $VF was: spr▢▇ */();
         ax.spr_u257C__u2585_/* $VF was: spr╼▅ */((int)(slideshowtransition.getAdvanceAfterTime() & 4294967295L));
         spr_u257A__u258D_/* $VF was: spr╺▍ */(ax, 'K', (slideshowtransition.getAdvanceAfterTime() & 4294967295L) != 0L);
         spr_u257A__u258D_/* $VF was: spr╺▍ */(ax, 'A', slideshowtransition.getAdvanceOnClick());
         if (slideshowtransition.getWavData() != null) {
            ax.spr_u215F__u2556_/* $VF was: spr⅟╖ */(sprcqy.spr_u2553__u258D_/* $VF was: spr╓▍ */(slideshowtransition, sprjoy));
         }

         spr_u257A__u258D_/* $VF was: spr╺▍ */(ax, 'G', slideshowtransition.getLoop());
         sprfzx sprfzxx;
         switch (sprdky.spr_u2031_[slideshowtransition.getSoundMode().ordinal()]) {
            case 1:
               sprfzxx = ax;


               spr_u257A__u258D_/* $VF was: spr╺▍ */(ax, 'I', false);
               spr_u257A__u258D_/* $VF was: spr╺▍ */(ax, 'E', false);
               break;
            case 2:
               sprfzxx = ax;
               spr_u257A__u258D_/* $VF was: spr╺▍ */(ax, 'I', false);
               spr_u257A__u258D_/* $VF was: spr╺▍ */(ax, 'E', true);
               break;
            case 3:
               spr_u257A__u258D_/* $VF was: spr╺▍ */(ax, 'I', true);
               spr_u257A__u258D_/* $VF was: spr╺▍ */(ax, 'E', false);
            default:
               sprfzxx = ax;
         }

         sprfzxx.spr_u2545__u2585_/* $VF was: spr╅▅ */(
            slideshowtransition.getType() != TransitionType.NONE
               ? (byte)sprjgga.spr_u2585__u2042__uFEFF__u2014_/* $VF was: spr▅⁂﻿— */(spr_u2031_, slideshowtransition.getType().getValue(), 0, spr_u2031_.length)
               : -1
         );
         spr_u222B__u258D_/* $VF was: spr∫▍ */(slideshowtransition, ax);
         switch (sprdky.spr_u203C_[slideshowtransition.getSpeed().ordinal()]) {
            case 1:
               sprfzxx = ax;


               ax.spr_u2556__u2586_/* $VF was: spr╖▆ */((byte)2);
               break;
            case 2:
               sprfzxx = ax;
               ax.spr_u2556__u2586_/* $VF was: spr╖▆ */((byte)1);
               break;
            case 3:
               ax.spr_u2556__u2586_/* $VF was: spr╖▆ */((byte)0);
            default:
               sprfzxx = ax;
         }

         sprfzxx.spr_u2525__u2586_/* $VF was: spr┥▆ */();
      }
   }

   static {
      int[] aint = new int[28];
      boolean flag = true;
      spr_u2031_ = aint;
      spr_u2031_[0] = TransitionType.CUT.getValue();
      spr_u2031_[1] = TransitionType.RANDOM.getValue();
      spr_u2031_[2] = TransitionType.BLINDS.getValue();
      spr_u2031_[3] = TransitionType.CHECKER.getValue();
      spr_u2031_[4] = TransitionType.COVER.getValue();
      spr_u2031_[5] = TransitionType.DISSOLVE.getValue();
      spr_u2031_[6] = TransitionType.FADE.getValue();
      spr_u2031_[7] = TransitionType.PULL.getValue();
      spr_u2031_[8] = TransitionType.RANDOM_BAR.getValue();
      spr_u2031_[9] = TransitionType.STRIPS.getValue();
      spr_u2031_[10] = TransitionType.WIPE.getValue();
      spr_u2031_[11] = TransitionType.ZOOM.getValue();
      spr_u2031_[13] = TransitionType.SPLIT.getValue();
      spr_u2031_[17] = TransitionType.DIAMOND.getValue();
      spr_u2031_[18] = TransitionType.PLUS.getValue();
      spr_u2031_[19] = TransitionType.WEDGE.getValue();
      spr_u2031_[20] = TransitionType.PUSH.getValue();
      spr_u2031_[21] = TransitionType.COMB.getValue();
      spr_u2031_[22] = TransitionType.NEWSFLASH.getValue();
      spr_u2031_[23] = TransitionType.FADE.getValue();
      spr_u2031_[26] = TransitionType.WHEEL.getValue();
      spr_u2031_[27] = TransitionType.CIRCLE.getValue();
   }

   private static void spr_u257A__u258D_(sprfzx atomRecord, char flag, boolean value) {
      int a = flag - 65;
      int a__local111_11 = (short)(1 << a);
      if (value) {
         atomRecord.spr_u2019__u2586_((short)(atomRecord.spr_u3027__u2585_() | a__local111_11));
      } else {
         atomRecord.spr_u2019__u2586_((short)(atomRecord.spr_u3027__u2585_() & (short)(~a__local111_11)));
      }
   }

   private static void spr_u222B__u258D_(com.spire.presentation.drawing.transition.SlideShowTransition arg0, com.spire.presentation.packages.sprfzx arg1) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprdky.spr_u2018_;
      com.spire.presentation.drawing.transition.TransitionType recoveredValue1 = ((com.spire.presentation.drawing.transition.SlideShowTransition)(arg0)).getType();
      int recoveredValue2 = ((com.spire.presentation.drawing.transition.TransitionType)(recoveredValue1)).ordinal();
      int recoveredValue3 = recoveredValue0[recoveredValue2];
      switch (recoveredValue3) {
         case 1: {
         com.spire.presentation.drawing.transition.SlideShowTransition recoveredValue4 = (com.spire.presentation.drawing.transition.SlideShowTransition)(arg0);
         looprecoveredValue5: while (true) {
            if (!(0 != 0)) {
               com.spire.presentation.drawing.transition.Transition recoveredValue6 = ((com.spire.presentation.drawing.transition.SlideShowTransition)(recoveredValue4)).getValue();
               java.lang.Class recoveredValue7 = com.spire.presentation.drawing.transition.BlindsSlideTransition.class;
               java.lang.Object recoveredValue8 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue6), (java.lang.Class)(recoveredValue7));
               com.spire.presentation.drawing.transition.BlindsSlideTransition recoveredValue9 = (com.spire.presentation.drawing.transition.BlindsSlideTransition)((java.lang.Object)(recoveredValue8));
               com.spire.presentation.drawing.transition.BlindsSlideTransition recoveredValue10 = recoveredValue9;
               if (recoveredValue9 == null) {
                  com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
                  com.spire.presentation.drawing.transition.TransitionDirection recoveredValue11 = ((com.spire.presentation.drawing.transition.BlindsSlideTransition)(recoveredValue10)).getDirection();
                  com.spire.presentation.drawing.transition.TransitionDirection recoveredValue12 = com.spire.presentation.drawing.transition.TransitionDirection.HORIZONTAL;
                  if (((java.lang.Object)(recoveredValue11)) != ((java.lang.Object)(recoveredValue12))) {
                     byte recoveredValue13 = (byte)(0);
                     ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue13));
                     return;
                  } else {
                     byte recoveredValue14 = (byte)(1);
                     ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue14));
                     return;
                  }
               } else {
                  com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                  com.spire.presentation.drawing.transition.TransitionDirection recoveredValue15 = ((com.spire.presentation.drawing.transition.BlindsSlideTransition)(recoveredValue10)).getDirection();
                  com.spire.presentation.drawing.transition.TransitionDirection recoveredValue16 = com.spire.presentation.drawing.transition.TransitionDirection.HORIZONTAL;
                  if (((java.lang.Object)(recoveredValue15)) != ((java.lang.Object)(recoveredValue16))) {
                     byte recoveredValue17 = (byte)(0);
                     ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue17));
                     return;
                  } else {
                     byte recoveredValue18 = (byte)(1);
                     ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue18));
                     return;
                  }
               }
            }
            com.spire.presentation.drawing.transition.SlideShowTransition recoveredValue19 = (com.spire.presentation.drawing.transition.SlideShowTransition)(recoveredValue4);
            recoveredValue4 = recoveredValue19;
            continue looprecoveredValue5;
         }
         }
         case 2: case 3: case 4: {
         com.spire.presentation.drawing.transition.Transition recoveredValue20 = ((com.spire.presentation.drawing.transition.SlideShowTransition)(arg0)).getValue();
         java.lang.Class recoveredValue21 = com.spire.presentation.drawing.transition.BlindsSlideTransition.class;
         java.lang.Object recoveredValue22 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue20), (java.lang.Class)(recoveredValue21));
         com.spire.presentation.drawing.transition.BlindsSlideTransition recoveredValue23 = (com.spire.presentation.drawing.transition.BlindsSlideTransition)((java.lang.Object)(recoveredValue22));
         com.spire.presentation.drawing.transition.BlindsSlideTransition recoveredValue24 = recoveredValue23;
         if (recoveredValue23 == null) {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
            com.spire.presentation.drawing.transition.TransitionDirection recoveredValue25 = ((com.spire.presentation.drawing.transition.BlindsSlideTransition)(recoveredValue24)).getDirection();
            com.spire.presentation.drawing.transition.TransitionDirection recoveredValue26 = com.spire.presentation.drawing.transition.TransitionDirection.VERTICAL;
            if (((java.lang.Object)(recoveredValue25)) != ((java.lang.Object)(recoveredValue26))) {
               byte recoveredValue27 = (byte)(0);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue27));
               return;
            } else {
               byte recoveredValue28 = (byte)(1);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue28));
               return;
            }
         } else {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
            com.spire.presentation.drawing.transition.TransitionDirection recoveredValue29 = ((com.spire.presentation.drawing.transition.BlindsSlideTransition)(recoveredValue24)).getDirection();
            com.spire.presentation.drawing.transition.TransitionDirection recoveredValue30 = com.spire.presentation.drawing.transition.TransitionDirection.VERTICAL;
            if (((java.lang.Object)(recoveredValue29)) != ((java.lang.Object)(recoveredValue30))) {
               byte recoveredValue31 = (byte)(0);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue31));
               return;
            } else {
               byte recoveredValue32 = (byte)(1);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue32));
               return;
            }
         }
         }
         case 5: case 6: {
         com.spire.presentation.drawing.transition.Transition recoveredValue33 = ((com.spire.presentation.drawing.transition.SlideShowTransition)(arg0)).getValue();
         java.lang.Class recoveredValue34 = com.spire.presentation.packages.sprnfr.class;
         java.lang.Object recoveredValue35 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue33), (java.lang.Class)(recoveredValue34));
         com.spire.presentation.packages.sprnfr recoveredValue36 = (com.spire.presentation.packages.sprnfr)((java.lang.Object)(recoveredValue35));
         com.spire.presentation.packages.sprnfr recoveredValue37 = recoveredValue36;
         if (recoveredValue36 == null) {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
            int[] recoveredValue38 = com.spire.presentation.packages.sprdky.spr_u2020_;
            com.spire.presentation.drawing.transition.TransitionEightDirection recoveredValue39 = ((com.spire.presentation.packages.sprnfr)(recoveredValue37)).spr_u3181__u2506_();
            int recoveredValue40 = ((com.spire.presentation.drawing.transition.TransitionEightDirection)(recoveredValue39)).ordinal();
            int recoveredValue41 = recoveredValue38[recoveredValue40];
            switch (recoveredValue41) {
               case 1: {
               com.spire.presentation.packages.sprfzx recoveredValue42 = (com.spire.presentation.packages.sprfzx)(arg1);
               looprecoveredValue43: while (true) {
                  if (!(0 != 0)) {
                     ((com.spire.presentation.packages.sprfzx)(recoveredValue42)).spr_u215D__u2585_((byte)((byte)(6)));
                     return;
                  }
                  com.spire.presentation.packages.sprfzx recoveredValue44 = (com.spire.presentation.packages.sprfzx)(recoveredValue42);
                  recoveredValue42 = recoveredValue44;
                  continue looprecoveredValue43;
               }
               }
               case 2: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(4)));
               return;
               }
               case 3: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(7)));
               return;
               }
               case 4: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(5)));
               return;
               }
               case 5: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(0)));
               return;
               }
               case 6: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(1)));
               return;
               }
               case 7: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(3)));
               return;
               }
               case 8: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(2)));
               return;
               }
               default: {
               return;
               }
            }
         } else {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
            int[] recoveredValue45 = com.spire.presentation.packages.sprdky.spr_u2020_;
            com.spire.presentation.drawing.transition.TransitionEightDirection recoveredValue46 = ((com.spire.presentation.packages.sprnfr)(recoveredValue37)).spr_u3181__u2506_();
            int recoveredValue47 = ((com.spire.presentation.drawing.transition.TransitionEightDirection)(recoveredValue46)).ordinal();
            int recoveredValue48 = recoveredValue45[recoveredValue47];
            switch (recoveredValue48) {
               case 1: {
               com.spire.presentation.packages.sprfzx recoveredValue49 = (com.spire.presentation.packages.sprfzx)(arg1);
               looprecoveredValue50: while (true) {
                  if (!(0 != 0)) {
                     ((com.spire.presentation.packages.sprfzx)(recoveredValue49)).spr_u215D__u2585_((byte)((byte)(6)));
                     return;
                  }
                  com.spire.presentation.packages.sprfzx recoveredValue51 = (com.spire.presentation.packages.sprfzx)(recoveredValue49);
                  recoveredValue49 = recoveredValue51;
                  continue looprecoveredValue50;
               }
               }
               case 2: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(4)));
               return;
               }
               case 3: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(7)));
               return;
               }
               case 4: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(5)));
               return;
               }
               case 5: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(0)));
               return;
               }
               case 6: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(1)));
               return;
               }
               case 7: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(3)));
               return;
               }
               case 8: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(2)));
               return;
               }
               default: {
               return;
               }
            }
         }
         }
         case 7: {
         com.spire.presentation.drawing.transition.Transition recoveredValue52 = ((com.spire.presentation.drawing.transition.SlideShowTransition)(arg0)).getValue();
         java.lang.Class recoveredValue53 = com.spire.presentation.drawing.transition.OptionalBlackTransition.class;
         java.lang.Object recoveredValue54 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue52), (java.lang.Class)(recoveredValue53));
         com.spire.presentation.drawing.transition.OptionalBlackTransition recoveredValue55 = (com.spire.presentation.drawing.transition.OptionalBlackTransition)((java.lang.Object)(recoveredValue54));
         com.spire.presentation.drawing.transition.OptionalBlackTransition recoveredValue56 = recoveredValue55;
         if (recoveredValue55 == null) {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
            boolean recoveredValue57 = ((com.spire.presentation.drawing.transition.OptionalBlackTransition)(recoveredValue56)).getFromBlack();
            if ((recoveredValue57 ? 1 : 0) == 0) {
               byte recoveredValue58 = (byte)(0);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue58));
               return;
            } else {
               byte recoveredValue59 = (byte)(1);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue59));
               return;
            }
         } else {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
            boolean recoveredValue60 = ((com.spire.presentation.drawing.transition.OptionalBlackTransition)(recoveredValue56)).getFromBlack();
            if ((recoveredValue60 ? 1 : 0) == 0) {
               byte recoveredValue61 = (byte)(0);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue61));
               return;
            } else {
               byte recoveredValue62 = (byte)(1);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue62));
               return;
            }
         }
         }
         case 8: {
         com.spire.presentation.drawing.transition.Transition recoveredValue63 = ((com.spire.presentation.drawing.transition.SlideShowTransition)(arg0)).getValue();
         java.lang.Class recoveredValue64 = com.spire.presentation.drawing.transition.OptionalBlackTransition.class;
         java.lang.Object recoveredValue65 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue63), (java.lang.Class)(recoveredValue64));
         com.spire.presentation.drawing.transition.OptionalBlackTransition recoveredValue66 = (com.spire.presentation.drawing.transition.OptionalBlackTransition)((java.lang.Object)(recoveredValue65));
         com.spire.presentation.drawing.transition.OptionalBlackTransition recoveredValue67 = recoveredValue66;
         if (recoveredValue66 == null) {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
            boolean recoveredValue68 = ((com.spire.presentation.drawing.transition.OptionalBlackTransition)(recoveredValue67)).getFromBlack();
            if ((recoveredValue68 ? 1 : 0) == 0) {
               byte recoveredValue69 = (byte)(23);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u2545__u2585_((byte)(recoveredValue69));
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(0)));
               return;
            } else {
               byte recoveredValue70 = (byte)(6);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u2545__u2585_((byte)(recoveredValue70));
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(0)));
               return;
            }
         } else {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
            boolean recoveredValue71 = ((com.spire.presentation.drawing.transition.OptionalBlackTransition)(recoveredValue67)).getFromBlack();
            if ((recoveredValue71 ? 1 : 0) == 0) {
               byte recoveredValue72 = (byte)(23);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u2545__u2585_((byte)(recoveredValue72));
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(0)));
               return;
            } else {
               byte recoveredValue73 = (byte)(6);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u2545__u2585_((byte)(recoveredValue73));
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(0)));
               return;
            }
         }
         }
         case 9: case 10: {
         com.spire.presentation.drawing.transition.Transition recoveredValue74 = ((com.spire.presentation.drawing.transition.SlideShowTransition)(arg0)).getValue();
         java.lang.Class recoveredValue75 = com.spire.presentation.drawing.transition.SideDirectionTransition.class;
         java.lang.Object recoveredValue76 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue74), (java.lang.Class)(recoveredValue75));
         com.spire.presentation.drawing.transition.SideDirectionTransition recoveredValue77 = (com.spire.presentation.drawing.transition.SideDirectionTransition)((java.lang.Object)(recoveredValue76));
         com.spire.presentation.drawing.transition.SideDirectionTransition recoveredValue78 = recoveredValue77;
         if (recoveredValue77 == null) {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
            int[] recoveredValue79 = com.spire.presentation.packages.sprdky.spr_u2026_;
            com.spire.presentation.drawing.transition.TransitionSideDirectionType recoveredValue80 = ((com.spire.presentation.drawing.transition.SideDirectionTransition)(recoveredValue78)).getDirection();
            int recoveredValue81 = ((com.spire.presentation.drawing.transition.TransitionSideDirectionType)(recoveredValue80)).ordinal();
            int recoveredValue82 = recoveredValue79[recoveredValue81];
            switch (recoveredValue82) {
               case 1: {
               com.spire.presentation.packages.sprfzx recoveredValue83 = (com.spire.presentation.packages.sprfzx)(arg1);
               looprecoveredValue84: while (true) {
                  if (!(0 != 0)) {
                     ((com.spire.presentation.packages.sprfzx)(recoveredValue83)).spr_u215D__u2585_((byte)((byte)(0)));
                     return;
                  }
                  com.spire.presentation.packages.sprfzx recoveredValue85 = (com.spire.presentation.packages.sprfzx)(recoveredValue83);
                  recoveredValue83 = recoveredValue85;
                  continue looprecoveredValue84;
               }
               }
               case 2: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(1)));
               return;
               }
               case 3: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(3)));
               return;
               }
               case 4: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(2)));
               return;
               }
               default: {
               return;
               }
            }
         } else {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
            int[] recoveredValue86 = com.spire.presentation.packages.sprdky.spr_u2026_;
            com.spire.presentation.drawing.transition.TransitionSideDirectionType recoveredValue87 = ((com.spire.presentation.drawing.transition.SideDirectionTransition)(recoveredValue78)).getDirection();
            int recoveredValue88 = ((com.spire.presentation.drawing.transition.TransitionSideDirectionType)(recoveredValue87)).ordinal();
            int recoveredValue89 = recoveredValue86[recoveredValue88];
            switch (recoveredValue89) {
               case 1: {
               com.spire.presentation.packages.sprfzx recoveredValue90 = (com.spire.presentation.packages.sprfzx)(arg1);
               looprecoveredValue91: while (true) {
                  if (!(0 != 0)) {
                     ((com.spire.presentation.packages.sprfzx)(recoveredValue90)).spr_u215D__u2585_((byte)((byte)(0)));
                     return;
                  }
                  com.spire.presentation.packages.sprfzx recoveredValue92 = (com.spire.presentation.packages.sprfzx)(recoveredValue90);
                  recoveredValue90 = recoveredValue92;
                  continue looprecoveredValue91;
               }
               }
               case 2: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(1)));
               return;
               }
               case 3: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(3)));
               return;
               }
               case 4: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(2)));
               return;
               }
               default: {
               return;
               }
            }
         }
         }
         case 11: {
         com.spire.presentation.drawing.transition.Transition recoveredValue93 = ((com.spire.presentation.drawing.transition.SlideShowTransition)(arg0)).getValue();
         java.lang.Class recoveredValue94 = com.spire.presentation.drawing.transition.SplitSlideTransition.class;
         java.lang.Object recoveredValue95 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue93), (java.lang.Class)(recoveredValue94));
         com.spire.presentation.drawing.transition.SplitSlideTransition recoveredValue96 = (com.spire.presentation.drawing.transition.SplitSlideTransition)((java.lang.Object)(recoveredValue95));
         com.spire.presentation.drawing.transition.SplitSlideTransition recoveredValue97 = recoveredValue96;
         if (recoveredValue96 == null) {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
            com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue98 = ((com.spire.presentation.drawing.transition.SplitSlideTransition)(recoveredValue97)).getDirection();
            com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue99 = com.spire.presentation.drawing.transition.TransitionSplitDirection.HORIZONTAL_IN;
            if (((java.lang.Object)(recoveredValue98)) == ((java.lang.Object)(recoveredValue99))) {
               com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue100 = ((com.spire.presentation.drawing.transition.SplitSlideTransition)(recoveredValue97)).getDirection();
               com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue101 = com.spire.presentation.drawing.transition.TransitionSplitDirection.HORIZONTAL_IN;
               if (((java.lang.Object)(recoveredValue100)) != ((java.lang.Object)(recoveredValue101))) {
                  byte recoveredValue102 = (byte)(0);
                  ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue102));
                  return;
               } else {
                  byte recoveredValue103 = (byte)(1);
                  ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue103));
                  return;
               }
            } else {
               com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue104 = ((com.spire.presentation.drawing.transition.SplitSlideTransition)(recoveredValue97)).getDirection();
               com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue105 = com.spire.presentation.drawing.transition.TransitionSplitDirection.HORIZONTAL_OUT;
               if (!(((java.lang.Object)(recoveredValue104)) != ((java.lang.Object)(recoveredValue105)))) {
                  com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue106 = ((com.spire.presentation.drawing.transition.SplitSlideTransition)(recoveredValue97)).getDirection();
                  com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue107 = com.spire.presentation.drawing.transition.TransitionSplitDirection.HORIZONTAL_IN;
                  if (((java.lang.Object)(recoveredValue106)) != ((java.lang.Object)(recoveredValue107))) {
                     byte recoveredValue108 = (byte)(0);
                     ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue108));
                     return;
                  } else {
                     byte recoveredValue109 = (byte)(1);
                     ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue109));
                     return;
                  }
               }
               com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue110 = ((com.spire.presentation.drawing.transition.SplitSlideTransition)(recoveredValue97)).getDirection();
               com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue111 = com.spire.presentation.drawing.transition.TransitionSplitDirection.VERTICAL_IN;
               if (((java.lang.Object)(recoveredValue110)) != ((java.lang.Object)(recoveredValue111))) {
                  byte recoveredValue112 = (byte)(2);
                  ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue112));
                  return;
               } else {
                  byte recoveredValue113 = (byte)(3);
                  ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue113));
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
            com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue114 = ((com.spire.presentation.drawing.transition.SplitSlideTransition)(recoveredValue97)).getDirection();
            com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue115 = com.spire.presentation.drawing.transition.TransitionSplitDirection.HORIZONTAL_IN;
            if (((java.lang.Object)(recoveredValue114)) == ((java.lang.Object)(recoveredValue115))) {
               com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue116 = ((com.spire.presentation.drawing.transition.SplitSlideTransition)(recoveredValue97)).getDirection();
               com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue117 = com.spire.presentation.drawing.transition.TransitionSplitDirection.HORIZONTAL_IN;
               if (((java.lang.Object)(recoveredValue116)) != ((java.lang.Object)(recoveredValue117))) {
                  byte recoveredValue118 = (byte)(0);
                  ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue118));
                  return;
               } else {
                  byte recoveredValue119 = (byte)(1);
                  ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue119));
                  return;
               }
            } else {
               com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue120 = ((com.spire.presentation.drawing.transition.SplitSlideTransition)(recoveredValue97)).getDirection();
               com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue121 = com.spire.presentation.drawing.transition.TransitionSplitDirection.HORIZONTAL_OUT;
               if (!(((java.lang.Object)(recoveredValue120)) != ((java.lang.Object)(recoveredValue121)))) {
                  com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue122 = ((com.spire.presentation.drawing.transition.SplitSlideTransition)(recoveredValue97)).getDirection();
                  com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue123 = com.spire.presentation.drawing.transition.TransitionSplitDirection.HORIZONTAL_IN;
                  if (((java.lang.Object)(recoveredValue122)) != ((java.lang.Object)(recoveredValue123))) {
                     byte recoveredValue124 = (byte)(0);
                     ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue124));
                     return;
                  } else {
                     byte recoveredValue125 = (byte)(1);
                     ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue125));
                     return;
                  }
               }
               com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue126 = ((com.spire.presentation.drawing.transition.SplitSlideTransition)(recoveredValue97)).getDirection();
               com.spire.presentation.drawing.transition.TransitionSplitDirection recoveredValue127 = com.spire.presentation.drawing.transition.TransitionSplitDirection.VERTICAL_IN;
               if (((java.lang.Object)(recoveredValue126)) != ((java.lang.Object)(recoveredValue127))) {
                  byte recoveredValue128 = (byte)(2);
                  ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue128));
                  return;
               } else {
                  byte recoveredValue129 = (byte)(3);
                  ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue129));
                  return;
               }
            }
         }
         }
         case 12: {
         com.spire.presentation.drawing.transition.Transition recoveredValue130 = ((com.spire.presentation.drawing.transition.SlideShowTransition)(arg0)).getValue();
         java.lang.Class recoveredValue131 = com.spire.presentation.drawing.transition.StripsSlideTransition.class;
         java.lang.Object recoveredValue132 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue130), (java.lang.Class)(recoveredValue131));
         com.spire.presentation.drawing.transition.StripsSlideTransition recoveredValue133 = (com.spire.presentation.drawing.transition.StripsSlideTransition)((java.lang.Object)(recoveredValue132));
         com.spire.presentation.drawing.transition.StripsSlideTransition recoveredValue134 = recoveredValue133;
         if (recoveredValue133 == null) {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
            int[] recoveredValue135 = com.spire.presentation.packages.sprdky.spr_u201D_;
            com.spire.presentation.drawing.transition.TransitionCornerDirection recoveredValue136 = ((com.spire.presentation.drawing.transition.StripsSlideTransition)(recoveredValue134)).getDirection();
            int recoveredValue137 = ((com.spire.presentation.drawing.transition.TransitionCornerDirection)(recoveredValue136)).ordinal();
            int recoveredValue138 = recoveredValue135[recoveredValue137];
            switch (recoveredValue138) {
               case 1: {
               com.spire.presentation.packages.sprfzx recoveredValue139 = (com.spire.presentation.packages.sprfzx)(arg1);
               looprecoveredValue140: while (true) {
                  if (!(0 != 0)) {
                     ((com.spire.presentation.packages.sprfzx)(recoveredValue139)).spr_u215D__u2585_((byte)((byte)(6)));
                     return;
                  }
                  com.spire.presentation.packages.sprfzx recoveredValue141 = (com.spire.presentation.packages.sprfzx)(recoveredValue139);
                  recoveredValue139 = recoveredValue141;
                  continue looprecoveredValue140;
               }
               }
               case 2: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(4)));
               return;
               }
               case 3: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(7)));
               return;
               }
               case 4: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(5)));
               return;
               }
               default: {
               return;
               }
            }
         } else {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
            int[] recoveredValue142 = com.spire.presentation.packages.sprdky.spr_u201D_;
            com.spire.presentation.drawing.transition.TransitionCornerDirection recoveredValue143 = ((com.spire.presentation.drawing.transition.StripsSlideTransition)(recoveredValue134)).getDirection();
            int recoveredValue144 = ((com.spire.presentation.drawing.transition.TransitionCornerDirection)(recoveredValue143)).ordinal();
            int recoveredValue145 = recoveredValue142[recoveredValue144];
            switch (recoveredValue145) {
               case 1: {
               com.spire.presentation.packages.sprfzx recoveredValue146 = (com.spire.presentation.packages.sprfzx)(arg1);
               looprecoveredValue147: while (true) {
                  if (!(0 != 0)) {
                     ((com.spire.presentation.packages.sprfzx)(recoveredValue146)).spr_u215D__u2585_((byte)((byte)(6)));
                     return;
                  }
                  com.spire.presentation.packages.sprfzx recoveredValue148 = (com.spire.presentation.packages.sprfzx)(recoveredValue146);
                  recoveredValue146 = recoveredValue148;
                  continue looprecoveredValue147;
               }
               }
               case 2: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(4)));
               return;
               }
               case 3: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(7)));
               return;
               }
               case 4: {
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)((byte)(5)));
               return;
               }
               default: {
               return;
               }
            }
         }
         }
         case 13: {
         com.spire.presentation.drawing.transition.Transition recoveredValue149 = ((com.spire.presentation.drawing.transition.SlideShowTransition)(arg0)).getValue();
         java.lang.Class recoveredValue150 = com.spire.presentation.drawing.transition.WheelSlideTransition.class;
         java.lang.Object recoveredValue151 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue149), (java.lang.Class)(recoveredValue150));
         com.spire.presentation.drawing.transition.WheelSlideTransition recoveredValue152 = (com.spire.presentation.drawing.transition.WheelSlideTransition)((java.lang.Object)(recoveredValue151));
         com.spire.presentation.drawing.transition.WheelSlideTransition recoveredValue153 = recoveredValue152;
         if (recoveredValue152 == null) {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
            int recoveredValue154 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
            if (recoveredValue154 == 1) {
               com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
               int recoveredValue155 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
               byte recoveredValue156 = (byte)(recoveredValue155);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue156));
               return;
            } else {
               int recoveredValue157 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
               if (recoveredValue157 == 2) {
                  com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                  int recoveredValue158 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                  byte recoveredValue159 = (byte)(recoveredValue158);
                  ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue159));
                  return;
               } else {
                  int recoveredValue160 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                  if (recoveredValue160 == 3) {
                     com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                     int recoveredValue161 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                     byte recoveredValue162 = (byte)(recoveredValue161);
                     ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue162));
                     return;
                  } else {
                     int recoveredValue163 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                     if (recoveredValue163 == 4) {
                        com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                        int recoveredValue164 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                        byte recoveredValue165 = (byte)(recoveredValue164);
                        ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue165));
                        return;
                     } else {
                        int recoveredValue166 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                        if (recoveredValue166 != 8) {
                           com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
                           int recoveredValue167 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                           byte recoveredValue168 = (byte)(recoveredValue167);
                           ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue168));
                           return;
                        } else {
                           com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                           int recoveredValue169 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                           byte recoveredValue170 = (byte)(recoveredValue169);
                           ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue170));
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
            int recoveredValue171 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
            if (recoveredValue171 == 1) {
               com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
               int recoveredValue172 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
               byte recoveredValue173 = (byte)(recoveredValue172);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue173));
               return;
            } else {
               int recoveredValue174 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
               if (recoveredValue174 == 2) {
                  com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                  int recoveredValue175 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                  byte recoveredValue176 = (byte)(recoveredValue175);
                  ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue176));
                  return;
               } else {
                  int recoveredValue177 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                  if (recoveredValue177 == 3) {
                     com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                     int recoveredValue178 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                     byte recoveredValue179 = (byte)(recoveredValue178);
                     ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue179));
                     return;
                  } else {
                     int recoveredValue180 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                     if (recoveredValue180 == 4) {
                        com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                        int recoveredValue181 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                        byte recoveredValue182 = (byte)(recoveredValue181);
                        ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue182));
                        return;
                     } else {
                        int recoveredValue183 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                        if (recoveredValue183 != 8) {
                           com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
                           int recoveredValue184 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                           byte recoveredValue185 = (byte)(recoveredValue184);
                           ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue185));
                           return;
                        } else {
                           com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                           int recoveredValue186 = ((com.spire.presentation.drawing.transition.WheelSlideTransition)(recoveredValue153)).getSpokes();
                           byte recoveredValue187 = (byte)(recoveredValue186);
                           ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue187));
                           return;
                        }
                     }
                  }
               }
            }
         }
         }
         case 14: {
         com.spire.presentation.drawing.transition.Transition recoveredValue188 = ((com.spire.presentation.drawing.transition.SlideShowTransition)(arg0)).getValue();
         java.lang.Class recoveredValue189 = com.spire.presentation.drawing.transition.ZoomSlideTransition.class;
         java.lang.Object recoveredValue190 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue188), (java.lang.Class)(recoveredValue189));
         com.spire.presentation.drawing.transition.ZoomSlideTransition recoveredValue191 = (com.spire.presentation.drawing.transition.ZoomSlideTransition)((java.lang.Object)(recoveredValue190));
         com.spire.presentation.drawing.transition.ZoomSlideTransition recoveredValue192 = recoveredValue191;
         if (recoveredValue191 == null) {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
            com.spire.presentation.drawing.transition.TransitionInOutDirection recoveredValue193 = ((com.spire.presentation.drawing.transition.ZoomSlideTransition)(recoveredValue192)).getDirection();
            com.spire.presentation.drawing.transition.TransitionInOutDirection recoveredValue194 = com.spire.presentation.drawing.transition.TransitionInOutDirection.IN;
            if (((java.lang.Object)(recoveredValue193)) != ((java.lang.Object)(recoveredValue194))) {
               byte recoveredValue195 = (byte)(0);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue195));
               return;
            } else {
               byte recoveredValue196 = (byte)(1);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue196));
               return;
            }
         } else {
            com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
            com.spire.presentation.drawing.transition.TransitionInOutDirection recoveredValue197 = ((com.spire.presentation.drawing.transition.ZoomSlideTransition)(recoveredValue192)).getDirection();
            com.spire.presentation.drawing.transition.TransitionInOutDirection recoveredValue198 = com.spire.presentation.drawing.transition.TransitionInOutDirection.IN;
            if (((java.lang.Object)(recoveredValue197)) != ((java.lang.Object)(recoveredValue198))) {
               byte recoveredValue199 = (byte)(0);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue199));
               return;
            } else {
               byte recoveredValue200 = (byte)(1);
               ((com.spire.presentation.packages.sprfzx)(arg1)).spr_u215D__u2585_((byte)(recoveredValue200));
               return;
            }
         }
         }
         default: {
         return;
         }
      }
   }
}
