package com.spire.presentation.packages;

public class sprykga {
   public Object spr_u2021_;
   public boolean spr_u2022_;
   private sprsiga spr_u00AE_;
   public int spr_u00A9_;
   public boolean spr_u2019_;
   public boolean spr_u00B6_;
   public sprroga spr_u201C_;
   public sprnlga spr_u2018_;
   public int spr_u2020_;
   public boolean spr_u2026_;
   public int spr_u203C_;
   private sprrmga spr_u201D_;
   public boolean spr_u2031_;

   public boolean spr_u2247__u2031__uFEFF__u2014_/* $VF was: spr≇‱﻿— */(Object object, boolean i, sprroga sprroga, int j, sprepa sprepa) {
      this.spr_u00A9_ = j;
      this.spr_u2021_ = object;
      this.spr_u2031_ = (boolean)i;
      this.spr_u2026_ |= i;
      this.spr_u201C_ = sprroga;
      this.spr_u00B6_ = false;
      this.spr_u2019_ = true;
      if (sprepa != null && sprepa.spr_u2546__u2019_/* $VF was: spr╆’ */()) {
         this.spr_u2022_ = true;
         this.spr_u203C_ = sprepa.spr_u2579__u2018_/* $VF was: spr╹‘ */();
         this.spr_u2020_ = sprepa.spr_u253D__u2019_/* $VF was: spr┽’ */();
      }

      int k;
      if (!(this.spr_u201D_.spr_u201D_.spr_u06E9__u2030__uFEFF__u2014_/* $VF was: spr۩‰﻿— */() instanceof sprltga)) {
         for (int l = k = 0; l < this.spr_u201D_.spr_u201D_.spr_u201C_.size(); l = ++k) {
            sprrmga sprrmga = this.spr_u201D_.spr_u201D_.spr_u201C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(k);
            if (this.spr_u201D_.spr_u2510__u2030__uFEFF__u2014_/* $VF was: spr┐‰﻿— */(sprrmga)) {
               return false;
            }
         }
      }

      return true;
   }

   public sprsiga spr_u2580__u2020_/* $VF was: spr▀† */() {
      return this.spr_u00AE_;
   }

   public sprykga(sprrmga sprrmga, sprsiga sprsiga) {
      this.spr_u201D_ = sprrmga;
      this.spr_u00AE_ = sprsiga;
   }

   public sprnlga spr_u2154__u2030__uFEFF__u2014_/* $VF was: spr⅔‰﻿— */(
      boolean i,
      Object object,
      spruiha spruiha,
      sprwvn sprwvn,
      String s,
      Object object1,
      sprdsa sprdsa,
      sprepa sprepa,
      int j,
      String s1,
      String s2,
      Object object2
   ) {
      sprnlga sprnlgax = null;

      int k;
      for (int j1 = k = 0; j1 < this.spr_u00AE_.spr_u2555__u253E_/* $VF was: spr╕┾ */().length; j1 = ++k) {
         sprnlga sprnlgax__local72_18;
         boolean flag = (sprnlgax__local72_18 = this.spr_u00AE_.spr_u2555__u253E_/* $VF was: spr╕┾ */()[k]).spr_u257E__u2030__uFEFF__u2014_/* $VF was: spr╾‰﻿— */();
         if (i == flag) {
            if (sprnlgax__local72_18.spr_u257E__u2030__uFEFF__u2014_/* $VF was: spr╾‰﻿— */()) {
               boolean flag1 = false;
               label149: {
                  sprtrga sprtrga = sprnlgax__local72_18.spr_u201D_[sprnlgax__local72_18.spr_u201D_.length - 1];
                  if (!sprtrga.spr_u2031_ && sprtrga.spr_u201D_ == null) {
                     if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprtrga.spr_u2020_, s1) && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprtrga.spr_u2026_, s2)) {
                        flag1 = true;
                     }
                  } else if (sprtrga.spr_u2031_ || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s2, sprtrga.spr_u201D_)) {
                     flag1 = true;
                     break label149;
                  }

                  
               }

               if (!flag1 || this.spr_u201D_.spr_u2031_ + (sprnlgax__local72_18.spr_u201D_.length - 1) != j - 1) {
                  continue;
               }

