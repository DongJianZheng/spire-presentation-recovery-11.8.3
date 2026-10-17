package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprobb extends sprpxa {
   public sprama spr_u2031_;

   public byte[] spr_u2018_() {
      com.spire.presentation.packages.sprama recoveredValue0 = ((com.spire.presentation.packages.sprobb)(this)).spr_u2031_;
      com.spire.presentation.packages.sprheb recoveredValue1 = ((com.spire.presentation.packages.sprpxa)(this)).spr_u2031_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprheb)(recoveredValue1)).spr_u2013_;
      byte[] recoveredValue3 = ((com.spire.presentation.packages.sprama)(recoveredValue0)).spr_u2533__u2020_((int)(recoveredValue2));
      return (byte[])(recoveredValue3);
   }

   public sprobb(byte[] abyte, sprheb sprheb) {
      super(false, sprheb);
      this.spr_u2031_ = sprama.spr_u257C__u2021_/* $VF was: spr╼‡ */(abyte, sprheb.spr_u201C_, sprheb.spr_u2013_);
   }

   public sprobb(InputStream inputstream, sprheb sprheb) throws IOException {
      super(false, sprheb);
      this.spr_u2031_ = sprama.spr_u2550__u2020_/* $VF was: spr═† */(inputstream, sprheb.spr_u201C_, sprheb.spr_u2013_);
   }

   public sprobb(sprama sprama, sprheb sprheb) {
      super(false, sprheb);
      this.spr_u2031_ = sprama;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null) {
         return false;
      }

      if (!(object instanceof sprobb)) {
         return false;
      }

      sprobb sprobb = (sprobb)object;
      if (this.spr_u2031_ == null) {
         if (sprobb.spr_u2031_ != null) {
            return false;
         }
      } else if (!this.spr_u2031_.equals(sprobb.spr_u2031_)) {
         return false;
      }

      if (this.spr_u2031_ == null) {
         if (sprobb.spr_u2031_ != null) {
            return false;
         }
      } else if (!this.spr_u2031_.equals(sprobb.spr_u2031_)) {
         return false;
      }

      return true;
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + (this.spr_u2031_ == null ? 0 : this.spr_u2031_.hashCode());
      return 31 * i + (this.spr_u2031_ == null ? 0 : this.spr_u2031_.hashCode());
   }

   public void spr_u215C__u2020_/* $VF was: spr⅜† */(OutputStream outputstream) throws IOException {
      outputstream.write(this.spr_u2018_/* $VF was: spr‘ */());
   }
}
