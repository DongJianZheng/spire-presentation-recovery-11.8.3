package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.KnownColors;
import com.spire.presentation.PresetShadowValue;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprica;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprvqz;
import java.lang.reflect.InvocationTargetException;

public class PresetShadow implements sprica {
   public ColorFormat spr_u2020_ = new ColorFormat(null, KnownColors.BLACK);
   public PresetShadowValue spr_u2026_ = PresetShadowValue.TOP_LEFT_DROP;
   public float spr_u203C_;
   private static sprvqz spr_u201D_;
   public double spr_u2031_;

   public double getDistance() {
      return this.spr_u2031_;
   }

   public ColorFormat getColorFormat() {
      return this.spr_u2020_;
   }

   public void setDistance(double d0) {
      this.spr_u2031_ = d0;
   }

   public void setPreset(PresetShadowValue presetshadowvalue) {
      this.spr_u2026_ = presetshadowvalue;
   }

   public PresetShadow(sprhfr sprhfr) throws Exception {
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u203C_ = sprhfr.spr_u25A4__u253A_/* $VF was: spr▤┺ */("dir", "", 0.0F);
      this.spr_u2031_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("dist", "", 0.0);
      this.spr_u2020_.spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfr, true);
      this.spr_u2026_ = PresetShadowValue.getPresetShadowValueFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201D_, "prst", "", -1));
   }

   public PresetShadow() throws Exception {
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("dir", "", this.spr_u203C_, 0.0F);
      sprhfr.spr_u2550__u253B_/* $VF was: spr═┻ */("dist", "", this.spr_u2031_, 0.0);
      this.spr_u2020_.spr_u2521__u2557_/* $VF was: spr┡╗ */(sprhfr, null, false);
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u201D_, "prst", "", this.spr_u2026_.getValue(), -1);
   }

   static {
      String[] astring = new String[20];
      boolean flag = true;
      astring[0] = "shdw1";
      astring[1] = "shdw10";
      astring[2] = "shdw11";
      astring[3] = "shdw12";
      astring[4] = "shdw13";
      astring[5] = "shdw14";
      astring[6] = "shdw15";
      astring[7] = "shdw16";
      astring[8] = "shdw17";
      astring[9] = "shdw18";
      astring[10] = "shdw19";
      astring[11] = "shdw2";
      astring[12] = "shdw20";
      astring[13] = "shdw3";
      astring[14] = "shdw4";
      astring[15] = "shdw5";
      astring[16] = "shdw6";
      astring[17] = "shdw7";
      astring[18] = "shdw8";
      astring[19] = "shdw9";
      spr_u201D_ = new sprvqz(astring);
   }

   public float getDirection() {
      return this.spr_u203C_;
   }

   public PresetShadowValue getPreset() {
      return this.spr_u2026_;
   }

   @Override
   public EffectNode spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(ActiveSlide activeslide, sprodr sprodr) {
      return new PresetShadowNode(this.spr_u203C_, this.spr_u2031_, this.spr_u2026_, this.spr_u2020_.spr_u258B__u2547_/* $VF was: spr▋╇ */(activeslide, sprodr));
   }

   public void setDirection(float f) {
      this.spr_u203C_ = f;
   }
}
