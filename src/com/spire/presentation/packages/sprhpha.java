package com.spire.presentation.packages;

public class sprhpha extends sprfcga {
   public boolean spr_u201D_ = false;
   public sprdtga spr_u2031_;

   public sprhpha(sprdtga sprdtga, sprowa sprowa) {
      if (sprowa != null) {
         sprdtga = sprowa.spr_u2580__u2018_/* $VF was: spr▀‘ */(sprdtga.toString());
         this.spr_u201D_ = true;
      }

      this.spr_u2031_ = sprdtga;
   }

   @Override
   public String toString() {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("U");
      astring[1] = this.spr_u2031_.toString();
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   @Override
   public boolean spr_u21A1__u2023_/* $VF was: spr↡‣ */() {
      return false;
   }

   @Override
   public Object spr_u251D__u203B__uFEFF__u2014_/* $VF was: spr┝※﻿— */(sprnaha sprnaha) {
      sprtva sprtva = null;
      sprdsa sprdsa;
      sprwrga sprwrga = (sprdsa = sprnaha.spr_u2440__u2030__uFEFF__u2014_/* $VF was: spr⑀‰﻿— */()) instanceof sprwrga ? (sprwrga)sprdsa : null;
      if (sprwrga != null) {
         if ((
               this.spr_u201D_
                  ? (sprtva = sprwrga.spr_u2586__u203B__uFEFF__u2014_/* $VF was: spr▆※﻿— */(this.spr_u2031_))
                  : (
                     sprtva = sprwrga.spr_u2586__u203B__uFEFF__u2014_/* $VF was: spr▆※﻿— */(new sprdtga(this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), this.spr_u2031_.spr_u257B__u2513_/* $VF was: spr╻┓ */()))
                  )
            )
            == null) {
            String[] astring = new String[3];
            boolean flag = true;
            astring[0] = sprwys.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007c\u0003k\u0010`\u001dgQ");
            astring[1] = this.spr_u2031_.toString();
            astring[2] = sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("G6\b,G>\b-\t<");
            throw new sprmxga(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
         } else {
            Object object;
            sprxxga sprxxga = (object = sprtva.spr_u2536__u2019_/* $VF was: spr┶’ */(sprwrga)) instanceof sprxxga ? (sprxxga)object : null;
            if (sprxxga != null) {
               return sprxxga instanceof sprnaha ? sprxxga : new sprvwga(sprxxga, sprnaha.spr_u2440__u2030__uFEFF__u2014_/* $VF was: spr⑀‰﻿— */());
            } else {
               return object;
            }
         }
      } else {
         String s = sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "?\u000b+\fG;\b6\u0013=\u001f,G1\u0014x\u0015=\u0016-\u000e*\u0002<G,\bx\u0015=\u00147\u000b.\u0002x\u00119\u00151\u0006:\u000b=Ix$-\u0015*\u00026\u0013x\t9\n=\u0014(\u0006;\u0002x\n9\t9\u0000=\u0015x\u000e6G;\u0012*\u0015=\t,G6\b<\u0002u\u0014=\u0013x@#W%@x\u000e+G\u007f\u001ci\u001a\u007f"
         );
         Object[] aobject = new Object[2];
         boolean flag1 = true;
         aobject[0] = sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(sprnaha);
         aobject[1] = sprnaha.spr_u2440__u2030__uFEFF__u2014_/* $VF was: spr⑀‰﻿— */() != null ? sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(sprnaha.spr_u2440__u2030__uFEFF__u2014_/* $VF was: spr⑀‰﻿— */()) : null;
         throw new sprmxga(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   @Override
   public int spr_u246B__u2018_/* $VF was: spr⑫‘ */() {
      return 5;
   }

   @Override
   public int spr_u257B__u203C__uFEFF__u2014_/* $VF was: spr╻‼﻿— */(sprnaha sprnaha) {
      return 5;
   }
}
