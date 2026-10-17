package com.spire.presentation.packages;

public class spryyca {

   private spryyca(int a, int b, int c, int d, int e) {
      this.spr_u2026_ = a;
      this.spr_u2031_ = b;
      this.spr_u2020_ = c;
      this.spr_u201D_ = d;
      this.spr_u2018_ = e;
   }
   public int spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   private static spryyca[] spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   static {
      spryyca[] aspryyca = new spryyca[10];
      boolean flag = true;
      boolean flag1 = false;
      aspryyca[0] = new spryyca(0, 0, 0, 0, 0);
      aspryyca[1] = new spryyca(4, 4, 8, 4, 1);
      aspryyca[2] = new spryyca(4, 5, 16, 8, 1);
      aspryyca[3] = new spryyca(4, 6, 32, 32, 1);
      aspryyca[4] = new spryyca(4, 4, 16, 16, 2);
      aspryyca[5] = new spryyca(8, 16, 32, 32, 2);
      aspryyca[6] = new spryyca(8, 16, 128, 128, 2);
      aspryyca[7] = new spryyca(8, 32, 128, 256, 2);
      aspryyca[8] = new spryyca(32, 128, 258, 1024, 2);
      aspryyca[9] = new spryyca(32, 258, 258, 4096, 2);
      spr_u203C_ = aspryyca;
   }

   public static spryyca spr_u2501__u2013_/* $VF was: spr━– */(int i) {
      return spr_u203C_[i];
   }
}
