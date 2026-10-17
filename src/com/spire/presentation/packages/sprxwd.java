package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprxwd {
   public spryxd spr_u2020_;
   private sprzsd spr_u2026_;
   public sprnte spr_u203C_;
   private sprije spr_u201D_;
   private sprere spr_u2031_;

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u203C_.spr_u2018_/* $VF was: spr‘ */();
   }

   public sprije spr_u252A__u21A1_/* $VF was: spr┪↡ */() {
      return this.spr_u201D_;
   }

   public sprvte spr_u254B__u21A1_/* $VF was: spr╋↡ */() {
      return this.spr_u2031_ == null ? null : new sprvte(this.spr_u2031_);
   }

   public sprnte spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u2122__u21A1_/* $VF was: spr™↡ */() {
      try {
         return this.spr_u2545__u21A0_/* $VF was: spr╅↠ */(this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */());
      } catch (Exception exception) {
         throw new RuntimeException(
            new StringBuilder()
               .insert(
                  0,
                  sprakia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "P\u0011V\fE\u001d\\\u0006[IR\fA\u001d\\\u0007RIP\u0007V\u001bL\u0019A\u0000Z\u0007\u0015\u0019T\u001bT\u0004P\u001dP\u001bFI"
                  )
               )
               .append(exception)
               .toString()
         );
      }
   }

   public sprxwd(byte[] abyte) throws sprlqd {
      this(sprerd.spr_u2327__u21A0_/* $VF was: spr⌧↠ */(abyte));
   }

   public sprxwd(InputStream inputstream) throws sprlqd {
      this(sprerd.spr_u2532__u21A0_/* $VF was: spr┲↠ */(inputstream));
   }

   public sprxwd(sprnte sprnte) throws sprlqd {
      this.spr_u203C_ = sprnte;

      try {
         sprase sprase;
         if ((sprase = com.spire.presentation.packages.sprase.spr_u2531__u201C_/* $VF was: spr┱“ */(sprnte.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */())).spr_u2595__u21A0_/* $VF was: spr▕↠ */() != null) {
            this.spr_u2026_ = new sprzsd(sprase.spr_u2595__u21A0_/* $VF was: spr▕↠ */());
         }

         sprere sprere = sprase.spr_u06E9__u21A0_/* $VF was: spr۩↠ */();
         spreoe spreoe = sprase.spr_u233E__u222B_/* $VF was: spr⌾∫ */();
         this.spr_u201D_ = spreoe.spr_u252A__u21A1_/* $VF was: spr┪↡ */();
         sprard sprard = new sprard(spreoe.spr_u2586__u222B_/* $VF was: spr▆∫ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
         sprxqd sprxqd = new sprxqd(this.spr_u201D_, sprard);
         this.spr_u2020_ = sprhqd.spr_u2514__u21A0_/* $VF was: spr└↠ */(sprere, this.spr_u201D_, sprxqd);
         this.spr_u2031_ = sprase.spr_u25A5__u222B_/* $VF was: spr▥∫ */();
      } catch (ClassCastException classcastexception) {
         throw new sprlqd(sprbho.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e^/Y,M.Z'\u001f P-K&Q7\u0011"), classcastexception);
      } catch (IllegalArgumentException illegalargumentexception) {
         throw new sprlqd(sprakia.spr_u2156__u201C_/* $VF was: spr⅖“ */("x\bY\u000fZ\u001bX\fQIV\u0006[\u001dP\u0007AG"), illegalargumentexception);
      }
   }

   public sprzsd spr_u2595__u21A0_/* $VF was: spr▕↠ */() {
      return this.spr_u2026_;
   }

   public String spr_u2583__u21A1_/* $VF was: spr▃↡ */() {
      return this.spr_u201D_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */();
   }

   public spryxd spr_u06E9__u21A0_/* $VF was: spr۩↠ */() {
      return this.spr_u2020_;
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
