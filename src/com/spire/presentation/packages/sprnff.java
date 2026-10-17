package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class sprnff extends sprjgf {
   public sprhgf spr_u203C_;
   public sprhm spr_u201D_;
   public sprhgf spr_u2031_;

   @Override
   public int hashCode() {
      int i = 1;
      i = 31 * i + (this.spr_u2031_ == null ? 0 : this.spr_u2031_.hashCode());
      i = 31 * i + (this.spr_u201D_ == null ? 0 : this.spr_u201D_.hashCode());
      return 31 * i + (this.spr_u203C_ == null ? 0 : this.spr_u203C_.hashCode());
   }

      public sprnff(java.io.InputStream arg0, com.spire.presentation.packages.sprugf arg1) throws java.io.IOException {
      super((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprugf)(arg1));
      int recoveredValue0 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u224B_;
      if (recoveredValue0 != 1) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u201C_;
         int recoveredValue2 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u00AE_;
         com.spire.presentation.packages.sprhgf recoveredValue3 = com.spire.presentation.packages.sprhgf.spr_u2550__u2020_((java.io.InputStream)(arg0), (int)(recoveredValue1), (int)(recoveredValue2));
         this.spr_u203C_ = recoveredValue3;
         int recoveredValue4 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u201C_;
         com.spire.presentation.packages.sprhgf recoveredValue5 = com.spire.presentation.packages.sprhgf.spr_u253E__u2020_((java.io.InputStream)(arg0), (int)(recoveredValue4));
         com.spire.presentation.packages.sprhgf recoveredValue6 = recoveredValue5;
         boolean recoveredValue7 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u2020_;
         if ((recoveredValue7 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprchf recoveredValue9 = new com.spire.presentation.packages.sprchf((com.spire.presentation.packages.sprhgf)(recoveredValue6));
            this.spr_u201D_ = recoveredValue9;
            this.spr_u2523__u2013_();
            return;
         } else {
            com.spire.presentation.packages.sprsxe recoveredValue11 = new com.spire.presentation.packages.sprsxe((com.spire.presentation.packages.sprhgf)(recoveredValue6));
            this.spr_u201D_ = recoveredValue11;
            this.spr_u2523__u2013_();
            return;
         }
      } else {
         int recoveredValue12 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u201C_;
         int recoveredValue13 = recoveredValue12;
         int recoveredValue14 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u2021_;
         int recoveredValue15 = recoveredValue14;
         int recoveredValue16 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u2042_;
         int recoveredValue17 = recoveredValue16;
         int recoveredValue18 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u00B6_;
         int recoveredValue19 = recoveredValue18;
         boolean recoveredValue20 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u201D_;
         if ((recoveredValue20 ? 1 : 0) == 0) {
            int recoveredValue21 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u00B6_;
            int recoveredValue22 = (recoveredValue21 - 1);
            int recoveredValue23 = recoveredValue22;
            int recoveredValue24 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u201C_;
            int recoveredValue25 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u00AE_;
            com.spire.presentation.packages.sprhgf recoveredValue26 = com.spire.presentation.packages.sprhgf.spr_u2550__u2020_((java.io.InputStream)(arg0), (int)(recoveredValue24), (int)(recoveredValue25));
            this.spr_u203C_ = recoveredValue26;
            com.spire.presentation.packages.spreye recoveredValue27 = com.spire.presentation.packages.spreye.spr_u257B__u2020_((java.io.InputStream)(arg0), (int)(recoveredValue13), (int)(recoveredValue15), (int)(recoveredValue17), (int)(recoveredValue19), (int)(recoveredValue23));
            this.spr_u201D_ = recoveredValue27;
            this.spr_u2523__u2013_();
            return;
         } else {
            int recoveredValue28 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u00B6_;
            int recoveredValue29 = recoveredValue28;
            int recoveredValue30 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u201C_;
            int recoveredValue31 = ((com.spire.presentation.packages.sprugf)(arg1)).spr_u00AE_;
            com.spire.presentation.packages.sprhgf recoveredValue32 = com.spire.presentation.packages.sprhgf.spr_u2550__u2020_((java.io.InputStream)(arg0), (int)(recoveredValue30), (int)(recoveredValue31));
            this.spr_u203C_ = recoveredValue32;
            com.spire.presentation.packages.spreye recoveredValue33 = com.spire.presentation.packages.spreye.spr_u257B__u2020_((java.io.InputStream)(arg0), (int)(recoveredValue13), (int)(recoveredValue15), (int)(recoveredValue17), (int)(recoveredValue19), (int)(recoveredValue29));
            this.spr_u201D_ = recoveredValue33;
            this.spr_u2523__u2013_();
            return;
         }
      }
   }


   public void spr_u215C__u2020_/* $VF was: spr⅜† */(OutputStream outputstream) throws IOException {
      outputstream.write(this.spr_u2018_/* $VF was: spr‘ */());
   }

      public sprnff(com.spire.presentation.packages.sprhgf arg0, com.spire.presentation.packages.sprhm arg1, com.spire.presentation.packages.sprhgf arg2, com.spire.presentation.packages.sprugf arg3) {
      super((boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprugf)(arg3));
      this.spr_u203C_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }


      public sprnff(byte[] arg0, com.spire.presentation.packages.sprugf arg1) throws java.io.IOException {
      java.io.ByteArrayInputStream recoveredValue1 = new java.io.ByteArrayInputStream((byte[])(arg0));
      this((java.io.InputStream)(recoveredValue1), (com.spire.presentation.packages.sprugf)(arg1));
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

      if (!(object instanceof sprnff)) {
         return false;
      }

      sprnff sprnff = (sprnff)object;
      if (this.spr_u2031_ == null) {
         if (sprnff.spr_u2031_ != null) {
            return false;
         }
      } else if (!this.spr_u2031_.equals(sprnff.spr_u2031_)) {
         return false;
      }

      if (this.spr_u201D_ == null) {
         if (sprnff.spr_u201D_ != null) {
            return false;
         }
      } else if (!this.spr_u201D_.equals(sprnff.spr_u201D_)) {
         return false;
      }

      return this.spr_u203C_.equals(sprnff.spr_u203C_);
   }

   public byte[] spr_u2018_() {
      com.spire.presentation.packages.sprhgf recoveredValue0 = ((com.spire.presentation.packages.sprnff)(this)).spr_u203C_;
      com.spire.presentation.packages.sprugf recoveredValue1 = ((com.spire.presentation.packages.sprjgf)(this)).spr_u2031_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprugf)(recoveredValue1)).spr_u00AE_;
      byte[] recoveredValue3 = ((com.spire.presentation.packages.sprhgf)(recoveredValue0)).spr_u2533__u2020_((int)(recoveredValue2));
      byte[] recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprhm recoveredValue5 = ((com.spire.presentation.packages.sprnff)(this)).spr_u201D_;
      boolean recoveredValue6 = (recoveredValue5 instanceof com.spire.presentation.packages.spreye);
      if ((recoveredValue6 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprhm recoveredValue7 = ((com.spire.presentation.packages.sprnff)(this)).spr_u201D_;
         com.spire.presentation.packages.sprhgf recoveredValue8 = ((com.spire.presentation.packages.sprhm)(recoveredValue7)).spr_u2247_();
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprhgf)(recoveredValue8)).spr_u25A4__u2021_();
         byte[] recoveredValue10 = recoveredValue9;
         int recoveredValue11 = recoveredValue4.length;
         int recoveredValue12 = recoveredValue10.length;
         int recoveredValue13 = (recoveredValue11 + recoveredValue12);
         byte[] recoveredValue14 = new byte[recoveredValue13];
         byte[] recoveredValue15 = recoveredValue14;
         int recoveredValue16 = recoveredValue4.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(0), (java.lang.Object)(recoveredValue15), (int)(0), (int)(recoveredValue16));
         int recoveredValue17 = recoveredValue4.length;
         int recoveredValue18 = recoveredValue10.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue10), (int)(0), (java.lang.Object)(recoveredValue15), (int)(recoveredValue17), (int)(recoveredValue18));
         return (byte[])(recoveredValue15);
      } else {
         com.spire.presentation.packages.sprhm recoveredValue19 = ((com.spire.presentation.packages.sprnff)(this)).spr_u201D_;
         com.spire.presentation.packages.spreye recoveredValue20 = (com.spire.presentation.packages.spreye)(recoveredValue19);
         byte[] recoveredValue21 = ((com.spire.presentation.packages.spreye)(recoveredValue20)).spr_u25A9__u2021_();
         byte[] recoveredValue22 = recoveredValue21;
         int recoveredValue23 = recoveredValue4.length;
         int recoveredValue24 = recoveredValue22.length;
         int recoveredValue25 = (recoveredValue23 + recoveredValue24);
         byte[] recoveredValue26 = new byte[recoveredValue25];
         byte[] recoveredValue27 = recoveredValue26;
         int recoveredValue28 = recoveredValue4.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue4), (int)(0), (java.lang.Object)(recoveredValue27), (int)(0), (int)(recoveredValue28));
         int recoveredValue29 = recoveredValue4.length;
         int recoveredValue30 = recoveredValue22.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue22), (int)(0), (java.lang.Object)(recoveredValue27), (int)(recoveredValue29), (int)(recoveredValue30));
         return (byte[])(recoveredValue27);
      }
   }

   private void spr_u2523__u2013_() {
      com.spire.presentation.packages.sprugf recoveredValue0 = ((com.spire.presentation.packages.sprjgf)(this)).spr_u2031_;
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprugf)(recoveredValue0)).spr_u201D_;
      if ((recoveredValue1 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprhm recoveredValue2 = ((com.spire.presentation.packages.sprnff)(this)).spr_u201D_;
         com.spire.presentation.packages.sprhgf recoveredValue3 = ((com.spire.presentation.packages.sprhm)(recoveredValue2)).spr_u2247_();
         com.spire.presentation.packages.sprhgf recoveredValue4 = ((com.spire.presentation.packages.sprhgf)(recoveredValue3)).spr_u257F__u2021_();
         ((com.spire.presentation.packages.sprnff)(this)).spr_u2031_ = recoveredValue4;
         return;
      } else {
         com.spire.presentation.packages.sprhgf recoveredValue8 = new com.spire.presentation.packages.sprhgf((int)((((com.spire.presentation.packages.sprugf)((((com.spire.presentation.packages.sprjgf)(this)).spr_u2031_))).spr_u201C_)));
         ((com.spire.presentation.packages.sprnff)(this)).spr_u2031_ = recoveredValue8;
         com.spire.presentation.packages.sprhgf recoveredValue9 = ((com.spire.presentation.packages.sprnff)(this)).spr_u2031_;
         int[] recoveredValue10 = ((com.spire.presentation.packages.sprhgf)(recoveredValue9)).spr_u201D_;
         recoveredValue10[0] = 1;
         return;
      }
   }
}
