package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcyd;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprknp;
import com.spire.presentation.packages.sprkte;
import com.spire.presentation.packages.sprla;
import com.spire.presentation.packages.sprmaaa;
import com.spire.presentation.packages.sprmfb;
import com.spire.presentation.packages.sprmra;
import com.spire.presentation.packages.sproa;
import com.spire.presentation.packages.spron;
import com.spire.presentation.packages.sprxue;
import com.spire.presentation.packages.sprywa;
import com.spire.presentation.packages.sprzod;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.IOException;

public class sprlud {
   private spron spr_u203C_;
   private sproa spr_u201D_;
   private sprla spr_u2031_;

   public sprkte spr_u2532_/* $VF was: spr┲ */(sprcyd sprcyd) throws sprzod {
      try {
         return this.spr_u244A__u21AE_/* $VF was: spr⑊↮ */(this.spr_u2444__u21AE_/* $VF was: spr⑄↮ */(sprcyd.spr_u2018_/* $VF was: spr‘ */()));
      } catch (IOException ioexception) {
         throw new sprzod(
            new StringBuilder()
               .insert(0, sprknp.spr_u2156__u201C_/* $VF was: spr⅖“ */("wEzJ{P4AzG{@q\u0004wAfP}B}GuPq\u001e4"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public sprlud(sprla sprla, sproa sproa) {
      this(sprla, sproa, null);
   }

   public sprlud(sprla sprla, sproa sproa, spron spron) {
      this.spr_u2031_ = sprla;
      this.spr_u201D_ = sproa;
      this.spr_u203C_ = spron;
   }

   public sprkte spr_u2513_/* $VF was: spr┓ */(char[] achar) throws sprzod {
      return this.spr_u244A__u21AE_/* $VF was: spr⑊↮ */(this.spr_u2444__u21AE_/* $VF was: spr⑄↮ */(sprywa.spr_u25A8__u201D_/* $VF was: spr▨” */(achar)));
   }

   private /* synthetic */ byte[] spr_u2444__u21AE_(byte[] arg0) {
        if (this.spr_u203C_ != null) {
            return this.spr_u203C_.spr_u2545_(arg0);
        }
        return arg0;
    }

   private /* synthetic */ sprkte spr_u244A__u21AE_(byte[] arg0) throws sprzod {
        sprmra sprmra2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        OutputStream outputStream = this.spr_u201D_.spr_u2440_((OutputStream)byteArrayOutputStream);
        try {
            OutputStream outputStream2 = outputStream;
            outputStream2.write(arg0);
            outputStream2.close();
        }
        catch (IOException iOException) {
            throw new sprzod(new StringBuilder().insert(0, sprmaaa.spr_u2156__u201C_((String)"f\u0010k\u001fj\u0005%\u0001w\u001ef\u0014v\u0002%\u0015d\u0005dK%")).append(iOException.getMessage()).toString(), (Throwable)iOException);
        }
        sprije sprije2 = null;
        sprije sprije3 = this.spr_u201D_.spr_u250C_();
        try {
            sprlud sprlud2 = this;
            sprlud2.spr_u2031_.spr_u251B_(sprlud2.spr_u201D_.spr_u2447_());
            sprlud sprlud3 = this;
            sprmra2 = new sprmra(sprlud3.spr_u2031_.spr_u251B_(sprlud3.spr_u201D_.spr_u2447_()));
        }
        catch (sprmfb sprmfb2) {
            throw new sprzod(new StringBuilder().insert(0, sprknp.spr_u2156__u201C_((String)"wEzJ{P4SfEd\u0004\u007fAm\u001e4")).append(sprmfb2.getMessage()).toString(), (Throwable)sprmfb2);
        }
        sprije sprije4 = this.spr_u2031_.spr_u250C_();
        sprxue sprxue2 = null;
        sprmra sprmra3 = new sprmra(byteArrayOutputStream.toByteArray());
        return new sprkte(sprije2, sprije3, sprmra2, sprije4, sprxue2, sprmra3);
    }
}
