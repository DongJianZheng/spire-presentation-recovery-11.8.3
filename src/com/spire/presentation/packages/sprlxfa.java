package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Graphics2D;
import java.io.IOException;

public class sprlxfa extends sprdega {
   private Color spr_u2031_;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      Graphics2D graphics2d;
      Color color = (graphics2d = sprocga.spr_u2243__u2026_/* $VF was: spr≃… */()).getBackground();

      try {
         graphics2d.setBackground(this.spr_u2031_);
         graphics2d.clearRect(0, 0, sprocga.spr_uFE3B_.width, sprocga.spr_uFE3B_.height);
      } catch (Throwable throwable) {
         graphics2d.setBackground(color);
         throw throwable;
      }

      graphics2d.setBackground(color);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      i += 4;
      int i1 = i + 4;
      int k = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      if (k != 16) {
         throw new sprrofa(
            new StringBuilder()
               .insert(0, sprdaka.spr_u2156__u201C_/* $VF was: spr⅖“ */("WX}YlD{Uj\u0016mBlC}BkD{\u0016[{XiNzKeAuRs_d$\u0016x_{Zz\u00169EwL{\u0011>\u000b>"))
               .append(k)
               .append(sprhsaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a9WdIe\u001as_1\ni\u000b!\u0013"))
               .toString()
         );
      }

      i = i1 + 4;
      int l = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i1);
      if (l != 4) {
         throw new sprrofa(
            new StringBuilder()
               .insert(0, sprdaka.spr_u2156__u201C_/* $VF was: spr⅖“ */("WX}YlD{Uj\u0016mBlC}BkD{\u0016[{XiNzKeAuRs_d$\u0016x_{Zz\u00169R\u007fB\u007fewL{\u0011>\u000b>"))
               .append(l)
               .append(sprhsaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a9WdIe\u001as_1\ni\n%\u0013"))
               .toString()
         );
      }

      int j1 = i + 4;
      this.spr_u2031_ = sprjsfa.spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(abyte, i);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      return 0;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 16;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 16393;
   }
}
