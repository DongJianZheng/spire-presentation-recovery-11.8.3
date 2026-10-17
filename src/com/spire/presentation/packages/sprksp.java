package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;

public final class sprksp implements sprrca {
   public static final boolean spr_u203C_ = !sprqop.class.desiredAssertionStatus();
   public final sprqop spr_u201C_;

   private final sprhrp spr_u2018_;
   private boolean spr_u2020_;
   private final sprhrp spr_u2026_;
   private final long spr_u201D_;
   private boolean spr_u2031_;

   public sprksp(sprqop owner, long limit, sprjsp unused) { this(owner, limit); }

   private sprksp(sprqop owner, long limit) {
      this.spr_u201C_ = owner;
      this.spr_u2026_ = new sprhrp();
      this.spr_u2018_ = new sprhrp();
      this.spr_u201D_ = limit;
   }

   @Override
   public long spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp sprhrp, long i) throws IOException {
      if (i < 0L) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprniaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fRiN^DhEi\u000b!\u000b-\u0011=")).append(i).toString()
         );
      }

      long j;
      synchronized (this.spr_u201C_) {
         this.spr_u2031__u2534_/* $VF was: spr‱┴ */();
         this.spr_u2555__u2535_/* $VF was: spr╕┵ */();
         if (this.spr_u2018_.spr_u2339_/* $VF was: spr⌹ */() == 0L) {
            return -1L;
         }

         j = this.spr_u2018_.spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp, Math.min(i, this.spr_u2018_.spr_u2339_/* $VF was: spr⌹ */()));
         this.spr_u201C_.spr_u201D_ += j;
         if (this.spr_u201C_.spr_u201D_ >= sprqop.spr_u21A1__u2535_/* $VF was: spr↡┵ */(this.spr_u201C_).spr_u2013_.spr_u2444__u2536_/* $VF was: spr⑄┶ */(65536) / 2) {
            sprqop.spr_u21A1__u2535_/* $VF was: spr↡┵ */(this.spr_u201C_).spr_u2504__u2535_/* $VF was: spr┄┵ */(sprqop.spr_u2590__u2535_/* $VF was: spr▐┵ */(this.spr_u201C_), this.spr_u201C_.spr_u201D_);
            this.spr_u201C_.spr_u201D_ = 0L;
         }
      }

      synchronized (sprqop.spr_u21A1__u2535_/* $VF was: spr↡┵ */(this.spr_u201C_)) {
         sprqop.spr_u21A1__u2535_/* $VF was: spr↡┵ */(this.spr_u201C_).spr_u00AC_ += j;
         if (sprqop.spr_u21A1__u2535_/* $VF was: spr↡┵ */(this.spr_u201C_).spr_u00AC_ >= sprqop.spr_u21A1__u2535_/* $VF was: spr↡┵ */(this.spr_u201C_).spr_u2013_.spr_u2444__u2536_/* $VF was: spr⑄┶ */(65536) / 2) {
            sprqop.spr_u21A1__u2535_/* $VF was: spr↡┵ */(this.spr_u201C_).spr_u2504__u2535_/* $VF was: spr┄┵ */(0, sprqop.spr_u21A1__u2535_/* $VF was: spr↡┵ */(this.spr_u201C_).spr_u00AC_);
            sprqop.spr_u21A1__u2535_/* $VF was: spr↡┵ */(this.spr_u201C_).spr_u00AC_ = 0L;
         }

         return j;
      }
   }

   public void spr_uFE3C__u2535_/* $VF was: spr︼┵ */(sprsia sprsia, long i) throws IOException {
      if (!spr_u203C_ && Thread.holdsLock(this.spr_u201C_)) {
         throw new AssertionError();
      }

      while (i > 0L) {
         boolean flag;
         boolean flag1;
         synchronized (this.spr_u201C_) {
            flag = this.spr_u2020_;
            flag1 = i + this.spr_u2018_.spr_u2339_/* $VF was: spr⌹ */() > this.spr_u201D_;
         }

         if (flag1) {
            sprsia.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(i);
            this.spr_u201C_.spr_u224C__u2535_/* $VF was: spr≌┵ */(sprmrp.spr_u2021_);
            return;
         }

         if (flag) {
            sprsia.spr_u21A1__uFEFF__u2014_/* $VF was: spr↡﻿— */(i);
            return;
         }

         long j;
         if ((j = sprsia.spr_u251F__u00A9_/* $VF was: spr┟© */(this.spr_u2026_, i)) == -1L) {
            throw new EOFException();
         }

         i -= j;
         synchronized (this.spr_u201C_) {
            boolean flag2 = this.spr_u2018_.spr_u2339_/* $VF was: spr⌹ */() == 0L;
            this.spr_u2018_.spr_u2579__u00AE_/* $VF was: spr╹® */(this.spr_u2026_);
            if (flag2) {
               this.spr_u201C_.notifyAll();
            }
         }
      }
   }

   @Override
   public void close() throws IOException {
      synchronized (this.spr_u201C_) {
         this.spr_u2031_ = true;
         this.spr_u2018_.spr_u222D_/* $VF was: spr∭ */();
         this.spr_u201C_.notifyAll();
      }

      sprqop.spr_u2535__u2535_/* $VF was: spr┵┵ */(this.spr_u201C_);
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return sprqop.spr_u2476__u2534_/* $VF was: spr⑶┴ */(this.spr_u201C_);
   }

   public static boolean spr_u254B__u2535_(sprksp arg0, boolean arg1) {
      return arg0.spr_u2020_ = (boolean)arg1;
   }

   public static boolean spr_u00A9__u2534_(sprksp stream) { return stream.spr_u2031_; }
   public static boolean spr_u2021__u2534_(sprksp stream) { return stream.spr_u2020_; }

   private void spr_u2031__u2534_() throws IOException {
      sprqop.spr_u2476__u2534_(this.spr_u201C_).spr_u2587__u252B_();
      try {
         while (this.spr_u2018_.spr_u2339_() == 0L && !this.spr_u2020_ && !this.spr_u2031_ && sprqop.spr_u232E__u2534_(this.spr_u201C_) == null) {
            sprqop.spr_u2046__u2534_(this.spr_u201C_);
         }
      } finally {
         sprqop.spr_u2476__u2534_(this.spr_u201C_).spr_u215E__u2535_();
      }
   }

   private void spr_u2555__u2535_() throws IOException {
      if (this.spr_u2031_) throw new IOException(sprpgo.spr_u2156__u201C_("NfOw\\\u007f\u001dqQ}NwY"));
      Object failure = sprqop.spr_u232E__u2534_(this.spr_u201C_);
      if (failure != null) throw new IOException(new StringBuilder().insert(0, sprniaa.spr_u2156__u201C_("XiYxJp\u000bjJn\u000boNnNi\u0011=")).append(failure).toString());
   }
}
