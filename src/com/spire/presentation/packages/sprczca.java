package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Iterator;

public class sprczca implements sprqca {
   private boolean spr_u00AE_;
   private BigInteger spr_u00A9_;
   private sprfxca spr_u2019_;
   private BigInteger spr_u00B6_;
   private sprecda spr_u201C_;
   private boolean spr_u2018_;
   private byte[] spr_u2020_;
   private BigInteger spr_u2026_;
   private sprww spr_u203C_;
   private boolean spr_u201D_;
   private sprtaa spr_u2031_;

   public void spr_u2586__u2158_/* $VF was: spr▆⅘ */(sprfxca sprfxca) {
      this.spr_u2019_ = sprfxca;
   }

   public sprczca(sprczca sprczca) {
      this.spr_u2019_ = sprczca.spr_u215B__u2440_/* $VF was: spr⅛⑀ */();
      this.spr_u201C_ = sprczca.spr_u232E__u2159_/* $VF was: spr⌮⅙ */();
      this.spr_u203C_ = sprczca.spr_u2534__u2159_/* $VF was: spr┴⅙ */();
      this.spr_u2026_ = sprczca.spr_u2154__u2158_/* $VF was: spr⅔⅘ */();
      this.spr_u00A9_ = sprczca.spr_u252A__u2158_/* $VF was: spr┪⅘ */();
      this.spr_u201D_ = sprczca.spr_u2543__u2159_/* $VF was: spr╃⅙ */();
      this.spr_u2018_ = sprczca.spr_u201D__u2159_/* $VF was: spr”⅙ */();
      this.spr_u00B6_ = sprczca.spr_u2122__u2159_/* $VF was: spr™⅙ */();
      this.spr_u2031_ = sprczca.spr_u2535__u2159_/* $VF was: spr┵⅙ */();
      this.spr_u00AE_ = sprczca.spr_u215A__u2158_/* $VF was: spr⅚⅘ */();
      this.spr_u2020_ = sprczca.spr_u201D__u201D_/* $VF was: spr”” */();
   }

   public void spr_u322C__u20DD__u2158_/* $VF was: spr㈬⃝⅘ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public void spr_u2588__u2159_/* $VF was: spr█⅙ */(sprtaa sprtaa) {
      this.spr_u2031_ = sprtaa;
   }

   public void spr_u2508__u2159_/* $VF was: spr┈⅙ */(sprww sprww) {
      this.spr_u203C_ = sprkeda.spr_u233E__u2159_/* $VF was: spr⌾⅙ */(sprww);
   }

   public sprecda spr_u232E__u2159_/* $VF was: spr⌮⅙ */() {
      return this.spr_u201C_;
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      sprxwca sprxwca;
      if ((sprxwca = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprxwca.class)) == null) {
         return false;
      }

      if (this.spr_u201C_ != null) {
         sprgtja sprgtjax = this.spr_u201C_.spr_u2540_/* $VF was: spr╀ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         sprgtja sprgtjax__local62_18 = sprxwca.spr_u21C6__u21A0_/* $VF was: spr⇆↠ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */();
         sprecda sprecda = sprxwca.spr_u250B__u21A0_/* $VF was: spr┋↠ */();
         if (sprgtjax__local62_18.spr_u203C__u2444__uFEFF__u2014_/* $VF was: spr‼⑄﻿— */(sprgtjax__local62_18.spr_u215C__u2530_/* $VF was: spr⅜┰ */()) < 0
            || sprecda == null
            || sprgtjax__local62_18.spr_u203C__u2444__uFEFF__u2014_/* $VF was: spr‼⑄﻿— */(sprecda.spr_u2540_/* $VF was: spr╀ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */()) >= 0) {
            return false;
         }
      }

      if (this.spr_u203C_ != null) {
         spruib spruib = sprxwca.spr_u2541__u2159_/* $VF was: spr╁⅙ */();
         boolean flag = false;
         Iterator iterator = this.spr_u203C_.iterator();

         boolean flag1;
         while (true) {
            if (!iterator.hasNext()) {
               flag1 = flag;
               break;
            }

            if (((spruib)iterator.next()).spr_uFE3C__u2031_/* $VF was: spr︼‱ */(spruib, true)) {
               flag1 = flag = true;
               break;
            }
         }

         if (!flag1) {
            return false;
         }
      }

