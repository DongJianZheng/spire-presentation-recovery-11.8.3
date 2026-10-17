package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprsza {
   public sprama spr_u2026_;
   public sprcya spr_u203C_;
   public sprk spr_u201D_;
   public sprk spr_u2031_;

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + (this.spr_u201D_ == null ? 0 : this.spr_u201D_.hashCode());
      i = 31 * i + (this.spr_u2031_ == null ? 0 : this.spr_u2031_.hashCode());
      i = 31 * i + (this.spr_u2026_ == null ? 0 : this.spr_u2026_.hashCode());
      return 31 * i + (this.spr_u203C_ == null ? 0 : this.spr_u203C_.hashCode());
   }

   public void spr_u2103__u2046_/* $VF was: spr℃⁆ */(OutputStream outputstream, boolean i) throws IOException {
      int j = this.spr_u203C_.spr_u222E_;
      outputstream.write(this.spr_u2154__u2046_/* $VF was: spr⅔⁆ */(this.spr_u201D_));
      boolean flag;
      if (this.spr_u203C_.spr_u2031_ == 0) {
         sprama sprama = this.spr_u2031_.spr_u2247_/* $VF was: spr≇ */();

         int k;
         for (int l = k = 0; l < sprama.spr_u2026_.length; l = k) {
            int i1 = k;
            int j1 = sprama.spr_u2026_[k] + j / 2;
            k++;
            sprama.spr_u2026_[i1] = j1;
         }

         outputstream.write(sprama.spr_u2533__u2020_/* $VF was: spr┳† */(j));
         flag = (boolean)i;
      } else {
         outputstream.write(this.spr_u2154__u2046_/* $VF was: spr⅔⁆ */(this.spr_u2031_));
         flag = (boolean)i;
      }

      if (flag) {
         outputstream.write(this.spr_u2026_.spr_u2533__u2020_/* $VF was: spr┳† */(j));
      }
   }

      public sprsza(com.spire.presentation.packages.sprk arg0, com.spire.presentation.packages.sprk arg1, com.spire.presentation.packages.sprama arg2, com.spire.presentation.packages.sprcya arg3) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      this.spr_u2026_ = arg2;
      this.spr_u203C_ = arg3;
      return;
   }


   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null) {
         return false;
      }

      if (!(object instanceof sprsza)) {
         return false;
      }

      sprsza sprsza = (sprsza)object;
      if (this.spr_u201D_ == null) {
         if (sprsza.spr_u201D_ != null) {
            return false;
         }
      } else if (!this.spr_u201D_.equals(sprsza.spr_u201D_)) {
         return false;
      }

      if (this.spr_u2031_ == null) {
         if (sprsza.spr_u2031_ != null) {
            return false;
         }
      } else if (!this.spr_u2031_.equals(sprsza.spr_u2031_)) {
         return false;
      }

      if (this.spr_u2026_ == null) {
         if (sprsza.spr_u2026_ != null) {
            return false;
         }
      } else if (!this.spr_u2026_.equals(sprsza.spr_u2026_)) {
         return false;
      }

      if (this.spr_u203C_ == null) {
         if (sprsza.spr_u203C_ != null) {
            return false;
         }
      } else if (!this.spr_u203C_.equals(sprsza.spr_u203C_)) {
         return false;
      }

      return true;
   }

   public sprsza(InputStream inputstream, sprcya sprcya, boolean i) throws IOException {
      int j = sprcya.spr_uFE3C_;
      int k = sprcya.spr_u222E_;
      int l = sprcya.spr_u2019_;
      int i1 = sprcya.spr_u2030_;
      int j1 = sprcya.spr_u2020_;
      boolean flag = sprcya.spr_u2122_;
      this.spr_u203C_ = sprcya;
      sprcya sprcyax;
      if (sprcya.spr_u00A7_ == 1) {
         sprcyax = sprcya;
         this.spr_u201D_ = sprpqa.spr_u257B__u2020_/* $VF was: spr╻† */(inputstream, j, l, i1, j1 + 1, j1);
      } else {
         sprama spramax = sprama.spr_u253E__u2020_/* $VF was: spr┾† */(inputstream, j);
         this.spr_u201D_ = flag ? new sproqa(spramax) : new sprwua(spramax);
         sprcyax = sprcya;
      }

      boolean flag1;
      if (sprcyax.spr_u2031_ == 0) {
         sprama sprama = com.spire.presentation.packages.sprama.spr_u2550__u2020_/* $VF was: spr═† */(inputstream, j, k);

         int k1;
         for (int l1 = k1 = 0; l1 < sprama.spr_u2026_.length; l1 = k1) {
            int i2 = k1;
            int j2 = sprama.spr_u2026_[k1] - k / 2;
            k1++;
            sprama.spr_u2026_[i2] = j2;
         }

         this.spr_u2031_ = sprama;
         flag1 = (boolean)i;
      } else if (sprcya.spr_u00A7_ == 1) {
         flag1 = (boolean)i;
         this.spr_u2031_ = sprpqa.spr_u257B__u2020_/* $VF was: spr╻† */(inputstream, j, l, i1, j1 + 1, j1);
      } else {
         this.spr_u2031_ = sprama.spr_u253E__u2020_/* $VF was: spr┾† */(inputstream, j);
         flag1 = (boolean)i;
      }

      if (flag1) {
         this.spr_u2026_ = sprama.spr_u2550__u2020_/* $VF was: spr═† */(inputstream, j, k);
      }
   }

   private byte[] spr_u2154__u2046_(com.spire.presentation.packages.sprk arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprpqa);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprama recoveredValue1 = ((com.spire.presentation.packages.sprk)(arg0)).spr_u2247_();
         byte[] recoveredValue2 = ((com.spire.presentation.packages.sprama)(recoveredValue1)).spr_u25A4__u2021_();
         return (byte[])(recoveredValue2);
      } else {
         com.spire.presentation.packages.sprpqa recoveredValue3 = (com.spire.presentation.packages.sprpqa)(arg0);
         byte[] recoveredValue4 = ((com.spire.presentation.packages.sprpqa)(recoveredValue3)).spr_u25A9__u2021_();
         return (byte[])(recoveredValue4);
      }
   }
}
