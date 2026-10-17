package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Locale;

public class sprkwc {
   private Hashtable spr_u2031_ = new Hashtable();

   public sprkwc spr_u21A0__u2022_/* $VF was: spr↠• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(16, abyte);
   }

   public sprkwc spr_u2501__u2022_/* $VF was: spr━• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(0, abyte);
   }

   public sprkwc spr_u251F__u2031_/* $VF was: spr┟‱ */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(20, abyte);
   }

   public sprgrc spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprgrc(this.spr_u2031_, null);
   }

   public sprkwc spr_u2447__u2022_/* $VF was: spr⑇• */(Date date, Locale locale, String s, String s1) {
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         OutputStreamWriter outputstreamwriter = new OutputStreamWriter(bytearrayoutputstream, "UTF-8");
         SimpleDateFormat simpledateformat = new SimpleDateFormat(sprrfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("a;a;u/|&"), locale);
         outputstreamwriter.write(simpledateformat.format(date));
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s);
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s1);
         outputstreamwriter.close();
         return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(8, bytearrayoutputstream.toByteArray());
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprrzp.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\\@@\u0014l\u001bj\u0014CULX@P\u001f\u0014")).append(ioexception).toString()
         );
      }
   }

   public sprkwc(Hashtable hashtable) {
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = hashtable.keys();

      while (enumeration1.hasMoreElements()) {
         Integer integer = (Integer)enumeration.nextElement();
         enumeration1 = enumeration;
         this.spr_u2031_.put(integer, hashtable.get(integer));
      }
   }

   public sprkwc spr_u222F__u2022_/* $VF was: spr∯• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(12, abyte);
   }

   public sprkwc spr_u253C__u2022_/* $VF was: spr┼• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(8, abyte);
   }

   public sprkwc spr_u258C__u2031_/* $VF was: spr▌‱ */(int i, byte[] abyte) {
      if (abyte == null) {
         throw new IllegalArgumentException(
            sprrfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2Y\u0010Y\u000f]\u0016]\u0010\u0018\u0014Y\u000eM\u0007\u0018\u000fM\u0011LBV\rLBZ\u0007\u0018\fM\u000eTL")
         );
      }

      if (i == 0 || i > 4 && i < 63 && i != 48) {
         if (i == 4) {
            throw new IllegalArgumentException(
               sprrfz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "h\u0003J\u0003U\u0007L\u0007JBL\u001bH\u0007\u0018V\u0018\u000bKBJ\u0007K\u0007J\u0014]\u0006\u0018\u0004W\u0010\u0018\u000bV\u0016]\u0010V\u0003TBM\u0011]L"
               )
            );
         }

         this.spr_u2031_.put(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(i), abyte);
         return this;
      } else {
         throw new IllegalArgumentException(
            sprrzp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "uUWUHQQQW\u0014QMUQV\u0014HAV@\u0005V@\u0014LZ\u0005@MQ\u0005FDZBQ\u0005\u0004\t\u0001\u000b\u001a\u0011\u0003\t\u0000\u001c\u001a\u000b\u0002\u0017\u001a"
            )
         );
      }
   }

   public sprkwc spr_u25A9__u2022_/* $VF was: spr▩• */(Date date, String s, String s1) {
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         OutputStreamWriter outputstreamwriter = new OutputStreamWriter(bytearrayoutputstream, "UTF-8");
         SimpleDateFormat simpledateformat = new SimpleDateFormat(sprrzp.spr_u2156__u201C_/* $VF was: spr⅖“ */("|m|mhyap"));
         outputstreamwriter.write(simpledateformat.format(date));
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s);
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s1);
         outputstreamwriter.close();
         return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(8, bytearrayoutputstream.toByteArray());
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprrfz.spr_u2156__u201C_/* $VF was: spr⅖“ */(" A\u0016]BqMwB^\u0003Q\u000e]\u0006\u0002B")).append(ioexception).toString()
         );
      }
   }

   public sprkwc() {
   }

   public sprkwc(sprgrc sprgrc) {
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = sprgrc.spr_u2532__uFE3B_/* $VF was: spr┲︻ */(sprgrc).keys();

      while (enumeration1.hasMoreElements()) {
         Integer integer = (Integer)enumeration.nextElement();
         enumeration1 = enumeration;
         this.spr_u2031_.put(integer, sprgrc.spr_u2532__uFE3B_/* $VF was: spr┲︻ */(sprgrc).get(integer));
      }
   }
}
