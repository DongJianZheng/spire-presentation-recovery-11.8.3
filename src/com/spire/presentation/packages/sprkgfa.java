package com.spire.presentation.packages;

public class sprkgfa {

   private sprkgfa(int a, int b, int c, int d, int e) {
      this.spr_u2026_ = a;
      this.spr_u2018_ = b;
      this.spr_u2031_ = c;
      this.spr_u2020_ = d;
      this.spr_u201D_ = e;
   }
   public int spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   private static final sprkgfa[] spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   static {
      sprkgfa[] asprkgfa = new sprkgfa[10];
      boolean flag = true;
      boolean flag1 = false;
      asprkgfa[0] = new sprkgfa(0, 0, 0, 0, 0);
      asprkgfa[1] = new sprkgfa(4, 4, 8, 4, 1);
      asprkgfa[2] = new sprkgfa(4, 5, 16, 8, 1);
      asprkgfa[3] = new sprkgfa(4, 6, 32, 32, 1);
      asprkgfa[4] = new sprkgfa(4, 4, 16, 16, 2);
      asprkgfa[5] = new sprkgfa(8, 16, 32, 32, 2);
      asprkgfa[6] = new sprkgfa(8, 16, 128, 128, 2);
      asprkgfa[7] = new sprkgfa(8, 32, 128, 256, 2);
      asprkgfa[8] = new sprkgfa(32, 128, 258, 1024, 2);
      asprkgfa[9] = new sprkgfa(32, 258, 258, 4096, 2);
      spr_u203C_ = asprkgfa;
   }

   public static sprkgfa spr_u2501__u2013_/* $VF was: spr━– */(int i) {
      return spr_u203C_[i];
   }
}
