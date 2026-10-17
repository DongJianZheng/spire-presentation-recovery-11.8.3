package com.spire.presentation.packages;

import java.io.IOException;

public final class sprdiea {
   private int spr_u201D_;
   private final sprzkea[] spr_u2031_;

   public void spr_u2510__u2121_/* $VF was: spr┐℡ */(sprvfea sprvfea, boolean i, boolean j) throws IOException {
      this.spr_u201D_ = sprvfea.spr_u232E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌮﻿—﻿— */(7);
      boolean flag = false;
      sprpdea sprpdea;
      int k = (sprpdea = spr_u25A6__u2121_/* $VF was: spr▦℡ */(sprvfea, 0)).spr_u2031_;
      flag = flag || sprpdea.spr_u201D_;
      int l = (sprpdea = spr_u25A6__u2121_/* $VF was: spr▦℡ */(sprvfea, 0)).spr_u2031_;
      flag = flag || sprpdea.spr_u201D_;
      int i1 = (sprpdea = spr_u25A6__u2121_/* $VF was: spr▦℡ */(sprvfea, 0)).spr_u2031_;
      flag = flag || sprpdea.spr_u201D_;
      int j1 = (sprpdea = spr_u25A6__u2121_/* $VF was: spr▦℡ */(sprvfea, 0)).spr_u2031_;
      flag = flag || sprpdea.spr_u201D_;
      int k1 = (sprpdea = spr_u25A6__u2121_/* $VF was: spr▦℡ */(sprvfea, 0)).spr_u2031_;
      if (!flag && !sprpdea.spr_u201D_) {
         boolean flag1 = false;
      } else {
         boolean flag2 = true;
      }

      sprzkea[] asprzkea = this.spr_u2031_;
      int l1 = this.spr_u2031_.length;

      int i2;
      for (int j2 = i2 = 0; j2 < l1; j2 = i2) {
         sprzkea sprzkeax = asprzkea[i2];
         sprzkea sprzkeax__local34_18 = sprzkeax;
         if (!i) {
            sprzkeax__local34_18.spr_u215A__u2121_/* $VF was: spr⅚℡ */(this.spr_u201D_);
         } else {
            if (!j) {
               sprzkeax__local34_18.spr_u215A__u2121_/* $VF was: spr⅚℡ */(sprzkeax__local34_18.spr_u2159__u2121_/* $VF was: spr⅙℡ */() + this.spr_u201D_);
            }

         }

         sprzkeax__local34_18.spr_u2440__u2120_/* $VF was: spr⑀℠ */(k);
         sprzkeax__local34_18.spr_u2109__u2122_/* $VF was: spr℉™ */(l);
         i2++;
         sprzkeax__local34_18.spr_u2526__u2121_/* $VF was: spr┦℡ */(i1);
         sprzkeax__local34_18.spr_u2326__u2121_/* $VF was: spr⌦℡ */(j1);
         sprzkeax__local34_18.spr_u3181__u2121_/* $VF was: sprㆁ℡ */(k1);
      }
   }

   public sprzkea[] spr_u2539__u2121_/* $VF was: spr┹℡ */() {
      return this.spr_u2031_;
   }

   public sprdiea() {
      sprzkea[] asprzkea1 = new sprzkea[4];
      boolean flag = true;
      this.spr_u2031_ = asprzkea1;

      int i;
      for (int k = i = 0; k < 4; k = i) {
         sprzkea[] asprzkea = this.spr_u2031_;
         int j = i;
         sprzkea sprzkea = new sprzkea();
         i++;
         asprzkea[j] = sprzkea;
      }
   }

   private static sprpdea spr_u25A6__u2121_(sprvfea arg0, int arg1) throws IOException {
      sprpdea var2 = new sprpdea();
      var2.spr_u2031_ = 0;
      var2.spr_u201D_ = false;
      if (arg0.spr_u2018__u2517_() > 0) {
         var2.spr_u2031_ = arg0.spr_u232E__uFEFF__u2014__uFEFF__u2014_(4);
         if (arg0.spr_u2018__u2517_() > 0) {
            var2.spr_u2031_ = -var2.spr_u2031_;
         }
      }

      if (var2.spr_u2031_ != arg1) {
         var2.spr_u201D_ = true;
      }

      return var2;
   }
}
