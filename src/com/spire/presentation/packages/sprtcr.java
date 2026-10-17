package com.spire.presentation.packages;

public class sprtcr extends sprjfr {
   public final sprazq spr_u00A7_;

   private final int spr_u00AC_;
   public sproyq spr_uFE3B_;
   public String spr_u203B_;
   public byte[] spr_u2046_;
   private final int spr_u2122_;
   private final int spr_u2021_;

   @Override
   public int spr_u06E9__u2538_/* $VF was: spr۩┸ */(byte[] abyte, int[] aint) {
      this.spr_uFE3B_.spr_u06E9__u2538_/* $VF was: spr۩┸ */(abyte, aint);
      aint[0] += this.spr_uFE3B_.spr_u2026__u21A0_/* $VF was: spr…↠ */();
      spr_u2543__u2538_/* $VF was: spr╃┸ */(abyte, aint, this.spr_u2046_);
      return 0;
   }

   @Override
   public void spr_u322B__u20E1__u2538_/* $VF was: spr㈫⃡┸ */(byte[] abyte, int[] aint) {
      this.spr_uFE3B_ = new sproyq(this.spr_u00A7_);
      this.spr_uFE3B_.spr_u322B__u20E1__u2538_/* $VF was: spr㈫⃡┸ */(abyte, aint);
      aint[0] += this.spr_uFE3B_.spr_u2026__u21A0_/* $VF was: spr…↠ */();
      int i = abyte.length - this.spr_uFE3B_.spr_u2026__u21A0_/* $VF was: spr…↠ */();
      this.spr_u2046_ = spr_u00AC__u2538_/* $VF was: spr¬┸ */(abyte, i, aint);
   }

   @Override
   public int spr_u2026__u21A0_/* $VF was: spr…↠ */() {
      return this.spr_u2046_ != null ? this.spr_u2046_.length + 16 : 0;
   }

   public sprtcr(sprazq sprazq, String s) {
      this.spr_u00A7_ = sprazq;
      this.spr_u2122_ = 0;
      this.spr_u2021_ = -559022081;
      this.spr_u00AC_ = 4;
      this.spr_u203B_ = s;
   }
}
