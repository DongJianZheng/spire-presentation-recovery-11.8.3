package com.spire.presentation.packages;

@sprtea
public class spruvm {

   private spruvm(int a, int b, int c, int d, int e) {
      this.spr_u203C_ = a;
      this.spr_u2020_ = b;
      this.spr_u2018_ = c;
      this.spr_u2031_ = d;
      this.spr_u201D_ = e;
   }
   @sprtea
   public int spr_u2018_;
   @sprtea
   public int spr_u2020_;
   private static spruvm[] spr_u2026_;
   @sprtea
   public int spr_u203C_;
   @sprtea
   public int spr_u201D_;
   @sprtea
   public int spr_u2031_;

   static {
      spruvm[] aspruvm = new spruvm[10];
      boolean flag = true;
      boolean flag1 = false;
      aspruvm[0] = new spruvm(0, 0, 0, 0, 0);
      aspruvm[1] = new spruvm(4, 4, 8, 4, 1);
      aspruvm[2] = new spruvm(4, 5, 16, 8, 1);
      aspruvm[3] = new spruvm(4, 6, 32, 32, 1);
      aspruvm[4] = new spruvm(4, 4, 16, 16, 2);
      aspruvm[5] = new spruvm(8, 16, 32, 32, 2);
      aspruvm[6] = new spruvm(8, 16, 128, 128, 2);
      aspruvm[7] = new spruvm(8, 32, 128, 256, 2);
      aspruvm[8] = new spruvm(32, 128, 258, 1024, 2);
      aspruvm[9] = new spruvm(32, 258, 258, 4096, 2);
      spr_u2026_ = aspruvm;
   }

      public static com.spire.presentation.packages.spruvm spr_u2501__u2013_(int arg0) {
      com.spire.presentation.packages.spruvm[] recoveredValue0 = com.spire.presentation.packages.spruvm.spr_u2026_;
      com.spire.presentation.packages.spruvm recoveredValue1 = recoveredValue0[arg0];
      return (com.spire.presentation.packages.spruvm)(recoveredValue1);
   }

}
