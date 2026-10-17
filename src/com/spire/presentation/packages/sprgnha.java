package com.spire.presentation.packages;

public class sprgnha implements sprjca {
   public sprbgha[] spr_u00B6_;
   public spruiha spr_u201C_;
   public String[] spr_u2018_;
   public String[] spr_u2020_;
   public sprhmha[] spr_u2026_;
   public spralq spr_u203C_;
   public sprzzga spr_u201D_;
   public sprejha[] spr_u2031_;

   public sprgnha(spruiha spruiha, sprejha[] asprejha, sprhmha[] asprhmha, sprbgha[] asprbgha, String[] astring, String[] astring1, spralq spralq) {
      this.spr_u2031_ = asprejha;
      this.spr_u2026_ = asprhmha;
      this.spr_u00B6_ = asprbgha;
      this.spr_u2018_ = astring;
      this.spr_u2020_ = astring1;
      this.spr_u203C_ = spralq;
      this.spr_u201C_ = spruiha;
      this.spr_u201D_ = new sprvhha(this);
   }

   @Override
   public sprzzga spr_u2557__u00AE_/* $VF was: spr╗® */() {
      return this.spr_u201D_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
   }
}
