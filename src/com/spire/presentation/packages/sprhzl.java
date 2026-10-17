package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Vector;

public class sprhzl extends sprqqe {
   public static final sprlem spr_u2022_ = sprdl.spr_uFE3C_;
   public static final sprlem spr_u00AE_ = new sprlem("1.3.14.3.2.7");
   public static final sprlem spr_u00A9_ = sprwr.spr_u232D_;
   public static final sprlem spr_u2019_ = new sprlem("1.3.6.1.4.1.188.7.1.1.2");
   public static final sprlem spr_u00B6_ = new sprlem("1.2.840.113533.7.66.10");
   public static final sprlem spr_u201C_ = sprdl.spr_u3020_;
   public static final sprlem spr_u2018_ = sprdl.spr_u251D_;
   public static final sprlem spr_u2020_ = sprwr.spr_u2503_;
   public static final sprlem spr_u2026_ = sprwr.spr_uFE3C_;
   public static final sprlem spr_u203C_ = sprdl.spr_u252F_;
   private sprszm spr_u201D_;
   public static final sprlem spr_u2031_ = sprdl.spr_u251F_;

   public static sprhzl spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprhzl) {
         return (sprhzl)object;
      } else if (object instanceof sprszm) {
         return new sprhzl((sprszm)object);
      } else if (object instanceof spruem) {
         return new sprhzl((sprszm)((spruem)object).spr_u251B__u21C6_/* $VF was: spr┛⇆ */().spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprksf.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0015/\u0015+\f*[+\u0019.\u001e'\u000fd\u0012*[\"\u001a'\u000f+\t=Ad"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public sprhzl(sprszm sprszm) {
      this.spr_u201D_ = sprszm;
   }

   public Vector spr_u2584__u2500_/* $VF was: spr▄─ */(sprlem sprlem) {
      Enumeration enumeration = this.spr_u201D_.spr_u2532__u222B_/* $VF was: spr┲∫ */();
      Vector vector = new Vector();
      if (sprlem == null) {
         Enumeration enumeration1 = enumeration;

         while (enumeration1.hasMoreElements()) {
            enumeration1 = enumeration;
            sprrhm sprrhm = com.spire.presentation.packages.sprrhm.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement());
            vector.addElement(sprrhm);
         }
      } else {
         while (enumeration.hasMoreElements()) {
            sprrhm sprrhmx = sprrhm.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement());
            if (sprlem.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprrhmx.spr_u2553__u21C7_/* $VF was: spr╓⇇ */())) {
               vector.addElement(sprrhmx);
            }
         }
      }

      return vector;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_;
   }
}
