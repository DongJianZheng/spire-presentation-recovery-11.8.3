package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprhoa extends sprmna {
   public sprnsa spr_u2590__u201D_/* $VF was: spr▐” */(sprbva sprbva, InputStream inputstream) throws sprlqd {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      if (inputstream != null) {
         try {
            sprbsa.spr_u2502__u201D_/* $VF was: spr│” */(inputstream, bytearrayoutputstream);
         } catch (IOException ioexception) {
            throw new sprlqd(
               new StringBuilder()
                  .insert(
                     0,
                     sproqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0000\u0017\u0006\n\u0015\u001b\f\u0000\u000bO\u0000\u0001\u0006\u000e\u0015\u001c\u0010\u0003\u0004\u001b\f\u0001\u0002O\u0006\u0000\u000b\u001b\u0000\u0001\u0011UE"
                     )
                  )
                  .append(ioexception.getMessage())
                  .toString(),
               ioexception
            );
         }
      }

      sprnle sprnle = null;
      if (bytearrayoutputstream.size() != 0) {
         sprnle = new sprnle(bytearrayoutputstream.toByteArray());
      }

      sprdwe sprdwe = new sprdwe(sprbva.spr_u00AC__u2021_/* $VF was: spr¬‡ */().spr_u2509__u201D_/* $VF was: spr┉” */());
      sprcae sprcae = null;
      if (this.spr_u201D_ != null) {
         sprcae = new sprcae(this.spr_u201D_.toString());
      }

      return new sprnsa(new sprnte(sprgl.spr_u00AE_, new sprdve(sprcae, this.spr_u2031_, sprnle, new sprqre(new spreqe(sprdwe)))));
   }

   public sprnsa spr_u251A__u2021_/* $VF was: spr┚‡ */(sprbva sprbva, byte[] abyte) throws sprlqd {
      return this.spr_u2590__u201D_/* $VF was: spr▐” */(sprbva, new ByteArrayInputStream(abyte));
   }

   public sprnsa spr_u2525__u201D_/* $VF was: spr┥” */(sprbva sprbva) throws sprlqd {
      return this.spr_u2590__u201D_/* $VF was: spr▐” */(sprbva, (InputStream)null);
   }
}
