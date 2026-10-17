package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.TextParagraphProperties;

public class sprelca {
   public ActiveSlide spr_u2018_;
   public sprodr spr_u2020_;
   private sprykca spr_u2026_;
   public int spr_u203C_;
   public TextParagraphProperties spr_u201D_;
   public sprnoca spr_u2031_;

   public sprykca spr_u224C__u2533_/* $VF was: spr≌┳ */() {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new sprykca(this.spr_u201D_, this.spr_u2018_, this.spr_u2020_);
      }

      return this.spr_u2026_;
   }

   public sprelca(TextParagraphProperties textparagraphproperties, sprnoca sprnoca, ActiveSlide activeslide, sprodr sprodr) {
      this.spr_u201D_ = textparagraphproperties;
      this.spr_u203C_ = sprnoca.spr_u201D_;
      this.spr_u2031_ = sprnoca;
      this.spr_u2018_ = activeslide;
      this.spr_u2020_ = sprodr;
   }
}
