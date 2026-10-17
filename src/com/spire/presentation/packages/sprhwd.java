package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;

public class sprhwd extends OutputStream {
   public final sprztd spr_u2031_;

   private OutputStream spr_u2018_;
   private sprhoe spr_u2020_;
   private sprtzd spr_u2026_;
   private sprhoe spr_u203C_;
   private sprhoe spr_u201D_;

      public sprhwd(com.spire.presentation.packages.sprztd arg0, java.io.OutputStream arg1, com.spire.presentation.packages.sprtzd arg2, com.spire.presentation.packages.sprhoe arg3, com.spire.presentation.packages.sprhoe arg4, com.spire.presentation.packages.sprhoe arg5) {
      this.spr_u2031_ = arg0;
      super();
      this.spr_u2018_ = arg1;
      this.spr_u2026_ = arg2;
      this.spr_u2020_ = arg3;
      this.spr_u203C_ = arg4;
      this.spr_u201D_ = arg5;
      return;
   }


   @Override
   public void write(int i) throws IOException {
      this.spr_u2018_.write(i);
   }

   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u2018_.write(abyte);
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u2018_.write(abyte, i, j);
   }

   @Override
   public void close() throws IOException {
      this.spr_u2018_.close();
      this.spr_u201D_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      this.spr_u2031_.spr_u2030_.clear();
      if (this.spr_u2031_.spr_u2046_.size() != 0) {
         sprere sprerex = sprerd.spr_u25D0__u21A0_/* $VF was: spr◐↠ */(this.spr_u2031_.spr_u2046_);
         this.spr_u203C_.spr_u2578__u21C6_/* $VF was: spr╸⇆ */().write(new sprdpe(false, 0, sprerex).spr_u2018_/* $VF was: spr‘ */());
      }

      if (this.spr_u2031_.spr_uFE34_.size() != 0) {
         sprere sprere = sprerd.spr_u25D0__u21A0_/* $VF was: spr◐↠ */(this.spr_u2031_.spr_uFE34_);
         this.spr_u203C_.spr_u2578__u21C6_/* $VF was: spr╸⇆ */().write(new sprdpe(false, 1, sprere).spr_u2018_/* $VF was: spr‘ */());
      }

      sprlre sprlre = new sprlre();

      for (Object __recoveredObject57 : this.spr_u2031_.spr_u201D_) { sprbod sprbod = (sprbod)__recoveredObject57;
         try {
            sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprbod.spr_u2510__u21A0_/* $VF was: spr┐↠ */(this.spr_u2026_));
            byte[] abyte = sprbod.spr_u25A6__u21A1_/* $VF was: spr▦↡ */();
            this.spr_u2031_.spr_u2030_.put(sprbod.spr_u2555__u2013_/* $VF was: spr╕– */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), abyte);
         } catch (sprlqd sprlqd) {
            throw new spruyd(
               new StringBuilder().insert(0, sprewi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f%y8j)s2t}}8t8h<n4t::.s:t8h. }")).append(sprlqd.getMessage()).toString(),
               sprlqd
            );
         }
      }

      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u2031_.spr_u224B_.iterator();

      while (iterator1.hasNext()) {
         sprpod sprpod = (sprpod)iterator.next();
         iterator1 = iterator;
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprpod.spr_u2509__u201D_/* $VF was: spr┉” */());
      }

      this.spr_u203C_.spr_u2578__u21C6_/* $VF was: spr╸⇆ */().write(new sprcwe(sprlre).spr_u2018_/* $VF was: spr‘ */());
      this.spr_u203C_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      this.spr_u2020_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }
}
