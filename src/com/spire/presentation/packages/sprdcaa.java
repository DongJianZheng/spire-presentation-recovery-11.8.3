package com.spire.presentation.packages;

public class sprdcaa extends sprxsz {
   public boolean spr_u203C_;
   public String spr_u201D_;
   public sprmy spr_u2031_;

   public sprdcaa(int i, int j, char[] achar, int k, int l, sprmy sprmy, boolean i1) {
      super(i, j);
      this.spr_u201D_ = new String(achar, k, l - k).toLowerCase();
      this.spr_u2031_ = sprmy;
      this.spr_u203C_ = (boolean)i1;
   }
}
