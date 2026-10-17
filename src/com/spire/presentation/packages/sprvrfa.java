package com.spire.presentation.packages;

import java.awt.Color;
import java.io.IOException;

public final class sprvrfa extends sprpofa {
   public short spr_u246B_;
   public short spr_u232C_;
   public Color spr_u2031_;

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 2;
      this.spr_u232C_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i = k + 4;
      this.spr_u246B_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k);
      this.spr_u2031_ = sprjsfa.spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(abyte, i);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 10;
   }

   public sprvrfa() {
   }

   public sprvrfa(Color color) {
      this.spr_u2031_ = color;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u232C_);
      i = j + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, this.spr_u246B_);
      int k = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u246B_);
      sprjsfa.spr_u253F__u2021__uFEFF__u2014_/* $VF was: spr┿‡﻿— */(abyte, k, this.spr_u2031_);
      return k + 4;
   }

   @Override
   public void spr_u2550__u2018_(com.spire.presentation.packages.sprocga arg0, com.spire.presentation.packages.sprgsfa arg1, int arg2) throws com.spire.presentation.packages.sprrofa {
      com.spire.presentation.packages.sprxyfa recoveredValue5 = new com.spire.presentation.packages.sprxyfa((java.awt.Stroke)((com.spire.presentation.packages.sprxyfa.spr_u2539__u2020__uFEFF__u2014_((int)((this.spr_u232C_)), (int)((this.spr_u246B_))))), (java.awt.Color)((this.spr_u2031_)));
      com.spire.presentation.packages.sprxyfa recoveredValue6 = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprocga)(arg0)).spr_u2585__u2021__uFEFF__u2014_((java.lang.Object)(recoveredValue6));
      super.spr_u2550__u2018_((com.spire.presentation.packages.sprocga)(arg0), (com.spire.presentation.packages.sprgsfa)(arg1), (int)(arg2));
      return;
   }

   public sprvrfa(sprfnfa sprfnfa) {
      this.spr_u2031_ = sprfnfa.spr_u2020_.spr_u00AE_;
      this.spr_u232C_ = (short)sprfnfa.spr_u2026_;
      this.spr_u246B_ = (short)sprfnfa.spr_u2031_;
   }

   public sprvrfa(sprfvja sprfvja) {
      this.spr_u2031_ = sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(sprfvja.spr_u224C__u00B6_/* $VF was: spr≌¶ */());
      short short1 = 0;
      switch (sprfvja.spr_u2547__u00A9_/* $VF was: spr╇© */()) {
         case 0:

            short1 = 8192;
            break;
         case 1:
            short1 = 4096;
      }

      byte b0 = 0;
      sprvrfa sprvrfa;
      switch (sprfvja.spr_u257F__u2527_/* $VF was: spr╿┧ */()) {
         case 0:

            short1 = 512;
            sprvrfa = this;
            break;
         case 1:
            short1 = 256;
         default:
            sprvrfa = this;
      }

      sprvrfa.spr_u232C_ = (short)(sprfvja.spr_u252E__u00A7_/* $VF was: spr┮§ */() | short1 | b0);
      this.spr_u246B_ = (short)sprfvja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 762;
   }
}
