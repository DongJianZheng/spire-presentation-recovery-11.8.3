package com.spire.presentation.packages;

import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.zip.InflaterInputStream;

public class sprhhd implements sprwl {
   public final sprije spr_u201D_;
   public final sprhmd spr_u2031_;

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_;
   }

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      FilterInputStream filterinputstream = new InflaterInputStream(inputstream);
      if (sprhmd.spr_u322E__u20DE__u21A1_/* $VF was: spr㈮⃞↡ */(this.spr_u2031_) >= 0L) {
         filterinputstream = new sprrjd(filterinputstream, sprhmd.spr_u322E__u20DE__u21A1_/* $VF was: spr㈮⃞↡ */(this.spr_u2031_));
      }

      return filterinputstream;
   }

   public sprhhd(sprhmd sprhmd, sprije sprije) {
      this.spr_u2031_ = sprhmd;
      this.spr_u201D_ = sprije;
   }
}
