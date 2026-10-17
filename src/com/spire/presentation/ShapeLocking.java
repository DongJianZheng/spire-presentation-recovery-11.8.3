package com.spire.presentation;

import com.spire.presentation.packages.sprenr;
import com.spire.presentation.packages.sprjica;

public class ShapeLocking extends BaseShapeLocking {
   private static int spr_u201D_;
   public sprenr spr_u2031_;

   public void setTextEditingProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u203B_, (boolean)i);
   }

   public void setSelectionProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u2018_, (boolean)i);
   }

   static {
      sprjica[] asprjica = new sprjica[11];
      boolean flag = true;
      asprjica[0] = sprjica.spr_u2026_;
      asprjica[1] = sprjica.spr_u2018_;
      asprjica[2] = sprjica.spr_u2021_;
      asprjica[3] = sprjica.spr_u201D_;
      asprjica[4] = sprjica.spr_u00A7_;
      asprjica[5] = sprjica.spr_u2020_;
      asprjica[6] = sprjica.spr_u00A9_;
      asprjica[7] = sprjica.spr_u201C_;
      asprjica[8] = sprjica.spr_u00B6_;
      asprjica[9] = sprjica.spr_u00AE_;
      asprjica[10] = sprjica.spr_u203B_;
      spr_u201D_ = spr_u2554__u2539_/* $VF was: spr╔┹ */(asprjica);
   }

   public void setAspectRatioProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u201D_, (boolean)i);
   }

   public void setShapeTypeProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u00AE_, (boolean)i);
   }

   public void setRotationProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u2021_, (boolean)i);
   }

   public boolean getSelectionProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u2018_);
   }

   public void setAdjustHandlesProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u201C_, (boolean)i);
   }

   public void setResizeProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u2020_, (boolean)i);
   }

   public boolean getTextEditingProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u203B_);
   }

   public boolean getRotationProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u2021_);
   }

   public boolean getAspectRatioProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u201D_);
   }

   public void setPositionProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u00A7_, (boolean)i);
   }

   public boolean getGroupingProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u2026_);
   }

   public void setEditPointProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u00A9_, (boolean)i);
   }

   public boolean getArrowheadChangesProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u00B6_);
   }

   public void setGroupingProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u2026_, (boolean)i);
   }

   public void setArrowheadChangesProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u00B6_, (boolean)i);
   }

   public boolean getResizeProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u2020_);
   }

   public boolean getShapeTypeProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u00AE_);
   }

   public boolean getPositionProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u00A7_);
   }

   public boolean getEditPointProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u00A9_);
   }

   public ShapeLocking() {
      super(spr_u201D_);
   }

   public boolean getAdjustHandlesProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u201C_);
   }
}
