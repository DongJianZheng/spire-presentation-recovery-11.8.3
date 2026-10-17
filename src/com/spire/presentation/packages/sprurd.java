package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public abstract class sprurd {
   private sprixd spr_u201C_;
   private byte[] spr_u2018_;
   public sprjxd spr_u2020_;
   public sprije spr_u2026_;
   private sprgi spr_u203C_;
   public sprije spr_u201D_;
   public sprch spr_u2031_;

   public byte[] spr_u25A0__u21A1_/* $VF was: spr■↡ */() {
      try {
         return this.spr_u2545__u21A0_/* $VF was: spr╅↠ */(this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */());
      } catch (Exception exception) {
         throw new RuntimeException(
            new StringBuilder().insert(0, sprcty.spr_u2156__u201C_/* $VF was: spr⅖“ */("!#'>4/-4*{#>0/-5#{!5')=+02+5d+%)%6!/!)7{")).append(exception).toString()
         );
      }
   }

   public String spr_u2535__u21A1_/* $VF was: spr┵↡ */() {
      return this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public abstract sprixd spr_u2518__u21A0_/* $VF was: spr┘↠ */(sprlh sprlh) throws sprlqd, IOException;

   public byte[] spr_u250D__u21A0_/* $VF was: spr┍↠ */() {
      return this.spr_u2031_ instanceof sprrqd ? ((sprrqd)this.spr_u2031_).spr_u2525_/* $VF was: spr┥ */() : null;
   }

   public sprije spr_u2586__u21A0_/* $VF was: spr▆↠ */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u2543__u21A0_/* $VF was: spr╃↠ */(sprlh sprlh) throws sprlqd {
      try {
         return sprerd.spr_u2550__u21A1_/* $VF was: spr═↡ */(this.spr_u2121__u21A1_/* $VF was: spr℡↡ */(sprlh).spr_u232D__u21A0_/* $VF was: spr⌭↠ */());
      } catch (IOException ioexception) {
         throw new sprlqd(
            new StringBuilder()
               .insert(0, sprlya.spr_u2156__u201C_/* $VF was: spr⅖“ */("AhUdXc\u0014r[&DgFuQ&]h@cFhUj\u0014u@tQgY<\u0014"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      if (this.spr_u2018_ == null && this.spr_u201C_.spr_u322D__u20DF__u21A1_/* $VF was: spr㈭⃟↡ */()) {
         sprurd sprurd;
         if (this.spr_u203C_ != null) {
            try {
               sprbsa.spr_u252D__u201D_/* $VF was: spr┭” */(
                  this.spr_u201C_.spr_u2508_/* $VF was: spr┈ */(new ByteArrayInputStream(this.spr_u203C_.spr_u2554__uFEFF__u2014_/* $VF was: spr╔﻿— */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER")))
               );
            } catch (IOException ioexception) {
               throw new IllegalStateException(
                  new StringBuilder().insert(0, sprcty.spr_u2156__u201C_/* $VF was: spr⅖“ */(".*:&7!{04d?6:-5d2*+1/~{")).append(ioexception.getMessage()).toString()
               );
            }

            sprurd = this;
         } else {
            sprurd = this;
         }

         sprurd.spr_u2018_ = this.spr_u201C_.spr_u2444_/* $VF was: spr⑄ */();
      }

      return this.spr_u2018_;
   }

   public sprhvd spr_u2121__u21A1_/* $VF was: spr℡↡ */(sprlh sprlh) throws sprlqd, IOException {
      this.spr_u201C_ = this.spr_u2518__u21A0_/* $VF was: spr┘↠ */(sprlh);
      return this.spr_u203C_ != null
         ? new sprhvd(this.spr_u2031_.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */())
         : new sprhvd(this.spr_u201C_.spr_u2508_/* $VF was: spr┈ */(this.spr_u2031_.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */()));
   }

   public sprjxd spr_u258F__u21A0_/* $VF was: spr▏↠ */() {
      return this.spr_u2020_;
   }

      public sprurd(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprije arg1, com.spire.presentation.packages.sprch arg2, com.spire.presentation.packages.sprgi arg3) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2026_ = arg1;
      this.spr_u2031_ = arg2;
      this.spr_u203C_ = arg3;
      return;
   }


   private byte[] spr_u2545__u21A0_(com.spire.presentation.packages.spra arg0) throws java.io.IOException {
      if (arg0 == null) {
         return (byte[])(null);
      } else {
         com.spire.presentation.packages.sprvva recoveredValue0 = ((com.spire.presentation.packages.spra)(arg0)).spr_u201C_();
         byte[] recoveredValue1 = ((com.spire.presentation.packages.sprvva)(recoveredValue0)).spr_u2018_();
         return (byte[])(recoveredValue1);
      }
   }
}
