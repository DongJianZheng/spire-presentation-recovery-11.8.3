package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprjne implements sprwf {
   private sprzre spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      try {
         return this.spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
      } catch (IOException ioexception) {
         throw new spraqe(
            new StringBuilder()
               .insert(0, sprouba.spr_u2156__u201C_/* $VF was: spr⅖“ */("BSNdhy{hbse<hsejnn\u007fue{+o\u007fnn}f<\u007fs+~rhn<jny}r&+"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   @Override
   public InputStream spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */() {
      return this.spr_u2031_;
   }

   public sprjne(sprzre sprzre) {
      this.spr_u2031_ = sprzre;
   }

   @Override
   public sprvva spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() throws IOException {
      return new sprlqe(this.spr_u2031_.spr_u21C7_/* $VF was: spr⇇ */());
   }
}
