package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import com.spire.presentation.Shape;
import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.drawing.timeline.TimeNodes;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprbyq {
   public TimeNodes spr_u2026_ = new TimeNodes(null);
   private static final String spr_u203C_ = "timing";
   public sprhfr spr_u201D_;
   public ExtensionList spr_u2031_ = new ExtensionList();

   public void spr_u201D__u253A_/* $VF was: spr”┺ */(sprwvn sprwvn) {
      try {
         spralq spralq = new spralq(sprwvn.size());
         Iterator a;
         Iterator iterator1 = a = sprwvn.iterator();

         while (iterator1.hasNext()) {
            Shape ax = (Shape)a.next();
            iterator1 = a;
            spralq.put(Long.toString(ax.spr_u2120__u253E_/* $VF was: spr℠┾ */()), ax);
         }

         this.spr_u2026_.spr_u2042__u253A_/* $VF was: spr⁂┺ */(spralq.spr_u2530__u252F_/* $VF was: spr┰┯ */(spralq));
      } catch (Exception exception) {
         spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
      }
   }

   public TimeNodes spr_u253D__u2539_/* $VF was: spr┽┹ */() {
      return this.spr_u2026_;
   }

   public sprbyq(sprhfr sprhfr) throws InvocationTargetException, DocumentReadException, InstantiationException, IllegalAccessException {
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) throws IllegalAccessException, DocumentReadException, InstantiationException, InvocationTargetException {
      String s = "http://schemas.openxmlformats.org/presentationml/2006/main";
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("timing", s)) == null) {
         sprhfr[] asprhfr = sprhfr.spr_u2122__u253C_/* $VF was: spr™┼ */("AlternateContent", "http://schemas.openxmlformats.org/markup-compatibility/2006");

         int ax;
         for (int j = ax = 0; j < asprhfr.length; j = ++ax) {
            sprhfr axx;
            if ((axx = asprhfr[ax].spr_u2120__u253A_/* $VF was: spr℠┺ */("timing", s)) != null) {
               this.spr_u2026_.spr_u2587__u2539_/* $VF was: spr▇┹ */(axx, "tnLst", s);
               this.spr_u201D_ = axx.spr_u2120__u253A_/* $VF was: spr℠┺ */("bldLst", s);
               this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(axx);
            }
         }
      } else {
         this.spr_u2026_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfrx, "tnLst", s);
         this.spr_u201D_ = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("bldLst", s);
         this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
      }
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String s = "http://schemas.openxmlformats.org/presentationml/2006/main";
      if (this.spr_u2026_.getCount() != 0 || this.spr_u201D_ != null || !this.spr_u2031_.isEmpty()) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("timing", s);
         this.spr_u2026_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx, "tnLst", s);
         if (this.spr_u201D_ != null && this.spr_u201D_.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0) {
            sprhfrx.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201D_);
         }

         this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
      }
   }

   public sprbyq() {
   }
}
