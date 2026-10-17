package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.Camera;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.LightRig;
import com.spire.presentation.PptObject;
import com.spire.presentation.Presentation;
import com.spire.presentation.PresetCameraType;
import com.spire.presentation.PresetLightRigType;
import com.spire.presentation.PresetMaterialType;
import com.spire.presentation.ShapeThreeD;
import com.spire.presentation.packages.sprgfr;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprvqz;
import java.lang.reflect.InvocationTargetException;

public class FormatThreeD extends PptObject implements ISlideComponent {
   private ShapeThreeD spr_u00A9_;
   public float spr_u2019_;
   public LightRig spr_u00B6_;
   private static final sprusca spr_u201C_;
   public Camera spr_u2018_ = new Camera();
   private ISlideComponent spr_u2020_;
   public Backdrop spr_u2026_;
   private static String[] spr_u203C_;
   private static sprvqz spr_u201D_;
   public boolean spr_u2031_;

   public boolean spr_u00AC__u253A_/* $VF was: spr¬┺ */(boolean i) {
      return i
            && this.getShapeThreeD().getPresetMaterial() != PresetMaterialType.NONE
            && this.getShapeThreeD().getPresetMaterial() != PresetMaterialType.WARM_MATTE
         || this.spr_u2018_.getPresetType() != PresetCameraType.NONE
         || this.spr_u00B6_.getPresetType() != PresetLightRigType.NONE;
   }

