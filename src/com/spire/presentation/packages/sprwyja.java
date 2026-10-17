package com.spire.presentation.packages;

@sprrsa
public class sprwyja<TKey, TValue> extends spryhea implements sprmba<sprueka<TKey, TValue>>, spryra<sprueka<TKey, TValue>> {
   public static final boolean spr_u2018_ = !sprtyo.class.desiredAssertionStatus();

   private sprtyo<TKey, TValue> spr_u2020_;
   public sprueka<TKey, TValue> spr_u2026_ ;
   private int spr_u203C_;
   private static final sprusca spr_u201D_;
   private int spr_u2031_;

   @Override
   public sprnyja spr_u2476__u2019_/* $VF was: spr⑶’ */() {
      this.spr_uFEFF__u2014__u2447__uFEFF__u2014_/* $VF was: spr﻿—⑇﻿— */();
      return new sprnyja(this.spr_u2026_.spr_u2447_/* $VF was: spr⑇ */(), this.spr_u2026_.spr_u2540_/* $VF was: spr╀ */());
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public void spr_u2582__u2446__uFEFF__u2014_/* $VF was: spr▂⑆﻿— */(sprwyja sprwyja) {
      sprwyja.spr_u2020_ = this.spr_u2020_;
      sprwyja.spr_u203C_ = this.spr_u203C_;
      sprwyja.spr_u2031_ = this.spr_u2031_;
      this.spr_u2026_.spr_u25A8__u2447__uFEFF__u2014_/* $VF was: spr▨⑇﻿— */(sprwyja.spr_u2026_);
   }

   

   @Override
   public int hashCode() {
      int i = this.spr_u2020_ != null ? this.spr_u2020_.hashCode() : 0;
      i = 31 * i + this.spr_u203C_;
      i = 31 * i + this.spr_u2031_;
      return 31 * i + (this.spr_u2026_ != null ? this.spr_u2026_.hashCode() : 0);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u25A2__u2447__uFEFF__u2014_/* $VF was: spr▢⑇﻿— */();
      this.spr_u203C_ = 0;
   }

   @Override
   public boolean hasNext() {
      this.spr_u25A2__u2447__uFEFF__u2014_/* $VF was: spr▢⑇﻿— */();
      if (this.spr_u203C_ < 0) {
         return false;
      }

      while (this.spr_u203C_ < sprtyo.spr_u322C__u20DD__u2525_/* $VF was: spr㈬⃝┥ */(this.spr_u2020_)) {
         int i = this.spr_u203C_++;
         if ((sprtyo.spr_u3180__u2525_/* $VF was: sprㆀ┥ */(this.spr_u2020_)[i].spr_u2031_ & -2147483648) != 0) {
            this.spr_u2026_ = new sprueka<>((TKey)sprtyo.spr_u25A6__u2525_/* $VF was: spr▦┥ */(this.spr_u2020_)[i], (TValue)sprtyo.spr_u215F__u2525_/* $VF was: spr⅟┥ */(this.spr_u2020_)[i]);
            return true;
         }
      }

      this.spr_u203C_ = -1;
      return false;
   }

   @Override
   public void dispose() {
      this.spr_u2020_ = null;
   }

   

   @Override
   public boolean equals(Object object) {
      if (!spr_u2018_ && object == null) {
         throw new AssertionError();
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(null, object)) {
         return false;
      } else if (sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this, object)) {
         return true;
      } else {
         return !(object instanceof sprwyja) ? false : this.spr_uFE3B__u2447__uFEFF__u2014_/* $VF was: spr︻⑇﻿— */((sprwyja)object);
      }
   }

   public sprueka<TKey, TValue> spr_u253A__u2536_/* $VF was: spr┺┶ */() {
      this.spr_uFEFF__u2014__u2447__uFEFF__u2014_/* $VF was: spr﻿—⑇﻿— */();
      return this.spr_u2026_;
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2327__u2521_/* $VF was: spr⌧┡ */();
   }

