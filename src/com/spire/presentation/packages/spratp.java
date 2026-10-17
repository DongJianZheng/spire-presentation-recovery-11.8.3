package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

public class spratp {
   private long spr_u2026_;
   private long spr_u203C_;
   public static final spratp spr_u201D_ = new sprymp();
   private boolean spr_u2031_;

   public spratp spr_u2530__u2536_/* $VF was: spr┰┶ */(long i) {
      this.spr_u2031_ = true;
      this.spr_u203C_ = i;
      return this;
   }

   public boolean spr_u2592__u252B_/* $VF was: spr▒┫ */() {
      return this.spr_u2031_;
   }

   public spratp spr_u2155__u252B_/* $VF was: spr⅕┫ */(long i, TimeUnit timeunit) {
      if (i < 0L) {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprpcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("~+g'e7~b6b:x*")).append(i).toString());
      }

      if (timeunit == null) {
         throw new IllegalArgumentException(sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\b\u0005\u0012L[QF\u0002\u0013\u0000\n"));
      }

      this.spr_u2026_ = timeunit.toNanos(i);
      return this;
   }

   public long spr_u2589__u2536_/* $VF was: spr▉┶ */() {
      return this.spr_u2026_;
   }

   public void spr_u2243__u2536_/* $VF was: spr≃┶ */() throws IOException {
      if (Thread.interrupted()) {
         throw new InterruptedIOException(sprpcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("6b0o#nbc,~'x0\u007f2~'n"));
      }

      if (this.spr_u2031_ && this.spr_u203C_ - System.nanoTime() <= 0L) {
         throw new InterruptedIOException(sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u0003\r\u0002\u0000\u000f\u0002\u0003L\u0014\t\u0007\u000f\u000e\t\u0002"));
      }
   }

   public long spr_u25A2__u252B_/* $VF was: spr▢┫ */() {
      if (!this.spr_u2031_) {
         throw new IllegalStateException(sprpcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("D-*&o#n.c,o"));
      } else {
         return this.spr_u203C_;
      }
   }

   public spratp spr_u2550__u2536_/* $VF was: spr═┶ */() {
      this.spr_u2026_ = 0L;
      return this;
   }

   public final spratp spr_u2520__u2536_/* $VF was: spr┠┶ */(long i, TimeUnit timeunit) {
      if (i <= 0L) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprsez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u0019\u0014\r\u0012\u0005\t\u0002FP[LVVF")).append(i).toString()
         );
      } else if (timeunit == null) {
         throw new IllegalArgumentException(sprpcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("7d+~b7\u007f*,\u007f.f"));
      } else {
         return this.spr_u2530__u2536_/* $VF was: spr┰┶ */(System.nanoTime() + timeunit.toNanos(i));
      }
   }

   public spratp spr_u250B__u2536_/* $VF was: spr┋┶ */() {
      this.spr_u2031_ = false;
      return this;
   }
}
