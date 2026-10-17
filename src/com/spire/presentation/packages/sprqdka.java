package com.spire.presentation.packages;

@sprrsa
public abstract class sprqdka<TKey, TItem> extends sprnxia<TItem> {
   private sprtyo<TKey, TItem> spr_u203C_;
   private int spr_u201D_;
   private sprhwa<TKey> spr_u2031_;

   public sprqdka(sprhwa<TKey> sprhwa) {
      this(sprhwa, 0);
   }

   public boolean spr_u215F__u00AC_/* $VF was: spr⅟¬ */(TKey object) {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */((TKey)object) : this.spr_u2591__u251F_/* $VF was: spr░┟ */((TKey)object) >= 0;
   }

   public sprtq<TKey, TItem> spr_u2526__u252F_/* $VF was: spr┦┯ */() {
      return this.spr_u203C_;
   }

   public TItem spr_u2447__u00A9_/* $VF was: spr⑇© */(TKey object) {
      if (this.spr_u203C_ != null) {
         return this.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */((TKey)object);
      } else {
         int i;
         if ((i = this.spr_u2591__u251F_/* $VF was: spr░┟ */((TKey)object)) >= 0) {
            return (TItem)super.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
         } else {
            throw new sprbzja();
         }
      }
   }

   @Override
   public void spr_u2530__u25A5_/* $VF was: spr┰▥ */(int i, TItem object) {
      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u250F__u00A9_/* $VF was: spr┏© */(this.spr_u253D__u2446__uFEFF__u2014_/* $VF was: spr┽⑆﻿— */((TItem)super.spr_u232C__u00A9_/* $VF was: spr⌬© */(i)));
         this.spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(this.spr_u253D__u2446__uFEFF__u2014_/* $VF was: spr┽⑆﻿— */((TItem)object), (TItem)object);
      }

