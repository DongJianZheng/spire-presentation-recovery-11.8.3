package com.spire.presentation.packages;

public class sprkeba {
   private String spr_u201C_;
   private sprziba spr_u2018_;
   private sprgtja spr_u2020_;
   private sprgvja spr_u2026_;
   private long spr_u203C_;
   private String spr_u201D_;
   private sprccba spr_u2031_;

   public void spr_u250F__u2589_/* $VF was: spr┏▉ */(long i) {
      this.spr_u203C_ = i;
   }

   public sprkeba(sprccba sprccba, sprziba sprziba, String s, String s1, sprgtja sprgtja, sprgvja sprgvja) {
      this(sprccba, sprziba, s, s1, sprziba.spr_u250F__u322C__u20DD_/* $VF was: spr┏㈬⃝ */(), sprgtja, sprgvja);
   }

   public String spr_u257C__u2578_/* $VF was: spr╼╸ */() {
      return this.spr_u201C_;
   }

   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) {
      this.spr_u201D_ = s;
   }

   public void spr_u2339__u322F__u20E0_/* $VF was: spr⌹㈯⃠ */(sprgvja sprgvja) {
      this.spr_u2026_ = sprgvja;
   }

   public long spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u252E__u322C__u20DD_(com.spire.presentation.packages.sprziba arg0) {
      com.spire.presentation.packages.sprziba recoveredValue0 = ((com.spire.presentation.packages.sprkeba)(this)).spr_u2018_;
      if (!(((java.lang.Object)(recoveredValue0)) != ((java.lang.Object)(arg0)))) {
         return;
      }
      com.spire.presentation.packages.sprccba recoveredValue1 = ((com.spire.presentation.packages.sprkeba)(this)).spr_u2031_;
      com.spire.presentation.packages.sprrraa recoveredValue2 = ((com.spire.presentation.packages.sprvzaa)(recoveredValue1)).spr_u201D_;
      com.spire.presentation.packages.sprziba recoveredValue3 = ((com.spire.presentation.packages.sprkeba)(this)).spr_u2018_;
      com.spire.presentation.packages.sprrraa recoveredValue4 = ((com.spire.presentation.packages.sprziba)(recoveredValue3)).spr_u2157__u2539_();
      if (!(((java.lang.Object)(recoveredValue2)) == ((java.lang.Object)(recoveredValue4)))) {
         java.lang.IllegalArgumentException recoveredValue8 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxlh.spr_u2156__u201C_((java.lang.String)(("#\u0005\u0001\n\u0002\u001e\u0002\u0002\u0004\tG\u001c\u0015\t\u0014\t\t\u0018\u0006\u0018\u000e\u0003\t\u001fI"))))));
         throw recoveredValue8;
      }
      ((com.spire.presentation.packages.sprkeba)(this)).spr_u2018_ = arg0;
      com.spire.presentation.packages.sprziba recoveredValue9 = ((com.spire.presentation.packages.sprkeba)(this)).spr_u2018_;
      long recoveredValue10 = ((com.spire.presentation.packages.sprziba)(recoveredValue9)).spr_u250F__u322C__u20DD_();
      ((com.spire.presentation.packages.sprkeba)(this)).spr_u203C_ = recoveredValue10;
      return;
   }

   public void spr_u2159__u322C__u20DD_/* $VF was: spr⅙㈬⃝ */(sprccba sprccba) {
      this.spr_u2031_ = sprccba;
   }

   public sprkeba(sprccba sprccba, sprziba sprziba, String s, String s1, long i, sprgtja sprgtja, sprgvja sprgvja) {
      this.spr_u2031_ = sprccba;
      this.spr_u2018_ = sprziba;
      this.spr_u201C_ = s;
      this.spr_u201D_ = s1;
      this.spr_u203C_ = i;
      this.spr_u2020_ = sprgtja;
      this.spr_u2026_ = sprgvja;
   }

   public sprziba spr_u2555__u2509_/* $VF was: spr╕┉ */() {
      return this.spr_u2018_;
   }

   public String spr_u2523__u00AC_/* $VF was: spr┣¬ */() {
      return this.spr_u201D_;
   }

   public sprccba spr_u251D__u00AE_/* $VF was: spr┝® */() {
      return this.spr_u2031_;
   }

   public void spr_u3004__u2578_/* $VF was: spr〄╸ */(String s) {
      this.spr_u201C_ = s;
   }

   public sprgtja spr_u252A__u322F__u20E0_/* $VF was: spr┪㈯⃠ */() {
      return this.spr_u2020_;
   }

   public void spr_uFE34__u322F__u20E0_/* $VF was: spr︴㈯⃠ */(sprgtja sprgtja) {
      this.spr_u2020_ = sprgtja;
   }

   public sprgvja spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u2026_;
   }
}
