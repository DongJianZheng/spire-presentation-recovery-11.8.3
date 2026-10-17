package com.spire.presentation.packages;

public class sprnqy extends sprany {
   private long spr_u2031_;

   public sprnqy(int i, boolean j, long k) {
      super(i, (boolean)j);
      this.spr_u215F__u2557_/* $VF was: spr⅟╗ */(k);
   }

   @Override
   public void spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja sprfgja) throws Exception {
      int a = this.spr_u2539__u2018_/* $VF was: spr┹‘ */() | (this.spr_u2545__u258A_/* $VF was: spr╅▊ */() ? 16384 : 0);
      sprfgja.spr_u252E__u252E_/* $VF was: spr┮┮ */((short)a);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2540_/* $VF was: spr╀ */());
   }

   public void spr_u215F__u2557_/* $VF was: spr⅟╗ */(long i) {
      this.spr_u2031_ = i;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 6;
   }

   public sprnqy(int i, long j) {
      super(i, false);
      this.spr_u215F__u2557_/* $VF was: spr⅟╗ */(j);
   }

   public long spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }
}
