package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprcir extends sprbgr implements sproq {
   private sprwvn spr_u2026_ = new sprwvn();
   public sprats spr_u203C_;
   public int spr_u201D_;
   private static sprvqz spr_u2031_;

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2026_.size();
   }

   @Override
   public void spr_u25A9__u253B_/* $VF was: spr▩┻ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u25CD__u253B_/* $VF was: spr◍┻ */(spr_u2031_, "type", "", this.spr_u203C_.spr_u2540_/* $VF was: spr╀ */());
      sprhfr.spr_u2593__u253A_/* $VF was: spr▓┺ */("rev", "", this.spr_u201D_, 0);
      Iterator a;
      Iterator iterator1 = a = this.iterator();

      while (iterator1.hasNext()) {
         sprhlr sprhlr = (sprhlr)a.next();
         sprhfr ax = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("param", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
         iterator1 = a;
         sprhlr.spr_u203B__u253A_/* $VF was: spr※┺ */(ax);
      }
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) {
      this.spr_u203C_ = sprats.spr_u2247__u2555_/* $VF was: spr≇╕ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, "type", "", 0));
      this.spr_u201D_ = sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("rev", "", 0);
      sprhfr[] a = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */("param", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      this.spr_u2026_.clear();
      if (a.length != 0) {
         sprhfr[] ax = a;
         int i = a.length;

         int axx;
         for (int k = axx = 0; k < i; k = axx) {
            sprhfr sprhfrx = ax[axx];
            axx++;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2026_, new sprhlr(sprhfrx));
         }
      }
   }

   public int spr_u253D__u253C_/* $VF was: spr┽┼ */(sprhlr sprhlr) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2026_, sprhlr);
   }

   public sprwvn spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2026_;
   }

   static {
      String[] astring = new String[10];
      boolean flag = true;
      astring[0] = spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0012?\r=\u000e;\t7");
      astring[1] = sprdgha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001A\f@");
      astring[2] = spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u00041\u00117");
      astring[3] = sprdgha.spr_u2156__u201C_/* $VF was: spr⅖“ */("F\u000bK\u0010m\nG\u000eJ");
      astring[4] = spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015;\u0018 /=\u0012&");
      astring[5] = "lin";
      astring[6] = sprdgha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012W\u0010O");
      astring[7] = spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u00133\u00167");
      astring[8] = "sp";
      astring[9] = "tx";
      spr_u2031_ = new sprvqz(astring);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2026_.iterator();
   }

   public sprhlr spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprhlr)this.spr_u2026_.get(i);
   }
}
