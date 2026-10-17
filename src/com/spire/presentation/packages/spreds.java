package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.AnimationMotion;
import com.spire.presentation.drawing.animation.AnimationMotionOrigin;
import com.spire.presentation.drawing.animation.AnimationMotionPathEditMode;
import com.spire.presentation.drawing.animation.MotionCmdPathEx;
import com.spire.presentation.drawing.animation.MotionCommandPathType;
import com.spire.presentation.drawing.animation.MotionPath;
import com.spire.presentation.drawing.animation.MotionPathPointsType;

public class spreds {
   public static void spr_u2509__u2544_/* $VF was: spr┉╄ */(AnimationMotion animationmotion, sprqtt sprqtt) throws sprecr {
      animationmotion.setOrigin(AnimationMotionOrigin.getAnimationMotionOriginFromValue(sprqtt.spr_u2505__u2509_/* $VF was: spr┅┉ */().spr_u2540_/* $VF was: spr╀ */()));
      animationmotion.setPathEditMode(
         AnimationMotionPathEditMode.getAnimationMotionPathEditModeFromValue(sprqtt.spr_uFE3C__u2553_/* $VF was: spr︼╓ */().spr_u2540_/* $VF was: spr╀ */())
      );
      animationmotion.setRelativeAngle(sprqtt.spr_u2120__u2554_/* $VF was: spr℠╔ */());
      animationmotion.setPath(spr_u2510__u2543_/* $VF was: spr┐╃ */(animationmotion, sprqtt.spr_u233C__u224B_/* $VF was: spr⌼≋ */(), sprqtt.spr_u2440__u2553_/* $VF was: spr⑀╓ */()));
      if (sprqtt.spr_u2535__u2556_/* $VF was: spr┵╖ */() != null) {
         animationmotion.spr_u2444__u2539_/* $VF was: spr⑄┹ */(
            new sprsuja(sprqtt.spr_u2535__u2556_/* $VF was: spr┵╖ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprqtt.spr_u2535__u2556_/* $VF was: spr┵╖ */().spr_u3181_())
         );
      }

      if (sprqtt.spr_u3004__u2556_/* $VF was: spr〄╖ */() != null) {
         animationmotion.spr_u233E__u2539_/* $VF was: spr⌾┹ */(
            new sprsuja(sprqtt.spr_u3004__u2556_/* $VF was: spr〄╖ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprqtt.spr_u3004__u2556_/* $VF was: spr〄╖ */().spr_u3181_())
         );
      }

      if (sprqtt.spr_u215E__u2557_/* $VF was: spr⅞╗ */() != null) {
         animationmotion.spr_u250D__u253A_/* $VF was: spr┍┺ */(
            new sprsuja(sprqtt.spr_u215E__u2557_/* $VF was: spr⅞╗ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprqtt.spr_u215E__u2557_/* $VF was: spr⅞╗ */().spr_u3181_())
         );
      }

      if (sprqtt.spr_u25A1__u2554_/* $VF was: spr□╔ */() != null) {
         animationmotion.spr_u2527__u253A_/* $VF was: spr┧┺ */(
            new sprsuja(sprqtt.spr_u25A1__u2554_/* $VF was: spr□╔ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprqtt.spr_u25A1__u2554_/* $VF was: spr□╔ */().spr_u3181_())
         );
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 2;
      int l1 = (2 ^ 5) << 4;
      int i2 = (2 ^ 5) << 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public static void spr_u222E__u2544_/* $VF was: spr∮╄ */(AnimationMotion animationmotion, sprrxs sprrxs, sprybt[] asprybt) throws Exception {
      sprqtt a;
      sprqtt sprqttx = a = (sprqtt)sprrxs.spr_u25A7__u2506_/* $VF was: spr▧┆ */("animMotion").spr_u2514__u2022_/* $VF was: spr└• */();
      asprybt[0] = a.spr_u322D__u20DF__u2555_/* $VF was: spr㈭⃟╕ */();
      a.spr_u2530__u2553_/* $VF was: spr┰╓ */(spryvq.spr_u2535__u2539_/* $VF was: spr┵┹ */(animationmotion.getOrigin().getValue()));
      a.spr_u2550__u2553_/* $VF was: spr═╓ */(sprhbr.spr_u2502__u2539_/* $VF was: spr│┹ */(animationmotion.getPathEditMode().getValue()));
      a.spr_u2592__u2554_/* $VF was: spr▒╔ */(animationmotion.getRelativeAngle());
      a.spr_u2515__u2553_/* $VF was: spr┕╓ */(spr_u222E__u253A_/* $VF was: spr∮┺ */(animationmotion.getPath()));
      sprqttx.spr_u224B__u2553_/* $VF was: spr≋╓ */(spr_u257F__u2539_/* $VF was: spr╿┹ */(animationmotion.getPath()));
      if (!Float.isNaN(animationmotion.spr_u2539__u2539_/* $VF was: spr┹┹ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */())
         && !Float.isNaN(animationmotion.spr_u2539__u2539_/* $VF was: spr┹┹ */().spr_u3181_())) {
         sprcrx.spr_u250E__u2584_/* $VF was: spr┎▄ */(a.spr_u252C__u2553_/* $VF was: spr┬╓ */(), animationmotion.spr_u2539__u2539_/* $VF was: spr┹┹ */());
      }

      if (!Float.isNaN(animationmotion.spr_u233B__u253A_/* $VF was: spr⌻┺ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */())
         && !Float.isNaN(animationmotion.spr_u233B__u253A_/* $VF was: spr⌻┺ */().spr_u3181_())) {
         sprcrx.spr_u250E__u2584_/* $VF was: spr┎▄ */(a.spr_u21AE__u2555_/* $VF was: spr↮╕ */(), animationmotion.spr_u233B__u253A_/* $VF was: spr⌻┺ */());
      }

      if (!Float.isNaN(animationmotion.spr_u2154__u2539_/* $VF was: spr⅔┹ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */())
         && !Float.isNaN(animationmotion.spr_u2154__u2539_/* $VF was: spr⅔┹ */().spr_u3181_())) {
         sprcrx.spr_u250E__u2584_/* $VF was: spr┎▄ */(a.spr_u2555__u2554_/* $VF was: spr╕╔ */(), animationmotion.spr_u2154__u2539_/* $VF was: spr⅔┹ */());
      }

      if (!Float.isNaN(animationmotion.spr_u06E9__u253A_/* $VF was: spr۩┺ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */())
         && !Float.isNaN(animationmotion.spr_u06E9__u253A_/* $VF was: spr۩┺ */().spr_u3181_())) {
         sprcrx.spr_u250E__u2584_/* $VF was: spr┎▄ */(a.spr_u2154__u2554_/* $VF was: spr⅔╔ */(), animationmotion.spr_u06E9__u253A_/* $VF was: spr۩┺ */());
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String spr_u222E__u253A_/* $VF was: spr∮┺ */(MotionPath motionpath) throws sprecr {
      String s = "";

      for (Object __recoveredObject110 : motionpath) { MotionCmdPathEx motioncmdpathex = (MotionCmdPathEx)__recoveredObject110;
         String s1;
         switch (spruyr.spr_u2031_[motioncmdpathex.getCommandType().ordinal()]) {
            case 1:

               s1 = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, (char)(motioncmdpathex.spr_u2109__u2539_/* $VF was: spr℉┹ */() ? 'm' : 'M'));
               break;
            case 2:
               s1 = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, (char)(motioncmdpathex.spr_u2109__u2539_/* $VF was: spr℉┹ */() ? 'l' : 'L'));
               break;
            case 3:
               s1 = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, (char)(motioncmdpathex.spr_u2109__u2539_/* $VF was: spr℉┹ */() ? 'c' : 'C'));
               break;
            case 4:
               s1 = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, (char)(motioncmdpathex.spr_u2109__u2539_/* $VF was: spr℉┹ */() ? 'z' : 'Z'));
               break;
            case 5:
               s1 = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, (char)(motioncmdpathex.spr_u2109__u2539_/* $VF was: spr℉┹ */() ? 'e' : 'E'));
               break;
            default:
               throw new sprecr(sprrfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004Y\u000bTL"));
         }

         s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s1, ' ');
         if (motioncmdpathex.spr_u2593__u00A7_/* $VF was: spr▓§ */() != null) {
            sprsuja[] a;
            int i = (a = motioncmdpathex.spr_u2593__u00A7_/* $VF was: spr▓§ */()).length;

            int ax;
            for (int k = ax = 0; k < i; k = ax) {
               float axx = a[ax].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
               float axxx = a[ax].spr_u3181_();
               s1 = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, Float.valueOf(axx).toString() + ' ');
               StringBuilder stringbuilder = new StringBuilder().insert(0, Float.valueOf(axxx).toString()).append(' ');
               ax++;
               s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s1, stringbuilder.toString());
            }
         }
      }

      return sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String spr_u257F__u2539_/* $VF was: spr╿┹ */(MotionPath motionpath) throws sprecr {
      String s = "";

      for (Object __recoveredObject158 : motionpath) { MotionCmdPathEx motioncmdpathex = (MotionCmdPathEx)__recoveredObject158;
         switch (spruyr.spr_u201D_[motioncmdpathex.spr_u2521__u2539_/* $VF was: spr┡┹ */().ordinal()]) {
            case 1:

               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 'A');
               break;
            case 2:
               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 'F');
               break;
            case 3:
               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 'T');
               break;
            case 4:
               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 'S');
               break;
            case 5:
               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 'a');
               break;
            case 6:
               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 'f');
               break;
            case 7:
               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 't');
               break;
            case 8:
               s = sprraia.spr_u2501__u222B__uFEFF__u2014_/* $VF was: spr━∫﻿— */(s, 's');
            case 9:
               break;
            default:
               throw new sprecr(sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("d'k*,"));
         }
      }

      return sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
   }

   public static MotionPath spr_u2510__u2543_/* $VF was: spr┐╃ */(AnimationMotion animationmotion, String s, String s1) throws sprecr {
      MotionPath motionpath = new MotionPath();
      int i = 0;
      String s2 = s == null ? "" : sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      int j = s2.length();
      int k = 0;
      int l = 0;

      for (int j1 = i; j1 != j; j1 = i) {
         int i1 = 0;
         MotionCommandPathType motioncommandpathtype = MotionCommandPathType.MOVE_TO;
         switch (s2.charAt(i)) {
            case 'C':

               k++;
               motioncommandpathtype = MotionCommandPathType.CURVE_TO;
               break;
            case 'E':
               motioncommandpathtype = MotionCommandPathType.END;
               break;
            case 'L':
               k++;
               motioncommandpathtype = MotionCommandPathType.LINE_TO;
               break;
            case 'M':
               k++;
               motioncommandpathtype = MotionCommandPathType.MOVE_TO;
               break;
            case 'Z':
               motioncommandpathtype = MotionCommandPathType.CLOSE_LOOP;
               break;
            case 'c':
               k++;
               i1 = 1;
               motioncommandpathtype = MotionCommandPathType.CURVE_TO;
               break;
            case 'l':
               k++;
               i1 = 1;
               motioncommandpathtype = MotionCommandPathType.LINE_TO;
               break;
            case 'm':
               k++;
               i1 = 1;
               motioncommandpathtype = MotionCommandPathType.MOVE_TO;
               break;
            default:
               throw new sprecr(sprrfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("7V\tV\rOB[\rU\u000fY\f\\L"));
         }

         MotionPathPointsType motionpathpointstype = MotionPathPointsType.NONE;
         if (s1 != null && s1.length() > 0 && k != l) {
            l = k;
            switch (s1.charAt(l - 1)) {
               case 'A':

                  motionpathpointstype = MotionPathPointsType.AUTO;
                  break;
               case 'F':
                  motionpathpointstype = MotionPathPointsType.CORNER;
                  break;
               case 'S':
                  motionpathpointstype = MotionPathPointsType.SMOOTH;
                  break;
               case 'T':
                  motionpathpointstype = MotionPathPointsType.STRAIGHT;
                  break;
               case 'a':
                  motionpathpointstype = MotionPathPointsType.CURVE_AUTO;
                  break;
               case 'f':
                  motionpathpointstype = MotionPathPointsType.CURVE_CORNER;
                  break;
               case 's':
                  motionpathpointstype = MotionPathPointsType.CURVE_SMOOTH;
                  break;
               case 't':
                  motionpathpointstype = MotionPathPointsType.CURVE_STRAIGHT;
                  break;
               default:
                  throw new sprecr(sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("W(i(m1\"%m+o'l\","));
            }
         }

         int[] aint1 = new int[1];
         boolean flag = true;
         aint1[0] = i;
         int[] aint = aint1;
         motionpath.spr_u2505__u253A_/* $VF was: spr┅┺ */(motioncommandpathtype, spr_u2449__u2539_/* $VF was: spr⑉┹ */(s2, s1, aint), motionpathpointstype, i1 != 0);
         i = aint[0];
      }

      return motionpath;
   }

   private static com.spire.presentation.packages.sprsuja[] spr_u2449__u2539_(java.lang.String arg0, java.lang.String arg1, int[] arg2) {
      int recoveredValue0 = arg2[0];
      char recoveredValue1 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue0));
      if (recoveredValue1 == 90) {
         int recoveredValue2 = arg2[0];
         int recoveredValue3 = (recoveredValue2 + 1);
         arg2[0] = recoveredValue3;
         looprecoveredValue4: while (true) {
            int recoveredValue5 = arg2[0];
            int recoveredValue6 = (recoveredValue5 + 1);
            int recoveredValue7 = ((java.lang.String)(arg0)).length();
            if (recoveredValue6 >= recoveredValue7) {
               return (com.spire.presentation.packages.sprsuja[])(null);
            } else {
               int recoveredValue8 = arg2[0];
               int recoveredValue9 = (recoveredValue8 + 1);
               arg2[0] = recoveredValue9;
               char recoveredValue10 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue9));
               if (recoveredValue10 == 32) {
                  continue looprecoveredValue4;
               } else {
                  return (com.spire.presentation.packages.sprsuja[])(null);
               }
            }
         }
      } else {
         int recoveredValue11 = arg2[0];
         char recoveredValue12 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue11));
         if (recoveredValue12 == 122) {
            int recoveredValue13 = arg2[0];
            int recoveredValue14 = (recoveredValue13 + 1);
            arg2[0] = recoveredValue14;
            looprecoveredValue15: while (true) {
               int recoveredValue16 = arg2[0];
               int recoveredValue17 = (recoveredValue16 + 1);
               int recoveredValue18 = ((java.lang.String)(arg0)).length();
               if (recoveredValue17 >= recoveredValue18) {
                  return (com.spire.presentation.packages.sprsuja[])(null);
               } else {
                  int recoveredValue19 = arg2[0];
                  int recoveredValue20 = (recoveredValue19 + 1);
                  arg2[0] = recoveredValue20;
                  char recoveredValue21 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue20));
                  if (recoveredValue21 == 32) {
                     continue looprecoveredValue15;
                  } else {
                     return (com.spire.presentation.packages.sprsuja[])(null);
                  }
               }
            }
         } else {
            int recoveredValue22 = arg2[0];
            char recoveredValue23 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue22));
            if (recoveredValue23 == 69) {
               int recoveredValue24 = arg2[0];
               int recoveredValue25 = (recoveredValue24 + 1);
               arg2[0] = recoveredValue25;
               looprecoveredValue26: while (true) {
                  int recoveredValue27 = arg2[0];
                  int recoveredValue28 = (recoveredValue27 + 1);
                  int recoveredValue29 = ((java.lang.String)(arg0)).length();
                  if (recoveredValue28 >= recoveredValue29) {
                     return (com.spire.presentation.packages.sprsuja[])(null);
                  } else {
                     int recoveredValue30 = arg2[0];
                     int recoveredValue31 = (recoveredValue30 + 1);
                     arg2[0] = recoveredValue31;
                     char recoveredValue32 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue31));
                     if (recoveredValue32 == 32) {
                        continue looprecoveredValue26;
                     } else {
                        return (com.spire.presentation.packages.sprsuja[])(null);
                     }
                  }
               }
            } else {
               int recoveredValue33 = arg2[0];
               char recoveredValue34 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue33));
               if (recoveredValue34 != 101) {
                  java.util.ArrayList recoveredValue36 = new java.util.ArrayList();
                  java.util.ArrayList recoveredValue37 = recoveredValue36;
                  java.lang.String recoveredValue38 = (java.lang.String)(arg0);
                  looprecoveredValue39: while (true) {
                     int recoveredValue40 = arg2[0];
                     char recoveredValue41 = ((java.lang.String)(recoveredValue38)).charAt((int)(recoveredValue40));
                     boolean recoveredValue42 = java.lang.Character.isDigit((char)(recoveredValue41));
                     if ((recoveredValue42 ? 1 : 0) != 0) {
                        looprecoveredValue43: while (true) {
                           int recoveredValue44 = arg2[0];
                           char recoveredValue45 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue44));
                           boolean recoveredValue46 = java.lang.Character.isLetter((char)(recoveredValue45));
                           if ((recoveredValue46 ? 1 : 0) != 0) {
                              com.spire.presentation.packages.sprsuja[] recoveredValue47 = new com.spire.presentation.packages.sprsuja[0];
                              java.lang.Object[] recoveredValue48 = ((java.util.ArrayList)(recoveredValue37)).toArray((java.lang.Object[])(recoveredValue47));
                              com.spire.presentation.packages.sprsuja[] recoveredValue49 = (com.spire.presentation.packages.sprsuja[])((java.lang.Object)(recoveredValue48));
                              com.spire.presentation.packages.sprsuja[] recoveredValue50 = (com.spire.presentation.packages.sprsuja[])((java.lang.Object)(recoveredValue49));
                              return (com.spire.presentation.packages.sprsuja[])(recoveredValue50);
                           } else {
                              int recoveredValue51 = arg2[0];
                              int recoveredValue52 = (recoveredValue51 + 1);
                              int recoveredValue53 = ((java.lang.String)(arg0)).length();
                              if (recoveredValue52 >= recoveredValue53) {
                                 com.spire.presentation.packages.sprsuja[] recoveredValue54 = new com.spire.presentation.packages.sprsuja[0];
                                 java.lang.Object[] recoveredValue55 = ((java.util.ArrayList)(recoveredValue37)).toArray((java.lang.Object[])(recoveredValue54));
                                 com.spire.presentation.packages.sprsuja[] recoveredValue56 = (com.spire.presentation.packages.sprsuja[])((java.lang.Object)(recoveredValue55));
                                 com.spire.presentation.packages.sprsuja[] recoveredValue57 = (com.spire.presentation.packages.sprsuja[])((java.lang.Object)(recoveredValue56));
                                 return (com.spire.presentation.packages.sprsuja[])(recoveredValue57);
                              } else {
                                 int recoveredValue58 = arg2[0];
                                 int recoveredValue59 = ((java.lang.String)(arg0)).indexOf((int)(32), (int)(recoveredValue58));
                                 int recoveredValue60 = recoveredValue59;
                                 int recoveredValue61 = arg2[0];
                                 int recoveredValue62 = arg2[0];
                                 int recoveredValue63 = arg2[0];
                                 int recoveredValue64 = (recoveredValue60 - recoveredValue63);
                                 int recoveredValue65 = (recoveredValue62 + recoveredValue64);
                                 java.lang.String recoveredValue66 = ((java.lang.String)(arg0)).substring((int)(recoveredValue61), (int)(recoveredValue65));
                                 java.lang.String recoveredValue67 = recoveredValue66;
                                 int recoveredValue68 = (recoveredValue60 + 1);
                                 arg2[0] = recoveredValue68;
                                 int recoveredValue69 = arg2[0];
                                 int recoveredValue70 = ((java.lang.String)(arg0)).indexOf((int)(32), (int)(recoveredValue69));
                                 int recoveredValue71 = recoveredValue70;
                                 int recoveredValue77;
                                 joinrecoveredValue72: {
                           if (recoveredValue70 != -1) {
                                    recoveredValue77 = (int)(recoveredValue71);
                                    break joinrecoveredValue72;
                                 } else {
                                    int recoveredValue74 = ((java.lang.String)(arg0)).length();
                                    int recoveredValue75 = recoveredValue74;
                                    recoveredValue77 = (int)(recoveredValue75);
                                    break joinrecoveredValue72;
                                 }
                                 }
                                 int recoveredValue78 = arg2[0];
                                 int recoveredValue79 = arg2[0];
                                 int recoveredValue80 = arg2[0];
                                 int recoveredValue81 = (recoveredValue77 - recoveredValue80);
                                 int recoveredValue82 = (recoveredValue79 + recoveredValue81);
                                 java.lang.String recoveredValue83 = ((java.lang.String)(arg0)).substring((int)(recoveredValue78), (int)(recoveredValue82));
                                 java.lang.String recoveredValue84 = recoveredValue83;
                                 arg2[0] = recoveredValue77;
                                 com.spire.presentation.packages.sprsuja recoveredValue90 = new com.spire.presentation.packages.sprsuja((float)((com.spire.presentation.packages.sprpaia.spr_u258C__u215A_((java.lang.String)(recoveredValue67), (com.spire.presentation.packages.sprcta)((com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_()))))), (float)((com.spire.presentation.packages.sprpaia.spr_u258C__u215A_((java.lang.String)(recoveredValue84), (com.spire.presentation.packages.sprcta)((com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_()))))));
                                 com.spire.presentation.packages.sprsuja recoveredValue91 = recoveredValue90;
                                 boolean recoveredValue92 = ((java.util.ArrayList)(recoveredValue37)).add((java.lang.Object)(recoveredValue91));
                                 int recoveredValue93 = ((java.lang.String)(arg0)).length();
                                 if (recoveredValue77 != recoveredValue93) {
                                    looprecoveredValue94: while (true) {
                                       int recoveredValue95 = arg2[0];
                                       int recoveredValue96 = (recoveredValue95 + 1);
                                       int recoveredValue97 = ((java.lang.String)(arg0)).length();
                                       if (recoveredValue96 >= recoveredValue97) {
                                          continue looprecoveredValue43;
                                       } else {
                                          int recoveredValue98 = arg2[0];
                                          int recoveredValue99 = (recoveredValue98 + 1);
                                          arg2[0] = recoveredValue99;
                                          char recoveredValue100 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue99));
                                          if (recoveredValue100 == 32) {
                                             continue looprecoveredValue94;
                                          } else {
                                             continue looprecoveredValue43;
                                          }
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprsuja[] recoveredValue101 = new com.spire.presentation.packages.sprsuja[0];
                                    java.lang.Object[] recoveredValue102 = ((java.util.ArrayList)(recoveredValue37)).toArray((java.lang.Object[])(recoveredValue101));
                                    com.spire.presentation.packages.sprsuja[] recoveredValue103 = (com.spire.presentation.packages.sprsuja[])((java.lang.Object)(recoveredValue102));
                                    com.spire.presentation.packages.sprsuja[] recoveredValue104 = (com.spire.presentation.packages.sprsuja[])((java.lang.Object)(recoveredValue103));
                                    return (com.spire.presentation.packages.sprsuja[])(recoveredValue104);
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue105 = arg2[0];
                        char recoveredValue106 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue105));
                        if (recoveredValue106 == 45) {
                           looprecoveredValue107: while (true) {
                              int recoveredValue108 = arg2[0];
                              char recoveredValue109 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue108));
                              boolean recoveredValue110 = java.lang.Character.isLetter((char)(recoveredValue109));
                              if ((recoveredValue110 ? 1 : 0) != 0) {
                                 com.spire.presentation.packages.sprsuja[] recoveredValue111 = new com.spire.presentation.packages.sprsuja[0];
                                 java.lang.Object[] recoveredValue112 = ((java.util.ArrayList)(recoveredValue37)).toArray((java.lang.Object[])(recoveredValue111));
                                 com.spire.presentation.packages.sprsuja[] recoveredValue113 = (com.spire.presentation.packages.sprsuja[])((java.lang.Object)(recoveredValue112));
                                 com.spire.presentation.packages.sprsuja[] recoveredValue114 = (com.spire.presentation.packages.sprsuja[])((java.lang.Object)(recoveredValue113));
                                 return (com.spire.presentation.packages.sprsuja[])(recoveredValue114);
                              } else {
                                 int recoveredValue115 = arg2[0];
                                 int recoveredValue116 = (recoveredValue115 + 1);
                                 int recoveredValue117 = ((java.lang.String)(arg0)).length();
                                 if (recoveredValue116 >= recoveredValue117) {
                                    com.spire.presentation.packages.sprsuja[] recoveredValue118 = new com.spire.presentation.packages.sprsuja[0];
                                    java.lang.Object[] recoveredValue119 = ((java.util.ArrayList)(recoveredValue37)).toArray((java.lang.Object[])(recoveredValue118));
                                    com.spire.presentation.packages.sprsuja[] recoveredValue120 = (com.spire.presentation.packages.sprsuja[])((java.lang.Object)(recoveredValue119));
                                    com.spire.presentation.packages.sprsuja[] recoveredValue121 = (com.spire.presentation.packages.sprsuja[])((java.lang.Object)(recoveredValue120));
                                    return (com.spire.presentation.packages.sprsuja[])(recoveredValue121);
                                 } else {
                                    int recoveredValue122 = arg2[0];
                                    int recoveredValue123 = ((java.lang.String)(arg0)).indexOf((int)(32), (int)(recoveredValue122));
                                    int recoveredValue124 = recoveredValue123;
                                    int recoveredValue125 = arg2[0];
                                    int recoveredValue126 = arg2[0];
                                    int recoveredValue127 = arg2[0];
                                    int recoveredValue128 = (recoveredValue124 - recoveredValue127);
                                    int recoveredValue129 = (recoveredValue126 + recoveredValue128);
                                    java.lang.String recoveredValue130 = ((java.lang.String)(arg0)).substring((int)(recoveredValue125), (int)(recoveredValue129));
                                    java.lang.String recoveredValue131 = recoveredValue130;
                                    int recoveredValue132 = (recoveredValue124 + 1);
                                    arg2[0] = recoveredValue132;
                                    int recoveredValue133 = arg2[0];
                                    int recoveredValue134 = ((java.lang.String)(arg0)).indexOf((int)(32), (int)(recoveredValue133));
                                    int recoveredValue135 = recoveredValue134;
                                    int recoveredValue141;
                                    joinrecoveredValue136: {
                              if (recoveredValue134 != -1) {
                                       recoveredValue141 = (int)(recoveredValue135);
                                       break joinrecoveredValue136;
                                    } else {
                                       int recoveredValue138 = ((java.lang.String)(arg0)).length();
                                       int recoveredValue139 = recoveredValue138;
                                       recoveredValue141 = (int)(recoveredValue139);
                                       break joinrecoveredValue136;
                                    }
                                    }
                                    int recoveredValue142 = arg2[0];
                                    int recoveredValue143 = arg2[0];
                                    int recoveredValue144 = arg2[0];
                                    int recoveredValue145 = (recoveredValue141 - recoveredValue144);
                                    int recoveredValue146 = (recoveredValue143 + recoveredValue145);
                                    java.lang.String recoveredValue147 = ((java.lang.String)(arg0)).substring((int)(recoveredValue142), (int)(recoveredValue146));
                                    java.lang.String recoveredValue148 = recoveredValue147;
                                    arg2[0] = recoveredValue141;
                                    com.spire.presentation.packages.sprsuja recoveredValue154 = new com.spire.presentation.packages.sprsuja((float)((com.spire.presentation.packages.sprpaia.spr_u258C__u215A_((java.lang.String)(recoveredValue131), (com.spire.presentation.packages.sprcta)((com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_()))))), (float)((com.spire.presentation.packages.sprpaia.spr_u258C__u215A_((java.lang.String)(recoveredValue148), (com.spire.presentation.packages.sprcta)((com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_()))))));
                                    com.spire.presentation.packages.sprsuja recoveredValue155 = recoveredValue154;
                                    boolean recoveredValue156 = ((java.util.ArrayList)(recoveredValue37)).add((java.lang.Object)(recoveredValue155));
                                    int recoveredValue157 = ((java.lang.String)(arg0)).length();
                                    if (recoveredValue141 != recoveredValue157) {
                                       looprecoveredValue158: while (true) {
                                          int recoveredValue159 = arg2[0];
                                          int recoveredValue160 = (recoveredValue159 + 1);
                                          int recoveredValue161 = ((java.lang.String)(arg0)).length();
                                          if (recoveredValue160 >= recoveredValue161) {
                                             continue looprecoveredValue107;
                                          } else {
                                             int recoveredValue162 = arg2[0];
                                             int recoveredValue163 = (recoveredValue162 + 1);
                                             arg2[0] = recoveredValue163;
                                             char recoveredValue164 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue163));
                                             if (recoveredValue164 == 32) {
                                                continue looprecoveredValue158;
                                             } else {
                                                continue looprecoveredValue107;
                                             }
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprsuja[] recoveredValue165 = new com.spire.presentation.packages.sprsuja[0];
                                       java.lang.Object[] recoveredValue166 = ((java.util.ArrayList)(recoveredValue37)).toArray((java.lang.Object[])(recoveredValue165));
                                       com.spire.presentation.packages.sprsuja[] recoveredValue167 = (com.spire.presentation.packages.sprsuja[])((java.lang.Object)(recoveredValue166));
                                       com.spire.presentation.packages.sprsuja[] recoveredValue168 = (com.spire.presentation.packages.sprsuja[])((java.lang.Object)(recoveredValue167));
                                       return (com.spire.presentation.packages.sprsuja[])(recoveredValue168);
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue169 = arg2[0];
                           int recoveredValue170 = (recoveredValue169 + 1);
                           int recoveredValue171 = ((java.lang.String)(arg0)).length();
                           if (recoveredValue170 >= recoveredValue171) {
                              com.spire.presentation.packages.sprecr recoveredValue175 = new com.spire.presentation.packages.sprecr((java.lang.String)((com.spire.presentation.packages.sprajp.spr_u2156__u201C_((java.lang.String)(("$p)i#lfr'v.,"))))));
                              java.lang.String recoveredValue176 = (java.lang.String)(arg0);
                              recoveredValue38 = recoveredValue176;
                              continue looprecoveredValue39;
                           } else {
                              int recoveredValue177 = arg2[0];
                              int recoveredValue178 = (recoveredValue177 + 1);
                              arg2[0] = recoveredValue178;
                              java.lang.String recoveredValue179 = (java.lang.String)(arg0);
                              recoveredValue38 = recoveredValue179;
                              continue looprecoveredValue39;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue180 = arg2[0];
                  int recoveredValue181 = (recoveredValue180 + 1);
                  arg2[0] = recoveredValue181;
                  looprecoveredValue182: while (true) {
                     int recoveredValue183 = arg2[0];
                     int recoveredValue184 = (recoveredValue183 + 1);
                     int recoveredValue185 = ((java.lang.String)(arg0)).length();
                     if (recoveredValue184 >= recoveredValue185) {
                        return (com.spire.presentation.packages.sprsuja[])(null);
                     } else {
                        int recoveredValue186 = arg2[0];
                        int recoveredValue187 = (recoveredValue186 + 1);
                        arg2[0] = recoveredValue187;
                        char recoveredValue188 = ((java.lang.String)(arg0)).charAt((int)(recoveredValue187));
                        if (recoveredValue188 == 32) {
                           continue looprecoveredValue182;
                        } else {
                           return (com.spire.presentation.packages.sprsuja[])(null);
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
