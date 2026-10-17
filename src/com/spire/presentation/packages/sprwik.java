package com.spire.presentation.packages;

public class sprwik implements Runnable {
   private volatile boolean spr_u201D_;
   private volatile int spr_u2031_;

   @Override
   public void run() {
      for (sprwik sprwik = this; !sprwik.spr_u201D_; this.spr_u2031_++) {
         sprwik = this;
      }
   }

   public byte[] spr_u2512__uFE34_/* $VF was: spr┒︴ */(int i, boolean j) {
      Thread thread = new Thread(this);
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_ = 0;
      this.spr_u201D_ = false;
      int k = 0;
      thread.start();
      int l;
      if (j) {
         l = i;
      } else {
         l = i * 8;
      }

      int i1;
      for (int k1 = i1 = 0; k1 < l; k1 = ++i1) {
         sprwik sprwik = this;

         while (sprwik.spr_u2031_ == k) {
            try {
               Thread.sleep(1L);
            } catch (InterruptedException interruptedexception) {
               sprwik = this;
               continue;
            }

            sprwik = this;
         }

         k = this.spr_u2031_;
         if (j) {
            abyte[i1] = (byte)(k & 0xFF);
         } else {
            int j1;
            abyte[j1 = i1 / 8] = (byte)(abyte[j1] << 1 | k & 1);
         }
      }

      this.spr_u201D_ = true;
      return abyte;
   }

   public sprwik(com.spire.presentation.packages.sprrhk arg0) {
      this();
   }

   private sprwik() {
      super();
      this.spr_u2031_ = 0;
      this.spr_u201D_ = false;
   }
}
