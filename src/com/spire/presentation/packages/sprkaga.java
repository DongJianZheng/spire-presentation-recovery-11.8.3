package com.spire.presentation.packages;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class sprkaga extends BufferedOutputStream {
   private char[] spr_u2026_ = sprbcja.spr_u2026_.toCharArray();
   private int spr_u203C_ = this.spr_u2026_.length - 1;
   private boolean spr_u201D_;
   private int spr_u2031_ = -1;

   @Override
   public synchronized void write(int i) throws IOException {
      this.spr_u2242__u203B__uFEFF__u2014_/* $VF was: spr≂※﻿— */(i);
      if (this.spr_u2031_ == this.spr_u203C_) {
         this.spr_u2031_ = -1;
         this.spr_u201D_ = true;
         this.flush();
      } else {
         super.write(i);
      }
   }

   @Override
   public void close() throws IOException {
      this.spr_u201D_ = true;
      super.close();
   }

   public sprkaga(OutputStream outputstream) {
      super(outputstream);
      this.spr_u201D_ = false;
   }

   @Override
   public synchronized void flush() throws IOException {
      if (this.spr_u201D_) {
         this.spr_u201D_ = false;
         super.flush();
      }
   }

   @Override
   public synchronized void write(byte[] abyte, int i, int j) throws IOException {
      while (--j >= 0) {
         this.write(abyte[i]);
         i++;
      }
   }

   private void spr_u2242__u203B__uFEFF__u2014_(int arg0) {
      char[] recoveredValue0 = this.spr_u2026_;
      int recoveredValue1 = this.spr_u2031_;
      int recoveredValue2 = (recoveredValue1 + 1);
      char recoveredValue3 = recoveredValue0[recoveredValue2];
      if (arg0 != recoveredValue3) {
         this.spr_u2031_ = -1;
         return;
      } else {
         int recoveredValue4 = this.spr_u2031_;
         int recoveredValue5 = (recoveredValue4 + 1);
         this.spr_u2031_ = recoveredValue5;
         return;
      }
   }
}
