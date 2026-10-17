package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprnze {
   public sprhgf spr_u2026_;
   public sproaf spr_u203C_;
   public sprhm spr_u201D_;
   public sprhm spr_u2031_;

      public sprnze(com.spire.presentation.packages.sprhm arg0, com.spire.presentation.packages.sprhm arg1, com.spire.presentation.packages.sprhgf arg2, com.spire.presentation.packages.sproaf arg3) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u2026_ = arg2;
      this.spr_u203C_ = arg3;
      return;
   }


   public void spr_u2103__u2046_/* $VF was: spr℃⁆ */(OutputStream outputstream, boolean i) throws IOException {
      int j = this.spr_u203C_.spr_u224C_;
      outputstream.write(this.spr_u2158__u222D_/* $VF was: spr⅘∭ */(this.spr_u2031_));
      boolean flag;
      if (this.spr_u203C_.spr_u2013_ == 0) {
         sprhgf sprhgf = this.spr_u201D_.spr_u2247_/* $VF was: spr≇ */();

         int k;
         for (int l = k = 0; l < sprhgf.spr_u201D_.length; l = k) {
            int i1 = k;
            int j1 = sprhgf.spr_u201D_[k] + j / 2;
            k++;
            sprhgf.spr_u201D_[i1] = j1;
         }

         outputstream.write(sprhgf.spr_u2533__u2020_/* $VF was: spr┳† */(j));
         flag = (boolean)i;
      } else {
         outputstream.write(this.spr_u2158__u222D_/* $VF was: spr⅘∭ */(this.spr_u201D_));
         flag = (boolean)i;
      }

      if (flag) {
         outputstream.write(this.spr_u2026_.spr_u2533__u2020_/* $VF was: spr┳† */(j));
      }
   }

   public sprnze(InputStream inputstream, sproaf sproaf, boolean i) throws IOException {
      int j = sproaf.spr_u00A7_;
      int k = sproaf.spr_u224C_;
      int l = sproaf.spr_uFE3C_;
      int i1 = sproaf.spr_u2019_;
      int j1 = sproaf.spr_u2021_;
      boolean flag = sproaf.spr_u2020_;
      this.spr_u203C_ = sproaf;
      sproaf sproafx;
      if (sproaf.spr_u2026_ == 1) {
         sproafx = sproaf;
         this.spr_u2031_ = spreye.spr_u257B__u2020_/* $VF was: spr╻† */(inputstream, j, l, i1, j1 + 1, j1);
      } else {
         sprhgf sprhgfx = sprhgf.spr_u253E__u2020_/* $VF was: spr┾† */(inputstream, j);
         this.spr_u2031_ = flag ? new sprsxe(sprhgfx) : new sprchf(sprhgfx);
         sproafx = sproaf;
      }

      boolean flag1;
      if (sproafx.spr_u2013_ == 0) {
         sprhgf sprhgf = com.spire.presentation.packages.sprhgf.spr_u2550__u2020_/* $VF was: spr═† */(inputstream, j, k);

         int k1;
         for (int l1 = k1 = 0; l1 < sprhgf.spr_u201D_.length; l1 = k1) {
            int i2 = k1;
            int j2 = sprhgf.spr_u201D_[k1] - k / 2;
            k1++;
            sprhgf.spr_u201D_[i2] = j2;
         }

         this.spr_u201D_ = sprhgf;
         flag1 = (boolean)i;
      } else if (sproaf.spr_u2026_ == 1) {
         flag1 = (boolean)i;
         this.spr_u201D_ = spreye.spr_u257B__u2020_/* $VF was: spr╻† */(inputstream, j, l, i1, j1 + 1, j1);
      } else {
         this.spr_u201D_ = sprhgf.spr_u253E__u2020_/* $VF was: spr┾† */(inputstream, j);
         flag1 = (boolean)i;
      }

      if (flag1) {
         this.spr_u2026_ = sprhgf.spr_u2550__u2020_/* $VF was: spr═† */(inputstream, j, k);
      }
   }

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + (this.spr_u2031_ == null ? 0 : this.spr_u2031_.hashCode());
      i = 31 * i + (this.spr_u201D_ == null ? 0 : this.spr_u201D_.hashCode());
      i = 31 * i + (this.spr_u2026_ == null ? 0 : this.spr_u2026_.hashCode());
      return 31 * i + (this.spr_u203C_ == null ? 0 : this.spr_u203C_.hashCode());
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null) {
         return false;
      }

      if (!(object instanceof sprnze)) {
         return false;
      }

      sprnze sprnze = (sprnze)object;
      if (this.spr_u2031_ == null) {
         if (sprnze.spr_u2031_ != null) {
            return false;
         }
      } else if (!this.spr_u2031_.equals(sprnze.spr_u2031_)) {
         return false;
      }

      if (this.spr_u201D_ == null) {
         if (sprnze.spr_u201D_ != null) {
            return false;
         }
      } else if (!this.spr_u201D_.equals(sprnze.spr_u201D_)) {
         return false;
      }

      if (this.spr_u2026_ == null) {
         if (sprnze.spr_u2026_ != null) {
            return false;
         }
      } else if (!this.spr_u2026_.equals(sprnze.spr_u2026_)) {
         return false;
      }

      if (this.spr_u203C_ == null) {
         if (sprnze.spr_u203C_ != null) {
            return false;
         }
      } else if (!this.spr_u203C_.equals(sprnze.spr_u203C_)) {
         return false;
      }

      return true;
   }

   private byte[] spr_u2158__u222D_(sprhm arg0) {
      return arg0 instanceof spreye ? ((spreye)arg0).spr_u25A9__u2021_() : arg0.spr_u2247_().spr_u25A4__u2021_();
   }
}
