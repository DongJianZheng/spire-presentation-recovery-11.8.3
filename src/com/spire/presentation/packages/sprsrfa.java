package com.spire.presentation.packages;

import java.awt.Color;
import java.io.IOException;

public final class sprsrfa extends sprpofa {
   public sprzwfa spr_u201D_;
   private Color spr_u2031_ = null;

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprubga sprubga = this.spr_u201D_.spr_u2503__u2046__uFEFF__u2014_/* $VF was: spr┃⁆﻿— */();
      sprocga.spr_u2585__u2021__uFEFF__u2014_/* $VF was: spr▅‡﻿— */(sprubga);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   public sprsrfa(sprzwfa sprzwfa) {
      this.spr_u201D_ = sprzwfa;
   }

   public Color spr_u2532__u2020__uFEFF__u2014_/* $VF was: spr┲†﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      return this.spr_u201D_.spr_u233A__u2021__uFEFF__u2014_/* $VF was: spr⌺‡﻿— */(abyte, i);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      this.spr_u201D_ = new sprzwfa();
      this.spr_u201D_.spr_u2509__u2020__uFEFF__u2014_/* $VF was: spr┉†﻿— */(abyte, i);
   }

   public static sprsrfa spr_u2525__u2020__uFEFF__u2014_/* $VF was: spr┥†﻿— */(spricja spricja) {
      byte b0 = 0;
      Color color = Color.BLACK;
      int i = 0;
      if (spricja instanceof sprmrja) {
         b0 = 2;
         sprmrja sprmrja;
         if ((sprmrja = (sprmrja)spricja).spr_u2158__u2527_/* $VF was: spr⅘┧ */() <= 6) {
            i = sprmrja.spr_u2158__u2527_/* $VF was: spr⅘┧ */();
         }

         color = sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(sprmrja.spr_u203C__u2026_/* $VF was: spr‼… */());
      } else if (spricja instanceof sprpgja) {
         color = sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(((sprpgja)spricja).spr_u224C__u00B6_/* $VF was: spr≌¶ */());
      }

      sprsrfa sprsrfa = new sprsrfa(b0, color, i);
      if (spricja instanceof sprmrja) {
         sprsrfa.spr_u2031_ = sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(((sprmrja)spricja).spr_u253B__u2026_/* $VF was: spr┻… */());
      }

      return sprsrfa;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return this.spr_u201D_.spr_u2502__u2020__uFEFF__u2014_/* $VF was: spr│†﻿— */();
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 764;
   }

   public sprsrfa(int i, Color color, int j) {
      this.spr_u201D_ = new sprzwfa(j, color, i);
   }

   public sprvrfa spr_u2026__u2020__uFEFF__u2014_/* $VF was: spr…†﻿— */() {
      return new sprvrfa(this.spr_u201D_.spr_u00AE_);
   }

   public sprsrfa() {
   }
}