      if (this.spr_u2026_ != null || this.spr_u00A9_ != null) {
         sprxue sprxuexx;
         if ((sprxuexx = sprxwca.spr_u2530__u2018_/* $VF was: spr┰‘ */(sprude.spr_u00AC_)) == null) {
            return false;
         }

         BigInteger biginteger = spraee.spr_u2531__u201C_/* $VF was: spr┱“ */(spradda.spr_u252E__u2159_/* $VF was: spr┮⅙ */(sprxuexx)).spr_u251B__u21AE_/* $VF was: spr┛↮ */();
         if (this.spr_u2026_ != null && biginteger.compareTo(this.spr_u2026_) > 0) {
            return false;
         }

         if (this.spr_u00A9_ != null && biginteger.compareTo(this.spr_u00A9_) < 0) {
            return false;
         }
      }

      sprooe sprooe = null;

      try {
         sprxue sprxuex;
         if ((sprxuex = sprxwca.spr_u2530__u2018_/* $VF was: spr┰‘ */(sprude.spr_u2021_)) != null) {
            sprooe = sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(spradda.spr_u252E__u2159_/* $VF was: spr┮⅙ */(sprxuex));
         }
      } catch (RuntimeException runtimeexception) {
         return false;
      }

      if (sprooe == null) {
         if (this.spr_u2543__u2159_/* $VF was: spr╃⅙ */()) {
            return false;
         }
      } else {
         if (this.spr_u201D__u2159_/* $VF was: spr”⅙ */()) {
            return false;
         }

         if (this.spr_u00B6_ != null && sprooe.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */().compareTo(this.spr_u00B6_) > 0) {
            return false;
         }
      }

      if (this.spr_u00AE_) {
         sprxue sprxue = sprxwca.spr_u2530__u2018_/* $VF was: spr┰‘ */(sprude.spr_u2031_);
         if (this.spr_u2020_ == null) {
            if (sprxue != null) {
               return false;
            }
         } else if (!sprbvca.spr_u2533__u2159_/* $VF was: spr┳⅙ */(sprxue.spr_u222D__u21C6_/* $VF was: spr∭⇆ */(), this.spr_u2020_)) {
            return false;
         }
      }

      return true;
   }

   public void spr_u2327__u2159_/* $VF was: spr⌧⅙ */(BigInteger biginteger) {
      this.spr_u00B6_ = biginteger;
   }

   public sprfxca spr_u215B__u2440_/* $VF was: spr⅛⑀ */() {
      return this.spr_u2019_;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprczca(this);
   }

   public sprczca() {
   }

   public void spr_u25A2__u201C_/* $VF was: spr▢“ */(boolean i) {
      this.spr_u00AE_ = (boolean)i;
   }

   public BigInteger spr_u2122__u2159_/* $VF was: spr™⅙ */() {
      return this.spr_u00B6_;
   }

   public boolean spr_u2543__u2159_/* $VF was: spr╃⅙ */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u252A__u2158_/* $VF was: spr┪⅘ */() {
      return this.spr_u00A9_;
   }

   public sprtaa spr_u2535__u2159_/* $VF was: spr┵⅙ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u215A__u2158_/* $VF was: spr⅚⅘ */() {
      return this.spr_u00AE_;
   }

   public BigInteger spr_u2154__u2158_/* $VF was: spr⅔⅘ */() {
      return this.spr_u2026_;
   }

   public void spr_u251E__u2159_/* $VF was: spr┞⅙ */(sprecda sprecda) {
      this.spr_u201C_ = sprecda;
   }

   public sprww spr_u2534__u2159_/* $VF was: spr┴⅙ */() {
      return sprkeda.spr_u233E__u2159_/* $VF was: spr⌾⅙ */(this.spr_u203C_);
   }

   public boolean spr_u201D__u2159_/* $VF was: spr”⅙ */() {
      return this.spr_u2018_;
   }

   public void spr_u2531__u2158_/* $VF was: spr┱⅘ */(BigInteger biginteger) {
      this.spr_u2026_ = biginteger;
   }

   public void spr_u201D__u201C_/* $VF was: spr”“ */(byte[] abyte) {
      this.spr_u2020_ = sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(abyte);
   }

   public byte[] spr_u201D__u201D_/* $VF was: spr”” */() {
      return sprbvca.spr_u2535__u2158_/* $VF was: spr┵⅘ */(this.spr_u2020_);
   }

   public void spr_u2510__u2159_/* $VF was: spr┐⅙ */(BigInteger biginteger) {
      this.spr_u00A9_ = biginteger;
   }

   public void spr_u25A1__u2159_/* $VF was: spr□⅙ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }
}
