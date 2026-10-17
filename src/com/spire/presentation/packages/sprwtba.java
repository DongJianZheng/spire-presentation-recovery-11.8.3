package com.spire.presentation.packages;

import com.spire.presentation.TextAlignmentType;
import java.lang.reflect.InvocationTargetException;

public class sprwtba {
   public int spr_u2019_;
   public boolean spr_u00B6_;
   public String spr_u201C_ = null;
   public boolean spr_u2018_;
   public TextAlignmentType spr_u2020_;
   public String spr_u2026_;
   public int spr_u203C_;
   public TextAlignmentType spr_u201D_;
   public String spr_u2031_ = null;

   public sprwtba() {
      this.spr_u203C_ = 0;
      this.spr_u2018_ = false;
      this.spr_u2019_ = 0;
      this.spr_u00B6_ = false;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 3 << 2 ^ 3;
      int l1 = (2 ^ 5) << 4 ^ 1;
      int i2 = (2 ^ 5) << 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("alignment", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (!this.spr_u201C_.equals("") && !this.spr_u201C_.equals(sprqzo.spr_u2156__u201C_/* $VF was: spr⅖“ */(",5%591'"))) {
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("horizontal", this.spr_u201C_);
      }

      if (!this.spr_u2031_.equals("") && !this.spr_u2031_.equals("bottom")) {
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("vertical", this.spr_u2031_);
      }

      if (this.spr_u203C_ > 0) {
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("textRotation", String.valueOf(this.spr_u203C_));
      }

      if (this.spr_u2018_) {
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("wrapText", "1");
      }

      if (this.spr_u2019_ > 0) {
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("indent", String.valueOf(this.spr_u2019_));
      }

      if (this.spr_u00B6_) {
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("shrinkToFit", "1");
      }

      if (!this.spr_u2026_.equals("")) {
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("readingOrder", this.spr_u2026_);
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u201C_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("horizontal");
      this.spr_u2031_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("vertical");
      this.spr_u203C_ = sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("textRotation", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 0);
      this.spr_u2018_ = "true".equals(sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("wrapText").toLowerCase())
         || "1".equals(sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("wrapText").toLowerCase());
      this.spr_u2019_ = sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("indent", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 0);
      this.spr_u00B6_ = "1".equals(sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("shrinkToFit"));
      this.spr_u2026_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("readingOrder");
   }
}
