package com.spire.presentation.packages;

import java.io.InputStream;
import javax.crypto.Cipher;

public class sprlvg implements sprbg {
   public final javax.crypto.Cipher spr_u201D_;
   public final sprcyg spr_u2031_;

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      return new sprsvj(inputstream, this.spr_u201D_);
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u201D_.getBlockSize();
   }

   @Override
   public sprsm spr_u2153__uFEFF__u2014_/* $VF was: spr⅓﻿— */() {
      return new sprwrg();
   }

   public sprlvg(sprcyg sprcyg, Cipher cipher) {
      this.spr_u2031_ = sprcyg;
      this.spr_u201D_ = cipher;
   }
}
