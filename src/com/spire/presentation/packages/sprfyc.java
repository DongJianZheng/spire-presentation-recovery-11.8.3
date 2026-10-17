package com.spire.presentation.packages;

public class sprfyc implements Runnable {
   private volatile boolean spr_u203C_;
   private volatile int spr_u2031_;

   @Override
   public void run() {
      for (sprfyc sprfyc = this; !sprfyc.spr_u203C_; this.spr_u2031_++) {
         sprfyc = this;
      }
   }

   public byte[] spr_u2512__uFE34_/* $VF was: spr┒︴ */(int i, boolean j) {
      Thread thread = new Thread(this);
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2031_ = 0;
      this.spr_u203C_ = false;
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
         sprfyc sprfyc = this;

         while (sprfyc.spr_u2031_ == k) {
            try {
               Thread.sleep(1L);
            } catch (InterruptedException interruptedexception) {
               sprfyc = this;
               continue;
            }

            sprfyc = this;
         }

         k = this.spr_u2031_;
         if (j) {
            abyte[i1] = (byte)(k & 0xFF);
         } else {
            int j1;
            abyte[j1 = i1 / 8] = (byte)(abyte[j1] << 1 | k & 1);
         }
      }

      this.spr_u203C_ = true;
      return abyte;
   }

   public final com.spire.presentation.packages.sprhsc spr_u201D_;
   private sprfyc(com.spire.presentation.packages.sprhsc arg0) {
      this.spr_u201D_ = arg0;
      super();
      this.spr_u2031_ = 0;
      this.spr_u203C_ = false;
   }

   public sprfyc(com.spire.presentation.packages.sprhsc arg0, com.spire.presentation.packages.sprpyc arg1) {
      this((com.spire.presentation.packages.sprhsc)(arg0));
   }
}
