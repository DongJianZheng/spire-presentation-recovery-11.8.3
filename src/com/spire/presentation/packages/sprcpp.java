package com.spire.presentation.packages;

public final class sprcpp {
   private final sprcpp[] spr_u203C_;
   private final int spr_u201D_;
   private final int spr_u2031_;

   public sprcpp() {
      sprcpp[] asprcpp = new sprcpp[256];
      boolean flag = true;
      this.spr_u203C_ = asprcpp;
      this.spr_u201D_ = 0;
      this.spr_u2031_ = 0;
   }

   public sprcpp(int i, int j) {
      this.spr_u203C_ = null;
      this.spr_u201D_ = i;
      int k;
      this.spr_u2031_ = (k = j & 7) == 0 ? 8 : k;
   }

   public static sprcpp[] spr_u21C6__u2535_(sprcpp arg0) {
      return arg0.spr_u203C_;
   }

   public static int spr_u252E__u2535_(sprcpp arg0) {
      return arg0.spr_u2031_;
   }

   public static int spr_uFE34__u2536_(com.spire.presentation.packages.sprcpp arg0) {
      int recoveredValue0 = arg0.spr_u201D_;
      return recoveredValue0;
   }
}
