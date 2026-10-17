package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprard implements sprql, sprvi {
   private final byte[] spr_u201D_;
   private final sprtzd spr_u2031_;

   @Override
   public InputStream spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() {
      return new ByteArrayInputStream(this.spr_u201D_);
   }

   @Override
   public void spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(OutputStream outputstream) throws IOException, sprlqd {
      outputstream.write(this.spr_u201D_);
   }

   public sprard(byte[] abyte) {
      this(new sprtzd(sprgl.spr_u2019_.spr_u2539__u2018_/* $VF was: spr┹‘ */()), abyte);
   }

   @Override
   public sprtzd spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u2031_;
   }

   public sprard(sprtzd sprtzd, byte[] abyte) {
      this.spr_u2031_ = sprtzd;
      this.spr_u201D_ = abyte;
   }

   @Override
   public Object spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }
}
