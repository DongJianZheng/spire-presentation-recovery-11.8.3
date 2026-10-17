package com.spire.presentation.packages;

public class sprhny extends sprppx implements sprifa {
   private sprpeja spr_u201D_ = new sprpeja(0, 0, 0, 0);
   public static final int spr_u2031_ = 61456;

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      int a;
      int ax;
      int axx;
      int l;
      sprhny sprhny;
      if (this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */() == 16) {
         sprhny = this;
         a = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         ax = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         axx = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
         l = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      } else {
         ax = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         a = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         axx = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         l = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
         sprhny = this;
      }

      sprhny.spr_u201D_ = new sprpeja(Math.min(a, axx), Math.min(ax, l), Math.abs(axx - a), Math.abs(l - ax));
   }

   @Override
   public void spr_u253E__u2122_/* $VF was: spr┾™ */(int i) {
      this.spr_u201D_.spr_u253E__u2122_/* $VF was: spr┾™ */(i);
   }

   @Override
   public void spr_u2519__u00A7_/* $VF was: spr┙§ */(int i) {
      this.spr_u201D_.spr_u2519__u00A7_/* $VF was: spr┙§ */(i);
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)this.spr_u201D_.spr_u3181_());
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)this.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)(this.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */()));
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)(this.spr_u201D_.spr_u3181_() + this.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));
   }

   public sprpeja spr_u2534__u2026_/* $VF was: spr┴… */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2122__u00A7_/* $VF was: spr™§ */(int i) {
      this.spr_u201D_.spr_u2122__u00A7_/* $VF was: spr™§ */(i);
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 8;
   }

   @Override
   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   @Override
   public void spr_u2504__u00A7_/* $VF was: spr┄§ */(int i) {
      this.spr_u201D_.spr_u2504__u00A7_/* $VF was: spr┄§ */(i);
   }

   @Override
   public int spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
   }

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   @Override
   public int spr_u3181_() {
      return this.spr_u201D_.spr_u3181_();
   }

   public sprhny() {
      super(61456, (byte)0);
   }
}
