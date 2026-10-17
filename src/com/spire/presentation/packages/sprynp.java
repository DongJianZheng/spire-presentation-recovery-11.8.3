package com.spire.presentation.packages;

public abstract class sprynp implements Runnable {
   public final String spr_u2031_;

   public abstract void spr_u2513__u2534_/* $VF was: spr┓┴ */();

   @Override
   public final void run() {
      String s = Thread.currentThread().getName();
      Thread.currentThread().setName(this.spr_u2031_);

      try {
         this.spr_u2513__u2534_/* $VF was: spr┓┴ */();
      } finally {
         Thread.currentThread().setName(s);
      }
   }

   public sprynp(String s, Object... aobject) {
      this.spr_u2031_ = String.format(s, aobject);
   }
}
