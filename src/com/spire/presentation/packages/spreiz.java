package com.spire.presentation.packages;

import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.TextParagraphProperties;

public class spreiz {
   public boolean spr_u2021_;
   public String spr_u2022_;
   public String spr_u00AE_;
   public String spr_u00A9_;
   public PortionFormatEx spr_u2019_;
   public float spr_u00B6_;
   public float spr_u201C_;
   public boolean spr_u2018_ = false;
   public float spr_u2020_;
   public boolean spr_u2026_ = false;
   public boolean spr_u203C_ = false;
   public TextParagraphProperties spr_u201D_;
   public float spr_u2031_;

   public spreiz(spreiz spreiz) throws Exception {
      this.spr_u2021_ = false;
      this.spr_u2022_ = "";
      this.spr_u2020_ = 0.0F;
      this.spr_u00B6_ = 0.0F;
      this.spr_u2031_ = 0.0F;
      this.spr_u201C_ = 0.0F;
      this.spr_u00A9_ = "";
      this.spr_u00AE_ = "";
      this.spr_u2019_ = new PortionFormatEx(spreiz.spr_u2019_);
      this.spr_u201D_ = new TextParagraphProperties(spreiz.spr_u201D_);
      this.spr_u2026_ = spreiz.spr_u2026_;
      this.spr_u2021_ = spreiz.spr_u2021_;
      this.spr_u2022_ = spreiz.spr_u2022_;
      this.spr_u2020_ = spreiz.spr_u2020_;
      this.spr_u00B6_ = spreiz.spr_u00B6_;
      this.spr_u2031_ = spreiz.spr_u2031_;
      this.spr_u201C_ = spreiz.spr_u201C_;
      this.spr_u00A9_ = spreiz.spr_u00A9_;
      this.spr_u00AE_ = spreiz.spr_u00AE_;
   }

   public spreiz() {
      this.spr_u2021_ = false;
      this.spr_u2022_ = "";
      this.spr_u2020_ = 0.0F;
      this.spr_u00B6_ = 0.0F;
      this.spr_u2031_ = 0.0F;
      this.spr_u201C_ = 0.0F;
      this.spr_u00A9_ = "";
      this.spr_u00AE_ = "";

      spreiz spreiz;
      label14: {
         try {
            this.spr_u2019_ = new PortionFormatEx();
         } catch (Exception exception) {
            spreiz = this;
            exception.printStackTrace();
            break label14;
         }

         spreiz = this;
      }

      spreiz.spr_u201D_ = new TextParagraphProperties();
   }
}
