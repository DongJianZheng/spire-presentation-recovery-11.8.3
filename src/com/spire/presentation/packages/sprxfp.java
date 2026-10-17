package com.spire.presentation.packages;


import com.spire.presentation.packages.sprabp;
import com.spire.presentation.packages.sprahp;
import com.spire.presentation.packages.sprpcp;
import com.spire.presentation.packages.sprqsp;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprukp;
import com.spire.presentation.packages.sprzlp;
import java.util.Comparator;

@sprtea
public class sprxfp implements Comparator {
   private sprukp spr_u201D_;
   private sprqsp spr_u2031_;

   public sprxfp(sprukp sprukp) {
      this.spr_u201D_ = sprukp;
      this.spr_u2031_ = new sprqsp();
   }

   @Override
   public int compare(Object object, Object object1) {
      sprahp sprahpx = (sprahp)object;
      sprahp sprahpx__local18_14 = (sprahp)object1;
      int i = 0;
      if (sprpcp.spr_u00AE__u2528_/* $VF was: spr®┨ */(sprahpx__local18_14.spr_u2583_/* $VF was: spr▃ */()) && sprpcp.spr_u00AE__u2528_/* $VF was: spr®┨ */(sprahpx__local18_14.spr_u2583_/* $VF was: spr▃ */())
         || sprpcp.spr_u25A8__u2528_/* $VF was: spr▨┨ */(sprahpx__local18_14.spr_u2583_/* $VF was: spr▃ */()) && sprpcp.spr_u25A8__u2528_/* $VF was: spr▨┨ */(sprahpx__local18_14.spr_u2583_/* $VF was: spr▃ */())) {
         i = sprahpx__local18_14.spr_u252D__u2013_/* $VF was: spr┭– */() - sprahpx__local18_14.spr_u252D__u2013_/* $VF was: spr┭– */();
      }

      if (i == 0) {
         i = sprahpx__local18_14.spr_u2583_/* $VF was: spr▃ */() - sprahpx__local18_14.spr_u2583_/* $VF was: spr▃ */();
      }

      if (i != 0) {
         return i;
      }

      float f = this.spr_u25A6__u2520_/* $VF was: spr▦┠ */(sprahpx__local18_14);
      float f1 = this.spr_u25A6__u2520_/* $VF was: spr▦┠ */(sprahpx__local18_14);
      return sprrgga.spr_u250E__u2042__uFEFF__u2014_/* $VF was: spr┎⁂﻿— */(f - f1);
   }

   private float spr_u25A6__u2520_(com.spire.presentation.packages.sprahp arg0) {
      com.spire.presentation.packages.sprqsp recoveredValue0 = ((com.spire.presentation.packages.sprxfp)(this)).spr_u2031_;
      double recoveredValue1 = ((com.spire.presentation.packages.sprqsp)(recoveredValue0)).spr_u2580__u2521_((java.lang.Object)(arg0));
      double recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = com.spire.presentation.packages.sprqsp.spr_u250E__u2529_((double)(recoveredValue1));
      if ((recoveredValue3 ? 1 : 0) != 0) {
         float recoveredValue4 = 3.4028234663852886e+38F;
         int recoveredValue5 = 0;
         float recoveredValue6 = (float)(recoveredValue4);
         int recoveredValue7 = (int)(recoveredValue5);
         int recoveredValue8 = (int)(0);
         looprecoveredValue9: while (true) {
            int recoveredValue10 = ((com.spire.presentation.packages.sprahp)(arg0)).spr_u2593__u00AC_();
            if (recoveredValue8 >= recoveredValue10) {
               com.spire.presentation.packages.sprqsp recoveredValue11 = ((com.spire.presentation.packages.sprxfp)(this)).spr_u2031_;
               double recoveredValue12 = (double)(recoveredValue6);
               ((com.spire.presentation.packages.sprqsp)(recoveredValue11)).spr_u2508__u2522_((java.lang.Object)(arg0), (double)(recoveredValue12));
               return (float)(recoveredValue6);
            } else {
               com.spire.presentation.packages.sprabp recoveredValue13 = ((com.spire.presentation.packages.sprahp)(arg0)).spr_u2534_((int)(recoveredValue7));
               com.spire.presentation.packages.sprabp recoveredValue14 = recoveredValue13;
               int recoveredValue15 = 0;
               float recoveredValue16 = (float)(recoveredValue6);
               int recoveredValue17 = (int)(recoveredValue15);
               int recoveredValue18 = (int)(0);
               looprecoveredValue19: while (true) {
                  int recoveredValue20 = ((com.spire.presentation.packages.sprabp)(recoveredValue14)).spr_u2593__u00AC_();
                  if (recoveredValue18 >= recoveredValue20) {
                     int recoveredValue21 = recoveredValue7 + (1);
                     float recoveredValue22 = (float)(recoveredValue16);
                     int recoveredValue23 = (int)(recoveredValue21);
                     int recoveredValue24 = (int)(recoveredValue21);
                     recoveredValue6 = recoveredValue22;
                     recoveredValue7 = recoveredValue23;
                     recoveredValue8 = recoveredValue24;
                     continue looprecoveredValue9;
                  } else {
                     com.spire.presentation.packages.sprukp recoveredValue25 = ((com.spire.presentation.packages.sprabp)(recoveredValue14)).spr_u2534_((int)(recoveredValue17));
                     com.spire.presentation.packages.sprukp recoveredValue26 = ((com.spire.presentation.packages.sprxfp)(this)).spr_u201D_;
                     float recoveredValue27 = com.spire.presentation.packages.sprzlp.spr_u251A__u2520_((com.spire.presentation.packages.sprukp)(recoveredValue25), (com.spire.presentation.packages.sprukp)(recoveredValue26));
                     float recoveredValue28 = recoveredValue27;
                     int recoveredValue29 = (recoveredValue27 < recoveredValue16 ? -1 : recoveredValue27 == recoveredValue16 ? 0 : 1);
                     if (recoveredValue29 >= 0) {
                        int recoveredValue30 = recoveredValue17 + (1);
                        float recoveredValue31 = (float)(recoveredValue16);
                        int recoveredValue32 = (int)(recoveredValue30);
                        int recoveredValue33 = (int)(recoveredValue30);
                        recoveredValue16 = recoveredValue31;
                        recoveredValue17 = recoveredValue32;
                        recoveredValue18 = recoveredValue33;
                        continue looprecoveredValue19;
                     } else {
                        float recoveredValue34 = recoveredValue28;
                        int recoveredValue35 = recoveredValue17 + (1);
                        float recoveredValue36 = (float)(recoveredValue34);
                        int recoveredValue37 = (int)(recoveredValue35);
                        int recoveredValue38 = (int)(recoveredValue35);
                        recoveredValue16 = recoveredValue36;
                        recoveredValue17 = recoveredValue37;
                        recoveredValue18 = recoveredValue38;
                        continue looprecoveredValue19;
                     }
                  }
               }
            }
         }
      } else {
         float recoveredValue39 = (float)(recoveredValue2);
         return (float)(recoveredValue39);
      }
   }
}
