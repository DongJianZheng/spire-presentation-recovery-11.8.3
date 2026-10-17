package com.spire.presentation.packages;

@sprtea
public class sprvgn extends spryzm {
   private int spr_u2031_;

   @sprtea
   public sprvgn(String s, int i) {
      super(s, i);
   }

   @sprtea
   public static sprvgn spr_u215E__u2504_/* $VF was: spr⅞┄ */(String s) {
      return new sprvgn(s, 11);
   }

   @sprtea
   public sprvgn(String s, boolean i, int j, int k, sprvzm sprvzm) {
      super(s, i ? 9 : 10);
      this.spr_u232B__u2505_/* $VF was: spr⌫┅ */(j);
      this.spr_u2593__u2505_/* $VF was: spr▓┅ */(sprvzm);
      this.spr_u2031_ = k;
   }

   public int spr_u25A0__u2504_/* $VF was: spr■┄ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public static sprvgn spr_u2121__u2504_/* $VF was: spr℡┄ */(String s) {
      return new sprvgn(s, 8);
   }

   @sprtea
   public sprvgn() {
   }

   @sprtea
   public static sprvgn spr_u2446__u2505_/* $VF was: spr⑆┅ */(String s, sprvzm sprvzm, long i, long j) {
      sprvgn sprvgn = new sprvgn(s, 16);
      sprvgn.spr_u2579__u2505_/* $VF was: spr╹┅ */(s);
      sprvgn.spr_u2593__u2505_/* $VF was: spr▓┅ */(sprvzm);
      sprvgn.spr_u2339__u2505_/* $VF was: spr⌹┅ */(i);
      sprvgn.spr_u2120__u2504_/* $VF was: spr℠┄ */(j);
      return sprvgn;
   }
}
