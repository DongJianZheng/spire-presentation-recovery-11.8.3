package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;

public class sprfii {
   private Map spr_u2031_ = new HashMap();

   public sprfii spr_u258C__u2031_/* $VF was: spr▌‱ */(int i, byte[] abyte) {
      if (abyte == null) {
         throw new IllegalArgumentException(
            sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("&j\u0004j\u001bn\u0002n\u0004+\u0000j\u001a~\u0013+\u001b~\u0005\u007fVe\u0019\u007fVi\u0013+\u0018~\u001agX")
         );
      }

      if (i == 0 || i > 4 && i < 63 && i != 48) {
         if (i == 4) {
            throw new IllegalArgumentException(
               sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "[\u0017y\u0017f\u0013\u007f\u0013yV\u007f\u000f{\u0013+B+\u001fxVy\u0013x\u0013y\u0000n\u0012+\u0010d\u0004+\u001fe\u0002n\u0004e\u0017gV~\u0005nX"
               )
            );
         }

         this.spr_u2031_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(i), abyte);
         return this;
      } else {
         throw new IllegalArgumentException(sprkpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010+2+-/4/2j430/3j-?3>`(%j)$`>(/`8!$'/`zl\u007fndt}l~ydn|rd"));
      }
   }

   public sprfii spr_u251F__u2031_/* $VF was: spr┟‱ */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(20, abyte);
   }

   public sprfii spr_u253C__u2022_/* $VF was: spr┼• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(8, abyte);
   }

   public sprfii() {
   }

   public sprfii spr_u2501__u2022_/* $VF was: spr━• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(0, abyte);
   }

   public sprfii spr_u222F__u2022_/* $VF was: spr∯• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(12, abyte);
   }

   public sprfii spr_u2447__u2022_/* $VF was: spr⑇• */(Date date, Locale locale, String s, String s1) {
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         OutputStreamWriter outputstreamwriter = new OutputStreamWriter(bytearrayoutputstream, "UTF-8");
         SimpleDateFormat simpledateformat = new SimpleDateFormat(sprkpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("9393\r\u0007$."), locale);
         outputstreamwriter.write(simpledateformat.format(date));
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s);
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s1);
         outputstreamwriter.close();
         return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(8, bytearrayoutputstream.toByteArray());
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("4r\u0002nVBYDVm\u0017b\u001an\u00121V")).append(ioexception).toString()
         );
      }
   }

   public sprezh spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprezh(this.spr_u2031_, null);
   }

   public sprfii spr_u25A9__u2022_/* $VF was: spr▩• */(Date date, String s, String s1) {
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         OutputStreamWriter outputstreamwriter = new OutputStreamWriter(bytearrayoutputstream, "UTF-8");
         SimpleDateFormat simpledateformat = new SimpleDateFormat(sprkpl.spr_u2156__u201C_/* $VF was: spr⅖“ */("9393\r\u0007$."));
         outputstreamwriter.write(simpledateformat.format(date));
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s);
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s1);
         outputstreamwriter.close();
         return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(8, bytearrayoutputstream.toByteArray());
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprpsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("4r\u0002nVBYDVm\u0017b\u001an\u00121V")).append(ioexception).toString()
         );
      }
   }

   public sprfii spr_u21A0__u2022_/* $VF was: spr↠• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(16, abyte);
   }

   public sprfii(sprezh sprezh) {
      Iterator iterator;
      Iterator iterator1 = iterator = sprezh.spr_u2595__u233C_/* $VF was: spr▕⌼ */(sprezh).keySet().iterator();

      while (iterator1.hasNext()) {
         Integer integer = (Integer)iterator.next();
         iterator1 = iterator;
         this.spr_u2031_.put(integer, sprezh.spr_u2595__u233C_/* $VF was: spr▕⌼ */(sprezh).get(integer));
      }
   }
}
