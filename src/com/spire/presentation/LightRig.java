package com.spire.presentation;

import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprvqz;
import java.lang.reflect.InvocationTargetException;

public class LightRig {
   private static sprvqz spr_u2020_;
   public float[] spr_u2026_;
   private static sprvqz spr_u203C_;
   public PresetLightRigType spr_u201D_;
   public LightingDirectionType spr_u2031_ = LightingDirectionType.NONE;

   public PresetLightRigType getPresetType() {
      return this.spr_u201D_;
   }

   public void setPresetType(PresetLightRigType presetlightrigtype) {
      this.spr_u201D_ = presetlightrigtype;
   }

   static {
      String[] astring = new String[27];
      boolean flag = true;
      astring[0] = "balanced";
      astring[1] = "brightRoom";
      astring[2] = "chilly";
      astring[3] = "contrasting";
      astring[4] = "flat";
      astring[5] = "flood";
      astring[6] = "freezing";
      astring[7] = "glow";
      astring[8] = "harsh";
      astring[9] = "legacyFlat1";
      astring[10] = "legacyFlat2";
      astring[11] = "legacyFlat3";
      astring[12] = "legacyFlat4";
      astring[13] = "legacyHarsh1";
      astring[14] = "legacyHarsh2";
      astring[15] = "legacyHarsh3";
      astring[16] = "legacyHarsh4";
      astring[17] = "legacyNormal1";
      astring[18] = "legacyNormal2";
      astring[19] = "legacyNormal3";
      astring[20] = "legacyNormal4";
      astring[21] = "morning";
      astring[22] = "soft";
      astring[23] = "sunrise";
      astring[24] = "sunset";
      astring[25] = "threePt";
      astring[26] = "twoPt";
      spr_u2020_ = new sprvqz(astring);
      astring = new String[8];
      flag = true;
      astring[0] = "tl";
      astring[1] = "t";
      astring[2] = "tr";
      astring[3] = "r";
      astring[4] = "br";
      astring[5] = "b";
      astring[6] = "bl";
      astring[7] = "l";
      spr_u203C_ = new sprvqz(astring);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      if (sprhfr != null) {
         sprhfr sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("lightRig", "http://schemas.openxmlformats.org/drawingml/2006/main");
         this.spr_u2031_ = LightingDirectionType.getLightingDirectionTypeFromValue(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u203C_, "dir", "", 0));
         this.spr_u201D_ = PresetLightRigType.getPresetLightRigTypeFromValue(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2020_, "rig", "", 0));
         sprhfr ax;
         if ((ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("rot", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
            this.spr_u2026_[0] = ax.spr_u25A4__u253A_/* $VF was: spr▤┺ */("lat", "", 0.0F);
            this.spr_u2026_[1] = ax.spr_u25A4__u253A_/* $VF was: spr▤┺ */("lon", "", 0.0F);
            this.spr_u2026_[2] = ax.spr_u25A4__u253A_/* $VF was: spr▤┺ */("rev", "", 0.0F);
         }
      }
   }

   public LightingDirectionType getDirection() {
      return this.spr_u2031_;
   }

   public float[] getRotation() {
      return this.spr_u2026_;
   }

   public LightRig() {
      this.spr_u201D_ = PresetLightRigType.NONE;
      float[] afloat = new float[3];
      boolean flag = true;
      this.spr_u2026_ = afloat;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (sprhfr != null) {
         sprhfr sprhfrx;
         (sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("lightRig", "http://schemas.openxmlformats.org/drawingml/2006/main"))
            .spr_u25CD__u253B_/* $VF was: spr◍┻ */(
               spr_u203C_, "dir", "", this.spr_u2031_.getValue() == LightingDirectionType.NONE.getValue() ? LightingDirectionType.TOP.getValue() : this.spr_u2031_.getValue()
            );
         sprhfrx.spr_u25CD__u253B_/* $VF was: spr◍┻ */(
            spr_u2020_, "rig", "", this.spr_u201D_.getValue() == PresetLightRigType.NONE.getValue() ? PresetLightRigType.TWO_PT.getValue() : this.spr_u201D_.getValue()
         );
         if (this.spr_u2026_[0] != 0.0F || this.spr_u2026_[1] != 0.0F || this.spr_u2026_[2] != 0.0F) {
            sprhfr ax = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("rot", "http://schemas.openxmlformats.org/drawingml/2006/main");
            ax.spr_u250A__u253B_/* $VF was: spr┊┻ */("lat", "", this.spr_u2026_[0]);
            ax.spr_u250A__u253B_/* $VF was: spr┊┻ */("lon", "", this.spr_u2026_[1]);
            ax.spr_u250A__u253B_/* $VF was: spr┊┻ */("rev", "", this.spr_u2026_[2]);
         }
      }
   }

   public void setDirection(LightingDirectionType lightingdirectiontype) {
      this.spr_u2031_ = lightingdirectiontype;
   }

   public void setRotation(float f, float f1, float f2) {
      this.spr_u2026_[0] = f;
      this.spr_u2026_[1] = f1;
      this.spr_u2026_[2] = f2;
   }
}
