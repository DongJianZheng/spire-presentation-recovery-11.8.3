package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;

public class sprcxl extends OutputStream {
   public final spruul spr_u201D_;

   private sprien spr_u2018_;
   private sprien spr_u2020_;
   private sprlem spr_u2026_;
   private OutputStream spr_u203C_;
   private sprien spr_u2031_;

   @Override
   public void close() throws IOException {
      this.spr_u203C_.close();
      this.spr_u2031_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      this.spr_u201D_.spr_u2022_.clear();
      if (this.spr_u201D_.spr_u2023_.size() != 0) {
         spridn spridnx = spreul.spr_u25D0__u21A0_/* $VF was: spr◐↠ */(this.spr_u201D_.spr_u2023_);
         this.spr_u2018_.spr_u2578__u21C6_/* $VF was: spr╸⇆ */().write(new sprkdn(false, 0, spridnx).spr_u2018_/* $VF was: spr‘ */());
      }

      if (this.spr_u201D_.spr_u201C_.size() != 0) {
         spridn spridn = spreul.spr_u25D0__u21A0_/* $VF was: spr◐↠ */(this.spr_u201D_.spr_u201C_);
         this.spr_u2018_.spr_u2578__u21C6_/* $VF was: spr╸⇆ */().write(new sprkdn(false, 1, spridn).spr_u2018_/* $VF was: spr‘ */());
      }

      sprrvm sprrvm = new sprrvm();

      for (Object __recoveredObject33 : this.spr_u201D_.spr_u232D_) { sprxxl sprxxl = (sprxxl)__recoveredObject33;
         try {
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprxxl.spr_u2509__u246B_/* $VF was: spr┉⑫ */(this.spr_u2026_));
            byte[] abyte = sprxxl.spr_u25A6__u21A1_/* $VF was: spr▦↡ */();
            this.spr_u201D_.spr_u2022_.put(sprxxl.spr_u2555__u2013_/* $VF was: spr╕– */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), abyte);
         } catch (sprlyl sprlyl) {
            throw new sprbql(
               new StringBuilder()
                  .insert(0, sprcdh.spr_u2156__u201C_/* $VF was: spr⅖“ */("VZPGCVZM]\u0002TG]GACGK]E\u0013QZE]GAQ\t\u0002"))
                  .append(sprlyl.getMessage())
                  .toString(),
               sprlyl
            );
         }
      }

      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u201D_.spr_u2030_.iterator();

      while (iterator1.hasNext()) {
         sprrpl sprrpl = (sprrpl)iterator.next();
         iterator1 = iterator;
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprrpl.spr_u2509__u201D_/* $VF was: spr┉” */());
      }

      this.spr_u2018_.spr_u2578__u21C6_/* $VF was: spr╸⇆ */().write(new sprocn(sprrvm).spr_u2018_/* $VF was: spr‘ */());
      this.spr_u2018_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      this.spr_u2020_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   @Override
   public void write(int i) throws IOException {
      this.spr_u203C_.write(i);
   }

      public sprcxl(com.spire.presentation.packages.spruul arg0, java.io.OutputStream arg1, com.spire.presentation.packages.sprlem arg2, com.spire.presentation.packages.sprien arg3, com.spire.presentation.packages.sprien arg4, com.spire.presentation.packages.sprien arg5) {
      this.spr_u201D_ = arg0;
      super();
      this.spr_u203C_ = arg1;
      this.spr_u2026_ = arg2;
      this.spr_u2020_ = arg3;
      this.spr_u2018_ = arg4;
      this.spr_u2031_ = arg5;
      return;
   }


   @Override
   public void write(byte[] abyte) throws IOException {
      this.spr_u203C_.write(abyte);
   }

   @Override
   public void write(byte[] abyte, int i, int j) throws IOException {
      this.spr_u203C_.write(abyte, i, j);
   }
}
