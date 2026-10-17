package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprzya extends sprhgb {
   private sprnbb spr_u201D_;
   public sprama spr_u2031_;

   public sprzya(InputStream inputstream, sprnbb sprnbb) throws IOException {
      super(false);
      this.spr_u2031_ = sprama.spr_u2550__u2020_/* $VF was: spr═† */(inputstream, sprnbb.spr_u00B6_, sprnbb.spr_u2122_);
      this.spr_u201D_ = sprnbb;
   }

   public sprzya(sprama sprama, sprnbb sprnbb) {
      super(false);
      this.spr_u2031_ = sprama;
      this.spr_u201D_ = sprnbb;
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      return this.spr_u2031_.spr_u2533__u2020_/* $VF was: spr┳† */(this.spr_u201D_.spr_u2122_);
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

      sprzya sprzya = (sprzya)object;
      if (this.spr_u2031_ == null) {
         if (sprzya.spr_u2031_ != null) {
            return false;
         }
      } else if (!this.spr_u2031_.equals(sprzya.spr_u2031_)) {
         return false;
      }

      if (this.spr_u201D_ == null) {
         if (sprzya.spr_u201D_ != null) {
            return false;
         }
      } else if (!this.spr_u201D_.equals(sprzya.spr_u201D_)) {
         return false;
      }

      return true;
   }

   public void spr_u215C__u2020_/* $VF was: spr⅜† */(OutputStream outputstream) throws IOException {
      outputstream.write(this.spr_u2018_/* $VF was: spr‘ */());
   }

   public sprzya(byte[] abyte, sprnbb sprnbb) {
      super(false);
      this.spr_u2031_ = sprama.spr_u257C__u2021_/* $VF was: spr╼‡ */(abyte, sprnbb.spr_u00B6_, sprnbb.spr_u2122_);
      this.spr_u201D_ = sprnbb;
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + (this.spr_u2031_ == null ? 0 : this.spr_u2031_.hashCode());
      return 31 * i + (this.spr_u201D_ == null ? 0 : this.spr_u201D_.hashCode());
   }
}
