package com.spire.presentation.packages;

import java.security.SecureRandom;
import java.util.Vector;

public class sprcqa extends sprrma {
   private int[] spr_u2020_;
   public sprhua[] spr_u2026_;
   private boolean spr_u203C_ = false;
   private boolean spr_u201D_ = false;
   private int spr_u2031_;

   public void spr_u2328__u2020_/* $VF was: spr_u2328__u2020_*/() {
      if (!this.spr_u00A9__u2020_()) {
         if (!this.spr_uFE34__u2020_()) {
            this.spr_u2595__u2020_();
         }
      }
   }

   public boolean spr_u2536__u2021_/* $VF was: spr_u2536__u2021_*/() {
      return this.spr_u201D_;
   }

   public int spr_u2527__u2020_/* $VF was: spr_u2527__u2020_*/() throws RuntimeException {
      if (!this.spr_u203C_) {
         throw new RuntimeException();
      } else {
         return this.spr_u2031_;
      }
   }

   @Override
   public void spr_u25D0__u2020_/* $VF was: spr_u25D0__u2020_*/(sprrma arg0) {
      if (((sprrma)this).spr_u2026_ != arg0.spr_u2026_) {
         throw new IllegalArgumentException(
            sprlxg.spr_u2156__u201C_(
               "\u0007|rT\u0010U,C.U-S!V\u0006S%V$\u0014#U-J5N%y\u000fx\r[4H)Bz\u001a\u0002\u000b`R!I`[`^)\\&_2_.N`^%]2_%\u001a!T$\u001a4R5I`Y!T.U4\u001a\"_`Y/L%H4_$\u001a4Ua"
            )
         );
      } else if (arg0 instanceof sprwla) {
         arg0.spr_u25D0__u2020_(this);
      } else {
         sprhua[] var10000 = new sprhua[((sprrma)this).spr_u2026_];
         boolean var10002 = true;
         sprhua[] var6 = var10000;

         int var2;
         for (int var11 = var2 = 0; var11 < ((sprrma)this).spr_u2026_; var11 = var2) {
            int var10001 = var2;
            sprhua var21 = new sprhua(((sprrma)this).spr_u2026_);
            var2++;
            var6[var10001] = var21;
         }

         spryua var5;
         while ((var5 = arg0.spr_u257D__u2021_(((sprrma)this).spr_u2031_)).spr_u21AE_()) {
         }

         spryua[] var4;
         if (var5 instanceof sprsta) {
            sprsta[] var12 = new sprsta[((sprrma)this).spr_u2026_];
            var10002 = true;
            var4 = var12;
            var12[((sprrma)this).spr_u2026_ - 1] = sprsta.spr_u2511__u2046_((sprwla)arg0);
         } else {
            spryoa[] var14 = new spryoa[((sprrma)this).spr_u2026_];
            var10002 = true;
            var4 = var14;
            var14[((sprrma)this).spr_u2026_ - 1] = spryoa.spr_u2531__u2021_((sprcqa)arg0);
         }

         var4[((sprrma)this).spr_u2026_ - 2] = var5;

         for (int var15 = var2 = ((sprrma)this).spr_u2026_ - 3; var15 >= 0; var15 = var2) {
            int var20 = var2;
            spryua var24 = (spryua)var4[var2 + 1].spr_u21A1__u2020_((sprrma)this);
            var2--;
            ((Object[])var4)[var20] = var24;
         }

         if (arg0 instanceof sprwla) {
            int var3;
            for (int var16 = var2 = 0; var16 < ((sprrma)this).spr_u2026_; var16 = ++var2) {
               for (int var17 = var3 = 0; var17 < ((sprrma)this).spr_u2026_; var17 = ++var3) {
                  if (var4[var2].spr_u2444__u2020_(((sprrma)this).spr_u2026_ - var3 - 1)) {
                     var6[((sprrma)this).spr_u2026_ - var3 - 1].spr_u233A__u2046_(((sprrma)this).spr_u2026_ - var2 - 1);
                  }
               }
            }
         } else {
            int var10;
            for (int var18 = var2 = 0; var18 < ((sprrma)this).spr_u2026_; var18 = ++var2) {
               for (int var19 = var10 = 0; var19 < ((sprrma)this).spr_u2026_; var19 = ++var10) {
                  if (var4[var2].spr_u2444__u2020_(var10)) {
                     var6[((sprrma)this).spr_u2026_ - var10 - 1].spr_u233A__u2046_(((sprrma)this).spr_u2026_ - var2 - 1);
                  }
               }
            }
         }

         ((sprrma)this).spr_u201D_.addElement(arg0);
         ((sprrma)this).spr_u203C_.addElement(var6);
         arg0.spr_u201D_.addElement(this);
         arg0.spr_u203C_.addElement(this.spr_u232B__u2020_(var6));
      }
   }

