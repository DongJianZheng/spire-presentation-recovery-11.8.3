package com.spire.presentation;

import com.spire.presentation.packages.spragp;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprvqz;
import java.lang.reflect.InvocationTargetException;

public class Camera {
   private boolean spr_u00B6_;
   public float spr_u201C_ = 45.0F;
   private boolean spr_u2018_;
   public PresetCameraType spr_u2020_;
   public float[] spr_u2026_;
   private static sprvqz spr_u203C_;
   public spragp spr_u201D_;
   public float spr_u2031_ = 100.0F;

   public boolean spr_u250B__u2158_/* $VF was: spr┋⅘ */() {
      return this.spr_u00B6_;
   }

   public Camera() {
      this.spr_u2020_ = PresetCameraType.NONE;
      this.spr_u2026_ = null;
      this.spr_u201D_ = new spragp(62);
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (sprhfr != null) {
         sprhfr sprhfrx;
         (sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("camera", "http://schemas.openxmlformats.org/drawingml/2006/main"))
            .spr_u25CD__u253B_/* $VF was: spr◍┻ */(
               spr_u203C_, "prst", "", this.spr_u2020_ == PresetCameraType.NONE ? PresetCameraType.PERSPECTIVE_FRONT.getValue() : this.spr_u2020_.getValue()
            );
         sprhfrx.spr_u2013__u253C_/* $VF was: spr–┼ */("zoom", "", this.spr_u2031_, 100.0F);
         sprhfrx.spr_u257A__u253B_/* $VF was: spr╺┻ */("fov", "", this.spr_u201C_, 45.0F);
         if (this.spr_u2026_ != null) {
            sprhfr ax = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("rot", "http://schemas.openxmlformats.org/drawingml/2006/main");
            ax.spr_u250A__u253B_/* $VF was: spr┊┻ */("lat", "", this.spr_u2026_[0]);
            ax.spr_u250A__u253B_/* $VF was: spr┊┻ */("lon", "", this.spr_u2026_[1]);
            ax.spr_u250A__u253B_/* $VF was: spr┊┻ */("rev", "", this.spr_u2026_[2]);
         }
      }
   }

   public void spr_u2500__u2158_/* $VF was: spr─⅘ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public void spr_u2557__u2157_/* $VF was: spr╗⅗ */(boolean i) {
      this.spr_u00B6_ = (boolean)i;
   }

   public void setCameraRotation(float f, float f1, float f2) {
      if (!Float.isNaN(f + f1 + f2)) {
         if (this.spr_u2026_ == null) {
            if (this.getPresetType() == PresetCameraType.NONE) {
               this.setPresetType(PresetCameraType.ORTHOGRAPHIC_FRONT);
            }

            float[] afloat = new float[3];
            boolean flag = true;
            this.spr_u2026_ = afloat;
         }

         this.spr_u2026_[0] = f;
         this.spr_u2026_[1] = f1;
         this.spr_u2026_[2] = f2;
      } else {
         this.spr_u2026_ = null;
      }
   }

   public float getFieldOfView() {
      return this.spr_u201C_;
   }

   public void setPresetType(PresetCameraType presetcameratype) {
      this.spr_u2557__u2157_/* $VF was: spr╗⅗ */(true);
      this.spr_u2020_ = presetcameratype;
   }

   public void setZoom(float f) {
      this.spr_u2031_ = f;
   }

   public boolean spr_u2328__u2158_/* $VF was: spr⌨⅘ */() {
      return this.spr_u2018_;
   }

   public void setFieldOfView(float f) {
      this.spr_u201C_ = f;
   }

