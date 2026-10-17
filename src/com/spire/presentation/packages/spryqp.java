package com.spire.presentation.packages;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public final class spryqp {
   private final CountDownLatch spr_u203C_ = new CountDownLatch(1);
   private long spr_u201D_;
   private long spr_u2031_ = -1L;

   public void spr_u2591__u2536_/* $VF was: spr░┶ */() {
      if (this.spr_u2031_ != -1L) {
         throw new IllegalStateException();
      }

      this.spr_u2031_ = System.nanoTime();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 3 << 1;
      int k1 = 3 << 3 ^ 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 4 << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public void spr_u2543__u00AE_/* $VF was: spr╃® */() {
      if (this.spr_u201D_ == -1L && this.spr_u2031_ != -1L) {
         this.spr_u201D_ = this.spr_u2031_ - 1L;
         this.spr_u203C_.countDown();
      } else {
         throw new IllegalStateException();
      }
   }

   public long spr_u2582__u2536_/* $VF was: spr▂┶ */(long i, TimeUnit timeunit) throws InterruptedException {
      return this.spr_u203C_.await(i, timeunit) ? this.spr_u201D_ - this.spr_u2031_ : -2L;
   }

   public long spr_u00B6__u2535_/* $VF was: spr¶┵ */() throws InterruptedException {
      this.spr_u203C_.await();
      return this.spr_u201D_ - this.spr_u2031_;
   }

   public spryqp() {
      this.spr_u201D_ = -1L;
   }

   public void spr_u2540__u2536_/* $VF was: spr╀┶ */() {
      if (this.spr_u201D_ == -1L && this.spr_u2031_ != -1L) {
         this.spr_u201D_ = System.nanoTime();
         this.spr_u203C_.countDown();
      } else {
         throw new IllegalStateException();
      }
   }
}
