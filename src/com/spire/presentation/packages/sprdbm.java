package com.spire.presentation.packages;

import java.io.IOException;

public class sprdbm extends sprzcm implements sprde {
   private byte[] spr_u2031_;

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      sprjah.spr_u2515__u232C_/* $VF was: spr┕⌬ */(13, this.spr_u2031_);
   }

   @Override
   public boolean equals(Object object) {
      return object instanceof sprdbm ? sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_, ((sprdbm)object).spr_u2031_) : false;
   }

   public String spr_u2544__u00B6_/* $VF was: spr╄¶ */() {
      return sprkoe.spr_u2102__u201D_/* $VF was: sprℂ” */(this.spr_u2031_);
   }

   public sprdbm(String s) {
      this.spr_u2031_ = sprkoe.spr_u2026__u2021_/* $VF was: spr…‡ */(s);
   }

   @Override
   public int hashCode() {
      return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_);
   }

   public sprdbm(sprmam sprmam) throws IOException {
      this.spr_u2031_ = sprmam.spr_uFEFF__u2014_/* $VF was: spr﻿— */();
   }

   public sprdbm(byte[] abyte) {
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   public byte[] spr_u2532__u2476_/* $VF was: spr┲⑶ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }
}
