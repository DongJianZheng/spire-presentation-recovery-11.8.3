package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Iterator;
import java.util.StringTokenizer;

public class sprfyg implements sprkh {
   private final sprnj spr_u2031_;

   @Override
   public Object spr_u250B__u2013_/* $VF was: spr┋– */(sprcle sprcle) throws IOException {
      boolean flag = false;
      String s = null;
      Iterator iterator = sprcle.spr_u2540__u201D_/* $VF was: spr╀” */().iterator();

      while (iterator.hasNext()) {
         sprqme sprqme;
         if ((sprqme = (sprqme)iterator.next()).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals(sprxun.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fR0Crt&P:"))
            && sprqme.spr_u2540_/* $VF was: spr╀ */().equals(sprshn.spr_u2156__u201C_/* $VF was: spr⅖“ */("~Q\u000f3\t/\u0013-\u001e8\u000e"))) {
            flag = true;
         } else if (sprqme.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals(sprxun.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u001akri1F0"))) {
            s = sprqme.spr_u2540_/* $VF was: spr╀ */();
         }
      }

      byte[] abyte1 = sprcle.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */();

      try {
         if (flag) {
            StringTokenizer stringtokenizer = new StringTokenizer(s, ",");
            String s1 = stringtokenizer.nextToken();
            byte[] abyte = sprfqe.spr_u250A__u201D_/* $VF was: spr┊” */(stringtokenizer.nextToken());
            return new sprxwg(s1, abyte, abyte1, this.spr_u2031_);
         } else {
            return this.spr_u2031_.spr_u2529_/* $VF was: spr┩ */(abyte1);
         }
      } catch (IOException ioexception) {
         if (flag) {
            throw new spragg(
               sprshn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u00182\u001e/\r>\u0014%\u0013j\u0019/\u001e%\u0019#\u0013-]g]:\u0011/\u001c9\u0018j\u001e\"\u0018)\u0016j\r+\u000e9\n%\u000f.]+\u0013.].\u001c>\u001cd"
               ),
               ioexception
            );
         } else {
            throw new spragg(ioexception.getMessage(), ioexception);
         }
      } catch (IllegalArgumentException illegalargumentexception) {
         if (flag) {
            throw new spragg(
               sprxun.spr_u2156__u201C_/* $VF was: spr⅖“ */("E'C:P+I0N\u007fD:C0D6N8\u0000r\u0000/L:A,E\u007fC7E<K\u007fP>S,W0R;\u0000>N;\u0000;A+Aq"),
               illegalargumentexception
            );
         } else {
            throw new spragg(illegalargumentexception.getMessage(), illegalargumentexception);
         }
      }
   }

   public sprfyg(sprnj sprnj) {
      this.spr_u2031_ = sprnj;
   }
}
