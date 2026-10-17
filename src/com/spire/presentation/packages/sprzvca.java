package com.spire.presentation.packages;

public class sprzvca implements sprqca {
   public final spra spr_u2031_;

   public spruib[] spr_u2021__u201D_/* $VF was: spr‡” */() {
      Object[] aobject = this.spr_u2542__u2019_/* $VF was: spr╂’ */();
      int i = 0;

      int j;
      for (int j1 = j = 0; j1 != aobject.length; j1 = ++j) {
         if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(aobject[j], spruib.class)) {
            i++;
         }
      }

      spruib[] aspruib1 = new spruib[i];
      boolean flag = true;
      spruib[] aspruib = aspruib1;
      int k = 0;

      int l;
      for (int i1 = l = 0; i1 != aobject.length; i1 = ++l) {
         if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(aobject[l], spruib.class)) {
            aspruib[k++] = (spruib)aobject[l];
         }
      }

      return aspruib;
   }

   public boolean spr_u2550__u2158_/* $VF was: spr═⅘ */(sprfxca sprfxca) {
      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(this.spr_u2031_, spryie.class)) {
         spryie spryie;
         return (spryie = (spryie)this.spr_u2031_).spr_u2545__u21AE_/* $VF was: spr╅↮ */() != null
            ? spryie.spr_u2545__u21AE_/* $VF was: spr╅↮ */().spr_u21A0__u21AE_/* $VF was: spr↠↮ */().spr_u2540_/* $VF was: spr╀ */().equals(sprfxca.spr_u00AC_/* $VF was: spr¬ */())
               && this.spr_u2583__u2158_/* $VF was: spr▃⅘ */(sprfxca.spr_u2541__u2159_/* $VF was: spr╁⅙ */(), spryie.spr_u2545__u21AE_/* $VF was: spr╅↮ */().spr_u2022_/* $VF was: spr• */())
            : this.spr_u2583__u2158_/* $VF was: spr▃⅘ */(sprfxca.spr_u2540__u2158_/* $VF was: spr╀⅘ */(), spryie.spr_u2121__u21AE_/* $VF was: spr℡↮ */());
      } else {
         return this.spr_u2583__u2158_/* $VF was: spr▃⅘ */(sprfxca.spr_u2540__u2158_/* $VF was: spr╀⅘ */(), (spryee)this.spr_u2031_);
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprzvca(sproee.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_));
   }

   public sprzvca(spruib spruib) {
      this.spr_u2031_ = new spryie(new spryee(new sprmee(spruib)));
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public sprzvca(sproee sproee) {
      this.spr_u2031_ = sproee.spr_u2022_/* $VF was: spr• */();
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, sprzvca.class)) {
         return false;
      }

      sprzvca sprzvca = (sprzvca)object;
      return this.spr_u2031_.equals(sprzvca.spr_u2031_);
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      return !spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, sprfxca.class) ? false : this.spr_u2550__u2158_/* $VF was: spr═⅘ */((sprfxca)object);
   }

   private boolean spr_u2583__u2158_(spruib arg0, spryee arg1) {
      sprmee[] var3 = arg1.spr_u2542__u2019_();

      int var4;
      for(int var10000 = var4 = 0; var10000 != var3.length; var10000 = var4) {
         sprmee var5;
         if ((var5 = var3[var4]).spr_u2502__uFEFF__u2014_() == 4) {
            try {
               if (spruib.spr_u2531__u201C_(var5.spr_u232D__uFEFF__u2014_()).equals(arg0)) {
                  return true;
               }
            } catch (RuntimeException var7) {
            }
         }

         ++var4;
      }

      return false;
   }

   private java.lang.Object[] spr_u2542__u2019_() {
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprzvca)(this)).spr_u2031_;
      java.lang.Class recoveredValue1 = com.spire.presentation.packages.spryie.class;
      boolean recoveredValue2 = com.spire.presentation.packages.spresca.spr_u2533__u2157_((java.lang.Object)(recoveredValue0), (java.lang.Class)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprzvca)(this)).spr_u2031_;
         com.spire.presentation.packages.spryee recoveredValue4 = (com.spire.presentation.packages.spryee)((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.spryee recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.sprmee[] recoveredValue6 = ((com.spire.presentation.packages.spryee)(recoveredValue4)).spr_u2542__u2019_();
         com.spire.presentation.packages.sprmee[] recoveredValue7 = recoveredValue6;
         int recoveredValue8 = 0;
         int recoveredValue9 = 0;
         int recoveredValue10 = (int)(recoveredValue8);
         int recoveredValue11 = (int)(recoveredValue9);
         int recoveredValue12 = (int)(0);
         looprecoveredValue13: while (true) {
            int recoveredValue14 = recoveredValue7.length;
            if (recoveredValue12 == recoveredValue14) {
               java.lang.Object[] recoveredValue15 = new java.lang.Object[recoveredValue10];
               java.lang.Object[] recoveredValue16 = recoveredValue15;
               int recoveredValue17 = 0;
               int recoveredValue18 = 0;
               int recoveredValue19 = (int)(recoveredValue17);
               int recoveredValue20 = (int)(recoveredValue18);
               int recoveredValue21 = (int)(0);
               looprecoveredValue22: while (true) {
                  int recoveredValue23 = recoveredValue7.length;
                  if (recoveredValue21 == recoveredValue23) {
                     return (java.lang.Object[])(recoveredValue16);
                  } else {
                     com.spire.presentation.packages.sprmee recoveredValue24 = recoveredValue7[recoveredValue20];
                     int recoveredValue25 = ((com.spire.presentation.packages.sprmee)(recoveredValue24)).spr_u2502__uFEFF__u2014_();
                     if (recoveredValue25 != 4) {
                        int recoveredValue26 = recoveredValue20 + (1);
                        int recoveredValue27 = (int)(recoveredValue19);
                        int recoveredValue28 = (int)(recoveredValue26);
                        int recoveredValue29 = (int)(recoveredValue26);
                        recoveredValue19 = recoveredValue27;
                        recoveredValue20 = recoveredValue28;
                        recoveredValue21 = recoveredValue29;
                        continue looprecoveredValue22;
                     } else {
                        int recoveredValue30 = recoveredValue19 + (1);
                        com.spire.presentation.packages.sprmee recoveredValue31 = recoveredValue7[recoveredValue20];
                        com.spire.presentation.packages.spra recoveredValue32 = ((com.spire.presentation.packages.sprmee)(recoveredValue31)).spr_u232D__uFEFF__u2014_();
                        com.spire.presentation.packages.spruib recoveredValue33 = com.spire.presentation.packages.spruib.spr_u2531__u201C_((java.lang.Object)(recoveredValue32));
                        ((java.lang.Object[])(recoveredValue16))[recoveredValue19] = recoveredValue33;
                        int recoveredValue34 = recoveredValue20 + (1);
                        int recoveredValue35 = (int)(recoveredValue30);
                        int recoveredValue36 = (int)(recoveredValue34);
                        int recoveredValue37 = (int)(recoveredValue34);
                        recoveredValue19 = recoveredValue35;
                        recoveredValue20 = recoveredValue36;
                        recoveredValue21 = recoveredValue37;
                        continue looprecoveredValue22;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprmee recoveredValue38 = recoveredValue7[recoveredValue11];
               int recoveredValue39 = ((com.spire.presentation.packages.sprmee)(recoveredValue38)).spr_u2502__uFEFF__u2014_();
               if (recoveredValue39 != 4) {
                  int recoveredValue40 = recoveredValue11 + (1);
                  int recoveredValue41 = (int)(recoveredValue10);
                  int recoveredValue42 = (int)(recoveredValue40);
                  int recoveredValue43 = (int)(recoveredValue40);
                  recoveredValue10 = recoveredValue41;
                  recoveredValue11 = recoveredValue42;
                  recoveredValue12 = recoveredValue43;
                  continue looprecoveredValue13;
               } else {
                  int recoveredValue44 = recoveredValue10 + (1);
                  int recoveredValue45 = recoveredValue11 + (1);
                  int recoveredValue46 = (int)(recoveredValue44);
                  int recoveredValue47 = (int)(recoveredValue45);
                  int recoveredValue48 = (int)(recoveredValue45);
                  recoveredValue10 = recoveredValue46;
                  recoveredValue11 = recoveredValue47;
                  recoveredValue12 = recoveredValue48;
                  continue looprecoveredValue13;
               }
            }
         }
      } else {
         com.spire.presentation.packages.spra recoveredValue49 = ((com.spire.presentation.packages.sprzvca)(this)).spr_u2031_;
         com.spire.presentation.packages.spryie recoveredValue50 = (com.spire.presentation.packages.spryie)((java.lang.Object)(recoveredValue49));
         com.spire.presentation.packages.spryee recoveredValue51 = ((com.spire.presentation.packages.spryie)(recoveredValue50)).spr_u2121__u21AE_();
         com.spire.presentation.packages.spryee recoveredValue52 = recoveredValue51;
         com.spire.presentation.packages.sprmee[] recoveredValue53 = ((com.spire.presentation.packages.spryee)(recoveredValue51)).spr_u2542__u2019_();
         com.spire.presentation.packages.sprmee[] recoveredValue54 = recoveredValue53;
         int recoveredValue55 = 0;
         int recoveredValue56 = 0;
         int recoveredValue57 = (int)(recoveredValue55);
         int recoveredValue58 = (int)(recoveredValue56);
         int recoveredValue59 = (int)(0);
         looprecoveredValue60: while (true) {
            int recoveredValue61 = recoveredValue54.length;
            if (recoveredValue59 == recoveredValue61) {
               java.lang.Object[] recoveredValue62 = new java.lang.Object[recoveredValue57];
               java.lang.Object[] recoveredValue63 = recoveredValue62;
               int recoveredValue64 = 0;
               int recoveredValue65 = 0;
               int recoveredValue66 = (int)(recoveredValue64);
               int recoveredValue67 = (int)(recoveredValue65);
               int recoveredValue68 = (int)(0);
               looprecoveredValue69: while (true) {
                  int recoveredValue70 = recoveredValue54.length;
                  if (recoveredValue68 == recoveredValue70) {
                     return (java.lang.Object[])(recoveredValue63);
                  } else {
                     com.spire.presentation.packages.sprmee recoveredValue71 = recoveredValue54[recoveredValue67];
                     int recoveredValue72 = ((com.spire.presentation.packages.sprmee)(recoveredValue71)).spr_u2502__uFEFF__u2014_();
                     if (recoveredValue72 != 4) {
                        int recoveredValue73 = recoveredValue67 + (1);
                        int recoveredValue74 = (int)(recoveredValue66);
                        int recoveredValue75 = (int)(recoveredValue73);
                        int recoveredValue76 = (int)(recoveredValue73);
                        recoveredValue66 = recoveredValue74;
                        recoveredValue67 = recoveredValue75;
                        recoveredValue68 = recoveredValue76;
                        continue looprecoveredValue69;
                     } else {
                        int recoveredValue77 = recoveredValue66 + (1);
                        com.spire.presentation.packages.sprmee recoveredValue78 = recoveredValue54[recoveredValue67];
                        com.spire.presentation.packages.spra recoveredValue79 = ((com.spire.presentation.packages.sprmee)(recoveredValue78)).spr_u232D__uFEFF__u2014_();
                        com.spire.presentation.packages.spruib recoveredValue80 = com.spire.presentation.packages.spruib.spr_u2531__u201C_((java.lang.Object)(recoveredValue79));
                        ((java.lang.Object[])(recoveredValue63))[recoveredValue66] = recoveredValue80;
                        int recoveredValue81 = recoveredValue67 + (1);
                        int recoveredValue82 = (int)(recoveredValue77);
                        int recoveredValue83 = (int)(recoveredValue81);
                        int recoveredValue84 = (int)(recoveredValue81);
                        recoveredValue66 = recoveredValue82;
                        recoveredValue67 = recoveredValue83;
                        recoveredValue68 = recoveredValue84;
                        continue looprecoveredValue69;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprmee recoveredValue85 = recoveredValue54[recoveredValue58];
               int recoveredValue86 = ((com.spire.presentation.packages.sprmee)(recoveredValue85)).spr_u2502__uFEFF__u2014_();
               if (recoveredValue86 != 4) {
                  int recoveredValue87 = recoveredValue58 + (1);
                  int recoveredValue88 = (int)(recoveredValue57);
                  int recoveredValue89 = (int)(recoveredValue87);
                  int recoveredValue90 = (int)(recoveredValue87);
                  recoveredValue57 = recoveredValue88;
                  recoveredValue58 = recoveredValue89;
                  recoveredValue59 = recoveredValue90;
                  continue looprecoveredValue60;
               } else {
                  int recoveredValue91 = recoveredValue57 + (1);
                  int recoveredValue92 = recoveredValue58 + (1);
                  int recoveredValue93 = (int)(recoveredValue91);
                  int recoveredValue94 = (int)(recoveredValue92);
                  int recoveredValue95 = (int)(recoveredValue92);
                  recoveredValue57 = recoveredValue93;
                  recoveredValue58 = recoveredValue94;
                  recoveredValue59 = recoveredValue95;
                  continue looprecoveredValue60;
               }
            }
         }
      }
   }
}
