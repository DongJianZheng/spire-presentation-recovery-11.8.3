package com.spire.presentation.packages;

import java.awt.color.ColorSpace;
import java.awt.color.ICC_ColorSpace;
import java.awt.color.ICC_Profile;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;

public final class sprjnea {
   private static WeakReference<ICC_Profile> spr_u2020_ = new WeakReference<>(null);
   public static final int spr_u2026_ = 5000;
   public static final int spr_u203C_ = 5001;
   private static final Map<sprmcea, ICC_ColorSpace> spr_u201D_ = new sprpeea<>(16);
   private static WeakReference<ICC_Profile> spr_u2031_ = new WeakReference<>(null);

   @Deprecated
   public static boolean spr_u253D__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┽﻿—﻿— */(ICC_Profile icc_profile) {
      return sprdcea.spr_u253D__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┽﻿—﻿— */(icc_profile);
   }

   public static java.awt.color.ICC_ColorSpace spr_u2594__u2120_(byte[] arg0) {
      com.spire.presentation.packages.sprmcea recoveredValue1 = new com.spire.presentation.packages.sprmcea((byte[])(arg0));
      java.awt.color.ICC_ColorSpace recoveredValue2 = com.spire.presentation.packages.sprjnea.spr_u2539__u2120_((com.spire.presentation.packages.sprmcea)(recoveredValue1));
      return (java.awt.color.ICC_ColorSpace)(recoveredValue2);
   }

