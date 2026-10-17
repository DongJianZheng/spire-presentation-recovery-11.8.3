package com.spire.presentation.packages;

import com.spire.presentation.TextHighLightingOptions;
import java.util.concurrent.TimeUnit;

public final class spregq {
   public int spr_u201C_;
   public int spr_u2018_ = -1;
   public boolean spr_u2020_;
   public boolean spr_u2026_;
   public boolean spr_u203C_;
   public int spr_u201D_;
   public boolean spr_u2031_;

   public com.spire.presentation.packages.sprugq spr_u2535__u2013_() {
      com.spire.presentation.packages.sprugq recoveredValue1 = new com.spire.presentation.packages.sprugq((com.spire.presentation.packages.spregq)(this), (com.spire.presentation.packages.sprhgq)(null));
      return (com.spire.presentation.packages.sprugq)(recoveredValue1);
   }

   public spregq spr_u222C__u2531_/* $VF was: spr∬┱ */() {
      this.spr_u2020_ = true;
      return this;
   }

   public spregq spr_u2247__u2531_/* $VF was: spr≇┱ */(int i, TimeUnit timeunit) {
      if (i < 0) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u0006\u001f&\u0000\u0002G[GW]G")).append(i).toString()
         );
      }

      long j = timeunit.toSeconds(i);
      this.spr_u2018_ = j > 2147483647L ? Integer.MAX_VALUE : (int)j;
      return this;
   }

   public spregq spr_u21AE__u2532_/* $VF was: spr↮┲ */(int i, TimeUnit timeunit) {
      if (i < 0) {
         throw new IllegalArgumentException(new StringBuilder().insert(0, sprqhca.spr_u2156__u201C_/* $VF was: spr⅖“ */("i$|\u0016p$h $y$u>e")).append(i).toString());
      }

      long j = timeunit.toSeconds(i);
      this.spr_u201C_ = j > 2147483647L ? Integer.MAX_VALUE : (int)j;
      return this;
   }

   public spregq() {
      this.spr_u201C_ = -1;
      this.spr_u201D_ = -1;
   }

   public spregq spr_u258A__u2532_/* $VF was: spr▊┲ */() {
      this.spr_u2026_ = true;
      return this;
   }

   public spregq spr_u253C__u2534_/* $VF was: spr┼┴ */() {
      this.spr_u2031_ = true;
      return this;
   }

   public spregq spr_u25D0__u2534_/* $VF was: spr◐┴ */() {
      this.spr_u203C_ = true;
      return this;
   }

   public spregq spr_u2505__u2533_/* $VF was: spr┅┳ */(int i, TimeUnit timeunit) {
      if (i < 0) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, TextHighLightingOptions.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u000e\t!\u0015\u0002\u0014\u000fG[GW]G")).append(i).toString()
         );
      }

      long j = timeunit.toSeconds(i);
      this.spr_u201D_ = j > 2147483647L ? Integer.MAX_VALUE : (int)j;
      return this;
   }
}
