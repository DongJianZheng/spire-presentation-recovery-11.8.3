package com.spire.presentation.packages;

import com.spire.presentation.charts.entity.ChartRotationThreeD;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public class sprkwf implements sprjn {
   private final sprlyf spr_u203C_;
   private final int spr_u201D_;
   private final spruag[] spr_u2031_;

   public sprlyf spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u203C_;
   }

   public spruag[] spr_u203C__u224B_/* $VF was: spr‼≋ */() {
      return this.spr_u2031_;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u201D_;
      i = 31 * i + Arrays.hashCode(this.spr_u2031_);
      return 31 * i + (this.spr_u203C_ != null ? this.spr_u203C_.hashCode() : 0);
   }

   public static sprkwf spr_u233E__u224B_/* $VF was: spr⌾≋ */(Object object, int i) throws IOException {
      if (object instanceof sprkwf) {
         return (sprkwf)object;
      }

      if (object instanceof DataInputStream) {
         int k;
         if ((k = ((DataInputStream)object).readInt()) != i - 1) {
            throw new IllegalStateException(sprnek.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015t\u000bl[b\u0003d\u001eb\u001fb\u001f'\u0016f\u0003I\bw\u0010"));
         }

         spruag[] aspruag1 = new spruag[k];
         boolean flag = true;
         spruag[] aspruag = aspruag1;
         int j;
         if (k != 0) {
            for (int l = j = 0; l < aspruag.length; l = j) {
               int i1 = j;
               spruag spruag = new spruag(sprlyf.spr_u2531__u201C_/* $VF was: spr┱“ */(object), sprbxf.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
               j++;
               aspruag[i1] = spruag;
            }
         }

         sprlyf sprlyf = com.spire.presentation.packages.sprlyf.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
         return new sprkwf(k, aspruag, sprlyf);
      } else if (object instanceof byte[]) {
         DataInputStream datainputstream = null;

         try {
            return spr_u233E__u224B_/* $VF was: spr⌾≋ */(datainputstream = new DataInputStream(new ByteArrayInputStream((byte[])object)), i);
         } finally {
            if (datainputstream != null) {
               datainputstream.close();
            }
         }
      } else if (object instanceof InputStream) {
         return spr_u233E__u224B_/* $VF was: spr⌾≋ */(sprkqe.spr_u203C__u201D_/* $VF was: spr‼” */((InputStream)object), i);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, ChartRotationThreeD.spr_u2156__u201C_/* $VF was: spr⅖“ */("D^IQHK\u0007OFMTZ\u0007")).append(object).toString()
         );
      }
   }

   public sprkwf(int i, spruag[] aspruag, sprlyf sprlyf) {
      this.spr_u201D_ = i;
      this.spr_u2031_ = aspruag;
      this.spr_u203C_ = sprlyf;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object != null && this.getClass() == object.getClass()) {
         sprkwf sprkwf = (sprkwf)object;
         if (this.spr_u201D_ != sprkwf.spr_u201D_) {
            return false;
         }

         if (this.spr_u2031_.length != sprkwf.spr_u2031_.length) {
            return false;
         }

         int i;
         for (int j = i = 0; j < this.spr_u2031_.length; j = ++i) {
            if (!this.spr_u2031_[i].equals(sprkwf.spr_u2031_[i])) {
               return false;
            }
         }

         return this.spr_u203C_ != null ? this.spr_u203C_.equals(sprkwf.spr_u203C_) : sprkwf.spr_u203C_ == null;
      } else {
         return false;
      }
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      sprutf sprutf;
      (sprutf = com.spire.presentation.packages.sprutf.spr_u215D__u224B_/* $VF was: spr⅝≋ */()).spr_u2520__u224B_/* $VF was: spr┠≋ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         spruag[] aspruag = this.spr_u2031_;
         int i = this.spr_u2031_.length;

         int j;
         for (int k = j = 0; k < i; k = j) {
            spruag spruag = aspruag[j];
            j++;
            sprutf.spr_u251A__u224B_/* $VF was: spr┚≋ */(spruag);
         }
      }

      sprutf.spr_u251A__u224B_/* $VF was: spr┚≋ */(this.spr_u203C_);
      return sprutf.spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public int spr_u00B6__u224B_/* $VF was: spr¶≋ */() {
      return this.spr_u201D_;
   }
}
