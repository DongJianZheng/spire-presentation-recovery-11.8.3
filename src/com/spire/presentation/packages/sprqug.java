package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

public class sprqug implements sprse {
   private sprrk spr_u201D_;
   private sprmam spr_u2031_;

   public sprqug(InputStream inputstream, sprrk sprrk) {
      this.spr_u2031_ = sprmam.spr_uFE3C__u2476_/* $VF was: spr︼⑶ */(inputstream);
      this.spr_u201D_ = sprrk;
   }

   public Object spr_u203C__u232B_/* $VF was: spr‼⌫ */() throws IOException {
      switch (this.spr_u2031_.spr_u2121__u246B_/* $VF was: spr℡⑫ */()) {
         case -1:

            return null;
         case 0:
         case 7:
         case 12:
         case 13:
         case 15:
         case 16:
         case 17:
         case 19:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         case 48:
         case 49:
         case 50:
         case 51:
         case 52:
         case 53:
         case 54:
         case 55:
         case 56:
         case 57:
         case 58:
         case 59:
         default:
            throw new IOException(
               new StringBuilder()
                  .insert(0, spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\rr\rv\u0014wCv\u0001s\u0006z\u00179\nwCj\u0017k\u0006x\u000e#C"))
                  .append(this.spr_u2031_.spr_u2121__u246B_/* $VF was: spr℡⑫ */())
                  .toString()
            );
         case 1:
         case 3:
         case 9:
         case 18:
         case 20:
            return new sprkbh(this.spr_u2031_);
         case 2:
            ArrayList arraylist1 = new ArrayList();
            sprqug sprqugx = this;

            while (sprqugx.spr_u2031_.spr_u2121__u246B_/* $VF was: spr℡⑫ */() == 2) {
               try {
                  arraylist1.add(new sprzyg(this.spr_u2031_));
               } catch (sprwhm sprwhm) {
                  sprqugx = this;
                  continue;
               } catch (sprtqg sprtqg) {
                  throw new IOException(
                     new StringBuilder()
                        .insert(0, spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000x\r>\u00179\u0000k\u0006x\u0017|Cj\n~\rx\u0017l\u0011|Cv\u0001s\u0006z\u0017#C"))
                        .append(sprtqg)
                        .toString()
                  );
               }

               sprqugx = this;
            }

            sprzyg[] asprzyg = new sprzyg[arraylist1.size()];
            boolean flag = true;
            return new sprtvg((sprzyg[]) arraylist1.toArray(asprzyg));
         case 4:
            ArrayList arraylist = new ArrayList();

            for (sprqug sprqug = this; sprqug.spr_u2031_.spr_u2121__u246B_/* $VF was: spr℡⑫ */() == 4; sprqug = this) {
               try {
                  arraylist.add(new sprpqg(this.spr_u2031_));
               } catch (sprtqg sprtqgx) {
                  throw new IOException(
                     new StringBuilder()
                        .insert(
                           0,
                           sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                              "\u0019s\u00145\u000e2\u0019`\u001fs\u000ewZ}\u0014wZb\u001ba\t2\t{\u001d|\u001bf\u000f`\u001f2\u0015p\u0010w\u0019f@2"
                           )
                        )
                        .append(sprtqgx)
                        .toString()
                  );
               }
            }

            sprpqg[] asprpqg = new sprpqg[arraylist.size()];
            boolean flag1 = true;
            return new sprwsg((sprpqg[]) arraylist.toArray(asprpqg));
         case 5:
            try {
               return new sprbrg(this.spr_u2031_, this.spr_u201D_);
            } catch (sprtqg sprtqgxx) {
               throw new IOException(
                  new StringBuilder()
                     .insert(
                        0,
                        sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019s\u00145\u000e2\u0019`\u001fs\u000ewZa\u001fq\bw\u000e2\u0011w\u00032\u0015p\u0010w\u0019f@2")
                     )
                     .append(sprtqgxx)
                     .toString()
               );
            }
         case 6:
            return new sprtbh(this.spr_u2031_, this.spr_u201D_);
         case 8:
            return new sprftg(this.spr_u2031_);
         case 10:
            return new sprttg(this.spr_u2031_);
         case 11:
            return new sprpzg(this.spr_u2031_);
         case 14:
            try {
               return sprtbh.spr_u251D__u2326_/* $VF was: spr┝⌦ */(this.spr_u2031_, this.spr_u201D_);
            } catch (sprtqg sprtqgxxx) {
               throw new IOException(
                  new StringBuilder()
                     .insert(0, spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0011v\u0000|\u0010j\nw\u00049\u0006k\u0011v\u0011#C"))
                     .append(sprtqgxxx.getMessage())
                     .toString()
               );
            }
         case 21:
            return new sprpug(this.spr_u2031_);
         case 60:
         case 61:
         case 62:
         case 63:
            return this.spr_u2031_.spr_u2446__u2476_/* $VF was: spr⑆⑶ */();
      }
   }

   public sprqug(byte[] abyte, sprrk sprrk) {
      this(new ByteArrayInputStream(abyte), sprrk);
   }

   @Override
   public Iterator iterator() {
      return new sprayg(this);
   }
}
