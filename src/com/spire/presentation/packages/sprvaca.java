package com.spire.presentation.packages;

import com.spire.presentation.FileFormat;
import java.util.concurrent.Callable;

public class sprvaca implements Callable {
   private boolean spr_u2018_;
   private spralq spr_u2020_;
   private sprjhca spr_u2026_;
   private FileFormat spr_u203C_;
   private sprnwba spr_u201D_;
   private sprkrz spr_u2031_;

   @Override
   public Object call() throws Exception {
      sprphja sprphja = new sprphja(
         (float)sprnmp.spr_u2522__u2523_/* $VF was: spr┢┣ */(this.spr_u201D_.getPresentation().getSlideSize().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(), 72.0),
         (float)sprnmp.spr_u2522__u2523_/* $VF was: spr┢┣ */(this.spr_u201D_.getPresentation().getSlideSize().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 72.0)
      );
      sprsqn a = new sprsqn(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      sprmrn ax = this.spr_u201D_.spr_u2514__u2153_/* $VF was: spr└⅓ */(this.spr_u2018_, this.spr_u2031_, this.spr_u2020_, this.spr_u2026_, this.spr_u203C_);
      if (this.spr_u201D_.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2556__u2155_/* $VF was: spr╖⅕ */()) {
         a = new sprsqn(this.spr_u201D_.spr_u2042_, sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + this.spr_u201D_.spr_u201D_);
      }

      a.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(ax);
      spreen spreen = new sprpdja();
      spronn axx = new spronn(new sprolp());
      axx.spr_u2328__u2508_/* $VF was: spr⌨┈ */(true);
      axx.spr_u222E__u2508_/* $VF was: spr∮┈ */(false);
      sprlas axxx = new sprlas(spreen, axx);
      axxx.spr_u215A__u2507_/* $VF was: spr⅚┇ */();
      axxx.spr_u2580__u2507_/* $VF was: spr▀┇ */(a);
      axxx.spr_u322E__u20DE__u00AC_/* $VF was: spr㈮⃞¬ */();
      byte[] axxxx = sprmvo.spr_u25A2__u2516_/* $VF was: spr▢┖ */(spreen);
      spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      return axxxx;
   }

   public sprvaca(sprnwba sprnwba, boolean i, sprkrz sprkrz, spralq spralq, sprjhca sprjhca, FileFormat fileformat) {
      this.spr_u201D_ = sprnwba;
      this.spr_u2018_ = (boolean)i;
      this.spr_u2031_ = sprkrz;
      this.spr_u2020_ = spralq;
      this.spr_u2026_ = sprjhca;
      this.spr_u203C_ = fileformat;
   }
}
