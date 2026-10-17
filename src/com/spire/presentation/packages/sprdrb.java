package com.spire.presentation.packages;

import javax.crypto.BadPaddingException;

public class sprdrb implements sprjc {
   private sprxdd spr_u2031_;

   @Override
   public boolean spr_u253D__uFEFF__u2014_/* $VF was: spr┽﻿— */() {
      return !(this.spr_u2031_ instanceof sprhkd);
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return this.spr_u2031_.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i);
   }

   public sprdrb(sprff sprff) {
      this.spr_u2031_ = new sprknd(sprff);
   }

   public sprdrb(sprff sprff, sprmf sprmf) {
      this.spr_u2031_ = new sprknd(sprff, sprmf);
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) throws IllegalArgumentException {
      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return this.spr_u2031_.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(i);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */();
   }

   @Override
   public void spr_uFE3C__uFEFF__u2014_/* $VF was: spr︼﻿— */(byte[] abyte, int i, int j) {
      throw new UnsupportedOperationException(
         sprmky.spr_u2156__u201C_/* $VF was: spr⅖“ */("9z<\u001b\u0011HXU\u0017OXH\rK\bT\nO\u001d_XR\u0016\u001b\fS\u001d\u001b\u001bN\nI\u001dU\f\u001b\u0015T\u001c^V")
      );
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws sprjkd {
      return this.spr_u2031_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) throws sprjkd {
      return this.spr_u2031_.spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */((byte)i, abyte, j);
   }

   @Override
   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2031_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */();
   }

   public sprdrb(sprxdd sprxdd) {
      this.spr_u2031_ = sprxdd;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) throws IllegalStateException, BadPaddingException {
      try {
         return this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
      } catch (sprpjd sprpjd) {
         throw new BadPaddingException(sprpjd.getMessage());
      }
   }
}
