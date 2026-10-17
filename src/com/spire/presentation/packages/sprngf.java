package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprngf extends spryye {
   private sprywe spr_u201D_;
   public sprhgf spr_u2031_;

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return this.spr_u2031_.spr_u2533__u2020_/* $VF was: spr┳† */(this.spr_u201D_.spr_u201C_);
   }

   public void spr_u215C__u2020_/* $VF was: spr⅜† */(OutputStream outputstream) throws IOException {
      outputstream.write(this.spr_u2018_/* $VF was: spr‘ */());
   }

   public sprngf(sprhgf sprhgf, sprywe sprywe) {
      super(false);
      this.spr_u2031_ = sprhgf;
      this.spr_u201D_ = sprywe;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null) {
         return false;
      }

      if (this.getClass() != object.getClass()) {
         return false;
      }

      sprngf sprngf = (sprngf)object;
      if (this.spr_u2031_ == null) {
         if (sprngf.spr_u2031_ != null) {
            return false;
         }
      } else if (!this.spr_u2031_.equals(sprngf.spr_u2031_)) {
         return false;
      }

      if (this.spr_u201D_ == null) {
         if (sprngf.spr_u201D_ != null) {
            return false;
         }
      } else if (!this.spr_u201D_.equals(sprngf.spr_u201D_)) {
         return false;
      }

      return true;
   }

   public sprngf(byte[] abyte, sprywe sprywe) {
      super(false);
      this.spr_u2031_ = sprhgf.spr_u257C__u2021_/* $VF was: spr╼‡ */(abyte, sprywe.spr_u00AE_, sprywe.spr_u201C_);
      this.spr_u201D_ = sprywe;
   }

   public sprngf(InputStream inputstream, sprywe sprywe) throws IOException {
      super(false);
      this.spr_u2031_ = sprhgf.spr_u2550__u2020_/* $VF was: spr═† */(inputstream, sprywe.spr_u00AE_, sprywe.spr_u201C_);
      this.spr_u201D_ = sprywe;
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + (this.spr_u2031_ == null ? 0 : this.spr_u2031_.hashCode());
      return 31 * i + (this.spr_u201D_ == null ? 0 : this.spr_u201D_.hashCode());
   }
}
