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

public class sprltb {
   private Map spr_u2031_ = new HashMap();

   public sprltb spr_u2501__u2022_/* $VF was: spr━• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(0, abyte);
   }

   public sprltb(spriqb spriqb) {
      Iterator iterator;
      Iterator iterator1 = iterator = spriqb.spr_u2590__u2022_/* $VF was: spr▐• */(spriqb).keySet().iterator();

      while (iterator1.hasNext()) {
         Integer integer = (Integer)iterator.next();
         iterator1 = iterator;
         this.spr_u2031_.put(integer, spriqb.spr_u2590__u2022_/* $VF was: spr▐• */(spriqb).get(integer));
      }
   }

   public sprltb() {
   }

   public sprltb spr_u251F__u2031_/* $VF was: spr┟‱ */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(20, abyte);
   }

   public sprltb spr_u253C__u2022_/* $VF was: spr┼• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(8, abyte);
   }

   public sprltb spr_u2447__u2022_/* $VF was: spr⑇• */(Date date, Locale locale, String s, String s1) {
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         OutputStreamWriter outputstreamwriter = new OutputStreamWriter(bytearrayoutputstream, "UTF-8");
         SimpleDateFormat simpledateformat = new SimpleDateFormat(sprksf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u001d\"\u001d6\t?\u0000"), locale);
         outputstreamwriter.write(simpledateformat.format(date));
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s);
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s1);
         outputstreamwriter.close();
         return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(8, bytearrayoutputstream.toByteArray());
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("X+n7:\u001b5\u001d:4{;v7~h:")).append(ioexception).toString()
         );
      }
   }

   public sprltb spr_u21A0__u2022_/* $VF was: spr↠• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(16, abyte);
   }

   public sprltb spr_u25A9__u2022_/* $VF was: spr▩• */(Date date, String s, String s1) {
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         OutputStreamWriter outputstreamwriter = new OutputStreamWriter(bytearrayoutputstream, "UTF-8");
         SimpleDateFormat simpledateformat = new SimpleDateFormat(sprksf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"\u001d\"\u001d6\t?\u0000"));
         outputstreamwriter.write(simpledateformat.format(date));
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s);
         outputstreamwriter.write(" ");
         outputstreamwriter.write(s1);
         outputstreamwriter.close();
         return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(8, bytearrayoutputstream.toByteArray());
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder().insert(0, sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("X+n7:\u001b5\u001d:4{;v7~h:")).append(ioexception).toString()
         );
      }
   }

   public com.spire.presentation.packages.spriqb spr_u2535__u2013_() {
      com.spire.presentation.packages.spriqb recoveredValue2 = new com.spire.presentation.packages.spriqb((java.util.Map)((this.spr_u2031_)), (com.spire.presentation.packages.sprenb)(null));
      return (com.spire.presentation.packages.spriqb)(recoveredValue2);
   }

   public sprltb spr_u258C__u2031_/* $VF was: spr▌‱ */(int i, byte[] abyte) {
      if (abyte == null) {
         throw new IllegalArgumentException(
            sprksf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u001a6\u001a)\u001e0\u001e6[2\u001a(\u000e![)\u000e7\u000fd\u0015+\u000fd\u0019![*\u000e(\u0017j")
         );
      }

      if (i == 0 || i > 4 && i < 63 && i != 48) {
         if (i == 4) {
            throw new IllegalArgumentException(
               sprksf.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "+%\t%\u0016!\u000f!\td\u000f=\u000b![p[-\bd\t!\b!\t2\u001e [\"\u00146[-\u00150\u001e6\u0015%\u0017d\u000e7\u001ej"
               )
            );
         }

         this.spr_u2031_.put(spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(i), abyte);
         return this;
      } else {
         throw new IllegalArgumentException(
            sprjoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002{ {?\u007f&\u007f :&c\"\u007f!:?o!nrx7:;trn:\u007frh3t5\u007fr*~/|4f-~.k4|,`4")
         );
      }
   }

   public sprltb spr_u222F__u2022_/* $VF was: spr∯• */(byte[] abyte) {
      return this.spr_u258C__u2031_/* $VF was: spr▌‱ */(12, abyte);
   }
}
