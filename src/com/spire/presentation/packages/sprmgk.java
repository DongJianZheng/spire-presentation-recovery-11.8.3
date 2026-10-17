package com.spire.presentation.packages;

public class sprmgk implements sprvm {
   private sprnuk spr_u2026_;
   private boolean spr_u203C_;
   private final sprznk spr_u201D_ = new sprznk(null);
   private sprbyk spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_.reset();
   }

   @Override
   public boolean spr_u2505_/* $VF was: spr┅ */(byte[] abyte) {
      if (!this.spr_u203C_ && null != this.spr_u2026_) {
         return this.spr_u201D_.spr_u2527__u2444_/* $VF was: spr┧⑄ */(this.spr_u2026_, abyte);
      } else {
         throw new IllegalStateException(
            sprrkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("}O\n\u001e\r\u001a\u0001xQLVNJ\u000bVDL\u000bQEQ_QJTBKN\\\u000b^DJ\u000bNNJB^B[JLBWE")
         );
      }
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      this.spr_u201D_.write(i);
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      this.spr_u201D_.write(abyte, i, j);
   }

   @Override
   public byte[] spr_u2511_/* $VF was: spr┑ */() {
      if (this.spr_u203C_ && null != this.spr_u2031_) {
         return this.spr_u201D_.spr_u251C__u2444_/* $VF was: spr├⑄ */(this.spr_u2031_);
      } else {
         throw new IllegalStateException(
            spruzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("PV'\u0007 \u0003,a|U{Wg\u0012{]a\u0012|\\|F|Sy[fWq\u0012s]g\u0012f[r\\tF`@p\u0012rW{WgSa[z\\;")
         );
      }
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (this.spr_u203C_ = (boolean)i) {
         this.spr_u2031_ = (sprbyk)sprbj;
         this.spr_u2026_ = null;
      } else {
         this.spr_u2031_ = null;
         this.spr_u2026_ = (sprnuk)sprbj;
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(sprsmk.spr_u233E__u2446_/* $VF was: spr⌾⑆ */("Ed25519", 128, sprbj, (boolean)i));
      this.spr_u2504_/* $VF was: spr┄ */();
   }
}
