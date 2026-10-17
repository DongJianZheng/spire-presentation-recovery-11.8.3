package com.spire.presentation.packages;

import java.util.Iterator;

public class sprebha extends sprzzga implements sprfoa {
   private static final String spr_u2020_ = "http://www.w3.org/XML/1998/namespace";
   private static final String spr_u2026_ = "http://www.w3.org/2000/xmlns/";
   private sprsuga spr_u203C_;
   private sprkgr spr_u201D_;
   private sprwvn spr_u2031_;

   @Override
   public boolean spr_u25A2__u06E9__uFEFF__u2014_() {
      com.spire.presentation.packages.sprsuga recoveredValue0 = ((com.spire.presentation.packages.sprebha)(this)).spr_u246B__u06E9__uFEFF__u2014_();
      if (recoveredValue0 == null) {
         com.spire.presentation.packages.sprkgr recoveredValue1 = this.spr_u201D_;
         com.spire.presentation.packages.sprkgr recoveredValue2 = this.spr_u2327__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprkgr)(recoveredValue1));
         com.spire.presentation.packages.sprkgr recoveredValue3 = recoveredValue2;
         if (recoveredValue2 != null) {
            this.spr_u201D_ = recoveredValue3;
            return ((1 & 1) != 0);
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   @Override
   public boolean spr_u252D__u2542_/* $VF was: spr┭╂ */() {
      if (this.spr_u201D_ == null) {
         return false;
      }

      if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() != 2) {
         return false;
      }

      int i = 0;
      sprqwq sprqwq;
      if ((sprqwq = ((sprsuga)this.spr_u201D_).spr_u232D__u06E9__uFEFF__u2014_/* $VF was: spr⌭۩﻿— */()) == null) {
         return false;
      }

      int j = sprqwq.spr_u2042_/* $VF was: spr⁂ */().size();
      int l = i;

      while (true) {
         if (l >= j) {
            l = i;
            break;
         }

         if (sprqwq.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(i) == this.spr_u201D_) {
            l = i;
            break;
         }

         l = ++i;
      }

      if (l == j) {
         return false;
      }

      for (int k = ++i; k < j; k = ++i) {
         if (!"http://www.w3.org/2000/xmlns/".equals(sprqwq.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(i).spr_u25A0__u250E_/* $VF was: spr■┎ */())) {
            this.spr_u201D_ = sprqwq.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(i);
            this.spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(null);
            return true;
         }
      }

      return false;
   }

   public sprywq spr_u232B__u2122_/* $VF was: spr⌫™ */() {
      if (this.spr_u201D_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 9) {
         return this.spr_u201D_ instanceof sprywq ? (sprywq)this.spr_u201D_ : null;
      } else {
         return this.spr_u201D_.spr_u25D0__u253A_/* $VF was: spr◐┺ */();
      }
   }

   @Override
   public void spr_u252B__u06E9__uFEFF__u2014_/* $VF was: spr┫۩﻿— */() {
      sprsuga sprsuga = this.spr_u201D_ instanceof sprsuga ? (sprsuga)this.spr_u201D_ : null;
      sprkgr sprkgrxx = sprsuga != null ? sprsuga.spr_u232D__u06E9__uFEFF__u2014_/* $VF was: spr⌭۩﻿— */() : this.spr_u201D_;
      if (sprkgrxx != null) {
         sprkgr sprkgrx;
         for (sprkgr sprkgrxx__local87_22 = sprkgrx = this.spr_u2520__u06E9__uFEFF__u2014_/* $VF was: spr┠۩﻿— */(sprkgrxx);
            sprkgrxx__local87_22 != null;
            sprkgrxx__local87_22 = sprkgrx = this.spr_u2520__u06E9__uFEFF__u2014_/* $VF was: spr┠۩﻿— */(sprkgrx)
         ) {
            sprkgrxx__local87_22 = sprkgrx;
         }

         this.spr_u201D_ = sprkgrxx;
         this.spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(null);
      }
   }

   @Override
   public String spr_u2525__u253B_/* $VF was: spr┥┻ */() {
      return this.spr_u201D_.spr_u2525__u253B_/* $VF was: spr┥┻ */();
   }

   @Override
   public boolean spr_u2042__u21A1__uFEFF__u2014_/* $VF was: spr⁂↡﻿— */(int i, sprzzga sprzzga) {
      return super.spr_u2042__u21A1__uFEFF__u2014_/* $VF was: spr⁂↡﻿— */(i, sprzzga);
   }

