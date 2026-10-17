package com.spire.presentation.packages;

public class sprmyk extends sprewk {
   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprali.spr_u2156__u201C_/* $VF was: spr⅖“ */("+{^\u0010\\");
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      this.spr_u203C_ = (boolean)i;
      this.spr_u201D_ = (spraxk)sprbj;
      sprmr sprmr = this.spr_u2031_;
      boolean flag;
      sprmyk sprmyk;
      if (!this.spr_u201D_.spr_u258E__u233E_/* $VF was: spr▎⌾ */()) {
         flag = true;
         sprmyk = this;
      } else {
         flag = false;
         sprmyk = this;
      }

      sprmr.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(flag, sprmyk.spr_u201D_.spr_u2447_/* $VF was: spr⑇ */().spr_u25A4__u2444_/* $VF was: spr▤⑄ */());
      if (this.spr_u201D_.spr_u252C__uFE34_/* $VF was: spr┬︴ */().length != 7) {
         throw new IllegalArgumentException(
            sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u0012\u000b\u0004\u0005E\u001d\r\u0001\u0010\u0002\u0001N\u0007\u000bE[SN\u0007\u0007\u0011\u001d")
         );
      }
   }

   @Override
   public int spr_u2547__u2449_/* $VF was: spr╇⑉ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      System.arraycopy(
         this.spr_u201D_.spr_u00A7__u2013_/* $VF was: spr§– */() > 256
            ? spr_u251B__u244A_/* $VF was: spr┛⑊ */(
               sprzal.spr_u2102__u2447_/* $VF was: sprℂ⑇ */(
                  this.spr_u2031_, this.spr_u201D_.spr_u2556__u233E_/* $VF was: spr╖⌾ */(), this.spr_u201D_.spr_u252C__uFE34_/* $VF was: spr┬︴ */(), spr_u322F__u20E0__u2449_/* $VF was: spr㈯⃠⑉ */(abyte), i, j / 2
               )
            )
            : sprzal.spr_u252C__u2447_/* $VF was: spr┬⑇ */(this.spr_u2031_, this.spr_u201D_.spr_u2556__u233E_/* $VF was: spr╖⌾ */(), this.spr_u201D_.spr_u252C__uFE34_/* $VF was: spr┬︴ */(), abyte, i, j),
         0,
         abyte1,
         k,
         j
      );
      return j;
   }

   @Override
   public int spr_u252B__u244A_/* $VF was: spr┫⑊ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      System.arraycopy(
         this.spr_u201D_.spr_u00A7__u2013_/* $VF was: spr§– */() > 256
            ? spr_u251B__u244A_/* $VF was: spr┛⑊ */(
               sprzal.spr_u2539__u2447_/* $VF was: spr┹⑇ */(
                  this.spr_u2031_, this.spr_u201D_.spr_u2556__u233E_/* $VF was: spr╖⌾ */(), this.spr_u201D_.spr_u252C__uFE34_/* $VF was: spr┬︴ */(), spr_u322F__u20E0__u2449_/* $VF was: spr㈯⃠⑉ */(abyte), i, j / 2
               )
            )
            : sprzal.spr_u25D0__u2447_/* $VF was: spr◐⑇ */(this.spr_u2031_, this.spr_u201D_.spr_u2556__u233E_/* $VF was: spr╖⌾ */(), this.spr_u201D_.spr_u252C__uFE34_/* $VF was: spr┬︴ */(), abyte, i, j),
         0,
         abyte1,
         k,
         j
      );
      return j;
   }

   public sprmyk() {
      this(sprael.spr_u258F__u2449_/* $VF was: spr▏⑉ */());
   }

   public sprmyk(sprmr sprmr) {
      super(sprmr);
      if (sprmr.spr_u257C_/* $VF was: spr╼ */() != 16) {
         throw new IllegalArgumentException(
            sprali.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\fN\b\u001d\u000eT\u001dU\bOMS\bX\tNMI\u0002\u001d\u000fXM\f_\u0005M_\u0004I\u001e")
         );
      }

      if (sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */("com.spire.psmodel.security.fpe.disable")) {
         throw new UnsupportedOperationException(sprfiz.spr_u2156__u201C_/* $VF was: spr⅖“ */("#> N\u0001\u0007\u0016\u000f\u0007\u0002\u0000\n"));
      }
   }
}
