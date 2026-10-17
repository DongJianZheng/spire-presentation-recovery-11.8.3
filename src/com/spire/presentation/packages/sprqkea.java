package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

public abstract class sprqkea extends ByteArrayOutputStream {
   private final int spr_u201D_;
   private long spr_u2031_ = 0L;

   public abstract void spr_u252E__u2013__uFEFF__u2014_/* $VF was: spr┮–﻿— */(byte[] abyte, int i);

   @Override
   public final void flush() throws IOException {
      super.flush();
      this.spr_u257B__u2013__uFEFF__u2014_/* $VF was: spr╻–﻿— */(true);
   }

   @Override
   public final void write(byte[] abyte) throws IOException {
      super.write(abyte);
      this.spr_u257B__u2013__uFEFF__u2014_/* $VF was: spr╻–﻿— */(false);
   }

   @Override
   public final synchronized void reset() {
      super.reset();
   }

   @Override
   public final void write(int i) {
      super.write(i);
      this.spr_u257B__u2013__uFEFF__u2014_/* $VF was: spr╻–﻿— */(false);
   }

   public long spr_u253E__u2013__uFEFF__u2014_/* $VF was: spr┾–﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public final void write(byte[] abyte, int i, int j) {
      super.write(abyte, i, j);
      this.spr_u257B__u2013__uFEFF__u2014_/* $VF was: spr╻–﻿— */(false);
   }

   @Override
   public final void close() throws IOException {
      this.flush();
      super.close();
   }

   public sprqkea(int i) {
      this.spr_u201D_ = i;
   }

   private final void spr_u257B__u2013__uFEFF__u2014_(boolean arg0) {
      while(arg0 || this.count >= this.spr_u201D_) {
         int var2;
         if ((var2 = this.spr_u201D_) > this.count) {
            var2 = this.count;
         }

         if (var2 == 0) {
            return;
         }

         this.spr_u252E__u2013__uFEFF__u2014_(this.buf, var2);
         this.spr_u2031_ += (long)var2;
         int var3;
         this.count = var3 = this.count - var2;
         if (var3 > 0) {
            System.arraycopy(this.buf, var2, this.buf, 0, var3);
         }
      }

   }
}
