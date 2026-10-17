package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class spraql implements sprsv, sprku {
   private final byte[] spr_u201D_;
   private final sprlem spr_u2031_;

   @Override
   public InputStream spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() {
      return new ByteArrayInputStream(this.spr_u201D_);
   }

   @Override
   public void spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(OutputStream outputstream) throws IOException, sprlyl {
      outputstream.write(this.spr_u201D_);
   }

   public spraql(sprlem sprlem, byte[] abyte) {
      this.spr_u2031_ = sprlem;
      this.spr_u201D_ = abyte;
   }

   @Override
   public sprlem spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public Object spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public spraql(byte[] abyte) {
      this(sprgz.spr_u201D_, abyte);
   }
}
