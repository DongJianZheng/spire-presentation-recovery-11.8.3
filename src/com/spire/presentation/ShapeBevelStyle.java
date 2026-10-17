package com.spire.presentation;

import com.spire.presentation.drawing.BevelPresetType;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprvqz;
import java.lang.reflect.InvocationTargetException;

public class ShapeBevelStyle {
   public BevelPresetType spr_u2020_;
   public double spr_u2026_ = 6.0;
   public double spr_u203C_ = 6.0;
   private boolean spr_u201D_;
   private static sprvqz spr_u2031_;

   public double getHeight() {
      return this.spr_u203C_;
   }

   public BevelPresetType getPresetType() {
      return this.spr_u2020_;
   }

   public double getWidth() {
      return this.spr_u2026_;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      if (this.spr_u2020_ != BevelPresetType.NONE && sprhfr != null) {
         String s = this.spr_u201D_ ? "bevelT" : "bevelB";
         sprhfr sprhfrx = null;

         label27: {
            try {
               sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, "http://schemas.openxmlformats.org/drawingml/2006/main");
            } catch (IllegalAccessException illegalaccessexception) {
               sprhfrx = sprhfrx;
               illegalaccessexception.printStackTrace();
               break label27;
            } catch (InvocationTargetException invocationtargetexception) {
               sprhfrx = sprhfrx;
               invocationtargetexception.printStackTrace();
               break label27;
            } catch (InstantiationException instantiationexception) {
               sprhfrx = sprhfrx;
               instantiationexception.printStackTrace();
               break label27;
            }

            sprhfrx = sprhfrx;
         }

         sprhfrx.spr_u2550__u253B_/* $VF was: spr═┻ */("w", "", this.spr_u2026_, 6.0);
         sprhfrx.spr_u2550__u253B_/* $VF was: spr═┻ */("h", "", this.spr_u203C_, 6.0);
         sprhfrx.spr_u25CD__u253B_/* $VF was: spr◍┻ */(spr_u2031_, "prst", "", this.spr_u2020_.getValue());
      }
   }

   public void setWidth(double d0) {
      this.spr_u2026_ = d0;
   }

   static {
      String[] astring = new String[12];
      boolean flag = true;
      astring[0] = "angle";
      astring[1] = "artDeco";
      astring[2] = "circle";
      astring[3] = "convex";
      astring[4] = "coolSlant";
      astring[5] = "cross";
      astring[6] = "divot";
      astring[7] = "hardEdge";
      astring[8] = "relaxedInset";
      astring[9] = "riblet";
      astring[10] = "slope";
      astring[11] = "softRound";
      spr_u2031_ = new sprvqz(astring);
   }

   public void setPresetType(BevelPresetType bevelpresettype) {
      this.spr_u2020_ = bevelpresettype;
   }

   public ShapeBevelStyle(boolean i) {
      this.spr_u2020_ = BevelPresetType.NONE;
      this.spr_u201D_ = (boolean)i;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      if (sprhfr != null) {
         String s = this.spr_u201D_ ? "bevelT" : "bevelB";
         sprhfr sprhfrx;
         if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
            this.spr_u2026_ = sprhfrx.spr_u2023__u253B_/* $VF was: spr‣┻ */("w", "", 6.0);
            this.spr_u203C_ = sprhfrx.spr_u2023__u253B_/* $VF was: spr‣┻ */("h", "", 6.0);
            this.spr_u2020_ = BevelPresetType.getBevelPresetTypeFromValue(sprhfrx.spr_u2102__u253B_/* $VF was: sprℂ┻ */(spr_u2031_, "prst", "", "circle"));
         }
      }
   }

   public void setHeight(double d0) {
      this.spr_u203C_ = d0;
   }
}
