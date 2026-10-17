package com.spire.presentation.packages;

import java.lang.Character.UnicodeBlock;

public class sprmsha extends sprekha {
   public final sprmvha spr_u201D_;
   public final java.lang.Character.UnicodeBlock spr_u2031_;

   public sprmsha(sprmvha sprmvha, UnicodeBlock unicodeblock) {
      super(null);
      this.spr_u201D_ = sprmvha;
      this.spr_u2031_ = unicodeblock;
   }

   @Override
   public boolean spr_u2120__u21AE__uFEFF__u2014_/* $VF was: spr℠↮﻿— */(int i) {
      return this.spr_u2031_ == UnicodeBlock.of(i);
   }
}
