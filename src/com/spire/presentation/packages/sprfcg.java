package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprfcg {
   private boolean spr_u2026_;
   private byte[] spr_u203C_;
   private final sprsil spr_u201D_;
   private final sprsvf spr_u2031_ = new sprsvf();

   public byte[] spr_u2586__u2243_/* $VF was: spr▆≃ */() {
      return ((spryvf)this.spr_u201D_.spr_u2155_/* $VF was: spr⅕ */()).spr_u2555__u224B_/* $VF was: spr╕≋ */();
   }

   public sprfcg(SecureRandom arg0) {
      this.spr_u203C_ = null;
      this.spr_u2026_ = false;
      sprowf var10002 = new sprowf();
      var10002.spr_u253A_/* $VF was: spr┺ */(new sprgye(arg0, 2048));
      this.spr_u201D_ = var10002.spr_u2503_/* $VF was: spr┃ */();
      this.spr_u2031_.spr_u2547__u2013_/* $VF was: spr╇– */(this.spr_u201D_.spr_u252B_/* $VF was: spr┫ */());
   }

   public sprezf spr_u2542__u2013_/* $VF was: spr╂– */(byte[] arg0) {
      if (this.spr_u2026_) {
         throw new IllegalStateException(sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("FZMC@JV\u000fECVJEK]\u000fQ\\AK"));
      }

      this.spr_u2026_ = true;
      return new sprezf(this.spr_u2031_.spr_u2531__u2013_/* $VF was: spr┱– */(new spryvf(arg0)), this.spr_u203C_, null);
   }

   public sprfcg spr_u2540__u224B_/* $VF was: spr╀≋ */(byte[] arg0) {
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(arg0);
      return this;
   }
}
