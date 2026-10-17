package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbsa;
import com.spire.presentation.packages.sprlqd;
import com.spire.presentation.packages.sprrl;
import com.spire.presentation.packages.sprugb;
import com.spire.presentation.packages.sprvi;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class spropd implements sprrl, sprvi {
   private boolean spr_u201D_ = false;
   private InputStream spr_u2031_;

   @Override
   public Object spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */();
   }

   @Override
   public InputStream spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() {
      this.spr_uFEFF__u2014__u21A0_/* $VF was: spr﻿—↠ */();
      return this.spr_u2031_;
   }

   @Override
   public void spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(OutputStream outputstream) throws IOException, sprlqd {
      this.spr_uFEFF__u2014__u21A0_/* $VF was: spr﻿—↠ */();
      sprbsa.spr_u2502__u201D_/* $VF was: spr│” */(this.spr_u2031_, outputstream);
      this.spr_u2031_.close();
   }

   public spropd(InputStream inputstream) {
      this.spr_u2031_ = inputstream;
   }

   private synchronized /* synthetic */ void spr_uFEFF__u2014__u21A0_() {
        if (this.spr_u201D_) {
            throw new IllegalStateException(sprugb.spr_u2156__u201C_((String)"M\u001d]\u0000|?m5}#o2b5G>~%z\u0003z\"k1cpm1`pa>b).2kp{#k4.?`3k"));
        }
        this.spr_u201D_ = true;
    }
}
