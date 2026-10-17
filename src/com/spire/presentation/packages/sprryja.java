package com.spire.presentation.packages;

public class sprryja<T> extends spryhea implements sprmba<T>, sprxt, spruga, sprpha {
   public static final boolean spr_u201C_ = !sprywja.class.desiredAssertionStatus();

   private int spr_u2019_;
   private sprywja<T> spr_u00B6_;
   private long spr_u2018_;
   private sprsgia spr_u2020_;
   private static final String spr_u2026_ = "version";
   private static final String spr_u203C_ = "index";
   private static final String spr_u201D_ = "list";
   private spreyja<T> spr_u2031_;

   @Override
   public void spr_u257E__u00A9_/* $VF was: spr╾© */(Object object) {
      throw new sprmmia();
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u00B6_ == null) {
         throw new sprofia(null);
      }

      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2018_, 10) != spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(sprywja.spr_u2542__u2447__uFEFF__u2014_/* $VF was: spr╂⑇﻿— */(this.spr_u00B6_), 10)) {
         throw new spreica(sprgkz.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u00012\u001ca\u0005.\f(\u000e(\r%"));
      }

      sprryja sprryja;
      if (this.spr_u2031_ == null) {
         sprryja = this;
         this.spr_u2031_ = this.spr_u00B6_.spr_u2020_;
      } else {
         this.spr_u2031_ = this.spr_u2031_.spr_u201D_;
         if (this.spr_u2031_ == this.spr_u00B6_.spr_u2020_) {
            this.spr_u2031_ = null;
         }

         sprryja = this;
      }

      if (sprryja.spr_u2031_ == null) {
         this.spr_u2019_ = -1;
         return false;
      } else {
         this.spr_u2019_++;
         return true;
      }
   }

   @Override
   public void spr_u252F__u00AE_/* $VF was: spr┯® */(sprsgia sprsgia, sprpjia sprpjia) {
      throw new sprmmia();
   }

   @Override
   public int hashCode() {
      int i = this.spr_u00B6_ != null ? this.spr_u00B6_.hashCode() : 0;
      i = 31 * i + (this.spr_u2031_ != null ? this.spr_u2031_.hashCode() : 0);
      i = 31 * i + this.spr_u2019_;
      i = 31 * i + (int)(this.spr_u2018_ ^ this.spr_u2018_ >>> 32);
      return 31 * i + (this.spr_u2020_ != null ? this.spr_u2020_.hashCode() : 0);
   }

   public sprryja spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprryja sprryja = new sprryja();
      this.spr_u2523__u2447__uFEFF__u2014_/* $VF was: spr┣⑇﻿— */(sprryja);
      return sprryja;
   }

   public sprryja() {
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public void spr_u2523__u2447__uFEFF__u2014_/* $VF was: spr┣⑇﻿— */(sprryja sprryja) {
      sprryja.spr_u00B6_ = this.spr_u00B6_;
      sprryja.spr_u2031_ = this.spr_u2031_;
      sprryja.spr_u2019_ = this.spr_u2019_;
      sprryja.spr_u2018_ = this.spr_u2018_;
      sprryja.spr_u2020_ = this.spr_u2020_;
   }

   public sprryja(sprsgia sprsgia, sprpjia sprpjia) {
      throw new sprmmia();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u00B6_ == null) {
         throw new sprofia(null);
      }

      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(this.spr_u2018_, 10) != spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(sprywja.spr_u2542__u2447__uFEFF__u2014_/* $VF was: spr╂⑇﻿— */(this.spr_u00B6_), 10)) {
         throw new spreica(sprspo.spr_u2156__u201C_/* $VF was: spr⅖“ */("@p_m\ftC}E\u007fE|H"));
      }

      this.spr_u2031_ = null;
      this.spr_u2019_ = -1;
   }

   public sprryja(sprywja<T> sprywja) {
      this.spr_u2020_ = null;
      this.spr_u00B6_ = sprywja;
      this.spr_u2031_ = null;
      this.spr_u2019_ = -1;
      this.spr_u2018_ = sprywja.spr_u2542__u2447__uFEFF__u2014_/* $VF was: spr╂⑇﻿— */(sprywja);
   }

   @Override
   public boolean equals(Object object) {
      if (!spr_u201C_ && object == null) {
         throw new AssertionError();
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return !(object instanceof sprryja) ? false : this.spr_u258D__u2446__uFEFF__u2014_/* $VF was: spr▍⑆﻿— */((sprryja)object);
      }
   }

      public static boolean spr_u253C__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprryja arg0, com.spire.presentation.packages.sprryja arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprryja)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   @Override
   public T next() {
      if (this.spr_u00B6_ == null) {
         throw new sprofia(null);
      } else {
         return this.spr_u2031_ == null ? null : this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   @Override
   public void dispose() {
      com.spire.presentation.packages.sprywja recoveredValue0 = this.spr_u00B6_;
      if (recoveredValue0 != null) {
         this.spr_u2031_ = null;
         this.spr_u00B6_ = null;
         return;
      } else {
         com.spire.presentation.packages.sprofia recoveredValue2 = new com.spire.presentation.packages.sprofia((java.lang.String)(null));
         throw recoveredValue2;
      }
   }

   private boolean spr_u258D__u2446__uFEFF__u2014_(com.spire.presentation.packages.sprryja arg0) {
      com.spire.presentation.packages.sprywja recoveredValue0 = arg0.spr_u00B6_;
      com.spire.presentation.packages.sprywja recoveredValue1 = this.spr_u00B6_;
      boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue0), (java.lang.Object)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         com.spire.presentation.packages.spreyja recoveredValue3 = arg0.spr_u2031_;
         com.spire.presentation.packages.spreyja recoveredValue4 = this.spr_u2031_;
         boolean recoveredValue5 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue3), (java.lang.Object)(recoveredValue4));
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue6 = arg0.spr_u2019_;
            int recoveredValue7 = this.spr_u2019_;
            if (recoveredValue6 != recoveredValue7) {
               return ((0 & 1) != 0);
            } else {
               long recoveredValue8 = arg0.spr_u2018_;
               long recoveredValue9 = this.spr_u2018_;
               int recoveredValue10 = (recoveredValue8 > recoveredValue9 ? 1 : recoveredValue8 == recoveredValue9 ? 0 : -1);
               if (recoveredValue10 != 0) {
                  return ((0 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprsgia recoveredValue11 = arg0.spr_u2020_;
                  com.spire.presentation.packages.sprsgia recoveredValue12 = this.spr_u2020_;
                  boolean recoveredValue13 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue11), (java.lang.Object)(recoveredValue12));
                  if ((recoveredValue13 ? 1 : 0) == 0) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      }
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprryja recoveredValue0 = (com.spire.presentation.packages.sprryja)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprryja)(this)).spr_u2523__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprryja)(recoveredValue0));
      return;
   }

}