      super.spr_u2530__u25A5_/* $VF was: spr┰▥ */(i, object);
   }

   public boolean spr_u250B__u2447__uFEFF__u2014_(TKey arg0) {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.sprtyo recoveredValue1 = this.spr_u203C_;
      if (recoveredValue1 == null) {
         int recoveredValue2 = this.spr_u2591__u251F_((TKey)(arg0));
         int recoveredValue3 = recoveredValue2;
         if (recoveredValue2 != -1) {
            ((com.spire.presentation.packages.sprqdka)(this)).spr_u233B__u00A9_((int)(recoveredValue3));
            return ((1 & 1) != 0);
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         java.lang.Object[] recoveredValue4 = new java.lang.Object[1];
         ((java.lang.Object[])(recoveredValue4))[0] = recoveredValue0;
         java.lang.Object[] recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.sprtyo recoveredValue6 = this.spr_u203C_;
         boolean recoveredValue7 = ((com.spire.presentation.packages.sprtyo)(recoveredValue6)).spr_u257B__u00AC_((java.lang.Object)(arg0), (java.lang.Object[])(recoveredValue5));
         boolean recoveredValue8 = recoveredValue7;
         java.lang.Object recoveredValue9 = recoveredValue5[0];
         java.lang.Object recoveredValue10 = recoveredValue9;
         if ((recoveredValue8 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            boolean recoveredValue11 = super.spr_u2527__u00AC_((java.lang.Object)(recoveredValue10));
            return recoveredValue11;
         }
      }
   }

   public sprqdka() {
      this(null, 0);
   }

   @Override
   public void spr_u2328__u00A9_/* $VF was: spr⌨© */(int i, TItem object) {
      Object object1;
      if ((object1 = this.spr_u253D__u2446__uFEFF__u2014_/* $VF was: spr┽⑆﻿— */((TItem)object)) == null) {
         throw new sprkyja(sprvse.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\Hof~T]BidoHv\u0005rY~@2"));
      }

      if (this.spr_u203C_ != null && this.spr_u203C_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */((TKey)object1)) {
         throw new sprquha(
            sprdtaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "0HQC\u001dC\u001cC\u001fRQQ\u0018R\u0019\u0006\u0005N\u0014\u0006\u0002G\u001cCQM\u0014_QG\u001dT\u0014G\u0015_QC\tO\u0002R\u0002\u0006\u0018HQR\u0019CQB\u0018E\u0005O\u001eH\u0010T\b\b"
            )
         );
      }

      int j;
      if (this.spr_u203C_ == null) {
         for (int i1 = j = 0; i1 < this.size(); i1 = ++j) {
            if (this.spr_u2031_.spr_u2533__u2019_/* $VF was: spr┳’ */((TKey)object1, this.spr_u253D__u2446__uFEFF__u2014_/* $VF was: spr┽⑆﻿— */((TItem)super.spr_u232C__u00A9_/* $VF was: spr⌬© */(j)))) {
               throw new sprquha(sprvse.spr_u2156__u201C_/* $VF was: spr⅖“ */("lu\r~A~@~Co\rlDoE;YsH;^z@~\rpHb\rzAiHzIb\r~Ur^o^;Du\roE~\r\u007fDxYrBuLiT5"));
            }
         }
      }

      super.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, object);
      if (this.spr_u203C_ != null) {
         this.spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */((TKey)object1, (TItem)object);
      } else {
         if (this.spr_u201D_ != -1 && this.size() > this.spr_u201D_) {
            int l = 0;
            this.spr_u203C_ = new sprtyo<>(this.spr_u2031_);

            for (int k = 0; l < this.size(); l = k) {
               Object object2 = super.spr_u232C__u00A9_/* $VF was: spr⌬© */(k);
               k++;
               this.spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(this.spr_u253D__u2446__uFEFF__u2014_/* $VF was: spr┽⑆﻿— */((TItem)object2), (TItem)object2);
            }
         }
      }
   }

   public abstract TKey spr_u253D__u2446__uFEFF__u2014_/* $VF was: spr┽⑆﻿— */(TItem titem);

   @Override
   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      if (this.spr_u203C_ != null) {
         Object object = this.spr_u253D__u2446__uFEFF__u2014_/* $VF was: spr┽⑆﻿— */((TItem)super.spr_u232C__u00A9_/* $VF was: spr⌬© */(i));
         this.spr_u203C_.spr_u250F__u00A9_/* $VF was: spr┏© */((TKey)object);
      }

      super.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
   }

   public sprhwa<TKey> spr_u2109__u2525_/* $VF was: spr℉┥ */() {
      return this.spr_u2031_;
   }

   public void spr_u2153__u2446__uFEFF__u2014_/* $VF was: spr⅓⑆﻿— */(TItem object, TKey object1) {
      if (!this.spr_u251A__u00AC_/* $VF was: spr┚¬ */((TItem)object)) {
         throw new sprquha();
      }

      Object object2 = this.spr_u253D__u2446__uFEFF__u2014_/* $VF was: spr┽⑆﻿— */((TItem)object);
      if (!this.spr_u2031_.spr_u2533__u2019_/* $VF was: spr┳’ */((TKey)object2, (TKey)object1)) {
         if (this.spr_u215F__u00AC_/* $VF was: spr⅟¬ */((TKey)object1)) {
            throw new sprquha();
         }

         if (this.spr_u203C_ != null) {
            if (!this.spr_u203C_.spr_u250F__u00A9_/* $VF was: spr┏© */((TKey)object2)) {
               throw new sprquha();
            }

            this.spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */((TKey)object1, (TItem)object);
         }
      }
   }

   public sprqdka(sprhwa<TKey> sprhwa, int i) {
      sprqdka sprqdka;
      if (sprhwa != null) {
         sprqdka = this;
         this.spr_u2031_ = sprhwa;
      } else {
         sprqdka = this;
         this.spr_u2031_ = new sprggka<>();
      }

      sprqdka.spr_u201D_ = i;
      if (i == 0) {
         this.spr_u203C_ = new sprtyo<>(this.spr_u2031_);
      }
   }

   @Override
   public TItem spr_u232C__u00A9_(int arg0) {
      com.spire.presentation.packages.sprtyo recoveredValue0 = this.spr_u203C_;
      if (recoveredValue0 == null) {
         java.lang.Object recoveredValue1 = super.spr_u232C__u00A9_((int)(arg0));
         return (TItem)((java.lang.Object)(recoveredValue1));
      } else {
         com.spire.presentation.packages.sprtyo recoveredValue2 = this.spr_u203C_;
         com.spire.presentation.packages.spriaka recoveredValue3 = ((com.spire.presentation.packages.sprtyo)(recoveredValue2)).spr_u257C__u00AC_();
         int recoveredValue4 = ((com.spire.presentation.packages.spriaka)(recoveredValue3)).size();
         if (recoveredValue4 <= 0) {
            java.lang.Object recoveredValue5 = super.spr_u232C__u00A9_((int)(arg0));
            return (TItem)((java.lang.Object)(recoveredValue5));
         } else {
            com.spire.presentation.packages.sprtyo recoveredValue6 = this.spr_u203C_;
            com.spire.presentation.packages.spriaka recoveredValue7 = ((com.spire.presentation.packages.sprtyo)(recoveredValue6)).spr_u257C__u00AC_();
            com.spire.presentation.packages.sprrvja recoveredValue8 = ((com.spire.presentation.packages.spriaka)(recoveredValue7)).spr_u222D__u00AC_();
            com.spire.presentation.packages.sprrvja recoveredValue9 = recoveredValue8;
            boolean recoveredValue10 = ((com.spire.presentation.packages.sprmba)(recoveredValue8)).hasNext();
            if ((recoveredValue10 ? 1 : 0) == 0) {
               java.lang.Object recoveredValue11 = super.spr_u232C__u00A9_((int)(arg0));
               return (TItem)((java.lang.Object)(recoveredValue11));
            } else {
               java.lang.Object recoveredValue12 = ((com.spire.presentation.packages.sprmba)(recoveredValue9)).next();
               boolean recoveredValue13 = (recoveredValue12 instanceof java.lang.Integer);
               if ((recoveredValue13 ? 1 : 0) == 0) {
                  java.lang.Object recoveredValue14 = super.spr_u232C__u00A9_((int)(arg0));
                  return (TItem)((java.lang.Object)(recoveredValue14));
               } else {
                  java.lang.Integer recoveredValue15 = java.lang.Integer.valueOf((int)(arg0));
                  java.lang.Object recoveredValue16 = ((com.spire.presentation.packages.sprqdka)(this)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue15));
                  return (TItem)((java.lang.Object)(recoveredValue16));
               }
            }
         }
      }
   }

   @Override
   public void clear() {
      if (this.spr_u203C_ != null) {
         this.spr_u203C_.clear();
      }

      super.clear();
   }

   private int spr_u2591__u251F_(TKey arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprqdka)(this)).size();
      int recoveredValue1 = (recoveredValue0 - 1);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(recoveredValue1);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 < 0) {
            return (int)(-1);
         } else {
            java.lang.Object recoveredValue6 = super.spr_u232C__u00A9_((int)(recoveredValue3));
            java.lang.Object recoveredValue7 = ((com.spire.presentation.packages.sprqdka)(this)).spr_u253D__u2446__uFEFF__u2014_((java.lang.Object)(recoveredValue6));
            java.lang.Object recoveredValue8 = recoveredValue7;
            com.spire.presentation.packages.sprhwa recoveredValue9 = ((com.spire.presentation.packages.sprqdka)(this)).spr_u2031_;
            boolean recoveredValue10 = ((com.spire.presentation.packages.sprhwa)(recoveredValue9)).spr_u2533__u2019_((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue8));
            if ((recoveredValue10 ? 1 : 0) == 0) {
               int recoveredValue11 = recoveredValue3 + (-1);
               int recoveredValue12 = (int)(recoveredValue11);
               int recoveredValue13 = (int)(recoveredValue11);
               recoveredValue3 = recoveredValue12;
               recoveredValue4 = recoveredValue13;
               continue looprecoveredValue5;
            } else {
               return (int)(recoveredValue3);
            }
         }
      }
   }
}
