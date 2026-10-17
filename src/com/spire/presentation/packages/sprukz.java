package com.spire.presentation.packages;

import com.spire.presentation.ClickHyperlink;
import java.lang.reflect.InvocationTargetException;

public final class sprukz {
   private sprvfz spr_u00B6_;
   public String spr_u201C_;
   public String spr_u2018_ = null;
   public ClickHyperlink spr_u2020_;
   public long spr_u2026_;
   public String spr_u203C_ = null;
   public boolean spr_u201D_ = false;
   public ClickHyperlink spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3 ^ 5;
      int l1 = (3 ^ 5) << 3 ^ 3 ^ 5;
      int i2 = 5 << 4 ^ 2 << 1;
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

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr, "hlinkClick", a);
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr, "hlinkHover", a);
      }

      if (this.spr_u00B6_ != null) {
         this.spr_u00B6_.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr);
      }

      sprhfr.spr_u257C__u253A_/* $VF was: spr╼┺ */("id", "", this.spr_u2026_ & 4294967295L);
      sprhfr.spr_u250F__u253B_/* $VF was: spr┏┻ */("name", "", this.spr_u201C_);
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("descr", "", this.spr_u2018_, null);
      if (!"".equals(this.spr_u203C_)) {
         sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("title", "", this.spr_u203C_, null);
      }

      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("hidden", "", this.spr_u201D_, false);
   }

   public sprukz(sprhfr sprhfr) {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("hlinkClick", s)) != null) {
         this.spr_u2020_ = new ClickHyperlink(sprhfrx);
      }

      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("hlinkHover", s)) != null) {
         this.spr_u2031_ = new ClickHyperlink(sprhfrx);
      }

      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", s)) != null) {
         this.spr_u00B6_ = new sprvfz(sprhfrx);
      }

      this.spr_u2026_ = sprhfr.spr_u252D__u253B_/* $VF was: spr┭┻ */("id", "", 0L);
      this.spr_u201C_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("name", "", null);
      this.spr_u2018_ = sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */("descr", "");
      this.spr_u203C_ = sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */("title", "");
      if (this.spr_u2018_ != null && this.spr_u2018_.length() == 0) {
         this.spr_u2018_ = null;
      }

      this.spr_u201D_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("hidden", "", false);
   }

   public sprukz(long i, String s) {
      this.spr_u2026_ = i;
      this.spr_u201C_ = s;
   }
}
