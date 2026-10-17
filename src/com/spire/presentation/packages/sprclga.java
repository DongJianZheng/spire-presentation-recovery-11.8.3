package com.spire.presentation.packages;

public class sprclga extends sprnhga {
   private sprnhga spr_u201D_;
   private sprnhga spr_u2031_;

   @Override
   public boolean spr_u2122__u2030__uFEFF__u2014_/* $VF was: spr™‰﻿— */() {
      return this.spr_u201D_.spr_u2122__u2030__uFEFF__u2014_/* $VF was: spr™‰﻿— */() ? this.spr_u2031_.spr_u2122__u2030__uFEFF__u2014_/* $VF was: spr™‰﻿— */() : false;
   }

   @Override
   public void spr_u322D__u20DF__u203C__uFEFF__u2014_/* $VF was: spr㈭⃟‼﻿— */(sprwvn sprwvn) {
      this.spr_u201D_.spr_u322D__u20DF__u203C__uFEFF__u2014_/* $VF was: spr㈭⃟‼﻿— */(sprwvn);
      this.spr_u2031_.spr_u322D__u20DF__u203C__uFEFF__u2014_/* $VF was: spr㈭⃟‼﻿— */(sprwvn);
   }

   @Override
   public sprnhga spr_u257A__u203C__uFEFF__u2014_/* $VF was: spr╺‼﻿— */(String s, String s1) {
      sprnhga sprnhga;
      if ((sprnhga = this.spr_u201D_.spr_u257A__u203C__uFEFF__u2014_/* $VF was: spr╺‼﻿— */(s, s1)) != sprnhga.spr_u254B__u2030__uFEFF__u2014_/* $VF was: spr╋‰﻿— */()) {
         return (this.spr_u201D_ = sprnhga) instanceof sprynga ? this.spr_u2031_ : this;
      } else {
         return !this.spr_u201D_.spr_u2122__u2030__uFEFF__u2014_/* $VF was: spr™‰﻿— */() ? sprnhga.spr_u254B__u2030__uFEFF__u2014_/* $VF was: spr╋‰﻿— */() : this.spr_u2031_.spr_u257A__u203C__uFEFF__u2014_/* $VF was: spr╺‼﻿— */(s, s1);
      }
   }

   @Override
   public boolean spr_u2511__u203C__uFEFF__u2014_/* $VF was: spr┑‼﻿— */() {
      if (this.spr_u201D_.spr_u2511__u203C__uFEFF__u2014_/* $VF was: spr┑‼﻿— */()) {
         return this.spr_u2031_.spr_u2122__u2030__uFEFF__u2014_/* $VF was: spr™‰﻿— */();
      } else {
         return !this.spr_u201D_.spr_u2122__u2030__uFEFF__u2014_/* $VF was: spr™‰﻿— */() ? false : this.spr_u2031_.spr_u2511__u203C__uFEFF__u2014_/* $VF was: spr┑‼﻿— */();
      }
   }

      public sprclga(com.spire.presentation.packages.sprkqga arg0, com.spire.presentation.packages.sprnhga arg1, com.spire.presentation.packages.sprnhga arg2) {
      super((com.spire.presentation.packages.sprkqga)(arg0));
      this.spr_u201D_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }

}