   public boolean spr_u257A__u2020_/* $VF was: spr_u257A__u2020_*/() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2546__u2020_/* $VF was: spr_u2546__u2020_*/() {
      if (!this.spr_u00A9__u2020_()) {
         if (!this.spr_uFE34__u2020_()) {
            this.spr_u2595__u2020_();
         }
      }
   }

   @Override
   public spryua spr_u257D__u2021_/* $VF was: spr_u257D__u2021_*/(sprhua arg0) {
      sprnma var7;
      int var10000 = (var7 = new sprnma(arg0, this)).spr_u2528_();

      while (var10000 > 1) {
         spryoa var4 = new spryoa(this, new SecureRandom());
         sprnma var3;
         (var3 = new sprnma(2, spryoa.spr_u258C__u2021_(this))).spr_u2158__u2021_(1, var4);
         sprnma var2 = new sprnma(var3);

         int var9;
         for (int var10 = var9 = 1; var10 <= ((sprrma)this).spr_u2026_ - 1; var10 = var9) {
            sprnma var11 = var2.spr_u258E__u2021_(var2, var7);
            var9++;
            var2 = var11.spr_u2449__u2020_(var3);
         }

         sprnma var5 = var2.spr_u252F__u2020_(var7);
         int var6 = var5.spr_u2528_();
         int var8 = var7.spr_u2528_();
         if (var6 != 0 && var6 != var8) {
            var10000 = (var6 << 1 > var8 ? (var7 = var7.spr_u232E__u2020_(var5)) : (var7 = new sprnma(var5))).spr_u2528_();
         }
      }

      return var7.spr_u2517__u2020_(0);
   }

   public sprcqa(int arg0) {
      int[] var10002 = new int[3];
      boolean var10004 = true;
      this.spr_u2020_ = var10002;
      if (arg0 < 3) {
         throw new IllegalArgumentException(sprliy.spr_u2156__u201C_("\u0006\u0003\u0000V\u001eWMA\b\u0003\fWMO\bB\u001eWM\u0010"));
      } else {
         ((sprrma)this).spr_u2026_ = arg0;
         this.spr_u2546__u2020_();
         this.spr_u2121__u2021_();
         ((sprrma)this).spr_u201D_ = new Vector();
         ((sprrma)this).spr_u203C_ = new Vector();
      }
   }

   public sprcqa(int arg0, sprhua arg1) throws RuntimeException {
      int[] var10002 = new int[3];
      boolean var10004 = true;
      this.spr_u2020_ = var10002;
      if (arg0 < 3) {
         throw new IllegalArgumentException(sprlxg.spr_u2156__u201C_("$_'H%_`W5I4\u001a\"_`[4\u001a,_!I4\u001as"));
      } else if (arg1.spr_u2031__u2013_() != arg0 + 1) {
         throw new RuntimeException();
      } else if (!arg1.spr_u232D__u2042_()) {
         throw new RuntimeException();
      } else {
         ((sprrma)this).spr_u2026_ = arg0;
         ((sprrma)this).spr_u2031_ = arg1;
         this.spr_u2121__u2021_();
         int var3 = 2;

         int var4;
         for (int var10000 = var4 = 1; var10000 < ((sprrma)this).spr_u2031_.spr_u2031__u2013_() - 1; var10000 = ++var4) {
            if (((sprrma)this).spr_u2031_.spr_u2444__u2020_(var4)) {
               if (++var3 == 3) {
                  this.spr_u2031_ = var4;
               }

               if (var3 <= 5) {
                  this.spr_u2020_[var3 - 3] = var4;
               }
            }
         }

         if (var3 == 3) {
            this.spr_u203C_ = true;
         }

         if (var3 == 5) {
            this.spr_u201D_ = true;
         }

         ((sprrma)this).spr_u201D_ = new Vector();
         ((sprrma)this).spr_u203C_ = new Vector();
      }
   }

   public int[] spr_u21C7__u2020_/* $VF was: spr_u21C7__u2020_*/() throws RuntimeException {
      if (!this.spr_u201D_) {
         throw new RuntimeException();
      } else {
         int[] var10000 = new int[3];
         boolean var10002 = true;
         int[] var1 = var10000;
         System.arraycopy(this.spr_u2020_, 0, var1, 0, 3);
         return var1;
      }
   }

   public sprcqa(int arg0, boolean arg1) {
      int[] var10002 = new int[3];
      boolean var10004 = true;
      this.spr_u2020_ = var10002;
      if (arg0 < 3) {
         throw new IllegalArgumentException(sprliy.spr_u2156__u201C_("\u0006\u0003\u0000V\u001eWMA\b\u0003\fWMO\bB\u001eWM\u0010"));
      } else {
         ((sprrma)this).spr_u2026_ = arg0;
         sprcqa var10000;
         if (arg1) {
            var10000 = this;
            this.spr_u2546__u2020_();
         } else {
            var10000 = this;
            this.spr_u2328__u2020_();
         }

         var10000.spr_u2121__u2021_();
         ((sprrma)this).spr_u201D_ = new Vector();
         ((sprrma)this).spr_u203C_ = new Vector();
      }
   }

