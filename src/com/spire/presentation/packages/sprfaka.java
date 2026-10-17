package com.spire.presentation.packages;

@sprrsa
public class sprfaka<T> extends spryhea implements sprmba<T>, sprxt {
   public static final boolean spr_u2031_ = !sprvrx.class.desiredAssertionStatus();

   private int spr_u2020_;
   private sprvrx<T> spr_u2026_ = new sprvrx<>();
   private int spr_u203C_;
   private T spr_u201D_;

   @Override
   public void dispose() {
   }

   public sprfaka() {
   }

   public sprfaka(sprvrx<T> sprvrx) {
      this();
      this.spr_u2026_ = sprvrx;
      this.spr_u203C_ = sprvrx.spr_u201D_/* $VF was: spr” */();
   }

   @Override
   public T next() {
      if (this.spr_u2020_ >= 0 && this.spr_u2020_ < this.spr_u2026_.size() + 1) {
         return this.spr_u201D_;
      } else {
         throw new spreica(sprjbz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cD,G<X8^0E7\n1K*\n<C-B<XyD6^yY-K+^<NyE+\n1K*\n8F+O8N \n?C7C*B<Nw"));
      }
   }

   @Override
   public void spr_u2504_() {
      this.spr_u25A2__u2447__uFEFF__u2014_();
      this.spr_u2020_ = 0;
      return;
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u203C_ == this.spr_u2026_.spr_u201D_/* $VF was: spr” */()) {
         if (this.spr_u2020_ < 0) {
            return false;
         } else if (this.spr_u2020_ < this.spr_u2026_.size()) {
            this.spr_u201D_ = this.spr_u2026_.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u2020_++);
            return true;
         } else {
            this.spr_u2020_ = this.spr_u2026_.size() + 1;
            return false;
         }
      } else {
         throw new spreica(
            sprhah.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0013\b<\u000b5\u0004$\u000e?\tp\u00101\u0014p\n?\u00039\u00019\u00024\\p\u0002>\u0012=\u0002\"\u0006$\u000e?\tp\b \u0002\"\u0006$\u000e?\tp\n1\u001ep\t?\u0013p\u0002(\u00023\u0012$\u0002~"
            )
         );
      }
   }

   @Override
   public boolean equals(java.lang.Object arg0) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprfaka.spr_u2031_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         boolean recoveredValue1 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(null), (java.lang.Object)(arg0));
         if ((recoveredValue1 ? 1 : 0) == 0) {
            boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(this), (java.lang.Object)(arg0));
            if ((recoveredValue2 ? 1 : 0) == 0) {
               boolean recoveredValue3 = (arg0 instanceof com.spire.presentation.packages.sprfaka);
               if ((recoveredValue3 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprfaka recoveredValue4 = (com.spire.presentation.packages.sprfaka)(arg0);
                  boolean recoveredValue5 = this.spr_u21AE__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprfaka)(recoveredValue4));
                  return recoveredValue5;
               } else {
                  return ((0 & 1) != 0);
               }
            } else {
               return ((1 & 1) != 0);
            }
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         if (arg0 != null) {
            boolean recoveredValue6 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(null), (java.lang.Object)(arg0));
            if ((recoveredValue6 ? 1 : 0) == 0) {
               boolean recoveredValue7 = com.spire.presentation.packages.sprriia.spr_u250F__u2242__uFEFF__u2014_((java.lang.Object)(this), (java.lang.Object)(arg0));
               if ((recoveredValue7 ? 1 : 0) == 0) {
                  boolean recoveredValue8 = (arg0 instanceof com.spire.presentation.packages.sprfaka);
                  if ((recoveredValue8 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprfaka recoveredValue9 = (com.spire.presentation.packages.sprfaka)(arg0);
                     boolean recoveredValue10 = this.spr_u21AE__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprfaka)(recoveredValue9));
                     return recoveredValue10;
                  } else {
                     return ((0 & 1) != 0);
                  }
               } else {
                  return ((1 & 1) != 0);
               }
            } else {
               return ((0 & 1) != 0);
            }
         } else {
            java.lang.AssertionError recoveredValue12 = new java.lang.AssertionError();
            throw recoveredValue12;
         }
      }
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public void spr_u25D0__u2446__uFEFF__u2014_/* $VF was: spr◐⑆﻿— */(sprfaka<T> sprfaka) {
      sprfaka.spr_u2026_ = this.spr_u2026_;
      sprfaka.spr_u2020_ = this.spr_u2020_;
      sprfaka.spr_u203C_ = this.spr_u203C_;
      sprfaka.spr_u201D_ = this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2026_ != null ? this.spr_u2026_.hashCode() : 0;
      i = 31 * i + this.spr_u2020_;
      i = 31 * i + this.spr_u203C_;
      return 31 * i + (this.spr_u201D_ != null ? this.spr_u201D_.hashCode() : 0);
   }

      public static boolean spr_u251D__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprfaka arg0, com.spire.presentation.packages.sprfaka arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprfaka)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   @Override
   public void remove() {
      throw new sprrdia();
   }

   public sprfaka<T> spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprfaka sprfaka = new sprfaka();
      this.spr_u25D0__u2446__uFEFF__u2014_/* $VF was: spr◐⑆﻿— */(sprfaka);
      return sprfaka;
   }

   private void spr_u25A2__u2447__uFEFF__u2014_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprfaka)(this)).spr_u203C_;
      com.spire.presentation.packages.sprvrx recoveredValue1 = ((com.spire.presentation.packages.sprfaka)(this)).spr_u2026_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1)).spr_u201D_();
      if (!(recoveredValue0 == recoveredValue2)) {
         com.spire.presentation.packages.spreica recoveredValue6 = new com.spire.presentation.packages.spreica((java.lang.String)((com.spire.presentation.packages.sprjbz.spr_u2156__u201C_((java.lang.String)(("\u001aE5F<I-C6Dy]8YyG6N0L0O=\u0011yO7_4O+K-C6DyE)O+K-C6DyG8SyD6^yO!O:_-Ow"))))));
         throw recoveredValue6;
      }
      return;
   }

   private boolean spr_u21AE__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprfaka arg0) {
      com.spire.presentation.packages.sprvrx recoveredValue0 = ((com.spire.presentation.packages.sprfaka)(arg0)).spr_u2026_;
      com.spire.presentation.packages.sprvrx recoveredValue1 = ((com.spire.presentation.packages.sprfaka)(this)).spr_u2026_;
      boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue0), (java.lang.Object)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue3 = ((com.spire.presentation.packages.sprfaka)(arg0)).spr_u2020_;
         int recoveredValue4 = ((com.spire.presentation.packages.sprfaka)(this)).spr_u2020_;
         if (recoveredValue3 != recoveredValue4) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue5 = ((com.spire.presentation.packages.sprfaka)(arg0)).spr_u203C_;
            int recoveredValue6 = ((com.spire.presentation.packages.sprfaka)(this)).spr_u203C_;
            if (recoveredValue5 != recoveredValue6) {
               return ((0 & 1) != 0);
            } else {
               java.lang.Object recoveredValue7 = ((com.spire.presentation.packages.sprfaka)(arg0)).spr_u201D_;
               java.lang.Object recoveredValue8 = ((com.spire.presentation.packages.sprfaka)(this)).spr_u201D_;
               boolean recoveredValue9 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue7), (java.lang.Object)(recoveredValue8));
               if ((recoveredValue9 ? 1 : 0) == 0) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprfaka recoveredValue0 = (com.spire.presentation.packages.sprfaka)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprfaka)(this)).spr_u25D0__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprfaka)(recoveredValue0));
      return;
   }

}
