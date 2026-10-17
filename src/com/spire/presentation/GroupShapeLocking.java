package com.spire.presentation;

import com.spire.presentation.packages.sprjica;

public class GroupShapeLocking extends BaseShapeLocking {
   public static int spr_u2031_;

   public boolean getAspectRatioProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u201D_);
   }

   public boolean getSelectionProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u2018_);
   }

   static {
      sprjica[] asprjica = new sprjica[7];
      boolean flag = true;
      asprjica[0] = sprjica.spr_u2026_;
      asprjica[1] = sprjica.spr_u2019_;
      asprjica[2] = sprjica.spr_u2018_;
      asprjica[3] = sprjica.spr_u2021_;
      asprjica[4] = sprjica.spr_u201D_;
      asprjica[5] = sprjica.spr_u00A7_;
      asprjica[6] = sprjica.spr_u2020_;
      spr_u2031_ = spr_u2554__u2539_/* $VF was: spr╔┹ */(asprjica);
   }

   public boolean getPositionProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u00A7_);
   }

   public void setResizeProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u2020_, (boolean)i);
   }

   public void setAspectRatioProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u201D_, (boolean)i);
   }

   public void setGroupingProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u2026_, (boolean)i);
   }

   public void setRotationProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u2021_, (boolean)i);
   }

   public GroupShapeLocking() {
      super(spr_u2031_);
   }

   public boolean getUngroupingProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u2019_);
   }

   public boolean getGroupingProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u2026_);
   }

   public void setUngroupingProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u2019_, (boolean)i);
   }

   public boolean getResizeProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u2020_);
   }

   public void setSelectionProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u2018_, (boolean)i);
   }

   public boolean getRotationProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u2021_);
   }

   public void setPositionProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u00A7_, (boolean)i);
   }
}
