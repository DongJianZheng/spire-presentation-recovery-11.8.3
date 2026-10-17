package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import com.spire.presentation.TriState;
import java.lang.reflect.InvocationTargetException;

public class sprigr extends spragr {
   public sprhfr spr_u2020_;
   public sprhfr spr_u2026_;
   public sprhfr spr_u203C_;
   public TriState spr_u201D_ = TriState.NULL;

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws InvocationTargetException, DocumentReadException, InstantiationException, IllegalAccessException {
      this.spr_u251F__u253A_/* $VF was: spr┟┺ */(sprhfr, "cBhvr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2026_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("by", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2020_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("from", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u203C_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("to", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_ = sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("zoomContents", "");
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u252E__u2539_/* $VF was: spr┮┹ */(sprhfr, "cBhvr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2026_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2026_);
      }

      if (this.spr_u2020_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2020_);
      }

      if (this.spr_u203C_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u203C_);
      }

      sprhfr.spr_u3004__u253B_/* $VF was: spr〄┻ */("zoomContents", "", this.spr_u201D_);
   }
}
