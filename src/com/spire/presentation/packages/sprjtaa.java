package com.spire.presentation.packages;

public class sprjtaa {
   public boolean[] spr_u203C_;
   public boolean[] spr_u201D_;
   public int[] spr_u2031_;

   public sprjtaa() {
      super();
      int j = 0;
      int[] aint = new int[256];
      boolean flag2 = true;
      this.spr_u2031_ = aint;
      boolean[] aboolean1 = new boolean[256];
      boolean flag1 = true;
      this.spr_u203C_ = aboolean1;
      boolean[] aboolean = new boolean[256];
      boolean flag = true;
      this.spr_u201D_ = aboolean;

      for (int a = 0; j < 256; j = a) {
         this.spr_u2031_[a] = -1;
         this.spr_u203C_[a] = false;
         this.spr_u201D_[a++] = false;
      }
   }
}
