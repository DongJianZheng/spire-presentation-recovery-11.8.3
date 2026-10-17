package com.spire.presentation.packages;

public class sprvps {
   private int spr_u2026_;
   private int spr_u203C_;
   private long spr_u201D_;
   private int spr_u2031_;

   public sprvps() {
   }

   public int spr_u2551__u2557_/* $VF was: spr║╗ */() {
      return this.spr_u2026_;
   }

   public sprvps(long i, int j, int k, int l) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = j;
      this.spr_u203C_ = k;
      this.spr_u2026_ = l;
   }

   public int spr_u21C6__u2556_/* $VF was: spr⇆╖ */() {
      return this.spr_u2031_;
   }

   public void spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u2540__u25A5_/* $VF was: spr╀▥ */(abyte, 0 + i, this.spr_u201D_ & 4294967295L);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 4 + i, this.spr_u2031_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 8 + i, this.spr_u203C_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, 12 + i, this.spr_u2026_);
   }

   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201D_ = sprtxaa.spr_u2013__u25A4_/* $VF was: spr–▤ */(abyte, i);
      this.spr_u2031_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 4);
      this.spr_u203C_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 8);
      this.spr_u2026_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i + 12);
   }

   public int spr_u2583__u2556_/* $VF was: spr▃╖ */() {
      return this.spr_u203C_;
   }

   public long spr_u2446__u2556_/* $VF was: spr⑆╖ */() {
      return this.spr_u201D_;
   }
}
