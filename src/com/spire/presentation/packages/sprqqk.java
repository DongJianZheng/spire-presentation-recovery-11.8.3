package com.spire.presentation.packages;

public class sprqqk extends sprewk {
   public sprqqk(sprmr sprmr) {
      super(sprmr);
      if (sprmr.spr_u257C_/* $VF was: spr╼ */() != 16) {
         throw new IllegalArgumentException(sprwdga.spr_u2156__u201C_/* $VF was: spr⅖“ */(",C=GnA'R&G<\u0002 G+F=\u0002:Mn@+\u0002\u007f\u0010v\u0002,K:Q"));
      } else if (sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */("com.spire.psmodel.security.fpe.disable")
         || sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */("com.spire.psmodel.security.fpe.disable_ff1")) {
         throw new UnsupportedOperationException(
            sprppr.spr_u2156__u201C_/* $VF was: spr⅖“ */("1!FG\u0012\t\u0014\u0015\u000e\u0017\u0003\u000e\u0018\tW\u0003\u001e\u0014\u0016\u0005\u001b\u0002\u0013")
         );
      }
   }

   @Override
   public int spr_u252B__u244A_/* $VF was: spr┫⑊ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      System.arraycopy(
         this.spr_u201D_.spr_u00A7__u2013_/* $VF was: spr§– */() > 256
            ? spr_u251B__u244A_/* $VF was: spr┛⑊ */(
               sprzal.spr_u233E__u2447_/* $VF was: spr⌾⑇ */(
                  this.spr_u2031_, this.spr_u201D_.spr_u2556__u233E_/* $VF was: spr╖⌾ */(), this.spr_u201D_.spr_u252C__uFE34_/* $VF was: spr┬︴ */(), spr_u322F__u20E0__u2449_/* $VF was: spr㈯⃠⑉ */(abyte), i, j / 2
               )
            )
            : sprzal.spr_u2514__u2449_/* $VF was: spr└⑉ */(this.spr_u2031_, this.spr_u201D_.spr_u2556__u233E_/* $VF was: spr╖⌾ */(), this.spr_u201D_.spr_u252C__uFE34_/* $VF was: spr┬︴ */(), abyte, i, j),
         0,
         abyte1,
         k,
         j
      );
      return j;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      this.spr_u203C_ = (boolean)i;
      this.spr_u201D_ = (spraxk)sprbj;
      sprmr sprmr = this.spr_u2031_;
      boolean flag;
      sprqqk sprqqk;
      if (!this.spr_u201D_.spr_u258E__u233E_/* $VF was: spr▎⌾ */()) {
         flag = true;
         sprqqk = this;
      } else {
         flag = false;
         sprqqk = this;
      }

      sprmr.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(flag, sprqqk.spr_u201D_.spr_u2447_/* $VF was: spr⑇ */());
   }

   @Override
   public int spr_u2547__u2449_/* $VF was: spr╇⑉ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      System.arraycopy(
         this.spr_u201D_.spr_u00A7__u2013_/* $VF was: spr§– */() > 256
            ? spr_u251B__u244A_/* $VF was: spr┛⑊ */(
               sprzal.spr_u2121__u2446_/* $VF was: spr℡⑆ */(
                  this.spr_u2031_, this.spr_u201D_.spr_u2556__u233E_/* $VF was: spr╖⌾ */(), this.spr_u201D_.spr_u252C__uFE34_/* $VF was: spr┬︴ */(), spr_u322F__u20E0__u2449_/* $VF was: spr㈯⃠⑉ */(abyte), i, j / 2
               )
            )
            : sprzal.spr_u2508__u244A_/* $VF was: spr┈⑊ */(this.spr_u2031_, this.spr_u201D_.spr_u2556__u233E_/* $VF was: spr╖⌾ */(), this.spr_u201D_.spr_u252C__uFE34_/* $VF was: spr┬︴ */(), abyte, i, j),
         0,
         abyte1,
         k,
         j
      );
      return j;
   }

   public sprqqk() {
      this(sprael.spr_u258F__u2449_/* $VF was: spr▏⑉ */());
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprwdga.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\b\u0013");
   }
}