               sprnlgax__local72_18 = sprnlgax__local72_18;
            }

            if (!this.spr_u2026_ || j <= this.spr_u00A9_ || this.spr_u2018_ != sprnlgax__local72_18) {
               if (sprnlgax__local72_18.spr_u201D_.length == 0) {
                  if (j == this.spr_u201D_.spr_u2031_) {
                     return sprnlgax__local72_18;
                  }
               } else if (j - this.spr_u201D_.spr_u2031_ >= sprnlgax__local72_18.spr_u201D_.length - 1) {
                  int l = sprnlgax__local72_18.spr_u201D_.length;
                  if (flag) {
                     l--;
                  }

                  if ((!sprnlgax__local72_18.spr_u2031_ || j >= this.spr_u201D_.spr_u2031_ + l) && (sprnlgax__local72_18.spr_u2031_ || j == this.spr_u201D_.spr_u2031_ + l)) {
                     for (int i1 = --l; i1 >= 0; i1 = --l) {
                        sprtrga sprtrgax;
                        if (!(sprtrgax = sprnlgax__local72_18.spr_u201D_[l]).spr_u2018_ && !sprtrgax.spr_u2031_) {
                           sprdtga sprdtga = (sprdtga)sprwvn.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u201D_.spr_u2031_ + l + (flag ? 0 : 1));
                           if ((sprtrgax.spr_u201D_ == null || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprdtga.spr_u257B__u2513_/* $VF was: spr╻┓ */(), sprtrgax.spr_u201D_))
                              && (
                                 !"*".equals(sprtrgax.spr_u2020_) && !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprtrgax.spr_u2020_, sprdtga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
                                    || !sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprtrgax.spr_u2026_, sprdtga.spr_u257B__u2513_/* $VF was: spr╻┓ */())
                              )) {
                              break;
                           }
                        }
                     }

                     if (l < 0 && !i) {
                        return sprnlgax__local72_18;
                     }
                  }
               }
            }
         }
      }

      if (sprnlgax != null) {
         this.spr_uFE3B__u2030__uFEFF__u2014_/* $VF was: spr︻‰﻿— */(object, spruiha, s, object1, sprdsa, object2, sprepa, j);
         if (this.spr_u2021_ != null) {
            return sprnlgax;
         }
      }

      return null;
   }

   private void spr_uFE3B__u2030__uFEFF__u2014_(java.lang.Object arg0, com.spire.presentation.packages.spruiha arg1, java.lang.String arg2, java.lang.Object arg3, com.spire.presentation.packages.sprdsa arg4, java.lang.Object arg5, com.spire.presentation.packages.sprepa arg6, int arg7) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprykga)(this)).spr_u2026_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.lang.String recoveredValue2;
         java.lang.String recoveredValue3;
         java.lang.Object[] recoveredValue4;
         java.lang.Object recoveredValue5;
         boolean recoveredValue6;
         java.lang.String recoveredValue20;
         java.lang.String recoveredValue21;
         com.spire.presentation.packages.sprrmga recoveredValue22;
         com.spire.presentation.packages.spronga recoveredValue23;
         com.spire.presentation.packages.sprzoga recoveredValue24;
         com.spire.presentation.packages.sprvsga recoveredValue25 = new com.spire.presentation.packages.sprvsga((switch (0) { default -> {
            recoveredValue2 = "\u0000N1\u0006?C-\u0006\"G8S1\u0006#G'\u00065J&C5B-\u00062I!H0\u00065Ut\u0001/\u0016)\u0001/\u0017)\b";
            recoveredValue3 = com.spire.presentation.packages.sprehaa.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
            recoveredValue4 = new java.lang.Object[2];
            recoveredValue5 = ((com.spire.presentation.packages.sprykga)(this)).spr_u2021_;
            ((java.lang.Object[])(recoveredValue4))[0] = recoveredValue5;
            recoveredValue6 = ((com.spire.presentation.packages.sprykga)(this)).spr_u2022_;
            joinrecoveredValue7: {
   if ((recoveredValue6 ? 1 : 0) == 0) {
            java.lang.String recoveredValue8 = "";
            recoveredValue20 = (java.lang.String)(recoveredValue8);
            break joinrecoveredValue7;
         } else {
            com.spire.presentation.packages.sprvfja recoveredValue10 = com.spire.presentation.packages.sprvfja.spr_u2042__u2243__uFEFF__u2014_();
            java.lang.String recoveredValue11 = "LR\u0018\u0013\u0000Z\u0002VLH\\N@\u0013\u001c\\\u001fZ\u0018Z\u0003]LH]N";
            java.lang.String recoveredValue12 = com.spire.presentation.packages.sprrkf.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
            java.lang.Object[] recoveredValue13 = new java.lang.Object[2];
            int recoveredValue14 = ((com.spire.presentation.packages.sprykga)(this)).spr_u203C_;
            java.lang.Integer recoveredValue15 = java.lang.Integer.valueOf((int)(recoveredValue14));
            ((java.lang.Object[])(recoveredValue13))[0] = recoveredValue15;
            int recoveredValue16 = ((com.spire.presentation.packages.sprykga)(this)).spr_u2020_;
            java.lang.Integer recoveredValue17 = java.lang.Integer.valueOf((int)(recoveredValue16));
            ((java.lang.Object[])(recoveredValue13))[1] = recoveredValue17;
            java.lang.String recoveredValue18 = com.spire.presentation.packages.sprraia.spr_u252E__u21C6__uFEFF__u2014_((com.spire.presentation.packages.sprcta)(recoveredValue10), (java.lang.String)(recoveredValue12), (java.lang.Object[])(recoveredValue13));
            recoveredValue20 = (java.lang.String)(recoveredValue18);
            break joinrecoveredValue7;
         }
         }
            ((java.lang.Object[])(recoveredValue4))[1] = recoveredValue20;
            recoveredValue21 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue3), (java.lang.Object[])(recoveredValue4));
            recoveredValue22 = ((com.spire.presentation.packages.sprykga)(this)).spr_u201D_;
            recoveredValue23 = ((com.spire.presentation.packages.sprrmga)(recoveredValue22)).spr_u201D_;
            recoveredValue24 = ((com.spire.presentation.packages.spronga)(recoveredValue23)).spr_u06E9__u2030__uFEFF__u2014_();
            yield (java.lang.String)(recoveredValue21);
         } }), (java.lang.Object)(arg0), (java.lang.String)(arg2), (com.spire.presentation.packages.sprwkga)(recoveredValue24), (com.spire.presentation.packages.sprcqq)(null));
         throw recoveredValue25;
      }
      boolean recoveredValue26 = ((java.lang.Object)(arg3) instanceof com.spire.presentation.packages.sprzkga);
      com.spire.presentation.packages.sprzkga recoveredValue31;
      joinrecoveredValue27: {
if ((recoveredValue26 ? 1 : 0) == 0) {
         recoveredValue31 = (com.spire.presentation.packages.sprzkga)(null);
         break joinrecoveredValue27;
      } else {
         com.spire.presentation.packages.sprzkga recoveredValue29 = (com.spire.presentation.packages.sprzkga)((java.lang.Object)(arg3));
         recoveredValue31 = (com.spire.presentation.packages.sprzkga)(recoveredValue29);
         break joinrecoveredValue27;
      }
      }
      com.spire.presentation.packages.sprzkga recoveredValue32 = recoveredValue31;
      boolean recoveredValue33 = ((java.lang.Object)(arg3) instanceof com.spire.presentation.packages.sprzpga);
      com.spire.presentation.packages.sprzpga recoveredValue38;
      joinrecoveredValue34: {
if ((recoveredValue33 ? 1 : 0) == 0) {
         recoveredValue38 = (com.spire.presentation.packages.sprzpga)(null);
         break joinrecoveredValue34;
      } else {
         com.spire.presentation.packages.sprzpga recoveredValue36 = (com.spire.presentation.packages.sprzpga)((java.lang.Object)(arg3));
         recoveredValue38 = (com.spire.presentation.packages.sprzpga)(recoveredValue36);
         break joinrecoveredValue34;
      }
      }
      com.spire.presentation.packages.sprzpga recoveredValue39 = recoveredValue38;
      com.spire.presentation.packages.sprzkga recoveredValue46;
      joinrecoveredValue40: {
if (recoveredValue32 != null) {
         recoveredValue46 = (com.spire.presentation.packages.sprzkga)(recoveredValue32);
         break joinrecoveredValue40;
      } else {
         if (recoveredValue39 == null) {
            recoveredValue46 = (com.spire.presentation.packages.sprzkga)(recoveredValue32);
            break joinrecoveredValue40;
         } else {
            com.spire.presentation.packages.sprzkga recoveredValue43 = ((com.spire.presentation.packages.sprzpga)(recoveredValue39)).spr_u2156__u2591_();
            com.spire.presentation.packages.sprzkga recoveredValue44 = recoveredValue43;
            recoveredValue46 = (com.spire.presentation.packages.sprzkga)(recoveredValue44);
            break joinrecoveredValue40;
         }
      }
      }
      try {
         boolean recoveredValue47 = ((java.lang.Object)(recoveredValue46) instanceof com.spire.presentation.packages.sprroga);
         com.spire.presentation.packages.sprroga recoveredValue52;
         joinrecoveredValue48: {
   if ((recoveredValue47 ? 1 : 0) == 0) {
            recoveredValue52 = (com.spire.presentation.packages.sprroga)(null);
            break joinrecoveredValue48;
         } else {
            com.spire.presentation.packages.sprroga recoveredValue50 = (com.spire.presentation.packages.sprroga)((java.lang.Object)(recoveredValue46));
            recoveredValue52 = (com.spire.presentation.packages.sprroga)(recoveredValue50);
            break joinrecoveredValue48;
         }
         }
         boolean recoveredValue53 = ((com.spire.presentation.packages.sprykga)(this)).spr_u2247__u2031__uFEFF__u2014_((java.lang.Object)(arg5), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprroga)(recoveredValue52), (int)(arg7), (com.spire.presentation.packages.sprepa)(arg6));
         if (!((recoveredValue53 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.sprvsga recoveredValue60 = new com.spire.presentation.packages.sprvsga((java.lang.String)((com.spire.presentation.packages.sprehaa.spr_u2156__u201C_((java.lang.String)(("\u0000Q;\u0006;TtK;T1\u0006=B1H O7G8\u00062O1J0\u0006#G'\u00062I!H0\b"))))), (java.lang.Object)(arg0), (java.lang.String)(arg2), (com.spire.presentation.packages.sprwkga)((((com.spire.presentation.packages.spronga)((((com.spire.presentation.packages.sprrmga)((((com.spire.presentation.packages.sprykga)(this)).spr_u201D_))).spr_u201D_))).spr_u06E9__u2030__uFEFF__u2014_())), (com.spire.presentation.packages.sprcqq)(null));
            throw recoveredValue60;
         }
         ((com.spire.presentation.packages.sprykga)(this)).spr_u00B6_ = ((1 & 1) != 0);
         ((com.spire.presentation.packages.sprykga)(this)).spr_u2026_ = ((1 & 1) != 0);
         return;
      } catch (com.spire.presentation.packages.sprcqq recoveredValue61) {
         com.spire.presentation.packages.sprvsga recoveredValue68 = new com.spire.presentation.packages.sprvsga((java.lang.String)((com.spire.presentation.packages.sprrkf.spr_u2156__u201C_((java.lang.String)(("u\rZ\u0000V\b\u0013\u0018\\LA\tR\b\u0013\u0018J\u001cV\b\u0013\u001aR\u0000F\t\u001d"))))), (java.lang.Object)(arg0), (java.lang.String)(arg2), (com.spire.presentation.packages.sprwkga)((((com.spire.presentation.packages.spronga)((((com.spire.presentation.packages.sprrmga)((((com.spire.presentation.packages.sprykga)(this)).spr_u201D_))).spr_u201D_))).spr_u06E9__u2030__uFEFF__u2014_())), (com.spire.presentation.packages.sprcqq)(recoveredValue61));
         throw recoveredValue68;
      }
   }
}
