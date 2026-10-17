package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprrqd implements sprch {
   private sprvi spr_u201D_;
   private sprpa spr_u2031_;

   public sprrqd(sprpa sprpa, sprvi sprvi) {
      this.spr_u2031_ = sprpa;
      this.spr_u201D_ = sprvi;
   }

   @Override
   public InputStream spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() throws IOException, sprlqd {
      return new sprwod(this, this.spr_u201D_.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */());
   }

   public byte[] spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u2031_.spr_u2525_/* $VF was: spr┥ */();
   }


    public static  sprpa spr_u258C__u21A1_(sprrqd arg0) {
        return arg0.spr_u2031_;
    }
}
