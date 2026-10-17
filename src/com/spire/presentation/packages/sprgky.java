package com.spire.presentation.packages;

import com.spire.presentation.PresetCameraType;
import com.spire.presentation.PresetLightRigType;
import com.spire.presentation.PresetMaterialType;
import com.spire.presentation.drawing.BevelPresetType;
import com.spire.presentation.drawing.ColorType;
import com.spire.presentation.drawing.FormatThreeD;

@sprtea
public class sprgky {
   @sprtea
   public static void spr_u258A__u258C_/* $VF was: spr▊▌ */(FormatThreeD formatthreed, spruny spruny, sprvpy sprvpy, sprjoy sprjoy) {
      sprfly sprfly = spruny.spr_u25A5__u251F_/* $VF was: spr▥┟ */();
      if (formatthreed == null) {
         int l;
         for (int k1 = l = 640; k1 < 653; k1 = l) {
            sprfly.spr_u258B__u2514_/* $VF was: spr▋└ */(l++);
         }

         sprfly.spr_u258B__u2514_/* $VF was: spr▋└ */(703);

         for (int l1 = l = 704; l1 < 730; l1 = l) {
            sprfly.spr_u258B__u2514_/* $VF was: spr▋└ */(l++);
         }

         sprfly.spr_u258B__u2514_/* $VF was: spr▋└ */(767);
      } else {
         int i = 0;
         sprbky a = new sprbky();
         a.spr_u2506__u258C_/* $VF was: spr┆▌ */(true);
         a.spr_u2592__u258B_/* $VF was: spr▒▋ */(true);
         a.spr_u2247__u258B_/* $VF was: spr≇▋ */(true);
         a.spr_uFE3B__u258C_/* $VF was: spr︻▌ */(true);
         a.spr_u2538__u258B_/* $VF was: spr┸▋ */(true);
         sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(a);
         sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprdoy());
         if (formatthreed.getCamera().getPresetType() != PresetCameraType.NONE || formatthreed.getLightRig().getPresetType() != PresetLightRigType.NONE) {
            sprvsy.spr_u2590__u258E_/* $VF was: spr▐▎ */(formatthreed.getCamera(), spruny, sprjoy);
            spruly.spr_u25A2__u258E_/* $VF was: spr▢▎ */(formatthreed.getLightRig(), spruny, sprjoy);
            sprhty.spr_u222E__u258E_/* $VF was: spr∮▎ */(formatthreed.spr_u2026_, spruny, sprvpy, sprjoy);
            i = 1;
         }

         if (formatthreed.getShapeThreeD().getContourWidth() != 0.0
            || formatthreed.getShapeThreeD().getExtrusionHeight() != 0.0
            || formatthreed.getShapeThreeD().getTopBevel().getPresetType() != BevelPresetType.NONE
            || formatthreed.getShapeThreeD().getBottomBevel().getPresetType() != BevelPresetType.NONE) {
            FormatThreeD formatthreed1;
            label95: {
               if (!(Math.abs(formatthreed.getShapeThreeD().getTopBevel().getWidth() - 1.062992125984252) > 1.0E-6)
                  && !(Math.abs(formatthreed.getShapeThreeD().getTopBevel().getHeight() - 1.062992125984252) > 1.0E-6)
                  && formatthreed.getShapeThreeD().getTopBevel().getPresetType() == BevelPresetType.ANGLE
                  && !(Math.abs(formatthreed.getShapeThreeD().getBottomBevel().getWidth() - 1.062992125984252) > 1.0E-6)
                  && !(Math.abs(formatthreed.getShapeThreeD().getBottomBevel().getHeight() - 1.062992125984252) > 1.0E-6)) {
                  if (formatthreed.getShapeThreeD().getBottomBevel().getPresetType() != BevelPresetType.ANGLE) {
                     formatthreed1 = formatthreed;
                     break label95;
                  }

                  int ax;
                  if ((ax = (int)(formatthreed.getShapeThreeD().getDepth() * 12700.0)) != 0) {
                     sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(644, ax));
                  }

                  long axx;
                  if (((axx = (long)(formatthreed.getShapeThreeD().getExtrusionHeight() * 12700.0 + 13500.0 + 13500.0 + ax) & 4294967295L) & 4294967295L)
                     != 457200L) {
                     sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(645, axx));
                  }

                  i = 1;
               }

               formatthreed1 = formatthreed;
            }

            if (formatthreed1.getShapeThreeD().getExtrusionColor().getColorType() != ColorType.NONE) {
               long i1;
               if (((i1 = sprmny.spr_u215E__u258D_/* $VF was: spr⅞▍ */(formatthreed.getShapeThreeD().getExtrusionColor(), sprjoy) & 4294967295L) & 4294967295L)
                  != 268435703L) {
                  sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(647, i1));
               }

               i = 1;
            }
         }

         int j1;
         label118: {
            if (formatthreed.getShapeThreeD().getPresetMaterial() != PresetMaterialType.NONE
               && formatthreed.getShapeThreeD().getPresetMaterial() != PresetMaterialType.LEGACY_MATTE) {
               if (formatthreed.getShapeThreeD().getPresetMaterial() == PresetMaterialType.LEGACY_PLASTIC) {
                  j1 = 1;
                  sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(640, 80000L));
                  sprfly.spr_u258B__u2514_/* $VF was: spr▋└ */(641);
                  sprfly.spr_u258B__u2514_/* $VF was: spr▋└ */(642);
                  boolean flag1 = true;
                  break label118;
               }

               if (formatthreed.getShapeThreeD().getPresetMaterial() == PresetMaterialType.LEGACY_METAL) {
                  j1 = 1;
                  sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(640, 80000L));
                  sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(641, 43712L));
                  sprfly.spr_u258B__u2514_/* $VF was: spr▋└ */(642);
                  a.spr_u2557__u258B_/* $VF was: spr╗▋ */(true);
                  boolean flag = true;
                  break label118;
               }

               if (formatthreed.getShapeThreeD().getPresetMaterial() == PresetMaterialType.LEGACY_WIREFRAME) {
                  sprfly.spr_u258B__u2514_/* $VF was: spr▋└ */(640);
                  sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(641, 0L));
                  sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(642, 0L));
                  sprfly.spr_u2505__u258C_/* $VF was: spr┅▌ */(new sprnqy(713, 1L));
                  i = 1;
               }
            } else {
               sprfly.spr_u258B__u2514_/* $VF was: spr▋└ */(640);
               sprfly.spr_u258B__u2514_/* $VF was: spr▋└ */(641);
               sprfly.spr_u258B__u2514_/* $VF was: spr▋└ */(642);
               if (formatthreed.getShapeThreeD().getPresetMaterial() == PresetMaterialType.LEGACY_MATTE) {
                  byte b0;
                  j1 = b0 = 1;
                  break label118;
               }
            }

            j1 = i;
         }

         if (j1 == 0) {
            sprfly.spr_u258B__u2514_/* $VF was: spr▋└ */(703);
            sprfly.spr_u258B__u2514_/* $VF was: spr▋└ */(767);
         }
      }
   }
}