   @Override
   public Object spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u2594__u2521_/* $VF was: spr▔┡ */();
   }

   public TValue spr_u2327__u2521_/* $VF was: spr⌧┡ */() {
      this.spr_uFEFF__u2014__u2447__uFEFF__u2014_/* $VF was: spr﻿—⑇﻿— */();
      return this.spr_u2026_.spr_u2540_/* $VF was: spr╀ */();
   }

   public sprwyja spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprwyja sprwyja = new sprwyja();
      this.spr_u2582__u2446__uFEFF__u2014_/* $VF was: spr▂⑆﻿— */(sprwyja);
      return sprwyja;
   }

      public static boolean spr_u2538__u2446__uFEFF__u2014_(com.spire.presentation.packages.sprwyja arg0, com.spire.presentation.packages.sprwyja arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprwyja)(arg0)).equals((java.lang.Object)(arg1));
      return recoveredValue0;
   }


   public TKey spr_u2594__u2521_/* $VF was: spr▔┡ */() {
      this.spr_uFEFF__u2014__u2447__uFEFF__u2014_/* $VF was: spr﻿—⑇﻿— */();
      return this.spr_u2026_.spr_u2447_/* $VF was: spr⑇ */();
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "Version";
      astring[1] = sprywz.spr_u2156__u201C_/* $VF was: spr⅖“ */("|+R4^6Z6");
      astring[2] = sprnlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/r\u0014{4z\u001dv");
      astring[3] = sprywz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fZ=i%S1Z\u0014^-M7");
      spr_u201D_ = new sprusca(astring);
   }

   @Override
   public sprueka<TKey, TValue> next() {
      return this.spr_u253A__u2536_();
   }

   private boolean spr_uFE3B__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprwyja arg0) {
      com.spire.presentation.packages.sprtyo recoveredValue0 = arg0.spr_u2020_;
      com.spire.presentation.packages.sprtyo recoveredValue1 = this.spr_u2020_;
      boolean recoveredValue2 = com.spire.presentation.packages.sprriia.spr_u2533__u2019_((java.lang.Object)(recoveredValue0), (java.lang.Object)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue3 = arg0.spr_u203C_;
         int recoveredValue4 = this.spr_u203C_;
         if (recoveredValue3 != recoveredValue4) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue5 = arg0.spr_u2031_;
            int recoveredValue6 = this.spr_u2031_;
            if (recoveredValue5 != recoveredValue6) {
               return ((0 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprueka recoveredValue7 = arg0.spr_u2026_;
               com.spire.presentation.packages.sprueka recoveredValue8 = this.spr_u2026_;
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

   private void spr_u25A2__u2447__uFEFF__u2014_() {
      com.spire.presentation.packages.sprtyo recoveredValue0 = this.spr_u2020_;
      if (recoveredValue0 != null) {
         return;
      } else {
         com.spire.presentation.packages.sprofia recoveredValue4 = new com.spire.presentation.packages.sprofia((java.lang.String)((((java.lang.Class)((((java.lang.Object)(this)).getClass()))).getName())));
         throw recoveredValue4;
      }
   }

   private void spr_uFEFF__u2014__u2447__uFEFF__u2014_() {
      this.spr_u25A2__u2447__uFEFF__u2014_();
      int recoveredValue0 = ((com.spire.presentation.packages.sprwyja)(this)).spr_u203C_;
      if (!(recoveredValue0 > 0)) {
         com.spire.presentation.packages.spreica recoveredValue4 = new com.spire.presentation.packages.spreica((java.lang.String)((com.spire.presentation.packages.sprnlaa.spr_u2156__u201C_((java.lang.String)(("$f\u0015a\u0002}\u00133\u000e`G}\bgGe\u0006\u007f\u000ew"))))));
         throw recoveredValue4;
      }
      return;
   }


   public sprwyja(com.spire.presentation.packages.sprtyo<TKey, TValue> arg0) {
      this();
      this.spr_u2020_ = (com.spire.presentation.packages.sprtyo<TKey, TValue>)(arg0);
      int recoveredValue0 = com.spire.presentation.packages.sprtyo.spr_u2509__u2525_((com.spire.presentation.packages.sprtyo)(arg0));
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   public sprwyja() {
      super();
      com.spire.presentation.packages.sprueka recoveredValue1 = new com.spire.presentation.packages.sprueka();
      this.spr_u2026_ = (com.spire.presentation.packages.sprueka<TKey, TValue>)(recoveredValue1);
      return;
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprwyja recoveredValue0 = (com.spire.presentation.packages.sprwyja)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprwyja)(this)).spr_u2582__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwyja)(recoveredValue0));
      return;
   }

}
