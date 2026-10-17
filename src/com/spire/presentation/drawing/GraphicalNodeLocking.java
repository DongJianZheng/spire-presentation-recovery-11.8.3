package com.spire.presentation.drawing;

import com.spire.presentation.BaseShapeLocking;
import com.spire.presentation.packages.sprjica;

public class GraphicalNodeLocking extends BaseShapeLocking {
   public static int spr_u2031_;

   public boolean getGroupingProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u2026_);
   }

   public void setGroupingProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u2026_, (boolean)i);
   }

   public void setDrilldownProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u203C_, (boolean)i);
   }

   public boolean getDrilldownProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u203C_);
   }

   public boolean getResizeProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u2020_);
   }

   public boolean getSelectionProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u2018_);
   }

   public void setPositionProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u00A7_, (boolean)i);
   }

   public boolean getPositionProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u00A7_);
   }

   public void setAspectRatioProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u201D_, (boolean)i);
   }

   public boolean getAspectRatioProtection() {
      return this.spr_u2523__u2539_/* $VF was: spr┣┹ */(sprjica.spr_u201D_);
   }

   static {
      sprjica[] asprjica = new sprjica[6];
      boolean flag = true;
      asprjica[0] = sprjica.spr_u2026_;
      asprjica[1] = sprjica.spr_u203C_;
      asprjica[2] = sprjica.spr_u2018_;
      asprjica[3] = sprjica.spr_u201D_;
      asprjica[4] = sprjica.spr_u00A7_;
      asprjica[5] = sprjica.spr_u2020_;
      spr_u2031_ = spr_u2554__u2539_/* $VF was: spr╔┹ */(asprjica);
   }

   public void setResizeProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u2020_, (boolean)i);
   }

   public void setSelectionProtection(boolean i) {
      this.spr_u2526__u2539_/* $VF was: spr┦┹ */(sprjica.spr_u2018_, (boolean)i);
   }

   public GraphicalNodeLocking() {
      super(spr_u2031_);
   }
}
