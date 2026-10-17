package com.spire.presentation.packages;

import com.sun.jna.Pointer;
import com.sun.jna.Structure;
import com.sun.jna.ptr.IntByReference;
import java.util.Arrays;
import java.util.List;

@sprtea
public class sprsrn extends Structure {
   public Pointer font = Pointer.NULL;

   public List<String> getFieldOrder() {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "font";
      return Arrays.asList(astring);
   }

   public sprsrn() {
   }

   public sprsrn(Pointer pointer) {
      this.font = pointer;
   }

   public int getYVariation(int i) {
      return sprfu.spr_u2031_.hb_ot_metrics_get_y_variation(this.font, i);
   }

   public int getXVariation(int i) {
      return sprfu.spr_u2031_.hb_ot_metrics_get_x_variation(this.font, i);
   }

   public float getVariation(int i) {
      return sprfu.spr_u2031_.hb_ot_metrics_get_variation(this.font, i);
   }

   public boolean tryGetPosition(int i, IntByReference intbyreference) {
      return sprfu.spr_u2031_.hb_ot_metrics_get_position(this.font, i, intbyreference);
   }
}