   @Override
   public boolean spr_u224B__u2030_() {
      com.spire.presentation.packages.sprsuga recoveredValue0 = ((com.spire.presentation.packages.sprebha)(this)).spr_u246B__u06E9__uFEFF__u2014_();
      if (recoveredValue0 == null) {
         int recoveredValue1 = ((com.spire.presentation.packages.sprebha)(this)).spr_u2586__u2122_();
         int recoveredValue2 = recoveredValue1;
         if (recoveredValue1 == 0) {
            int recoveredValue3 = 1;
            if (recoveredValue3 == 0) {
               return ((0 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprkgr recoveredValue4 = this.spr_u201D_;
               com.spire.presentation.packages.sprkgr recoveredValue5 = this.spr_u21C6__u21A1__uFEFF__u2014_((com.spire.presentation.packages.sprkgr)(recoveredValue4));
               if (recoveredValue5 == null) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         } else {
            if (recoveredValue2 != 1) {
               int recoveredValue6 = 0;
               if (recoveredValue6 == 0) {
                  return ((0 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprkgr recoveredValue7 = this.spr_u201D_;
                  com.spire.presentation.packages.sprkgr recoveredValue8 = this.spr_u21C6__u21A1__uFEFF__u2014_((com.spire.presentation.packages.sprkgr)(recoveredValue7));
                  if (recoveredValue8 == null) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               int recoveredValue9 = 1;
               if (recoveredValue9 == 0) {
                  return ((0 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprkgr recoveredValue10 = this.spr_u201D_;
                  com.spire.presentation.packages.sprkgr recoveredValue11 = this.spr_u21C6__u21A1__uFEFF__u2014_((com.spire.presentation.packages.sprkgr)(recoveredValue10));
                  if (recoveredValue11 == null) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   @Override
   public boolean spr_u2530__u06E9__uFEFF__u2014_/* $VF was: spr┰۩﻿— */(sprzzga sprzzga) {
      sprebha sprebha = sprzzga instanceof sprebha ? (sprebha)sprzzga : null;
      if (sprebha != null && this.spr_u232B__u2122_/* $VF was: spr⌫™ */() == sprebha.spr_u232B__u2122_/* $VF was: spr⌫™ */()) {
         this.spr_u201D_ = sprebha.spr_u201D_;
         this.spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(sprebha.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */());
         return true;
      } else {
         return false;
      }
   }

   @Override
   public int spr_u2586__u2122_() {
      com.spire.presentation.packages.sprsuga recoveredValue0 = ((com.spire.presentation.packages.sprebha)(this)).spr_u246B__u06E9__uFEFF__u2014_();
      if (recoveredValue0 == null) {
         com.spire.presentation.packages.sprkgr recoveredValue1 = ((com.spire.presentation.packages.sprebha)(this)).spr_u201D_;
         com.spire.presentation.packages.sprkgr recoveredValue2 = recoveredValue1;
         int recoveredValue3 = 0;
         com.spire.presentation.packages.sprkgr recoveredValue4 = (com.spire.presentation.packages.sprkgr)(recoveredValue2);
         int recoveredValue5 = (int)(recoveredValue3);
         looprecoveredValue6: while (true) {
            int recoveredValue7 = ((com.spire.presentation.packages.sprkgr)(recoveredValue4)).spr_u2586__u2122_();
            switch (recoveredValue7) {
               case 3: case 4: {
               if (0 != 0) {
                  int recoveredValue8 = (int)(4);
                  looprecoveredValue9: while (true) {
                     if (0 != 0) {
                        int recoveredValue10 = (int)(recoveredValue8);
                        recoveredValue8 = recoveredValue10;
                        continue looprecoveredValue9;
                     } else {
                        return (int)(recoveredValue8);
                     }
                  }
               } else {
                  return (int)(4);
               }
               }
               case 13: {
               com.spire.presentation.packages.sprkgr recoveredValue11 = this.spr_u2593__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprkgr)(recoveredValue4));
               com.spire.presentation.packages.sprkgr recoveredValue12 = recoveredValue11;
               if (recoveredValue11 != null) {
                  com.spire.presentation.packages.sprkgr recoveredValue13 = (com.spire.presentation.packages.sprkgr)(recoveredValue12);
                  int recoveredValue14 = (int)(recoveredValue5);
                  recoveredValue4 = recoveredValue13;
                  recoveredValue5 = recoveredValue14;
                  continue looprecoveredValue6;
               } else {
                  if (recoveredValue5 == 0) {
                     com.spire.presentation.packages.sprkgr recoveredValue15 = ((com.spire.presentation.packages.sprebha)(this)).spr_u201D_;
                     int recoveredValue16 = ((com.spire.presentation.packages.sprkgr)(recoveredValue15)).spr_u25A8__u253B_();
                     return (int)(recoveredValue16);
                  } else {
                     return (int)(5);
                  }
               }
               }
               case 14: {
               int recoveredValue17 = 1;
               com.spire.presentation.packages.sprkgr recoveredValue18 = this.spr_u2593__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprkgr)(recoveredValue4));
               com.spire.presentation.packages.sprkgr recoveredValue19 = recoveredValue18;
               if (recoveredValue18 != null) {
                  com.spire.presentation.packages.sprkgr recoveredValue20 = (com.spire.presentation.packages.sprkgr)(recoveredValue19);
                  int recoveredValue21 = (int)(recoveredValue17);
                  recoveredValue4 = recoveredValue20;
                  recoveredValue5 = recoveredValue21;
                  continue looprecoveredValue6;
               } else {
                  if (recoveredValue17 == 0) {
                     com.spire.presentation.packages.sprkgr recoveredValue22 = ((com.spire.presentation.packages.sprebha)(this)).spr_u201D_;
                     int recoveredValue23 = ((com.spire.presentation.packages.sprkgr)(recoveredValue22)).spr_u25A8__u253B_();
                     return (int)(recoveredValue23);
                  } else {
                     return (int)(5);
                  }
               }
               }
               default: {
               java.lang.Object recoveredValue24 = null;
               if (null != null) {
                  com.spire.presentation.packages.sprkgr recoveredValue25 = (com.spire.presentation.packages.sprkgr)((com.spire.presentation.packages.sprkgr)(recoveredValue24));
                  int recoveredValue26 = (int)(recoveredValue5);
                  recoveredValue4 = recoveredValue25;
                  recoveredValue5 = recoveredValue26;
                  continue looprecoveredValue6;
               } else {
                  if (recoveredValue5 == 0) {
                     com.spire.presentation.packages.sprkgr recoveredValue27 = ((com.spire.presentation.packages.sprebha)(this)).spr_u201D_;
                     int recoveredValue28 = ((com.spire.presentation.packages.sprkgr)(recoveredValue27)).spr_u25A8__u253B_();
                     return (int)(recoveredValue28);
                  } else {
                     return (int)(5);
                  }
               }
               }
            }
         }
      } else {
         return (int)(3);
      }
   }

   @Override
   public String spr_u3027__u2018_/* $VF was: spr〧‘ */(String s) {
      return super.spr_u3027__u2018_/* $VF was: spr〧‘ */(s);
   }

   @Override
   public boolean spr_u2530__uFE3B__uFEFF__u2014_/* $VF was: spr┰︻﻿— */(String s, String s1, sprzzga sprzzga) {
      return super.spr_u2530__uFE3B__uFEFF__u2014_/* $VF was: spr┰︻﻿— */(s, s1, sprzzga);
   }

   @Override
   public sprfva spr_u2020__u253B_/* $VF was: spr†┻ */() {
      return this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */() != null ? null : this.spr_u201D_.spr_u2020__u253B_/* $VF was: spr†┻ */();
   }

   @Override
   public boolean spr_u322F__u20E0__u06E9__uFEFF__u2014_/* $VF was: spr㈯⃠۩﻿— */(String s, String s1) {
      return super.spr_u322F__u20E0__u06E9__uFEFF__u2014_/* $VF was: spr㈯⃠۩﻿— */(s, s1);
   }

   public void spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(sprsuga sprsuga) {
      sprebha sprebha;
      if (sprsuga == null) {
         sprebha = this;
         this.spr_u2031_ = null;
      } else {
         if (this.spr_u2031_ == null) {
            sprebha = this;
            this.spr_u2031_ = new sprwvn();
         } else {
            if (this.spr_u2031_.spr_u232B__u00A9_/* $VF was: spr⌫© */()) {
               this.spr_u2031_ = new sprwvn(this.spr_u2031_);
            }

            sprebha = this;
         }

         sprebha.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprsuga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
         sprebha = this;
      }

      sprebha.spr_u203C_ = sprsuga;
   }

   @Override
   public boolean spr_u257B__u203B__uFEFF__u2014_/* $VF was: spr╻※﻿— */() {
      if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1) {
         sprqwq sprqwq = this.spr_u201D_ instanceof sprqwq ? (sprqwq)this.spr_u201D_ : null;
         if (!sprqwq.spr_u25A2__u253B_/* $VF was: spr▢┻ */()) {
            return false;
         }

         int i;
         for (int j = i = 0; j < this.spr_u201D_.spr_u2042_/* $VF was: spr⁂ */().size(); j = ++i) {
            sprsuga sprsuga = this.spr_u201D_.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(i);
            if (!"http://www.w3.org/2000/xmlns/".equals(sprsuga.spr_u25A0__u250E_/* $VF was: spr■┎ */())) {
               this.spr_u201D_ = sprsuga;
               this.spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(null);
               return true;
            }
         }
      }

      return false;
   }

   @Override
   public boolean spr_u2579__u06E9__uFEFF__u2014_/* $VF was: spr╹۩﻿— */(String s) {
      sprqwq sprqwq;
      if ((sprqwq = this.spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u2506__u253B_/* $VF was: spr┆┻ */(s)) == null) {
         return false;
      }

      this.spr_u201D_ = sprqwq;
      return true;
   }

   @Override
   public sprkgr spr_u2535__u2018_/* $VF was: spr┵‘ */() {
      return this.spr_u21A1__u21A1__uFEFF__u2014_/* $VF was: spr↡↡﻿— */();
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      if (this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */() != null) {
         return this.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
      }

      int i;
      boolean flag = (i = this.spr_u2586__u2122_/* $VF was: spr▆™ */()) == 1 || i == 2 || i == 7 || i == 3;
      return flag ? this.spr_u201D_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() : sprraia.spr_u201D_;
   }

   public sprebha(sprkgr sprkgr) {
      this.spr_u201D_ = sprkgr;
      if (sprkgr.spr_u2586__u2122_/* $VF was: spr▆™ */() == 2 && "http://www.w3.org/2000/xmlns/".equals(sprkgr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) {
         this.spr_u203C_ = (sprsuga)sprkgr;
         sprkgr sprqwq = this.spr_u203C_.spr_u232D__u06E9__uFEFF__u2014_/* $VF was: spr⌭۩﻿— */();
      }
   }

   @Override
   public boolean spr_u2523__u06E9__uFEFF__u2014_/* $VF was: spr┣۩﻿— */(sprzzga sprzzga) {
      sprebha sprebha = sprzzga instanceof sprebha ? (sprebha)sprzzga : null;
      return sprebha != null ? this.spr_u201D_ == sprebha.spr_u201D_ && this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */() == sprebha.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */() : false;
   }

   @Override
   public boolean spr_u257E__u06E9__uFEFF__u2014_/* $VF was: spr╾۩﻿— */(String s) {
      if ("xml".equals(s)) {
         this.spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(this.spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u201C__u253B_/* $VF was: spr“┻ */());
         return true;
      }

      if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
         return false;
      }

      sprqwq sprqwq = this.spr_u201D_ instanceof sprqwq ? (sprqwq)this.spr_u201D_ : null;

      do {
         int i;
         if (sprqwq.spr_u25A2__u253B_/* $VF was: spr▢┻ */()) {
            for (int j = i = 0; j < sprqwq.spr_u2042_/* $VF was: spr⁂ */().size(); j = ++i) {
               sprsuga sprsuga = sprqwq.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(i);
               if ("http://www.w3.org/2000/xmlns/".equals(sprsuga.spr_u25A0__u250E_/* $VF was: spr■┎ */())
                  && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprsuga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), s)) {
                  this.spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(sprsuga);
                  return true;
               }
            }
         }

         sprkgr sprkgr;
         sprqwq = (sprkgr = this.spr_u2520__u06E9__uFEFF__u2014_/* $VF was: spr┠۩﻿— */(this.spr_u201D_)) instanceof sprqwq ? (sprqwq)sprkgr : null;
      } while (sprqwq != null);

      return false;
   }

   @Override
   public boolean spr_u2046__u21A1__uFEFF__u2014_/* $VF was: spr⁆↡﻿— */(String s, String s1) {
      return super.spr_u2046__u21A1__uFEFF__u2014_/* $VF was: spr⁆↡﻿— */(s, s1);
   }

   @Override
   public String spr_u2525__u2018_/* $VF was: spr┥‘ */(String s) {
      return super.spr_u2525__u2018_/* $VF was: spr┥‘ */(s);
   }

   @Override
   public boolean spr_u2589__u2542_/* $VF was: spr▉╂ */() {
      return this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */() != null
         ? false
         : this.spr_u201D_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 1 && ((sprqwq)this.spr_u201D_).spr_u250A__u2013_/* $VF was: spr┊– */();
   }

   @Override
   public sprzzga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprebha sprebha = new sprebha(this.spr_u201D_);
      sprebha.spr_u203C_ = this.spr_u203C_;
      sprebha.spr_u2031_ = this.spr_u2031_ != null && !this.spr_u2031_.spr_u232B__u00A9_/* $VF was: spr⌫© */() ? sprwvn.spr_u2122__u2510_/* $VF was: spr™┐ */(this.spr_u2031_) : this.spr_u2031_;
      return sprebha;
   }

   @Override
   public String spr_u251F__uFE3C__uFEFF__u2014_/* $VF was: spr┟︼﻿— */(String s) {
      return this.spr_u21A1__u21A1__uFEFF__u2014_/* $VF was: spr↡↡﻿— */().spr_u232E__u253B_/* $VF was: spr⌮┻ */(s);
   }

   @Override
   public spruiha spr_u3027__u252E_/* $VF was: spr〧┮ */() {
      return this.spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u3027__u252E_/* $VF was: spr〧┮ */();
   }

   @Override
   public String spr_u2540_/* $VF was: spr╀ */() {
      switch (this.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
         case 0:
         case 1:

            return this.spr_u201D_.spr_u201D__u253B_/* $VF was: spr”┻ */();
         case 2:
         case 7:
         case 8:
            return this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */();
         case 3:
            if (this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */() == this.spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u201C__u253B_/* $VF was: spr“┻ */()) {
               return "http://www.w3.org/XML/1998/namespace";
            }

            return this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */().spr_u2540_/* $VF was: spr╀ */();
         case 4:
         case 5:
         case 6: {
            String s = this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */();

            sprkgr sprkgrx;
            for (sprkgr sprkgr = sprkgrx = this.spr_u2593__u06E9__uFEFF__u2014_/* $VF was: spr▓۩﻿— */(this.spr_u201D_);
               sprkgr != null;
               sprkgr = sprkgrx = this.spr_u2593__u06E9__uFEFF__u2014_/* $VF was: spr▓۩﻿— */(sprkgrx)
            ) {
               switch (sprkgrx.spr_u25A8__u253B_/* $VF was: spr▨┻ */()) {
                  case 4:
                  case 5:
                  case 6:

                     s = sprraia.spr_u2519__u222B__uFEFF__u2014_/* $VF was: spr┙∫﻿— */(s, sprkgrx.spr_u2540_/* $VF was: spr╀ */());
                     break;
                  default:
                     return s;
               }
            }

            return s;
         }
         default:
            return sprraia.spr_u201D_;
      }
   }

   public sprsuga spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */() {
      return this.spr_u203C_;
   }

   @Override
   public String spr_u222E__u253B_/* $VF was: spr∮┻ */() {
      return this.spr_u201D_.spr_u222E__u253B_/* $VF was: spr∮┻ */();
   }

   @Override
   public boolean spr_u224C__u06E9__uFEFF__u2014_/* $VF was: spr≌۩﻿— */(int i) {
      return super.spr_u224C__u06E9__uFEFF__u2014_/* $VF was: spr≌۩﻿— */(i);
   }

   @Override
   public boolean spr_u252F__uFE3B__uFEFF__u2014_/* $VF was: spr┯︻﻿— */() {
      if (this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */() != null) {
         return false;
      }

      sprkgr sprkgr = this.spr_u201D_;
      if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() == 4) {
         label27:
         while (true) {
            if ((sprkgr = this.spr_u2593__u06E9__uFEFF__u2014_/* $VF was: spr▓۩﻿— */(sprkgr)) == null) {
               return false;
            }

            switch (sprkgr.spr_u2586__u2122_/* $VF was: spr▆™ */()) {
               case 3:
               case 4:
               case 13:
               case 14:
                  break;
               default:
                  break label27;
            }
         }
      } else {
         sprkgr = this.spr_u2593__u06E9__uFEFF__u2014_/* $VF was: spr▓۩﻿— */(sprkgr);
      }

      if (sprkgr == null) {
         return false;
      }

      this.spr_u201D_ = sprkgr;
      return true;
   }

   @Override
   public boolean spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */() {
      if (this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */() != null) {
         this.spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(null);
         return true;
      }

      if (this.spr_u201D_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 2) {
         sprqwq sprqwq;
         if ((sprqwq = ((sprsuga)this.spr_u201D_).spr_u232D__u06E9__uFEFF__u2014_/* $VF was: spr⌭۩﻿— */()) != null) {
            this.spr_u201D_ = sprqwq;
            this.spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(null);
            return true;
         } else {
            return false;
         }
      } else {
         sprkgr sprkgr;
         if ((sprkgr = this.spr_u2520__u06E9__uFEFF__u2014_/* $VF was: spr┠۩﻿— */(this.spr_u201D_)) == null) {
            return false;
         }

         this.spr_u201D_ = sprkgr;
         this.spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(null);
         return true;
      }
   }

   @Override
   public String spr_u25A7__u253B_/* $VF was: spr▧┻ */() {
      sprsuga sprsuga;
      if ((sprsuga = this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */()) != null) {
         if (sprsuga == this.spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u201C__u253B_/* $VF was: spr“┻ */()) {
            return "xml";
         } else {
            return "xmlns".equals(sprsuga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()) ? sprraia.spr_u201D_ : sprsuga.spr_u25A7__u253B_/* $VF was: spr▧┻ */();
         }
      } else {
         int i;
         boolean flag = (i = this.spr_u2586__u2122_/* $VF was: spr▆™ */()) == 1 || i == 2 || i == 7 || i == 3;
         return flag ? this.spr_u201D_.spr_u25A7__u253B_/* $VF was: spr▧┻ */() : sprraia.spr_u201D_;
      }
   }

   @Override
   public boolean spr_u215D__u06E9__uFEFF__u2014_/* $VF was: spr⅝۩﻿— */(int i) {
      if (this.spr_u2586__u2122_/* $VF was: spr▆™ */() != 1) {
         return false;
      }

      sprqwq sprqwq = this.spr_u201D_ instanceof sprqwq ? (sprqwq)this.spr_u201D_ : null;

      do {
         int j;
         if (sprqwq.spr_u25A2__u253B_/* $VF was: spr▢┻ */()) {
            for (int k = j = 0; k < sprqwq.spr_u2042_/* $VF was: spr⁂ */().size(); k = ++j) {
               sprsuga sprsuga = sprqwq.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(j);
               if ("http://www.w3.org/2000/xmlns/".equals(sprsuga.spr_u25A0__u250E_/* $VF was: spr■┎ */())
                  && !this.spr_u232E__u06E9__uFEFF__u2014_/* $VF was: spr⌮۩﻿— */(sprsuga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprsuga.spr_u2540_/* $VF was: spr╀ */())) {
                  this.spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(sprsuga);
                  return true;
               }
            }
         }

         if (i == 2) {
            return false;
         }

         sprkgr sprkgr;
         sprqwq = (sprkgr = this.spr_u2520__u06E9__uFEFF__u2014_/* $VF was: spr┠۩﻿— */(sprqwq)) instanceof sprqwq ? (sprqwq)sprkgr : null;
      } while (sprqwq != null);

      if (i != 0) {
         return false;
      }

      if (this.spr_u232E__u06E9__uFEFF__u2014_/* $VF was: spr⌮۩﻿— */(
         this.spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u201C__u253B_/* $VF was: spr“┻ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(),
         this.spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u201C__u253B_/* $VF was: spr“┻ */().spr_u2540_/* $VF was: spr╀ */()
      )) {
         return false;
      }

      this.spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(this.spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u201C__u253B_/* $VF was: spr“┻ */());
      return true;
   }

   @Override
   public boolean spr_u2242__u21A1__uFEFF__u2014_/* $VF was: spr≂↡﻿— */(sprzzga sprzzga) {
      if (this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */() != null) {
         return false;
      }

      sprebha sprebha = sprzzga instanceof sprebha ? (sprebha)sprzzga : null;
      if (sprebha == null) {
         return false;
      }

      sprkgr sprkgrx = sprebha.spr_u201D_.spr_u2586__u2122_/* $VF was: spr▆™ */() == 2
         ? ((sprsuga)sprebha.spr_u201D_).spr_u232D__u06E9__uFEFF__u2014_/* $VF was: spr⌭۩﻿— */()
         : sprebha.spr_u201D_.spr_u00A9__u253B_/* $VF was: spr©┻ */();

      for (sprkgr sprkgrx__local537_19 = sprkgrx; sprkgrx__local537_19 != null; sprkgrx__local537_19 = sprkgrx__local537_19 = sprkgrx__local537_19.spr_u00A9__u253B_/* $VF was: spr©┻ */()) {
         if (sprkgrx__local537_19 == this.spr_u201D_) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean spr_u322E__u20DE__u06E9__uFEFF__u2014_/* $VF was: spr㈮⃞۩﻿— */() {
      if (this.spr_u224B__u2030_/* $VF was: spr≋‰ */()) {
         sprkgr sprkgr;
         if ((sprkgr = this.spr_u21C6__u21A1__uFEFF__u2014_/* $VF was: spr⇆↡﻿— */(this.spr_u201D_)) == null) {
            return false;
         }

         this.spr_u201D_ = sprkgr;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public String spr_u258D__u250F_/* $VF was: spr▍┏ */() {
      return this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */() != null ? sprraia.spr_u201D_ : this.spr_u201D_.spr_u258D__u250F_/* $VF was: spr▍┏ */();
   }

   @Override
   public boolean spr_u25A2__u253B_/* $VF was: spr▢┻ */() {
      if (this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */() != null) {
         return false;
      }

      sprqwq sprqwq = this.spr_u201D_ instanceof sprqwq ? (sprqwq)this.spr_u201D_ : null;
      if (sprqwq != null && sprqwq.spr_u25A2__u253B_/* $VF was: spr▢┻ */()) {
         int i;
         for (int j = i = 0; j < this.spr_u201D_.spr_u2042_/* $VF was: spr⁂ */().size(); j = ++i) {
            if (!"http://www.w3.org/2000/xmlns/".equals(this.spr_u201D_.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(i).spr_u25A0__u250E_/* $VF was: spr■┎ */())) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Override
   public boolean spr_u2018__u06E9__uFEFF__u2014_/* $VF was: spr‘۩﻿— */(int i) {
      if (this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */() == this.spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u201C__u253B_/* $VF was: spr“┻ */()) {
         return false;
      }

      if (this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */() == null) {
         return false;
      }

      int j = 0;
      sprqwq sprqwqx;
      if ((sprqwqx = this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */().spr_u232D__u06E9__uFEFF__u2014_/* $VF was: spr⌭۩﻿— */()) == null) {
         return false;
      }

      int k = sprqwqx.spr_u2042_/* $VF was: spr⁂ */().size();
      int k1 = j;

      while (true) {
         if (k1 >= k) {
            k1 = j;
            break;
         }

         if (sprqwqx.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(j) == this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */()) {
            k1 = j;
            break;
         }

         k1 = ++j;
      }

      if (k1 == k) {
         return false;
      }

      for (int i1 = ++j; i1 < k; i1 = ++j) {
         if ("http://www.w3.org/2000/xmlns/".equals(sprqwqx.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(j).spr_u25A0__u250E_/* $VF was: spr■┎ */())) {
            sprsuga sprsugax = sprqwqx.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(j);
            if (!this.spr_u232E__u06E9__uFEFF__u2014_/* $VF was: spr⌮۩﻿— */(sprsugax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprsugax.spr_u2540_/* $VF was: spr╀ */())) {
               this.spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(sprsugax);
               return true;
            }
         }
      }

      if (i == 2) {
         return false;
      }

      sprkgr sprkgrx;
      sprqwqx = (sprkgrx = this.spr_u2520__u06E9__uFEFF__u2014_/* $VF was: spr┠۩﻿— */(sprqwqx)) instanceof sprqwq ? (sprqwq)sprkgrx : null;

      for (sprqwq sprqwqx__local641_19 = sprqwqx; sprqwqx__local641_19 != null; sprqwqx__local641_19 = sprqwqx__local641_19) {
         int l;
         if (sprqwqx__local641_19.spr_u25A2__u253B_/* $VF was: spr▢┻ */()) {
            for (int j1 = l = 0; j1 < sprqwqx__local641_19.spr_u2042_/* $VF was: spr⁂ */().size(); j1 = ++l) {
               sprsuga sprsuga = sprqwqx__local641_19.spr_u2042_/* $VF was: spr⁂ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(l);
               if ("http://www.w3.org/2000/xmlns/".equals(sprsuga.spr_u25A0__u250E_/* $VF was: spr■┎ */())
                  && !this.spr_u232E__u06E9__uFEFF__u2014_/* $VF was: spr⌮۩﻿— */(sprsuga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprsuga.spr_u2540_/* $VF was: spr╀ */())) {
                  this.spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(sprsuga);
                  return true;
               }
            }
         }

         sprkgr sprkgrx__local654_17;
         sprqwqx__local641_19 = (sprkgrx__local654_17 = this.spr_u2520__u06E9__uFEFF__u2014_/* $VF was: spr┠۩﻿— */(sprqwqx__local641_19)) instanceof sprqwq ? (sprqwq)sprkgrx__local654_17 : null;
      }

      if (i != 0) {
         return false;
      }

      if (this.spr_u232E__u06E9__uFEFF__u2014_/* $VF was: spr⌮۩﻿— */(
         this.spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u201C__u253B_/* $VF was: spr“┻ */().spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(),
         this.spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u201C__u253B_/* $VF was: spr“┻ */().spr_u2540_/* $VF was: spr╀ */()
      )) {
         return false;
      }

      this.spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(this.spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u201C__u253B_/* $VF was: spr“┻ */());
      return true;
   }

   @Override
   public boolean spr_u251D__u06E9__uFEFF__u2014_/* $VF was: spr┝۩﻿— */(int i) {
      return super.spr_u251D__u06E9__uFEFF__u2014_/* $VF was: spr┝۩﻿— */(i);
   }

   @Override
   public boolean spr_u2157__u2030__uFEFF__u2014_/* $VF was: spr⅗‰﻿— */(String s, String s1) {
      sprsuga sprsuga;
      if (this.spr_u25A2__u253B_/* $VF was: spr▢┻ */() && (sprsuga = this.spr_u201D_.spr_u2042_/* $VF was: spr⁂ */().spr_u2120__u06E9__uFEFF__u2014_/* $VF was: spr℠۩﻿— */(s, s1)) != null) {
         this.spr_u201D_ = sprsuga;
         this.spr_u2512__u06E9__uFEFF__u2014_/* $VF was: spr┒۩﻿— */(null);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public Object spr_u2021__uFE3C__uFEFF__u2014_/* $VF was: spr‡︼﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public String spr_u25A0__u250E_/* $VF was: spr■┎ */() {
      return this.spr_u246B__u06E9__uFEFF__u2014_/* $VF was: spr⑫۩﻿— */() != null ? sprraia.spr_u201D_ : this.spr_u201D_.spr_u25A0__u250E_/* $VF was: spr■┎ */();
   }

   @Override
   public String spr_u258B__u253B_/* $VF was: spr▋┻ */(String s, String s1) {
      if (this.spr_u25A2__u253B_/* $VF was: spr▢┻ */()) {
         sprkgr sprkgr;
         sprqwq sprqwq = (sprkgr = this.spr_u21A1__u21A1__uFEFF__u2014_/* $VF was: spr↡↡﻿— */()) instanceof sprqwq ? (sprqwq)sprkgr : null;
         return sprqwq != null ? sprqwq.spr_u258B__u253B_/* $VF was: spr▋┻ */(s, s1) : sprraia.spr_u201D_;
      } else {
         return sprraia.spr_u201D_;
      }
   }

   private sprkgr spr_u2520__u06E9__uFEFF__u2014_(sprkgr arg0) {
      if (arg0.spr_u00A9__u253B_() == null) {
         return null;
      } else {
         sprkgr var2;
         for(sprkgr var10000 = var2 = arg0.spr_u00A9__u253B_(); var10000 != null; var10000 = var2 = var2.spr_u00A9__u253B_()) {
            if (var2.spr_u2586__u2122_() != 5) {
               return var2;
            }
         }

         return null;
      }
   }

   private sprkgr spr_u2593__u06E9__uFEFF__u2014_(sprkgr arg0) {
      sprkgr var2;
      if ((var2 = arg0.spr_u2122__u250A_()) == null) {
         return arg0.spr_u00A9__u253B_() != null && arg0.spr_u00A9__u253B_().spr_u2586__u2122_() == 5 ? this.spr_u2593__u06E9__uFEFF__u2014_(arg0.spr_u00A9__u253B_()) : null;
      } else {
         switch (var2.spr_u2586__u2122_()) {
            case 5:

               sprkgr var3;
               return (var3 = this.spr_u21C6__u21A1__uFEFF__u2014_(var2)) != null ? var3 : this.spr_u2593__u06E9__uFEFF__u2014_(var2);
            case 10:
            case 17:
               return this.spr_u2593__u06E9__uFEFF__u2014_(var2);
            default:
               return arg0.spr_u2122__u250A_();
         }
      }
   }

   private boolean spr_u232E__u06E9__uFEFF__u2014_(String arg0, String arg1) {
      if (this.spr_u2031_ != null && this.spr_u2031_.contains(arg0)) {
         return true;
      } else if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_(arg1, sprraia.spr_u201D_)) {
         sprebha var10000;
         if (this.spr_u2031_ == null) {
            var10000 = this;
            this.spr_u2031_ = new sprwvn();
         } else {
            if (this.spr_u2031_.spr_u232B__u00A9_()) {
               this.spr_u2031_ = new sprwvn(this.spr_u2031_);
            }

            var10000 = this;
         }

         var10000.spr_u2031_.spr_u3028__u00AC_("xmlns");
         return true;
      } else {
         return false;
      }
   }

   private sprkgr spr_u21C6__u21A1__uFEFF__u2014_(sprkgr arg0) {
      if (arg0.spr_u2500__u253B_() == null) {
         return null;
      } else {
         switch (arg0.spr_u2500__u253B_().spr_u2586__u2122_()) {
            case 5:

               Iterator var2 = arg0.spr_u25CF__u253A_().iterator();

               while(var2.hasNext()) {
                  sprkgr var3;
                  if ((var3 = (sprkgr)var2.next()).spr_u2586__u2122_() != 5) {
                     return var3;
                  }

                  sprkgr var4;
                  if ((var4 = this.spr_u21C6__u21A1__uFEFF__u2014_(var3)) != null) {
                     return var4;
                  }
               }

               return null;
            case 10:
            case 17:
               return this.spr_u2593__u06E9__uFEFF__u2014_(arg0.spr_u2500__u253B_());
            default:
               return arg0.spr_u2500__u253B_();
         }
      }
   }

   private sprkgr spr_u21A1__u21A1__uFEFF__u2014_() {
      return (sprkgr)(this.spr_u246B__u06E9__uFEFF__u2014_() != null ? this.spr_u246B__u06E9__uFEFF__u2014_() : this.spr_u201D_);
   }

   private com.spire.presentation.packages.sprkgr spr_u2327__u06E9__uFEFF__u2014_(com.spire.presentation.packages.sprkgr arg0) {
      com.spire.presentation.packages.sprkgr recoveredValue0 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u2446__u2509_();
      com.spire.presentation.packages.sprkgr recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         com.spire.presentation.packages.sprkgr recoveredValue2 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u00A9__u253B_();
         if (recoveredValue2 == null) {
            return (com.spire.presentation.packages.sprkgr)(null);
         } else {
            com.spire.presentation.packages.sprkgr recoveredValue3 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u00A9__u253B_();
            int recoveredValue4 = ((com.spire.presentation.packages.sprkgr)(recoveredValue3)).spr_u2586__u2122_();
            if (recoveredValue4 == 5) {
               com.spire.presentation.packages.sprkgr recoveredValue5 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u00A9__u253B_();
               com.spire.presentation.packages.sprkgr recoveredValue6 = this.spr_u2327__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprkgr)(recoveredValue5));
               return (com.spire.presentation.packages.sprkgr)(recoveredValue6);
            } else {
               return (com.spire.presentation.packages.sprkgr)(null);
            }
         }
      } else {
         int recoveredValue7 = ((com.spire.presentation.packages.sprkgr)(recoveredValue1)).spr_u2586__u2122_();
         switch (recoveredValue7) {
            case 5: {
            com.spire.presentation.packages.sprebha recoveredValue8 = (com.spire.presentation.packages.sprebha)(this);
            looprecoveredValue9: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprebha recoveredValue10 = (com.spire.presentation.packages.sprebha)(recoveredValue8);
                  recoveredValue8 = recoveredValue10;
                  continue looprecoveredValue9;
               } else {
                  com.spire.presentation.packages.sprkgr recoveredValue11 = recoveredValue8.spr_u215C__uFE3C__uFEFF__u2014_((com.spire.presentation.packages.sprkgr)(recoveredValue1));
                  com.spire.presentation.packages.sprkgr recoveredValue12 = recoveredValue11;
                  if (recoveredValue11 == null) {
                     com.spire.presentation.packages.sprkgr recoveredValue13 = this.spr_u2327__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprkgr)(recoveredValue1));
                     return (com.spire.presentation.packages.sprkgr)(recoveredValue13);
                  } else {
                     return (com.spire.presentation.packages.sprkgr)(recoveredValue12);
                  }
               }
            }
            }
            case 10: case 17: {
            com.spire.presentation.packages.sprkgr recoveredValue14 = this.spr_u2327__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprkgr)(recoveredValue1));
            return (com.spire.presentation.packages.sprkgr)(recoveredValue14);
            }
            default: {
            return (com.spire.presentation.packages.sprkgr)(recoveredValue1);
            }
         }
      }
   }

   private com.spire.presentation.packages.sprkgr spr_u215C__uFE3C__uFEFF__u2014_(com.spire.presentation.packages.sprkgr arg0) {
      com.spire.presentation.packages.sprkgr recoveredValue0 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u215D__u253A_();
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprkgr recoveredValue1 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u215D__u253A_();
         int recoveredValue2 = ((com.spire.presentation.packages.sprkgr)(recoveredValue1)).spr_u2586__u2122_();
         switch (recoveredValue2) {
            case 5: {
            com.spire.presentation.packages.sprkgr recoveredValue3 = (com.spire.presentation.packages.sprkgr)(arg0);
            looprecoveredValue4: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprkgr recoveredValue5 = (com.spire.presentation.packages.sprkgr)(recoveredValue3);
                  recoveredValue3 = recoveredValue5;
                  continue looprecoveredValue4;
               } else {
                  com.spire.presentation.packages.sprkgr recoveredValue6 = ((com.spire.presentation.packages.sprkgr)(recoveredValue3)).spr_u215D__u253A_();
                  com.spire.presentation.packages.sprkgr recoveredValue7 = recoveredValue6;
                  com.spire.presentation.packages.sprkgr recoveredValue8 = (com.spire.presentation.packages.sprkgr)(recoveredValue7);
                  com.spire.presentation.packages.sprkgr recoveredValue9 = (com.spire.presentation.packages.sprkgr)(recoveredValue6);
                  looprecoveredValue10: while (true) {
                     if (recoveredValue9 == null) {
                        return (com.spire.presentation.packages.sprkgr)(null);
                     } else {
                        int recoveredValue11 = ((com.spire.presentation.packages.sprkgr)(recoveredValue8)).spr_u2586__u2122_();
                        if (recoveredValue11 != 5) {
                           return (com.spire.presentation.packages.sprkgr)(recoveredValue8);
                        } else {
                           com.spire.presentation.packages.sprkgr recoveredValue12 = this.spr_u215C__uFE3C__uFEFF__u2014_((com.spire.presentation.packages.sprkgr)(recoveredValue8));
                           com.spire.presentation.packages.sprkgr recoveredValue13 = recoveredValue12;
                           if (recoveredValue12 == null) {
                              com.spire.presentation.packages.sprkgr recoveredValue14 = ((com.spire.presentation.packages.sprkgr)(recoveredValue8)).spr_u2446__u2509_();
                              com.spire.presentation.packages.sprkgr recoveredValue15 = recoveredValue14;
                              com.spire.presentation.packages.sprkgr recoveredValue16 = (com.spire.presentation.packages.sprkgr)(recoveredValue15);
                              com.spire.presentation.packages.sprkgr recoveredValue17 = (com.spire.presentation.packages.sprkgr)(recoveredValue14);
                              recoveredValue8 = recoveredValue16;
                              recoveredValue9 = recoveredValue17;
                              continue looprecoveredValue10;
                           } else {
                              return (com.spire.presentation.packages.sprkgr)(recoveredValue13);
                           }
                        }
                     }
                  }
               }
            }
            }
            case 10: case 17: {
            com.spire.presentation.packages.sprkgr recoveredValue18 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u215D__u253A_();
            com.spire.presentation.packages.sprkgr recoveredValue19 = this.spr_u2327__u06E9__uFEFF__u2014_((com.spire.presentation.packages.sprkgr)(recoveredValue18));
            return (com.spire.presentation.packages.sprkgr)(recoveredValue19);
            }
            default: {
            com.spire.presentation.packages.sprkgr recoveredValue20 = ((com.spire.presentation.packages.sprkgr)(arg0)).spr_u215D__u253A_();
            return (com.spire.presentation.packages.sprkgr)(recoveredValue20);
            }
         }
      } else {
         return (com.spire.presentation.packages.sprkgr)(null);
      }
   }
}
