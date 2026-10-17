package com.spire.presentation.packages;

import java.io.IOException;

public class sprdjq extends sprmjq {
   private boolean spr_u2031_;

   @Override
   public void close() throws IOException {
      if (!this.spr_u2031_) {
         try {
            super.close();
         } catch (IOException ioexception) {
            this.spr_u2031_ = true;
            this.spr_u2584__u2535_/* $VF was: spr▄┵ */(ioexception);
         }
      }
   }

   @Override
   public void flush() throws IOException {
      if (!this.spr_u2031_) {
         try {
            super.flush();
         } catch (IOException ioexception) {
            this.spr_u2031_ = true;
            this.spr_u2584__u2535_/* $VF was: spr▄┵ */(ioexception);
         }
      }
   }

   public sprdjq(sprwda sprwda) {
      super(sprwda);
   }

   @Override
   public void spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp sprhrp, long i) throws IOException {
      if (this.spr_u2031_) {
         sprhrp.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(i);
      } else {
         try {
            super.spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp, i);
         } catch (IOException ioexception) {
            this.spr_u2031_ = true;
            this.spr_u2584__u2535_/* $VF was: spr▄┵ */(ioexception);
         }
      }
   }

   public void spr_u2584__u2535_/* $VF was: spr▄┵ */(IOException ioexception) {
   }
}
