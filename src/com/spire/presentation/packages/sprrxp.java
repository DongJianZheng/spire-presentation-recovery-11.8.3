package com.spire.presentation.packages;

import java.io.IOException;

public final class sprrxp implements sprwda {
   public static final boolean spr_u2020_ = !sprqop.class.desiredAssertionStatus();

   public final sprqop spr_u203C_;

   private boolean spr_u2018_;
   private final sprhrp spr_u2026_;
   private static final long spr_u201D_ = 16384L;
   private boolean spr_u2031_;

   @Override
   public void flush() throws IOException {
      if (!spr_u2020_ && Thread.holdsLock(this.spr_u203C_)) {
         throw new AssertionError();
      }

      synchronized (this.spr_u203C_) {
         sprqop.spr_u2156__u2535_/* $VF was: spr⅖┵ */(this.spr_u203C_);
      }

      sprrxp sprrxp = this;

      while (sprrxp.spr_u2026_.spr_u2339_/* $VF was: spr⌹ */() > 0L) {
         sprrxp = this;
         this.spr_u2553__u2535_/* $VF was: spr╓┵ */(false);
         sprqop.spr_u21A1__u2535_/* $VF was: spr↡┵ */(this.spr_u203C_).spr_u222D__u00AE_/* $VF was: spr∭® */();
      }
   }

   public sprrxp(sprqop sprqop) {
      this.spr_u203C_ = sprqop;
      this.spr_u2026_ = new sprhrp();
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return sprqop.spr_u233A__u2535_/* $VF was: spr⌺┵ */(this.spr_u203C_);
   }

   @Override
   public void spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp sprhrp, long i) throws IOException {
      if (!spr_u2020_ && Thread.holdsLock(this.spr_u203C_)) {
         throw new AssertionError();
      }

      sprrxp sprrxp = this;
      this.spr_u2026_.spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp, i);

      while (sprrxp.spr_u2026_.spr_u2339_/* $VF was: spr⌹ */() >= 16384L) {
         sprrxp = this;
         this.spr_u2553__u2535_/* $VF was: spr╓┵ */(false);
      }
   }

   @Override
   public void close() throws IOException {
      if (!spr_u2020_ && Thread.holdsLock(this.spr_u203C_)) {
         throw new AssertionError();
      }

      synchronized (this.spr_u203C_) {
         if (this.spr_u2018_) {
            return;
         }
      }

      if (!this.spr_u203C_.spr_u2018_.spr_u2031_) {
         if (this.spr_u2026_.spr_u2339_/* $VF was: spr⌹ */() > 0L) {
            sprrxp sprrxp = this;

            while (sprrxp.spr_u2026_.spr_u2339_/* $VF was: spr⌹ */() > 0L) {
               sprrxp = this;
               this.spr_u2553__u2535_/* $VF was: spr╓┵ */(true);
            }
         } else {
            sprqop.spr_u21A1__u2535_/* $VF was: spr↡┵ */(this.spr_u203C_).spr_u2446__u2534_/* $VF was: spr⑆┴ */(sprqop.spr_u2590__u2535_/* $VF was: spr▐┵ */(this.spr_u203C_), true, null, 0L);
         }
      }

      synchronized (this.spr_u203C_) {
         this.spr_u2018_ = true;
      }

      sprqop.spr_u21A1__u2535_/* $VF was: spr↡┵ */(this.spr_u203C_).spr_u222D__u00AE_/* $VF was: spr∭® */();
      sprqop.spr_u2535__u2535_/* $VF was: spr┵┵ */(this.spr_u203C_);
   }

   public static boolean spr_u21A0__u2534_(sprrxp arg0, boolean arg1) {
      return arg0.spr_u2031_ = (boolean)arg1;
   }

   private void spr_u2553__u2535_(boolean arg0) throws IOException {
      long var2;
      synchronized(this.spr_u203C_) {
         sprqop.spr_u233A__u2535_(this.spr_u203C_).spr_u2587__u252B_();

         try {
            while(this.spr_u203C_.spr_u00B6_ <= 0L && !this.spr_u2031_ && !this.spr_u2018_ && sprqop.spr_u232E__u2534_(this.spr_u203C_) == null) {
               sprqop.spr_u2046__u2534_(this.spr_u203C_);
            }
         } catch (Throwable var15) {
            sprqop.spr_u233A__u2535_(this.spr_u203C_).spr_u215E__u2535_();
            throw var15;
         }

         sprqop.spr_u233A__u2535_(this.spr_u203C_).spr_u215E__u2535_();
         sprqop.spr_u2156__u2535_(this.spr_u203C_);
         var2 = Math.min(this.spr_u203C_.spr_u00B6_, this.spr_u2026_.spr_u2339_());
         sprqop var10001 = this.spr_u203C_;
         var10001.spr_u00B6_ -= var2;
      }

      sprqop.spr_u233A__u2535_(this.spr_u203C_).spr_u2587__u252B_();

      try {
         sprxvp var10000 = sprqop.spr_u21A1__u2535_(this.spr_u203C_);
         int var17 = sprqop.spr_u2590__u2535_(this.spr_u203C_);
         boolean var10002;
         sprrxp var10003;
         if (arg0 && var2 == this.spr_u2026_.spr_u2339_()) {
            var10002 = true;
            var10003 = this;
         } else {
            var10002 = false;
            var10003 = this;
         }

         var10000.spr_u2446__u2534_(var17, var10002, var10003.spr_u2026_, var2);
      } catch (Throwable var14) {
         sprqop.spr_u233A__u2535_(this.spr_u203C_).spr_u215E__u2535_();
         throw var14;
      }

      sprqop.spr_u233A__u2535_(this.spr_u203C_).spr_u215E__u2535_();
   }

   public static boolean spr_u2026__u2534_(sprrxp source) { return source.spr_u2018_; }
   public static boolean spr_uFE3B__u2534_(sprrxp source) { return source.spr_u2031_; }
}
