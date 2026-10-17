package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Locale;

public class sprwlk {
   private Hashtable spr_u2031_ = new Hashtable();

   public sprwlk spr_u2447__u2022_/* $VF was: spr⑇• */(Date date, Locale locale, String s, String s1) {
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         OutputStreamWriter outputstreamwriter = new OutputStreamWriter(bytearrayoutputstream, "UTF-8");
         SimpleDateFormat simpledateformat = new SimpleDateFormat(sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e!\u001e!*\u0015\u0003<"), locale);
         outputstreamwriter.write(simpledateformat.format(date));
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s);
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s1);
         outputstreamwriter.close();
         return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(8, bytearrayoutputstream.toByteArray());
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprqld.spr_u2156__u201C_/* $VF was: spr⅖“ */("%m\u0013qG]H[Gr\u0006}\u000bq\u0003.G")).append(ioexception).toString()
         );
      }
   }

   public sprwlk spr_u253C__u2022_/* $VF was: spr┼• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(8, abyte);
   }

   public sprwlk spr_u21A0__u2022_/* $VF was: spr↠• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(16, abyte);
   }

   public sprwlk(Hashtable hashtable) {
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = hashtable.keys();

      while (enumeration1.hasMoreElements()) {
         Integer integer = (Integer)enumeration.nextElement();
         enumeration1 = enumeration;
         this.spr_u2031_.put(integer, hashtable.get(integer));
      }
   }

   public sprwlk(sprahk sprahk) {
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = sprahk.spr_u25CD__u2444_/* $VF was: spr◍⑄ */(sprahk).keys();

      while (enumeration1.hasMoreElements()) {
         Integer integer = (Integer)enumeration.nextElement();
         enumeration1 = enumeration;
         this.spr_u2031_.put(integer, sprahk.spr_u25CD__u2444_/* $VF was: spr◍⑄ */(sprahk).get(integer));
      }
   }

   public sprwlk spr_u222F__u2022_/* $VF was: spr∯• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(12, abyte);
   }

   public sprwlk spr_u251F__u2031_/* $VF was: spr┟‱ */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(20, abyte);
   }

   public sprwlk spr_u25A9__u2022_/* $VF was: spr▩• */(Date date, String s, String s1) {
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         OutputStreamWriter outputstreamwriter = new OutputStreamWriter(bytearrayoutputstream, "UTF-8");
         SimpleDateFormat simpledateformat = new SimpleDateFormat(sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e!\u001e!*\u0015\u0003<"));
         outputstreamwriter.write(simpledateformat.format(date));
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s);
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s1);
         outputstreamwriter.close();
         return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(8, bytearrayoutputstream.toByteArray());
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprqld.spr_u2156__u201C_/* $VF was: spr⅖“ */("%m\u0013qG]H[Gr\u0006}\u000bq\u0003.G")).append(ioexception).toString()
         );
      }
   }

   public sprahk spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprahk(this.spr_u2031_, null);
   }

   public sprwlk spr_u2501__u2022_/* $VF was: spr━• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(0, abyte);
   }

   public sprwlk() {
   }

   public sprwlk spr_u258C__u2031_/* $VF was: spr▌‱ */(int i, byte[] abyte) {
      if (abyte == null) {
         throw new IllegalArgumentException(
            sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u0006*\u00065\u0002,\u0002*G.\u00064\u0012=G5\u0012+\u0013x\t7\u0013x\u0005=G6\u00124\u000bv")
         );
      }

      if (i == 0 || i >= 4 && i < 63 && i != 48) {
         if (i == 4) {
            throw new IllegalArgumentException(
               sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "79\u00159\n=\u0013=\u0015x\u0013!\u0017=GlG1\u0014x\u0015=\u0014=\u0015.\u0002<G>\b*G1\t,\u0002*\t9\u000bx\u0012+\u0002v"
               )
            );
         }

         this.spr_u2031_.put(spruaf.spr_u2449__u201D_/* $VF was: spr⑉” */(i), abyte);
         return this;
      } else {
         throw new IllegalArgumentException(
            sprqld.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "D\u0006f\u0006y\u0002`\u0002fG`\u001ed\u0002gGy\u0012g\u00134\u0005qG}\t4\u0013|\u00024\u0015u\ts\u00024W8R:I P8S-I:Q&I"
            )
         );
      }
   }
}
