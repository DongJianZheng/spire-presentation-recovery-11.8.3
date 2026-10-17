package com.spire.presentation.packages;

import java.util.concurrent.ThreadFactory;

public final class sprvpp implements ThreadFactory {
   public final java.lang.String spr_u201D_;
   public final boolean spr_u2031_;

   public sprvpp(String s, boolean i) {
      this.spr_u201D_ = s;
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public Thread newThread(Runnable runnable) {
      Thread thread = new Thread(runnable, this.spr_u201D_);
      thread.setDaemon(this.spr_u2031_);
      return thread;
   }
}
