package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

public class spryok implements sprhp<SSLSession>, sprls, sprgx {
   private final spres spr_u203C_;
   public final SSLSocket spr_u201D_;
   private final Long spr_u2031_;

   @Override
   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() throws IOException {
      this.spr_u201D_.close();
   }

   @Override
   public InputStream spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() throws IOException {
      return this.spr_u201D_.getInputStream();
   }

   @Override
   public boolean spr_u2529__u2013_/* $VF was: spr┩– */() {
      return this.spr_u203C_.spr_u2526__u2013_/* $VF was: spr┦– */(this.spr_u201D_);
   }

   public SSLSession spr_u3020__uFEFF__u2014_/* $VF was: spr〠﻿— */() {
      return this.spr_u201D_.getSession();
   }

   @Override
   public Long spr_u2102__uFEFF__u2014_/* $VF was: sprℂ﻿— */() {
      return this.spr_u2031_;
   }

   public spryok(SSLSocket sslsocket, spres spres, Long olong) {
      this.spr_u201D_ = sslsocket;
      this.spr_u203C_ = spres;
      this.spr_u2031_ = olong;
   }

   @Override
   public byte[] spr_u2550__u2013_/* $VF was: spr═– */() {
      if (this.spr_u2529__u2013_/* $VF was: spr┩– */()) {
         return this.spr_u203C_.spr_uFE3B__u00AC_/* $VF was: spr︻¬ */(this.spr_u201D_, sprhym.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c5\u001bt\u001d7\u0001(\u001d<"));
      } else {
         throw new IllegalStateException(sprppc.spr_u2156__u201C_/* $VF was: spr⅖“ */("t+\u001a&S*^-T#\u001a4H+L-^!Hj"));
      }
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() throws IOException {
      return this.spr_u201D_.getOutputStream();
   }
}
