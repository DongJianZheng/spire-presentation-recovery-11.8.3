package com.spire.presentation.packages;

import java.util.LinkedList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class sprifj implements Runnable {
   private final LinkedList<Runnable> spr_u201D_ = new LinkedList<>();
   private static final Logger spr_u2031_ = Logger.getLogger(sprifj.class.getName());

   public void spr_u3004__u233C_/* $VF was: spr〄⌼ */(Runnable runnable) {
      synchronized (this.spr_u201D_) {
         this.spr_u201D_.add(runnable);
      }
   }

   @Override
   public void run() {
      while (!Thread.currentThread().isInterrupted()) {
         Runnable runnable;
         synchronized (this.spr_u201D_) {
            runnable = this.spr_u201D_.poll();
         }

         if (runnable != null) {
            try {
               runnable.run();
            } catch (Throwable throwable) {
            }
         } else {
            try {
               Thread.sleep(5000L);
            } catch (InterruptedException interruptedexception) {
               Thread.currentThread().interrupt();
            }
         }
      }

      if (spr_u2031_.isLoggable(Level.FINE)) {
         spr_u2031_.fine(
            sprczx.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001f\u001f\u000e\u0003\u0015\u0001\u0003Q\u000e\u0019\b\u0014\u001b\u0015Z\u0018\u0014\u0005\u001f\u0003\b\u0004\n\u0005\u001f\u0015Z\\Z\u0014\u0002\u0018\u000e\u0018\u0014\u0016"
            )
         );
      }
   }
}
