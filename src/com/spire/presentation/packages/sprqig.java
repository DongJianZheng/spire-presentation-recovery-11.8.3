package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbhg;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprcs;
import com.spire.presentation.packages.sprgrk;
import com.spire.presentation.packages.sprirk;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmh;
import com.spire.presentation.packages.sprmr;
import com.spire.presentation.packages.sprpl;
import com.spire.presentation.packages.sprqrm;
import com.spire.presentation.packages.sprvkg;
import com.spire.presentation.packages.sprwil;
import com.spire.presentation.packages.sprxyk;
import java.security.SecureRandom;

public class sprqig {
   private sprirk spr_u2020_;
   private SecureRandom spr_u2026_;
   private sprpl spr_u203C_;
   private sprlem spr_u201D_;
   private int spr_u2031_ = 1024;

   public sprmh spr_u2513_/* $VF was: spr┓ */(char[] achar) {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new SecureRandom();
      }

      byte[] abyte1 = new byte[20];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2026_.nextBytes(abyte);
      sprqrm sprqrm = new sprqrm(abyte, this.spr_u2031_);
      sprbj sprbj = sprbhg.spr_u25A9__u2328_/* $VF was: spr▩⌨ */(this.spr_u201D_, this.spr_u203C_, this.spr_u2020_.spr_u257C_/* $VF was: spr╼ */(), sprqrm, achar);
      this.spr_u2020_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprbj);
      return new sprvkg(this, sprqrm, achar);
   }

   public sprqig(sprlem sprlem, sprmr sprmr, sprpl sprpl) {
      this.spr_u201D_ = sprlem;
      this.spr_u2020_ = new sprgrk(sprmr, new sprxyk());
      this.spr_u203C_ = sprpl;
   }

   public sprqig spr_u2517__u2042_/* $VF was: spr┗⁂ */(int i) {
      this.spr_u2031_ = i;
      return this;
   }

   public sprqig(sprlem sprlem, sprmr sprmr) {
      this(sprlem, sprmr, new sprwil());
   }

   public static /* synthetic */ sprlem spr_u2580__u2327_(sprqig arg0) {
        return arg0.spr_u201D_;
    }

   public static com.spire.presentation.packages.sprirk spr_u2157__u2327_(com.spire.presentation.packages.sprqig arg0) {
      com.spire.presentation.packages.sprirk recoveredValue0 = arg0.spr_u2020_;
      return recoveredValue0;
   }
}
