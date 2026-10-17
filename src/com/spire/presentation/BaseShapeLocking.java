package com.spire.presentation;

import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprjica;
import com.spire.presentation.packages.sprsuga;
import com.spire.presentation.packages.spruwga;
import com.spire.presentation.packages.sprvqz;
import com.spire.presentation.packages.sprwmca;
import com.spire.presentation.packages.sprxmaa;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class BaseShapeLocking extends PptObject {
   private static sprvqz spr_u2026_;
   private int spr_u203C_ = 0;
   private int spr_u201D_ = 65535;
   private ExtensionList spr_u2031_ = new ExtensionList();

   public void spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica sprjica, boolean i) {
      int j = 1 << sprjica.spr_u2540_/* $VF was: spr╀ */();
      BaseShapeLocking baseshapelocking1;
      if (i) {
         baseshapelocking1 = this;
         this.spr_u203C_ |= j;
      } else {
         baseshapelocking1 = this;
         this.spr_u203C_ &= ~(j & 65535);
      }

      if (baseshapelocking1 instanceof ShapeLocking
         && ((ShapeLocking)this).spr_u2031_ != null
         && ((ShapeLocking)this).spr_u2031_.getPlaceholder() != null
         && ((ShapeLocking)this).spr_u2031_.getPlaceholder().getType() == PlaceholderType.SLIDE_NUMBER
         && ((ShapeLocking)this).spr_u2031_.getSlide() instanceof sprwmca) {
         ((ShapeLocking)this).spr_u2031_.getSlide().getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u253D__u2154_/* $VF was: spr┽⅔ */().spr_u253C__u2156_/* $VF was: spr┼⅖ */();
      }
   }

   public static boolean spr_u215E__u2539_/* $VF was: spr⅞┹ */(int i, sprjica sprjica) {
      return (i & 65535 & 1 << sprjica.spr_u2540_/* $VF was: spr╀ */()) != 0;
   }

   public void spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      int a;
      if (((a = this.spr_u203C_ & 65535 & this.spr_u201D_ & 65535) & 65535) != 0 || !this.spr_u2031_.isEmpty()) {
         sprhfr ax = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
         byte b1 = 0;
         this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(ax);

         for (int axx = 0; b1 < sprjica.spr_uFE3B_.spr_u2540_/* $VF was: spr╀ */(); b1 = (byte)++axx) {
            if (spr_u215E__u2539_/* $VF was: spr⅞┹ */(a, sprjica.spr_u322C__u20DD__u2156_/* $VF was: spr㈬⃝⅖ */(axx))) {
               ax.spr_uFE3C__u253B_/* $VF was: spr︼┻ */(spr_u2026_.spr_u2534_/* $VF was: spr┴ */(axx), "1");
            }
         }
      }
   }

   public BaseShapeLocking() {
   }

   static {
      String[] astring = new String[14];
      boolean flag = true;
      astring[0] = "noGrp";
      astring[1] = "noSelect";
      astring[2] = "noRot";
      astring[3] = "noChangeAspect";
      astring[4] = "noMove";
      astring[5] = "noResize";
      astring[6] = "noEditPoints";
      astring[7] = "noAdjustHandles";
      astring[8] = "noChangeArrowheads";
      astring[9] = "noChangeShapeType";
      astring[10] = "noTextEdit";
      astring[11] = "noCrop";
      astring[12] = "noUngrp";
      astring[13] = "noDrilldown";
      spr_u2026_ = new sprvqz(astring);
   }

   public boolean spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica sprjica) {
      return (this.spr_u203C_ & 65535 & 1 << sprjica.spr_u2540_/* $VF was: spr╀ */()) != 0;
   }

   public static int spr_u2554__u2539_/* $VF was: spr╔┹ */(sprjica... asprjica) {
      int i = 0;
      sprjica[] a = asprjica;
      int j = asprjica.length;

      int ax;
      for (int l = ax = 0; l < j; l = ax) {
         sprjica sprjica = a[ax];
         byte b0 = sprjica.spr_u2540_/* $VF was: spr╀ */();
         ax++;
         i |= 1 << b0;
      }

      return i;
   }

   public void spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) {
      this.spr_u203C_ = 0;
      this.spr_u2031_.spr_u222D_/* $VF was: spr∭ */();
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1)) != null) {
         this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
         this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
         if ("".equals(sprhfrx.spr_u251B__u253B_/* $VF was: spr┛┻ */("noSelect"))) {
            sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("noSelect", "false");
         }

         Iterator iterator = sprhfrx.spr_u2042_/* $VF was: spr⁂ */().iterator();

         label54:
         while (true) {
            for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
               sprsuga ax;
               if ((ax = (sprsuga)iterator.next()).spr_u25A0__u250E_/* $VF was: spr■┎ */().length() != 0) {
                  continue label54;
               }

               if (spr_u2026_.spr_u2440__u2516_/* $VF was: spr⑀┖ */(ax.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  if ("true".equals(ax.spr_u2540_/* $VF was: spr╀ */()) || "false".equals(ax.spr_u2540_/* $VF was: spr╀ */()) || "1".equals(ax.spr_u2540_/* $VF was: spr╀ */())) {
                     boolean i = spruwga.spr_u250E__u3020_/* $VF was: spr┎〠 */(ax.spr_u2540_/* $VF was: spr╀ */());
                     sprjica sprjica = com.spire.presentation.packages.sprjica.spr_u322C__u20DD__u2156_/* $VF was: spr㈬⃝⅖ */(spr_u2026_.spr_u251A_/* $VF was: spr┚ */(ax.spr_u25A7__u253B_/* $VF was: spr▧┻ */()));
                     this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica, i);
                     if (!spr_u215E__u2539_/* $VF was: spr⅞┹ */(this.spr_u201D_, sprjica)) {
                        try {
                           throw new DocumentReadException(sprxmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u0011_\u001cS\u0014\u0016\u0004YPD\u0015W\u0014\u0018"));
                        } catch (DocumentReadException documentreadexception) {
                           documentreadexception.printStackTrace();
                        }
                     }
                  }
                  continue label54;
               }
            }

            return;
         }
      }
   }

   public boolean spr_u253F__u2539_/* $VF was: spr┿┹ */() {
      return this.spr_u203C_ != 0;
   }

   public BaseShapeLocking(int i) {
      this.spr_u201D_ = i;
   }
}
