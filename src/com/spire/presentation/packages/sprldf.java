package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprldf extends sprvff {
   public sprdef spr_u00B6__u222E_/* $VF was: spr¶∮ */(sprqxe sprqxe, byte[] abyte) throws sprlyl {
      return this.spr_u2103__u222D_/* $VF was: spr℃∭ */(sprqxe, new ByteArrayInputStream(abyte));
   }

   public sprdef spr_u2103__u222D_/* $VF was: spr℃∭ */(sprqxe sprqxe, InputStream inputstream) throws sprlyl {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      if (inputstream != null) {
         try {
            sprkqe.spr_u2502__u201D_/* $VF was: spr│” */(inputstream, bytearrayoutputstream);
         } catch (IOException ioexception) {
            throw new sprlyl(
               new StringBuilder()
                  .insert(0, spraxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2A4\\'M>V9\u00192W4X'J\"U6M>W0\u00194V9M2W#\u0003w"))
                  .append(ioexception.getMessage())
                  .toString(),
               ioexception
            );
         }
      }

      sprfwm sprfwm = null;
      if (bytearrayoutputstream.size() != 0) {
         sprfwm = new sprfwm(bytearrayoutputstream.toByteArray());
      }

      sprmvm sprmvm = new sprmvm(sprqxe.spr_u00AC__u2021_/* $VF was: spr¬‡ */().spr_u2509__u201D_/* $VF was: spr┉” */());
      sprnrm sprnrm = null;
      if (this.spr_u2031_ != null) {
         sprnrm = new sprnrm(this.spr_u2031_.toString());
      }

      return new sprdef(new sprlvm(sprgz.spr_u2019_, new sprlmm(sprnrm, this.spr_u201D_, sprfwm, new spramm(new sprzpm(sprmvm)))));
   }

   public sprdef spr_u2120__u222D_/* $VF was: spr℠∭ */(sprqxe sprqxe) throws sprlyl {
      return this.spr_u2103__u222D_/* $VF was: spr℃∭ */(sprqxe, (InputStream)null);
   }
}
