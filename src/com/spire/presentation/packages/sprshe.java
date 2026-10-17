package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Vector;

public class sprshe extends sprkra {
   public static final sprtzd spr_u201C_ = sprm.spr_u251A_;
   public static final sprtzd spr_u2018_ = sprm.spr_u2519_;
   public static final sprtzd spr_u2020_ = sprm.spr_u2019_;
   public static final sprtzd spr_u2026_ = sprm.spr_u2013_;
   private sprbne spr_u203C_;
   public static final sprtzd spr_u201D_ = new sprtzd("1.3.14.3.2.7");
   public static final sprtzd spr_u2031_ = sprm.spr_u246B_;

   public Vector spr_u2512__u21C6_/* $VF was: spr┒⇆ */(sprtzd sprtzd) {
      Enumeration enumeration = this.spr_u203C_.spr_u2532__u222B_/* $VF was: spr┲∫ */();
      Vector vector = new Vector();
      if (sprtzd == null) {
         Enumeration enumeration1 = enumeration;

         while (enumeration1.hasMoreElements()) {
            enumeration1 = enumeration;
            sprtge sprtge = com.spire.presentation.packages.sprtge.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement());
            vector.addElement(sprtge);
         }
      } else {
         while (enumeration.hasMoreElements()) {
            sprtge sprtgex = sprtge.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement());
            if (sprtzd.equals(sprtgex.spr_u2553__u21C7_/* $VF was: spr╓⇇ */())) {
               vector.addElement(sprtgex);
            }
         }
      }

      return vector;
   }

   public static sprshe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprshe) {
         return (sprshe)object;
      } else if (object instanceof sprbne) {
         return new sprshe((sprbne)object);
      } else if (object instanceof sprche) {
         return new sprshe((sprbne)((sprche)object).spr_u251B__u21C6_/* $VF was: spr┛⇆ */().spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0, sprjze.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fM\u0012M\u0016T\u0017\u0003\u0016A\u0013F\u001aWYJ\u0017\u0003\u001fB\u001aW\u0016Q\u0000\u0019Y")
               )
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public sprshe(sprbne sprbne) {
      this.spr_u203C_ = sprbne;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u203C_;
   }
}