   static {
      String[] astring = new String[62];
      boolean flag = true;
      astring[0] = "isometricBottomDown";
      astring[1] = "isometricBottomUp";
      astring[2] = "isometricLeftDown";
      astring[3] = "isometricLeftUp";
      astring[4] = "isometricOffAxis1Left";
      astring[5] = "isometricOffAxis1Right";
      astring[6] = "isometricOffAxis1Top";
      astring[7] = "isometricOffAxis2Left";
      astring[8] = "isometricOffAxis2Right";
      astring[9] = "isometricOffAxis2Top";
      astring[10] = "isometricOffAxis3Bottom";
      astring[11] = "isometricOffAxis3Left";
      astring[12] = "isometricOffAxis3Right";
      astring[13] = "isometricOffAxis4Bottom";
      astring[14] = "isometricOffAxis4Left";
      astring[15] = "isometricOffAxis4Right";
      astring[16] = "isometricRightDown";
      astring[17] = "isometricRightUp";
      astring[18] = "isometricTopDown";
      astring[19] = "isometricTopUp";
      astring[20] = "legacyObliqueBottom";
      astring[21] = "legacyObliqueBottomLeft";
      astring[22] = "legacyObliqueBottomRight";
      astring[23] = "legacyObliqueFront";
      astring[24] = "legacyObliqueLeft";
      astring[25] = "legacyObliqueRight";
      astring[26] = "legacyObliqueTop";
      astring[27] = "legacyObliqueTopLeft";
      astring[28] = "legacyObliqueTopRight";
      astring[29] = "legacyPerspectiveBottom";
      astring[30] = "legacyPerspectiveBottomLeft";
      astring[31] = "legacyPerspectiveBottomRight";
      astring[32] = "legacyPerspectiveFront";
      astring[33] = "legacyPerspectiveLeft";
      astring[34] = "legacyPerspectiveRight";
      astring[35] = "legacyPerspectiveTop";
      astring[36] = "legacyPerspectiveTopLeft";
      astring[37] = "legacyPerspectiveTopRight";
      astring[38] = "obliqueBottom";
      astring[39] = "obliqueBottomLeft";
      astring[40] = "obliqueBottomRight";
      astring[41] = "obliqueLeft";
      astring[42] = "obliqueRight";
      astring[43] = "obliqueTop";
      astring[44] = "obliqueTopLeft";
      astring[45] = "obliqueTopRight";
      astring[46] = "orthographicFront";
      astring[47] = "perspectiveAbove";
      astring[48] = "perspectiveAboveLeftFacing";
      astring[49] = "perspectiveAboveRightFacing";
      astring[50] = "perspectiveBelow";
      astring[51] = "perspectiveContrastingLeftFacing";
      astring[52] = "perspectiveContrastingRightFacing";
      astring[53] = "perspectiveFront";
      astring[54] = "perspectiveHeroicExtremeLeftFacing";
      astring[55] = "perspectiveHeroicExtremeRightFacing";
      astring[56] = "perspectiveHeroicLeftFacing";
      astring[57] = "perspectiveHeroicRightFacing";
      astring[58] = "perspectiveLeft";
      astring[59] = "perspectiveRelaxed";
      astring[60] = "perspectiveRelaxedModerately";
      astring[61] = "perspectiveRight";
      spr_u203C_ = new sprvqz(astring);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      if (sprhfr != null) {
         sprhfr sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("camera", "http://schemas.openxmlformats.org/drawingml/2006/main");
         this.spr_u2020_ = PresetCameraType.getBarCodeTypeFromValue(sprhfrx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u203C_, "prst", "", PresetCameraType.NONE.getValue()));
         this.spr_u2031_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("zoom", "", 100.0F);
         this.spr_u201C_ = sprhfrx.spr_u25A4__u253A_/* $VF was: spr▤┺ */("fov", "", 45.0F);
         sprhfr ax;
         if ((ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("rot", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
            float[] afloat = new float[3];
            boolean flag = true;
            this.spr_u2026_ = afloat;
            this.spr_u2026_[0] = ax.spr_u25A4__u253A_/* $VF was: spr▤┺ */("lat", "", 0.0F);
            this.spr_u2026_[1] = ax.spr_u25A4__u253A_/* $VF was: spr▤┺ */("lon", "", 0.0F);
            this.spr_u2026_[2] = ax.spr_u25A4__u253A_/* $VF was: spr▤┺ */("rev", "", 0.0F);
         } else {
            this.spr_u2026_ = null;
         }
      }
   }

   public float getZoom() {
      return this.spr_u2031_;
   }

   public float[] getCameraRotations() {
      return this.spr_u2026_ != null ? (float[])this.spr_u2026_.clone() : null;
   }

   public PresetCameraType getPresetType() {
      return this.spr_u2020_;
   }
}
