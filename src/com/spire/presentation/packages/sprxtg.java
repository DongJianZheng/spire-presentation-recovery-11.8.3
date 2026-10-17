package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcyg;
import com.spire.presentation.packages.sprdhea;
import com.spire.presentation.packages.sprfbh;
import com.spire.presentation.packages.sprgwg;
import com.spire.presentation.packages.sprkhi;
import com.spire.presentation.packages.sprmrg;
import com.spire.presentation.packages.sprnrg;
import com.spire.presentation.packages.sprrd;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrul;
import com.spire.presentation.packages.sprth;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprxil;
import java.security.Provider;

public class sprxtg implements sprrd {
   private sprth spr_u2026_;
   private final char[] spr_u203C_;
   private sprmrg spr_u201D_;
   private sprcyg spr_u2031_ = new sprcyg(new sprrul());

   public sprxtg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprcyg(new sprxil(s));
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      }

      return this;
   }

   @Override
   public sprgwg spr_u2122__uFEFF__u2014_/* $VF was: spr™﻿— */(String s) throws sprtqg {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = this.spr_u201D_.spr_u2535__u2013_/* $VF was: spr┵– */();
      }

      return s.indexOf(sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u001fR")) >= 0 ? new sprfbh(this, this.spr_u203C_, this.spr_u2026_) : new sprnrg(this, this.spr_u203C_, this.spr_u2026_);
   }

   public sprxtg(char[] achar, sprth sprth) {
      this.spr_u203C_ = achar;
      this.spr_u2026_ = sprth;
   }

   public sprxtg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprcyg(new sprkhi(provider));
      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      }

      return this;
   }

   public sprxtg(char[] achar) {
      this.spr_u203C_ = achar;
      this.spr_u201D_ = new sprmrg();
   }

   public static /* synthetic */ sprcyg spr_u258B__u2326_(sprxtg arg0) {
        return arg0.spr_u2031_;
    }
}
