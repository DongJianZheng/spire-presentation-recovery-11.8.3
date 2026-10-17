package com.spire.presentation.packages;


import com.spire.presentation.packages.sprfoq;
import com.spire.presentation.packages.sprkqe;
import com.spire.presentation.packages.sprku;
import com.spire.presentation.packages.sprlyl;
import com.spire.presentation.packages.sprpy;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprytl implements sprpy, sprku {
   private boolean spr_u201D_ = false;
   private InputStream spr_u2031_;

   @Override
   public void spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(OutputStream outputstream) throws IOException, sprlyl {
      this.spr_uFEFF__u2014__u21A0_/* $VF was: spr﻿—↠ */();
      sprkqe.spr_u2502__u201D_/* $VF was: spr│” */(this.spr_u2031_, outputstream);
      this.spr_u2031_.close();
   }

   @Override
   public Object spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */();
   }

   public sprytl(InputStream inputstream) {
      this.spr_u2031_ = inputstream;
   }

   @Override
   public InputStream spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() {
      this.spr_uFEFF__u2014__u21A0_/* $VF was: spr﻿—↠ */();
      return this.spr_u2031_;
   }

   private synchronized /* synthetic */ void spr_uFEFF__u2014__u21A0_() {
        if (this.spr_u201D_) {
            throw new IllegalStateException(sprfoq.spr_u2156__u201C_((String)"6?&\"\u0007\u001d\u0016\u0017\u0006\u0001\u0014\u0010\u0019\u0017<\u001c\u0005\u0007\u0001!\u0001\u0000\u0010\u0013\u0018R\u0016\u0013\u001bR\u001a\u001c\u0019\u000bU\u0010\u0010R\u0000\u0001\u0010\u0016U\u001d\u001b\u0011\u0010"));
        }
        this.spr_u201D_ = true;
    }
}