   public sprhua spr_u215E__u2021_/* $VF was: spr_u215E__u2021_*/(int arg0) {
      return new sprhua(this.spr_u2026_[arg0]);
   }
   private boolean spr_u00A9__u2020_() {
      boolean found = false;
      ((sprrma)this).spr_u2031_ = new sprhua(((sprrma)this).spr_u2026_ + 1);
      ((sprrma)this).spr_u2031_.spr_u233A__u2046_(0);
      ((sprrma)this).spr_u2031_.spr_u233A__u2046_(((sprrma)this).spr_u2026_);
      for (int i = 1; i < ((sprrma)this).spr_u2026_ && !found; i++) {
         ((sprrma)this).spr_u2031_.spr_u233A__u2046_(i);
         found = ((sprrma)this).spr_u2031_.spr_u232D__u2042_();
         if (found) {
            this.spr_u203C_ = true;
            this.spr_u2031_ = i;
            return true;
         }
         ((sprrma)this).spr_u2031_.spr_u224B__u2046_(i);
         found = ((sprrma)this).spr_u2031_.spr_u232D__u2042_();
      }
      return found;
   }

   private boolean spr_u2595__u2020_() {
      ((sprrma)this).spr_u2031_ = new sprhua(((sprrma)this).spr_u2026_ + 1);
      while (true) {
         ((sprrma)this).spr_u2031_.spr_u3180__u2020_();
         ((sprrma)this).spr_u2031_.spr_u233A__u2046_(((sprrma)this).spr_u2026_);
         ((sprrma)this).spr_u2031_.spr_u233A__u2046_(0);
         if (((sprrma)this).spr_u2031_.spr_u232D__u2042_()) {
            return true;
         }
      }
   }

   private boolean spr_uFE34__u2020_() {
      boolean found = false;
      int size = ((sprrma)this).spr_u2026_;
      ((sprrma)this).spr_u2031_ = new sprhua(size + 1);
      ((sprrma)this).spr_u2031_.spr_u233A__u2046_(0);
      ((sprrma)this).spr_u2031_.spr_u233A__u2046_(size);
      for (int i = 1; i <= size - 3 && !found; i++) {
         ((sprrma)this).spr_u2031_.spr_u233A__u2046_(i);
         for (int j = i + 1; j <= size - 2 && !found; j++) {
            ((sprrma)this).spr_u2031_.spr_u233A__u2046_(j);
            for (int k = j + 1; k <= size - 1 && !found; k++) {
               ((sprrma)this).spr_u2031_.spr_u233A__u2046_(k);
               if ((size & 1) != 0 || (i & 1) != 0 || (j & 1) != 0 || (k & 1) != 0) {
                  found = ((sprrma)this).spr_u2031_.spr_u232D__u2042_();
                  if (found) {
                     this.spr_u201D_ = true;
                     this.spr_u2020_[0] = i;
                     this.spr_u2020_[1] = j;
                     this.spr_u2020_[2] = k;
                     return true;
                  }
               }
               ((sprrma)this).spr_u2031_.spr_u224B__u2046_(k);
            }
            ((sprrma)this).spr_u2031_.spr_u224B__u2046_(j);
         }
         ((sprrma)this).spr_u2031_.spr_u224B__u2046_(i);
      }
      return found;
   }

   private void spr_u2121__u2021_() {
      int size = ((sprrma)this).spr_u2026_;
      sprhua[] basis = new sprhua[size - 1];
      this.spr_u2026_ = new sprhua[size];
      for (int i = 0; i < this.spr_u2026_.length; i++) {
         this.spr_u2026_[i] = new sprhua(size, sprliy.spr_u2156__u201C_("7f?l"));
      }
      for (int i = 0; i < size - 1; i++) {
         basis[i] = new sprhua(1, sprlxg.spr_u2156__u201C_("\u000ft\u0005"))
            .spr_u252A__u2021_(size + i).spr_u2444__u2046_(((sprrma)this).spr_u2031_);
      }
      for (int n = 1; n <= Math.abs(size >> 1); n++) {
         for (int i = 1; i <= size; i++) {
            if (basis[size - (n << 1)].spr_u2444__u2020_(size - i)) {
               this.spr_u2026_[i - 1].spr_u233A__u2046_(size - n);
            }
         }
      }
      for (int n = Math.abs(size >> 1) + 1; n <= size; n++) {
         this.spr_u2026_[(n << 1) - size - 1].spr_u233A__u2046_(size - n);
      }
   }

}
