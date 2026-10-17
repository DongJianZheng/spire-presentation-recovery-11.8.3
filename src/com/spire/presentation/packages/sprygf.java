package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprygf extends sprjgf {
   public sprhgf spr_u2031_;

   public sprygf(InputStream inputstream, sprugf sprugf) throws IOException {
      super(false, sprugf);
      this.spr_u2031_ = sprhgf.spr_u2550__u2020_/* $VF was: spr═† */(inputstream, sprugf.spr_u201C_, sprugf.spr_u00AE_);
   }

   public sprygf(sprhgf sprhgf, sprugf sprugf) {
      super(false, sprugf);
      this.spr_u2031_ = sprhgf;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null) {
         return false;
      }

      if (!(object instanceof sprygf)) {
         return false;
      }

      sprygf sprygf = (sprygf)object;
      if (this.spr_u2031_ == null) {
         if (sprygf.spr_u2031_ != null) {
            return false;
         }
      } else if (!this.spr_u2031_.equals(sprygf.spr_u2031_)) {
         return false;
      }

      if (this.spr_u2031_ == null) {
         if (sprygf.spr_u2031_ != null) {
            return false;
         }
      } else if (!this.spr_u2031_.equals(sprygf.spr_u2031_)) {
         return false;
      }

      return true;
   }

   public byte[] spr_u2018_() {
      com.spire.presentation.packages.sprhgf recoveredValue0 = ((com.spire.presentation.packages.sprygf)(this)).spr_u2031_;
      com.spire.presentation.packages.sprugf recoveredValue1 = ((com.spire.presentation.packages.sprjgf)(this)).spr_u2031_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprugf)(recoveredValue1)).spr_u00AE_;
      byte[] recoveredValue3 = ((com.spire.presentation.packages.sprhgf)(recoveredValue0)).spr_u2533__u2020_((int)(recoveredValue2));
      return (byte[])(recoveredValue3);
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

   public sprygf(byte[] abyte, sprugf sprugf) {
      super(false, sprugf);
      this.spr_u2031_ = sprhgf.spr_u257C__u2021_/* $VF was: spr╼‡ */(abyte, sprugf.spr_u201C_, sprugf.spr_u00AE_);
   }
}
