package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprhzn extends sprtsn {
   public sprhzn spr_u2519__u250E_/* $VF was: spr┙┎ */(byte[] abyte, String s) {
      if (abyte == null) {
         return this;
      }

      this.spr_u2031__u250E_/* $VF was: spr‱┎ */(abyte, s);
      return this;
   }

   public sprhzn(String s, sprtsn sprtsn) {
      super(s, sprtsn);
   }

   public String spr_u25A1__u2511_/* $VF was: spr□┑ */(byte[] abyte) {
      Iterator iterator = this.spr_u2512__u250C_/* $VF was: spr┒┌ */().iterator();

      sprueka sprueka;
      label23:
      while (true) {
         for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
            if (((byte[])(sprueka = (sprueka)iterator.next()).spr_u2540_/* $VF was: spr╀ */()).length == abyte.length) {
               if (spraco.spr_uFE3C__u2511_/* $VF was: spr︼┑ */((byte[])sprueka.spr_u2540_/* $VF was: spr╀ */(), abyte)) {
                  break label23;
               }
               continue label23;
            }
         }

         return "";
      }

      return sprraia.spr_u224C__u201D_/* $VF was: spr≌” */((String)sprueka.spr_u2447_/* $VF was: spr⑇ */(), '/')[sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(
            (String)sprueka.spr_u2447_/* $VF was: spr⑇ */(), '/'
         ).length
         - 1];
   }
}