   public void spr_u2535__u253A_/* $VF was: spr┵┺ */(sprhfr sprhfr, String s) {
      this.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      this.spr_u00B6_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      this.spr_u2026_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   public void setCamera(Camera camera) {
      this.spr_u2018_ = camera;
   }

   public ShapeThreeD getShapeThreeD() {
      return this.spr_u00A9_;
   }

   public void spr_u253C__u2539_/* $VF was: spr┼┹ */(sprhfr sprhfr, String s) {
      switch (spr_u201C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(sprhfr.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
         case 0:

            this.spr_u2535__u253A_/* $VF was: spr┵┺ */(sprhfr, s);
            return;
         case 1:
            this.spr_u2553__u253A_/* $VF was: spr╓┺ */(sprhfr, s);
            return;
         case 2:
            this.spr_u2031_ = true;
            this.spr_u2019_ = (float)sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("z", "", 0.0);
            return;
      }
   }

   public LightRig getLightRig() {
      return this.spr_u00B6_;
   }

   static {
      String[] astring1 = new String[15];
      boolean flag1 = true;
      astring1[0] = "clear";
      astring1[1] = "dkEdge";
      astring1[2] = "flat";
      astring1[3] = "legacyMatte";
      astring1[4] = "legacyMetal";
      astring1[5] = "legacyPlastic";
      astring1[6] = "legacyWireframe";
      astring1[7] = "matte";
      astring1[8] = "metal";
      astring1[9] = "plastic";
      astring1[10] = "powder";
      astring1[11] = "softEdge";
      astring1[12] = "softmetal";
      astring1[13] = "translucentPowder";
      astring1[14] = "warmMatte";
      spr_u201D_ = new sprvqz(astring1);
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "flatTx";
      astring[1] = "sp3d";
      astring[2] = "scene3d";
      spr_u203C_ = astring;
      astring1 = new String[3];
      flag1 = true;
      astring1[0] = "scene3d";
      astring1[1] = "sp3d";
      astring1[2] = "flatTx";
      spr_u201C_ = new sprusca(astring1);
   }

   public void spr_u25A5__u2539_/* $VF was: spr▥┹ */(sprhfr sprhfr, String s) {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("sp3d", s)) != null) {
         this.spr_u2553__u253A_/* $VF was: spr╓┺ */(sprhfrx, s);
      }

      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("scene3d", s)) != null) {
         this.spr_u2535__u253A_/* $VF was: spr┵┺ */(sprhfrx, s);
      }

      this.spr_u2031_ = false;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("flatTx", s)) != null) {
         this.spr_u2031_ = true;
         this.spr_u2019_ = (float)sprhfrx.spr_u2023__u253B_/* $VF was: spr‣┻ */("z", "", 0.0);
      }
   }

   public FormatThreeD() {
      this.spr_u00B6_ = new LightRig();
      this.spr_u2026_ = new Backdrop();
      this.spr_u2031_ = false;
      this.spr_u2019_ = 0.0F;

      try {
         this.spr_u00A9_ = new ShapeThreeD();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public FormatThreeD(ISlideComponent islidecomponent) {
      this.spr_u00B6_ = new LightRig();
      this.spr_u2026_ = new Backdrop();
      this.spr_u2031_ = false;
      this.spr_u2019_ = 0.0F;
      this.spr_u2020_ = islidecomponent;

      try {
         this.spr_u00A9_ = new ShapeThreeD();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public void spr_u2512__u253A_/* $VF was: spr┒┺ */(sprhfr sprhfr, boolean i) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u2525__u253A_/* $VF was: spr┥┺ */(sprhfr, "http://schemas.openxmlformats.org/drawingml/2006/main", (boolean)i);
   }

   public void spr_u2525__u253A_/* $VF was: spr┥┺ */(sprhfr sprhfr, String s, boolean i) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (sprhfr != null) {
         if (this.spr_u2031_) {
            sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("flatTx", s).spr_u2550__u253B_/* $VF was: spr═┻ */("z", "", this.spr_u2019_, 0.0);
         }

         if (this.spr_u00AC__u253A_/* $VF was: spr¬┺ */((boolean)i)) {
            sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("scene3d", s);
            this.spr_u2018_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
            this.spr_u00B6_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
            this.spr_u2026_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
            if (i
               && (
                  this.getShapeThreeD().getPresetMaterial() != PresetMaterialType.NONE
                        && this.getShapeThreeD().getPresetMaterial() != PresetMaterialType.WARM_MATTE
                     || this.getShapeThreeD().getContourWidth() != 0.0
                     || this.getShapeThreeD().getExtrusionHeight() != 0.0
                     || this.getShapeThreeD().getTopBevel().spr_u2020_ != BevelPresetType.NONE
                     || this.getShapeThreeD().getBottomBevel().spr_u2020_ != BevelPresetType.NONE
               )) {
               sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("sp3d", s);
               sprhfrx.spr_u2550__u253B_/* $VF was: spr═┻ */("contourW", "", this.getShapeThreeD().getContourWidth(), 0.0);
               sprhfrx.spr_u2550__u253B_/* $VF was: spr═┻ */("extrusionH", "", this.getShapeThreeD().getExtrusionHeight(), 0.0);
               sprhfrx.spr_u2550__u253B_/* $VF was: spr═┻ */("z", "", this.getShapeThreeD().getDepth(), 0.0);
               sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(
                  spr_u201D_,
                  "prstMaterial",
                  "",
                  this.getShapeThreeD().getPresetMaterial().getValue() == PresetMaterialType.NONE.getValue()
                     ? PresetMaterialType.WARM_MATTE.getValue()
                     : this.getShapeThreeD().getPresetMaterial().getValue(),
                  PresetMaterialType.WARM_MATTE.getValue()
               );
               this.getShapeThreeD().getTopBevel().spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
               this.getShapeThreeD().getBottomBevel().spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
               if (this.getShapeThreeD().getExtrusionColor().spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
                  this.getShapeThreeD()
                     .getExtrusionColor()
                     .spr_u201D__u2557_/* $VF was: spr”╗ */(sprhfrx, "extrusionClr", "http://schemas.openxmlformats.org/drawingml/2006/main");
               }

               if (this.getShapeThreeD().getContourColor().spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
                  this.getShapeThreeD()
                     .getContourColor()
                     .spr_u201D__u2557_/* $VF was: spr”╗ */(sprhfrx, "contourClr", "http://schemas.openxmlformats.org/drawingml/2006/main");
               }
            }
         }
      }
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u2020_ != null ? this.spr_u2020_.getPresentation() : null;
   }

   public void spr_u2553__u253A_/* $VF was: spr╓┺ */(sprhfr sprhfr, String s) {
      this.getShapeThreeD().setContourWidth(sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("contourW", "", 0.0));
      this.getShapeThreeD().setExtrusionHeight(sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("extrusionH", "", 0.0));
      this.getShapeThreeD().setDepth(sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("z", "", 0.0));
      this.getShapeThreeD()
         .setPresetMaterial(
            PresetMaterialType.getPresetMaterialTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201D_, "prstMaterial", "", PresetMaterialType.NONE.getValue()))
         );
      this.getShapeThreeD().getTopBevel().spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      this.getShapeThreeD().getBottomBevel().spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      this.getShapeThreeD().setBevelColorMode(BevelColorType.CONTOUR);
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("contourClr", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
         this.getShapeThreeD().getContourColor().spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfrx, false);
      }

      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extrusionClr", "http://schemas.openxmlformats.org/drawingml/2006/main")) != null) {
         this.getShapeThreeD().setBevelColorMode(BevelColorType.EXTRUSION);
         this.getShapeThreeD().getExtrusionColor().spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfrx, false);
      }
   }

   public Camera getCamera() {
      return this.spr_u2018_;
   }

   public void setLightRig(LightRig lightrig) {
      this.spr_u00B6_ = lightrig;
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u2020_ != null ? this.spr_u2020_.getSlide() : null;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u25A5__u2539_/* $VF was: spr▥┹ */(sprhfr, "http://schemas.openxmlformats.org/drawingml/2006/main");
   }
}
