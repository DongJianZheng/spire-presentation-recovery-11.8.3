package com.spire.presentation.packages;


import com.spire.presentation.packages.sprlqd;
import com.spire.presentation.packages.sprmwe;
import com.spire.presentation.packages.sprpa;
import com.spire.presentation.packages.sprtre;
import com.spire.presentation.packages.sprvaea;
import com.spire.presentation.packages.sprx;
import java.io.IOException;

public class spreta {
   private final sprmwe spr_u2031_;

   public void spr_u2328__u2021_/* $VF was: spr⌨‡ */(sprpa sprpa) throws sprlqd {
      if (this.spr_u2031_ != null && this.spr_u2031_.spr_u252A__u222B_/* $VF was: spr┪∫ */()) {
         try {
            sprpa.spr_u233C_/* $VF was: spr⌼ */().write(this.spr_u2031_.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         } catch (IOException ioexception) {
            throw new sprlqd(
               new StringBuilder()
                  .insert(0, sprvaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("k;\u007f7r0>!quw;w!w4r<m0>6\u007f9} r4j:lux'q8>8{!\u007f\u0011\u007f!\u007fo>"))
                  .append(ioexception.getMessage())
                  .toString(),
               ioexception
            );
         }
      }
   }

   public String spr_u257F__u201D_/* $VF was: spr╿” */() {
      return this.spr_u2031_ != null ? this.spr_u2444__u2021_/* $VF was: spr⑄‡ */(this.spr_u2031_.spr_u257F__u201D_/* $VF was: spr╿” */()) : null;
   }

   public String spr_u2509__u2021_/* $VF was: spr┉‡ */() {
      return this.spr_u2031_ != null ? this.spr_u2444__u2021_/* $VF was: spr⑄‡ */(this.spr_u2031_.spr_u2509__u2021_/* $VF was: spr┉‡ */()) : null;
   }

   public spreta(sprmwe sprmwe) {
      this.spr_u2031_ = sprmwe;
   }

   public sprtre spr_u2159__u201D_/* $VF was: spr⅙” */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u2159__u201D_/* $VF was: spr⅙” */() : null;
   }

   private /* synthetic */ String spr_u2444__u2021_(sprx arg0) {
        if (arg0 != null) {
            return arg0.toString();
        }
        return null;
    }
}