   public static java.awt.color.ICC_ColorSpace spr_u2518__u2120_(java.awt.color.ICC_Profile arg0) {
      java.lang.String recoveredValue0 = "'w8c>i2";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprccb.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      java.lang.Object recoveredValue2 = com.spire.presentation.packages.sprdhea.spr_u2042__u2121_((java.lang.Object)(arg0), (java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprdcea.spr_u3180__u2018_((java.awt.color.ICC_Profile)(arg0));
      byte[] recoveredValue3 = com.spire.presentation.packages.sprdcea.spr_u2502__u2120_((java.awt.color.ICC_Profile)(arg0));
      byte[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((java.awt.color.ICC_Profile)(arg0)).getColorSpaceType();
      java.awt.color.ICC_ColorSpace recoveredValue6 = com.spire.presentation.packages.sprjnea.spr_u2512__uFEFF__u2014__uFEFF__u2014_((int)(recoveredValue5), (byte[])(recoveredValue4));
      java.awt.color.ICC_ColorSpace recoveredValue7 = recoveredValue6;
      if (!(recoveredValue7 == null)) {
         return (java.awt.color.ICC_ColorSpace)(recoveredValue7);
      }
      java.awt.color.ICC_ColorSpace recoveredValue8 = com.spire.presentation.packages.sprjnea.spr_u215F__u2120_((java.awt.color.ICC_Profile)(arg0), (byte[])(recoveredValue4));
      return (java.awt.color.ICC_ColorSpace)(recoveredValue8);
   }

   public static void spr_u253A__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┺﻿—﻿— */(ICC_ColorSpace icc_colorspace) {
      float[] afloat = new float[3];
      boolean flag = true;
      afloat[0] = 0.999F;
      afloat[1] = 0.5F;
      afloat[2] = 0.001F;
      icc_colorspace.fromRGB(afloat);
      icc_colorspace.getProfile().getData();
   }

   public static ICC_ColorSpace spr_u2512__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┒﻿—﻿— */(int i, byte[] abyte) {
      if (i == 5 && Arrays.equals(abyte, sprnmea.spr_u2031_)) {
         return (ICC_ColorSpace)ColorSpace.getInstance(1000);
      } else if (i == 6 && Arrays.equals(abyte, sproeea.spr_u2031_)) {
         return (ICC_ColorSpace)ColorSpace.getInstance(1003);
      } else if (i == 13 && Arrays.equals(abyte, sprccea.spr_u2031_)) {
         return (ICC_ColorSpace)ColorSpace.getInstance(1002);
      } else if (i == 5 && Arrays.equals(abyte, sprqeea.spr_u2031_)) {
         return (ICC_ColorSpace)ColorSpace.getInstance(1004);
      } else {
         return i == 0 && Arrays.equals(abyte, sprjcea.spr_u2031_) ? (ICC_ColorSpace)ColorSpace.getInstance(1001) : null;
      }
   }


   private sprjnea() {
      super();
      return;
   }

   private static java.awt.color.ICC_ColorSpace spr_u215F__u2120_(java.awt.color.ICC_Profile arg0, byte[] arg1) {
      com.spire.presentation.packages.sprmcea recoveredValue1 = new com.spire.presentation.packages.sprmcea((byte[])(arg1));
      com.spire.presentation.packages.sprmcea recoveredValue2 = recoveredValue1;
      java.util.Map recoveredValue3 = com.spire.presentation.packages.sprjnea.spr_u201D_;
      java.util.Map recoveredValue4 = recoveredValue3;
      java.awt.color.ICC_ColorSpace recoveredValue26;
      java.awt.color.ICC_ColorSpace recoveredValue27;
      monitorExitrecoveredValue5: {
synchronized ((java.lang.Object)(recoveredValue3)) {
      java.awt.color.ICC_ColorSpace recoveredValue6 = com.spire.presentation.packages.sprjnea.spr_u2539__u2120_((com.spire.presentation.packages.sprmcea)(recoveredValue2));
      java.awt.color.ICC_ColorSpace recoveredValue7 = recoveredValue6;
      java.awt.color.ICC_ColorSpace recoveredValue24;
      joinrecoveredValue8: {
if (recoveredValue6 != null) {
         recoveredValue24 = (java.awt.color.ICC_ColorSpace)(recoveredValue7);
         break joinrecoveredValue8;
      } else {
         java.awt.color.ICC_ColorSpace recoveredValue11 = new java.awt.color.ICC_ColorSpace((java.awt.color.ICC_Profile)(arg0));
         java.awt.color.ICC_ColorSpace recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprjnea.spr_u253A__uFEFF__u2014__uFEFF__u2014_((java.awt.color.ICC_ColorSpace)(recoveredValue11));
         java.util.Map recoveredValue13 = com.spire.presentation.packages.sprjnea.spr_u201D_;
         java.lang.Object recoveredValue14 = ((java.util.Map)(recoveredValue13)).put((java.lang.Object)(recoveredValue2), (java.lang.Object)(recoveredValue12));
         boolean recoveredValue15 = com.spire.presentation.packages.sprdcea.spr_u257A__u2018_();
         if ((recoveredValue15 ? 1 : 0) == 0) {
            recoveredValue24 = (java.awt.color.ICC_ColorSpace)(recoveredValue12);
            break joinrecoveredValue8;
         } else {
            java.util.Map recoveredValue17 = com.spire.presentation.packages.sprjnea.spr_u201D_;
            com.spire.presentation.packages.sprmcea recoveredValue21 = new com.spire.presentation.packages.sprmcea((byte[])((com.spire.presentation.packages.sprdcea.spr_u2502__u2120_((java.awt.color.ICC_Profile)((((java.awt.color.ICC_ColorSpace)(recoveredValue12)).getProfile()))))));
            java.lang.Object recoveredValue22 = ((java.util.Map)(recoveredValue17)).put((java.lang.Object)(recoveredValue21), (java.lang.Object)(recoveredValue12));
            recoveredValue24 = (java.awt.color.ICC_ColorSpace)(recoveredValue12);
            break joinrecoveredValue8;
         }
      }
      }
      recoveredValue26 = (java.awt.color.ICC_ColorSpace)(recoveredValue24);
recoveredValue27 = (java.awt.color.ICC_ColorSpace)(recoveredValue24);
      break monitorExitrecoveredValue5;

      }
      }
      return (java.awt.color.ICC_ColorSpace)(recoveredValue27);
   }

   private static java.awt.color.ICC_ColorSpace spr_u2539__u2120_(com.spire.presentation.packages.sprmcea arg0) {
      java.util.Map recoveredValue0 = com.spire.presentation.packages.sprjnea.spr_u201D_;
      java.util.Map recoveredValue1 = recoveredValue0;
      java.awt.color.ICC_ColorSpace recoveredValue7;
      monitorExitrecoveredValue2: {
synchronized ((java.lang.Object)(recoveredValue0)) {
      java.util.Map recoveredValue3 = com.spire.presentation.packages.sprjnea.spr_u201D_;
      java.lang.Object recoveredValue4 = ((java.util.Map)(recoveredValue3)).get((java.lang.Object)(arg0));
      java.awt.color.ICC_ColorSpace recoveredValue5 = (java.awt.color.ICC_ColorSpace)((java.lang.Object)(recoveredValue4));
      recoveredValue7 = (java.awt.color.ICC_ColorSpace)(recoveredValue5);
      break monitorExitrecoveredValue2;

      }
      }
      return (java.awt.color.ICC_ColorSpace)(recoveredValue7);
   }
}
