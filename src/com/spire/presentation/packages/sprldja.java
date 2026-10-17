package com.spire.presentation.packages;

import java.io.File;
import java.util.Date;

@sprrsa
public abstract class sprldja {
   public boolean spr_u2026_ = false;
   public String spr_u203C_;
   private static sprgtja spr_u201D_ = new sprgtja(1601, 1, 1);
   public String spr_u2031_ = null;

   public void spr_u253B__u2326__uFEFF__u2014_/* $VF was: spr┻⌦﻿— */() {
      this.spr_u252A__u2326__uFEFF__u2014_/* $VF was: spr┪⌦﻿— */(true);
   }

   public abstract boolean spr_u00B6__u2512_/* $VF was: spr¶┒ */();

   public void spr_u252A__u2326__uFEFF__u2014_/* $VF was: spr┪⌦﻿— */(boolean i) {
      if (!this.spr_u2026_ || i) {
         this.spr_u2026_ = true;
      }
   }

   public String spr_u2551__u250C_/* $VF was: spr║┌ */() {
      return this.spr_u2031_;
   }

   public void spr_u253F__u2326__uFEFF__u2014_/* $VF was: spr┿⌦﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("path");
      }

      if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() == 0) {
         throw new sprquha(sprmbba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\bi\u0003$\u0016=\u001fi\u0000 \n,F'\u0007$\u0003i\u000f:F'\t=F?\u0007%\u000f-H"));
      }
   }

   public abstract void spr_u252D__u250E_/* $VF was: spr┭┎ */();

   public sprgtja spr_u215F__u2326__uFEFF__u2014_/* $VF was: spr⅟⌦﻿— */() {
      sprgtja sprgtja = spr_u201D_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
      File file1;
      if (this.spr_u2031_ != null && (file1 = new File(this.spr_u2031_)).isFile()) {
         long i = file1.lastModified();
         sprgtja = sprgtja.spr_u2021__u2444__uFEFF__u2014_/* $VF was: spr‡⑄﻿— */(new Date(i));
      }

      return sprgtja;
   }

   public abstract String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();

   public String spr_u222D__u222B_/* $VF was: spr∭∫ */() {
      return sprazia.spr_u2541__u2326__uFEFF__u2014_/* $VF was: spr╁⌦﻿— */(this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }
}
