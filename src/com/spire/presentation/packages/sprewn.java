package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public abstract class sprewn extends sprbln implements sprcq {
   private String spr_u2018_;
   private sprqvn spr_u2020_;
   private String spr_u2026_;
   private sprmvn spr_u203C_;
   private boolean spr_u201D_;
   private boolean spr_u2031_;

   public void spr_u215F__u2510_/* $VF was: spr⅟┐ */(int i, int[] aint) {
      this.spr_u2020_.spr_u25A6__u2510_/* $VF was: spr▦┐ */(i, aint);
   }

   public sprewn(sprgdo sprgdo, boolean i, boolean j, sprmvn sprmvn, sprqvn sprqvn) {
      super(sprgdo);
      this.spr_u2031_ = (boolean)i;
      this.spr_u201D_ = (boolean)j;
      this.spr_u203C_ = sprmvn;
      this.spr_u2020_ = sprqvn;
      this.spr_u2026_ = this.spr_u00A7__u2510_/* $VF was: spr§┐ */();
      this.spr_u2018_ = this.spr_u2155__u250C_/* $VF was: spr⅕┌ */();
   }

   public float spr_u25A7__u2510_/* $VF was: spr▧┐ */() {
      return this.spr_u2022__u250D_/* $VF was: spr•┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u25A7__u2510_/* $VF was: spr▧┐ */();
   }

   public sprmvn spr_u2122__u00AE_/* $VF was: spr™® */() {
      return this.spr_u203C_;
   }

   public boolean spr_u222E__u2510_/* $VF was: spr∮┐ */() {
      return this.spr_u2031_;
   }

   public sprgeja spr_u322B__u20E1__u2510_/* $VF was: spr㈫⃡┐ */() {
      return new sprgeja(
         this.spr_u2449__u250D_/* $VF was: spr⑉┍ */(this.spr_u2022__u250D_/* $VF was: spr•┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2527__u2524_/* $VF was: spr┧┤ */()),
         this.spr_u2449__u250D_/* $VF was: spr⑉┍ */(this.spr_u2022__u250D_/* $VF was: spr•┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u250E__u2524_/* $VF was: spr┎┤ */()),
         this.spr_u2449__u250D_/* $VF was: spr⑉┍ */(
            this.spr_u2022__u250D_/* $VF was: spr•┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2544__u251C_/* $VF was: spr╄├ */()
               - this.spr_u2022__u250D_/* $VF was: spr•┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2527__u2524_/* $VF was: spr┧┤ */()
         ),
         this.spr_u2449__u250D_/* $VF was: spr⑉┍ */(
            this.spr_u2022__u250D_/* $VF was: spr•┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_uFEFF__u2014__u2524_/* $VF was: spr﻿—┤ */()
               - this.spr_u2022__u250D_/* $VF was: spr•┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u250E__u2524_/* $VF was: spr┎┤ */()
         )
      );
   }

   public void spr_u2580__u2510_/* $VF was: spr▀┐ */(String s) {
      Iterator iterator;
      Iterator iterator1 = iterator = new sprcop(s).iterator();

      while (iterator1.hasNext()) {
         int i = (Integer)iterator.next();
         iterator1 = iterator;
         int j = this.spr_u2020_.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2440__u2506_/* $VF was: spr⑀┆ */().spr_u2555__u2524_/* $VF was: spr╕┤ */(i).spr_u2520__u2507_/* $VF was: spr┠┇ */();
         this.spr_u2020_.spr_uFEFF__u2014__u250D_/* $VF was: spr﻿—┍ */(j, i);
      }
   }

   @sprtea
   public sprqvn spr_u2022__u250D_/* $VF was: spr•┍ */() {
      return this.spr_u2020_;
   }

   public int spr_u21C6__u2510_/* $VF was: spr⇆┐ */() {
      return this.spr_u2449__u250D_/* $VF was: spr⑉┍ */(this.spr_u2022__u250D_/* $VF was: spr•┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u21C6__u2510_/* $VF was: spr⇆┐ */());
   }

   public void spr_u2500__u250D_/* $VF was: spr─┍ */(String s, spryjn spryjn) {
      this.spr_u203C_.spr_u2328__u2510_/* $VF was: spr⌨┐ */(spryjn);
      Iterator iterator;
      Iterator iterator1 = iterator = new sprcop(s).iterator();

      while (iterator1.hasNext()) {
         int i = (Integer)iterator.next();
         iterator1 = iterator;
         this.spr_u253A__u2510_/* $VF was: spr┺┐ */(
            this.spr_u2020_.spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2440__u2506_/* $VF was: spr⑀┆ */().spr_u2555__u2524_/* $VF was: spr╕┤ */(i).spr_u2520__u2507_/* $VF was: spr┠┇ */(), i, spryjn
         );
      }

      this.spr_u203C_.spr_u2447__u2510_/* $VF was: spr⑇┐ */(spryjn);
   }

   @sprtea
   public static int spr_u00AE__u250D_/* $VF was: spr®┍ */(int i, int j) {
      return spryxp.spr_u2156__u2523_/* $VF was: spr⅖┣ */(i * 1000.0 / j);
   }

   @Override
   public String spr_u2534__u00AC_/* $VF was: spr┴¬ */() {
      return this.spr_u2026_;
   }

   public int spr_u2528__u21C7_/* $VF was: spr┨⇇ */() {
      int i = 0;
      return (i = 0 | 32)
         | ((this.spr_u2022__u250D_/* $VF was: spr•┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2156__u00AE_/* $VF was: spr⅖® */() & 2) != 0 ? 64 : 0)
         | ((this.spr_u2022__u250D_/* $VF was: spr•┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u2156__u00AE_/* $VF was: spr⅖® */() & 1) != 0 ? 262144 : 0);
   }

   public void spr_u253A__u2510_/* $VF was: spr┺┐ */(int i, int j, spryjn spryjn) {
      this.spr_u2020_.spr_uFEFF__u2014__u250D_/* $VF was: spr﻿—┍ */(i, j);
      this.spr_u203C_.spr_u2507__u250D_/* $VF was: spr┇┍ */(i, j, spryjn);
   }

   public boolean spr_u2504__u2510_/* $VF was: spr┄┐ */() {
      return this.spr_u201D_;
   }

   public String spr_u215C__u250C_/* $VF was: spr⅜┌ */() {
      return this.spr_u2018_;
   }

   public int spr_u252F__u00AC_/* $VF was: spr┯¬ */() {
      int i = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u2525__u250D_/* $VF was: spr┥┍ */()
         ? this.spr_u2022__u250D_/* $VF was: spr•┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_uFEFF__u2014__u2524_/* $VF was: spr﻿—┤ */()
         : this.spr_u2022__u250D_/* $VF was: spr•┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u252F__u00AC_/* $VF was: spr┯¬ */();
      return this.spr_u2449__u250D_/* $VF was: spr⑉┍ */(i);
   }

   @sprtea
   public int spr_u2449__u250D_/* $VF was: spr⑉┍ */(int i) {
      return spr_u00AE__u250D_/* $VF was: spr®┍ */(i, this.spr_u2022__u250D_/* $VF was: spr•┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u224C__u2524_/* $VF was: spr≌┤ */());
   }

   public int spr_u258F__u00AC_/* $VF was: spr▏¬ */() {
      int i = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u2525__u250D_/* $VF was: spr┥┍ */()
         ? sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */(this.spr_u2022__u250D_/* $VF was: spr•┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u250E__u2524_/* $VF was: spr┎┤ */())
         : this.spr_u2022__u250D_/* $VF was: spr•┍ */().spr_u251E__u2510_/* $VF was: spr┞┐ */().spr_u258F__u00AC_/* $VF was: spr▏¬ */();
      return -this.spr_u2449__u250D_/* $VF was: spr⑉┍ */(i);
   }

   private java.lang.String spr_u2155__u250C_() {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprgdo recoveredValue3 = ((com.spire.presentation.packages.sprewn)(this)).spr_u2531__u00AC_();
      com.spire.presentation.packages.sprbzn recoveredValue4 = ((com.spire.presentation.packages.sprgdo)(recoveredValue3)).spr_u253E__u2508_();
      boolean recoveredValue5 = ((com.spire.presentation.packages.sprbzn)(recoveredValue4)).spr_u2511__u250D_();
      if ((recoveredValue5 ? 1 : 0) != 0) {
         java.lang.StringBuilder recoveredValue6 = ((java.lang.StringBuilder)(recoveredValue2)).append((char)((char)(47)));
         java.lang.String recoveredValue7 = this.spr_u2444__u2510_();
         java.lang.StringBuilder recoveredValue8 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue7));
         boolean recoveredValue9 = ((com.spire.presentation.packages.sprewn)(this)).spr_u222E__u2510_();
         if ((recoveredValue9 ? 1 : 0) == 0) {
            boolean recoveredValue10 = ((com.spire.presentation.packages.sprewn)(this)).spr_u222E__u2510_();
            if ((recoveredValue10 ? 1 : 0) == 0) {
               boolean recoveredValue11 = ((com.spire.presentation.packages.sprewn)(this)).spr_u2504__u2510_();
               if ((recoveredValue11 ? 1 : 0) == 0) {
                  java.lang.String recoveredValue12 = " ";
                  java.lang.String recoveredValue13 = "l\t\u007f";
                  java.lang.String recoveredValue14 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue13));
                  java.lang.StringBuilder recoveredValue15 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue12), (java.lang.String)(recoveredValue14));
                  java.lang.String recoveredValue16 = ((java.lang.StringBuilder)(recoveredValue15)).toString();
                  return (java.lang.String)(recoveredValue16);
               } else {
                  java.lang.String recoveredValue17 = "9\u0018a0y8v";
                  java.lang.String recoveredValue18 = com.spire.presentation.packages.sprogb.spr_u2156__u201C_((java.lang.String)(recoveredValue17));
                  java.lang.StringBuilder recoveredValue19 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue18));
                  java.lang.String recoveredValue20 = " ";
                  java.lang.String recoveredValue21 = "l\t\u007f";
                  java.lang.String recoveredValue22 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue21));
                  java.lang.StringBuilder recoveredValue23 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue20), (java.lang.String)(recoveredValue22));
                  java.lang.String recoveredValue24 = ((java.lang.StringBuilder)(recoveredValue23)).toString();
                  return (java.lang.String)(recoveredValue24);
               }
            } else {
               java.lang.String recoveredValue25 = "cy W+";
               java.lang.String recoveredValue26 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue25));
               java.lang.StringBuilder recoveredValue27 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue26));
               java.lang.String recoveredValue28 = " ";
               java.lang.String recoveredValue29 = "l\t\u007f";
               java.lang.String recoveredValue30 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue29));
               java.lang.StringBuilder recoveredValue31 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue28), (java.lang.String)(recoveredValue30));
               java.lang.String recoveredValue32 = ((java.lang.StringBuilder)(recoveredValue31)).toString();
               return (java.lang.String)(recoveredValue32);
            }
         } else {
            boolean recoveredValue33 = ((com.spire.presentation.packages.sprewn)(this)).spr_u2504__u2510_();
            if ((recoveredValue33 ? 1 : 0) == 0) {
               boolean recoveredValue34 = ((com.spire.presentation.packages.sprewn)(this)).spr_u222E__u2510_();
               if ((recoveredValue34 ? 1 : 0) == 0) {
                  boolean recoveredValue35 = ((com.spire.presentation.packages.sprewn)(this)).spr_u2504__u2510_();
                  if ((recoveredValue35 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue36 = " ";
                     java.lang.String recoveredValue37 = "l\t\u007f";
                     java.lang.String recoveredValue38 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue37));
                     java.lang.StringBuilder recoveredValue39 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue36), (java.lang.String)(recoveredValue38));
                     java.lang.String recoveredValue40 = ((java.lang.StringBuilder)(recoveredValue39)).toString();
                     return (java.lang.String)(recoveredValue40);
                  } else {
                     java.lang.String recoveredValue41 = "9\u0018a0y8v";
                     java.lang.String recoveredValue42 = com.spire.presentation.packages.sprogb.spr_u2156__u201C_((java.lang.String)(recoveredValue41));
                     java.lang.StringBuilder recoveredValue43 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue42));
                     java.lang.String recoveredValue44 = " ";
                     java.lang.String recoveredValue45 = "l\t\u007f";
                     java.lang.String recoveredValue46 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue45));
                     java.lang.StringBuilder recoveredValue47 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue44), (java.lang.String)(recoveredValue46));
                     java.lang.String recoveredValue48 = ((java.lang.StringBuilder)(recoveredValue47)).toString();
                     return (java.lang.String)(recoveredValue48);
                  }
               } else {
                  java.lang.String recoveredValue49 = "cy W+";
                  java.lang.String recoveredValue50 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue49));
                  java.lang.StringBuilder recoveredValue51 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue50));
                  java.lang.String recoveredValue52 = " ";
                  java.lang.String recoveredValue53 = "l\t\u007f";
                  java.lang.String recoveredValue54 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue53));
                  java.lang.StringBuilder recoveredValue55 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue52), (java.lang.String)(recoveredValue54));
                  java.lang.String recoveredValue56 = ((java.lang.StringBuilder)(recoveredValue55)).toString();
                  return (java.lang.String)(recoveredValue56);
               }
            } else {
               java.lang.String recoveredValue57 = "9\u0013z=q\u0018a0y8v";
               java.lang.String recoveredValue58 = com.spire.presentation.packages.sprogb.spr_u2156__u201C_((java.lang.String)(recoveredValue57));
               java.lang.StringBuilder recoveredValue59 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue58));
               java.lang.String recoveredValue60 = " ";
               java.lang.String recoveredValue61 = "l\t\u007f";
               java.lang.String recoveredValue62 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue61));
               java.lang.StringBuilder recoveredValue63 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue60), (java.lang.String)(recoveredValue62));
               java.lang.String recoveredValue64 = ((java.lang.StringBuilder)(recoveredValue63)).toString();
               return (java.lang.String)(recoveredValue64);
            }
         }
      } else {
         com.spire.presentation.packages.sprqvn recoveredValue65 = ((com.spire.presentation.packages.sprewn)(this)).spr_u2022__u250D_();
         boolean recoveredValue66 = ((com.spire.presentation.packages.sprqvn)(recoveredValue65)).spr_u2550__u2510_();
         if ((recoveredValue66 ? 1 : 0) == 0) {
            java.lang.StringBuilder recoveredValue67 = ((java.lang.StringBuilder)(recoveredValue2)).append((char)((char)(47)));
            java.lang.String recoveredValue68 = this.spr_u2444__u2510_();
            java.lang.StringBuilder recoveredValue69 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue68));
            boolean recoveredValue70 = ((com.spire.presentation.packages.sprewn)(this)).spr_u222E__u2510_();
            if ((recoveredValue70 ? 1 : 0) == 0) {
               boolean recoveredValue71 = ((com.spire.presentation.packages.sprewn)(this)).spr_u222E__u2510_();
               if ((recoveredValue71 ? 1 : 0) == 0) {
                  boolean recoveredValue72 = ((com.spire.presentation.packages.sprewn)(this)).spr_u2504__u2510_();
                  if ((recoveredValue72 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue73 = " ";
                     java.lang.String recoveredValue74 = "l\t\u007f";
                     java.lang.String recoveredValue75 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue74));
                     java.lang.StringBuilder recoveredValue76 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue73), (java.lang.String)(recoveredValue75));
                     java.lang.String recoveredValue77 = ((java.lang.StringBuilder)(recoveredValue76)).toString();
                     return (java.lang.String)(recoveredValue77);
                  } else {
                     java.lang.String recoveredValue78 = "9\u0018a0y8v";
                     java.lang.String recoveredValue79 = com.spire.presentation.packages.sprogb.spr_u2156__u201C_((java.lang.String)(recoveredValue78));
                     java.lang.StringBuilder recoveredValue80 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue79));
                     java.lang.String recoveredValue81 = " ";
                     java.lang.String recoveredValue82 = "l\t\u007f";
                     java.lang.String recoveredValue83 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue82));
                     java.lang.StringBuilder recoveredValue84 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue81), (java.lang.String)(recoveredValue83));
                     java.lang.String recoveredValue85 = ((java.lang.StringBuilder)(recoveredValue84)).toString();
                     return (java.lang.String)(recoveredValue85);
                  }
               } else {
                  java.lang.String recoveredValue86 = "cy W+";
                  java.lang.String recoveredValue87 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue86));
                  java.lang.StringBuilder recoveredValue88 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue87));
                  java.lang.String recoveredValue89 = " ";
                  java.lang.String recoveredValue90 = "l\t\u007f";
                  java.lang.String recoveredValue91 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue90));
                  java.lang.StringBuilder recoveredValue92 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue89), (java.lang.String)(recoveredValue91));
                  java.lang.String recoveredValue93 = ((java.lang.StringBuilder)(recoveredValue92)).toString();
                  return (java.lang.String)(recoveredValue93);
               }
            } else {
               boolean recoveredValue94 = ((com.spire.presentation.packages.sprewn)(this)).spr_u2504__u2510_();
               if ((recoveredValue94 ? 1 : 0) == 0) {
                  boolean recoveredValue95 = ((com.spire.presentation.packages.sprewn)(this)).spr_u222E__u2510_();
                  if ((recoveredValue95 ? 1 : 0) == 0) {
                     boolean recoveredValue96 = ((com.spire.presentation.packages.sprewn)(this)).spr_u2504__u2510_();
                     if ((recoveredValue96 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue97 = " ";
                        java.lang.String recoveredValue98 = "l\t\u007f";
                        java.lang.String recoveredValue99 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue98));
                        java.lang.StringBuilder recoveredValue100 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue97), (java.lang.String)(recoveredValue99));
                        java.lang.String recoveredValue101 = ((java.lang.StringBuilder)(recoveredValue100)).toString();
                        return (java.lang.String)(recoveredValue101);
                     } else {
                        java.lang.String recoveredValue102 = "9\u0018a0y8v";
                        java.lang.String recoveredValue103 = com.spire.presentation.packages.sprogb.spr_u2156__u201C_((java.lang.String)(recoveredValue102));
                        java.lang.StringBuilder recoveredValue104 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue103));
                        java.lang.String recoveredValue105 = " ";
                        java.lang.String recoveredValue106 = "l\t\u007f";
                        java.lang.String recoveredValue107 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue106));
                        java.lang.StringBuilder recoveredValue108 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue105), (java.lang.String)(recoveredValue107));
                        java.lang.String recoveredValue109 = ((java.lang.StringBuilder)(recoveredValue108)).toString();
                        return (java.lang.String)(recoveredValue109);
                     }
                  } else {
                     java.lang.String recoveredValue110 = "cy W+";
                     java.lang.String recoveredValue111 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue110));
                     java.lang.StringBuilder recoveredValue112 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue111));
                     java.lang.String recoveredValue113 = " ";
                     java.lang.String recoveredValue114 = "l\t\u007f";
                     java.lang.String recoveredValue115 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue114));
                     java.lang.StringBuilder recoveredValue116 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue113), (java.lang.String)(recoveredValue115));
                     java.lang.String recoveredValue117 = ((java.lang.StringBuilder)(recoveredValue116)).toString();
                     return (java.lang.String)(recoveredValue117);
                  }
               } else {
                  java.lang.String recoveredValue118 = "9\u0013z=q\u0018a0y8v";
                  java.lang.String recoveredValue119 = com.spire.presentation.packages.sprogb.spr_u2156__u201C_((java.lang.String)(recoveredValue118));
                  java.lang.StringBuilder recoveredValue120 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue119));
                  java.lang.String recoveredValue121 = " ";
                  java.lang.String recoveredValue122 = "l\t\u007f";
                  java.lang.String recoveredValue123 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue122));
                  java.lang.StringBuilder recoveredValue124 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue121), (java.lang.String)(recoveredValue123));
                  java.lang.String recoveredValue125 = ((java.lang.StringBuilder)(recoveredValue124)).toString();
                  return (java.lang.String)(recoveredValue125);
               }
            }
         } else {
            java.lang.String recoveredValue126 = ((com.spire.presentation.packages.sprewn)(this)).spr_u2026_;
            java.lang.StringBuilder recoveredValue127 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue126));
            java.lang.String recoveredValue128 = "+";
            java.lang.StringBuilder recoveredValue129 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue128));
            java.lang.String recoveredValue130 = this.spr_u2444__u2510_();
            java.lang.StringBuilder recoveredValue131 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue130));
            boolean recoveredValue132 = ((com.spire.presentation.packages.sprewn)(this)).spr_u222E__u2510_();
            if ((recoveredValue132 ? 1 : 0) == 0) {
               boolean recoveredValue133 = ((com.spire.presentation.packages.sprewn)(this)).spr_u222E__u2510_();
               if ((recoveredValue133 ? 1 : 0) == 0) {
                  boolean recoveredValue134 = ((com.spire.presentation.packages.sprewn)(this)).spr_u2504__u2510_();
                  if ((recoveredValue134 ? 1 : 0) == 0) {
                     java.lang.String recoveredValue135 = " ";
                     java.lang.String recoveredValue136 = "l\t\u007f";
                     java.lang.String recoveredValue137 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue136));
                     java.lang.StringBuilder recoveredValue138 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue135), (java.lang.String)(recoveredValue137));
                     java.lang.String recoveredValue139 = ((java.lang.StringBuilder)(recoveredValue138)).toString();
                     return (java.lang.String)(recoveredValue139);
                  } else {
                     java.lang.String recoveredValue140 = "9\u0018a0y8v";
                     java.lang.String recoveredValue141 = com.spire.presentation.packages.sprogb.spr_u2156__u201C_((java.lang.String)(recoveredValue140));
                     java.lang.StringBuilder recoveredValue142 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue141));
                     java.lang.String recoveredValue143 = " ";
                     java.lang.String recoveredValue144 = "l\t\u007f";
                     java.lang.String recoveredValue145 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue144));
                     java.lang.StringBuilder recoveredValue146 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue143), (java.lang.String)(recoveredValue145));
                     java.lang.String recoveredValue147 = ((java.lang.StringBuilder)(recoveredValue146)).toString();
                     return (java.lang.String)(recoveredValue147);
                  }
               } else {
                  java.lang.String recoveredValue148 = "cy W+";
                  java.lang.String recoveredValue149 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue148));
                  java.lang.StringBuilder recoveredValue150 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue149));
                  java.lang.String recoveredValue151 = " ";
                  java.lang.String recoveredValue152 = "l\t\u007f";
                  java.lang.String recoveredValue153 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue152));
                  java.lang.StringBuilder recoveredValue154 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue151), (java.lang.String)(recoveredValue153));
                  java.lang.String recoveredValue155 = ((java.lang.StringBuilder)(recoveredValue154)).toString();
                  return (java.lang.String)(recoveredValue155);
               }
            } else {
               boolean recoveredValue156 = ((com.spire.presentation.packages.sprewn)(this)).spr_u2504__u2510_();
               if ((recoveredValue156 ? 1 : 0) == 0) {
                  boolean recoveredValue157 = ((com.spire.presentation.packages.sprewn)(this)).spr_u222E__u2510_();
                  if ((recoveredValue157 ? 1 : 0) == 0) {
                     boolean recoveredValue158 = ((com.spire.presentation.packages.sprewn)(this)).spr_u2504__u2510_();
                     if ((recoveredValue158 ? 1 : 0) == 0) {
                        java.lang.String recoveredValue159 = " ";
                        java.lang.String recoveredValue160 = "l\t\u007f";
                        java.lang.String recoveredValue161 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue160));
                        java.lang.StringBuilder recoveredValue162 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue159), (java.lang.String)(recoveredValue161));
                        java.lang.String recoveredValue163 = ((java.lang.StringBuilder)(recoveredValue162)).toString();
                        return (java.lang.String)(recoveredValue163);
                     } else {
                        java.lang.String recoveredValue164 = "9\u0018a0y8v";
                        java.lang.String recoveredValue165 = com.spire.presentation.packages.sprogb.spr_u2156__u201C_((java.lang.String)(recoveredValue164));
                        java.lang.StringBuilder recoveredValue166 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue165));
                        java.lang.String recoveredValue167 = " ";
                        java.lang.String recoveredValue168 = "l\t\u007f";
                        java.lang.String recoveredValue169 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue168));
                        java.lang.StringBuilder recoveredValue170 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue167), (java.lang.String)(recoveredValue169));
                        java.lang.String recoveredValue171 = ((java.lang.StringBuilder)(recoveredValue170)).toString();
                        return (java.lang.String)(recoveredValue171);
                     }
                  } else {
                     java.lang.String recoveredValue172 = "cy W+";
                     java.lang.String recoveredValue173 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue172));
                     java.lang.StringBuilder recoveredValue174 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue173));
                     java.lang.String recoveredValue175 = " ";
                     java.lang.String recoveredValue176 = "l\t\u007f";
                     java.lang.String recoveredValue177 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue176));
                     java.lang.StringBuilder recoveredValue178 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue175), (java.lang.String)(recoveredValue177));
                     java.lang.String recoveredValue179 = ((java.lang.StringBuilder)(recoveredValue178)).toString();
                     return (java.lang.String)(recoveredValue179);
                  }
               } else {
                  java.lang.String recoveredValue180 = "9\u0013z=q\u0018a0y8v";
                  java.lang.String recoveredValue181 = com.spire.presentation.packages.sprogb.spr_u2156__u201C_((java.lang.String)(recoveredValue180));
                  java.lang.StringBuilder recoveredValue182 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue181));
                  java.lang.String recoveredValue183 = " ";
                  java.lang.String recoveredValue184 = "l\t\u007f";
                  java.lang.String recoveredValue185 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue184));
                  java.lang.StringBuilder recoveredValue186 = com.spire.presentation.packages.sprghha.spr_u2501__u21C7__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue183), (java.lang.String)(recoveredValue185));
                  java.lang.String recoveredValue187 = ((java.lang.StringBuilder)(recoveredValue186)).toString();
                  return (java.lang.String)(recoveredValue187);
               }
            }
         }
      }
   }

   private java.lang.String spr_u2444__u2510_() {
      com.spire.presentation.packages.sprqvn recoveredValue0 = ((com.spire.presentation.packages.sprewn)(this)).spr_u2022__u250D_();
      com.spire.presentation.packages.sprfzo recoveredValue1 = ((com.spire.presentation.packages.sprqvn)(recoveredValue0)).spr_u251E__u2510_();
      java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprfzo)(recoveredValue1)).spr_u215C__u251C_();
      java.lang.String recoveredValue3 = recoveredValue2;
      if (recoveredValue2 != null) {
         return (java.lang.String)(recoveredValue3);
      } else {
         com.spire.presentation.packages.sprqvn recoveredValue4 = ((com.spire.presentation.packages.sprewn)(this)).spr_u2022__u250D_();
         com.spire.presentation.packages.sprfzo recoveredValue5 = ((com.spire.presentation.packages.sprqvn)(recoveredValue4)).spr_u251E__u2510_();
         java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprfzo)(recoveredValue5)).spr_u3020__u251C_();
         java.lang.String recoveredValue7 = recoveredValue6;
         return (java.lang.String)(recoveredValue7);
      }
   }

   private java.lang.String spr_u00A7__u2510_() {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = "@\u007f\u0001\u000b\u000e2";
      java.lang.String recoveredValue4 = "S";
      java.lang.String recoveredValue5 = com.spire.presentation.packages.sprogb.spr_u2156__u201C_((java.lang.String)(recoveredValue4));
      java.lang.StringBuilder recoveredValue6 = com.spire.presentation.packages.sprghha.spr_u2018__u21C6__uFEFF__u2014_((java.lang.StringBuilder)(recoveredValue2), (java.lang.String)(recoveredValue5));
      java.lang.String recoveredValue7 = com.spire.presentation.packages.sprixl.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
      java.lang.Object[] recoveredValue8 = new java.lang.Object[1];
      int recoveredValue9 = ((com.spire.presentation.packages.sprewn)(this)).spr_u2539__u2018_();
      java.lang.Integer recoveredValue10 = java.lang.Integer.valueOf((int)(recoveredValue9));
      ((java.lang.Object[])(recoveredValue8))[0] = recoveredValue10;
      java.lang.String recoveredValue11 = com.spire.presentation.packages.sprraia.spr_u215C__u2031__uFEFF__u2014_((java.lang.String)(recoveredValue7), (java.lang.Object[])(recoveredValue8));
      java.lang.String recoveredValue12 = recoveredValue11;
      int recoveredValue13 = 17;
      int recoveredValue14 = 0;
      int recoveredValue15 = (int)(recoveredValue14);
      int recoveredValue16 = (int)(0);
      looprecoveredValue17: while (true) {
         int recoveredValue18 = ((java.lang.String)(recoveredValue12)).length();
         if (recoveredValue16 >= recoveredValue18) {
            java.lang.String recoveredValue19 = ((java.lang.StringBuilder)(recoveredValue2)).toString();
            return (java.lang.String)(recoveredValue19);
         } else {
            char recoveredValue20 = ((java.lang.String)(recoveredValue12)).charAt((int)(recoveredValue15));
            int recoveredValue21 = recoveredValue15 + (1);
            int recoveredValue22 = (recoveredValue20 + recoveredValue13);
            char recoveredValue23 = (char)(recoveredValue22);
            java.lang.StringBuilder recoveredValue24 = ((java.lang.StringBuilder)(recoveredValue2)).append((char)(recoveredValue23));
            int recoveredValue25 = (int)(recoveredValue21);
            int recoveredValue26 = (int)(recoveredValue21);
            recoveredValue15 = recoveredValue25;
            recoveredValue16 = recoveredValue26;
            continue looprecoveredValue17;
         }
      }
   }
}
