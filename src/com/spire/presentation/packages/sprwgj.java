package com.spire.presentation.packages;

import com.spire.presentation.drawing.GradientStopData;
import java.io.IOException;
import java.security.PrivilegedAction;

public class sprwgj implements PrivilegedAction<Integer> {
   public final byte[] spr_u2026_;
   public final int spr_u203C_;
   public final int spr_u201D_;
   public final spryaj spr_u2031_;

   public Integer spr_u2515__u201C_/* $VF was: spr┕“ */() {
      try {
         return spryaj.spr_u258B__u233E_/* $VF was: spr▋⌾ */(this.spr_u2031_).read(this.spr_u2026_, this.spr_u203C_, this.spr_u201D_);
      } catch (IOException ioexception) {
         throw new InternalError(GradientStopData.spr_u2156__u201C_/* $VF was: spr⅖“ */("U3A?L8\u0000)O}R8A9\u0000/A3D2M}S2U/C8"));
      }
   }

   public sprwgj(spryaj spryaj, byte[] abyte, int i, int j) {
      this.spr_u2031_ = spryaj;
      this.spr_u2026_ = abyte;
      this.spr_u203C_ = i;
      this.spr_u201D_ = j;
   }
   @Override
   public Integer run() {
      return this.spr_u2515__u201C_();
   }
}
