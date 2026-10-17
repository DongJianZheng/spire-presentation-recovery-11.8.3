package com.spire.presentation.packages;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.NoSuchProviderException;
import java.util.Iterator;

public class sprazg {
   public static sprvbh spr_u2503__u2326_/* $VF was: spr┃⌦ */(InputStream inputstream) throws IOException, sprtqg {
      Iterator iterator = new sprryg(sprmxg.spr_u250D__u232B_/* $VF was: spr┍⌫ */(inputstream), new sprmwg()).spr_u258D__u2326_/* $VF was: spr▍⌦ */();

      while (iterator.hasNext()) {
         Iterator iterator1 = ((sprtbh)iterator.next()).spr_u2339__u232B_/* $VF was: spr⌹⌫ */();

         while (iterator1.hasNext()) {
            sprvbh sprvbh;
            if ((sprvbh = (sprvbh)iterator1.next()).spr_u3004__u232C_/* $VF was: spr〄⌬ */()) {
               return sprvbh;
            }
         }
      }

      throw new IllegalArgumentException(
         sprmky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "x\u0019U_OX]\u0011U\u001c\u001b\u001dU\u001bI\u0001K\fR\u0017UXP\u001dBXR\u0016\u001b\u0013^\u0001\u001b\nR\u0016\\V"
         )
      );
   }

   public static sprvbh spr_u2512__u232B_/* $VF was: spr┒⌫ */(String s) throws IOException, sprtqg {
      BufferedInputStream bufferedinputstream = new BufferedInputStream(new FileInputStream(s));
      sprvbh sprvbh = spr_u2503__u2326_/* $VF was: spr┃⌦ */(bufferedinputstream);
      bufferedinputstream.close();
      return sprvbh;
   }

   public static spriyg spr_u250A__u2326_/* $VF was: spr┊⌦ */(InputStream inputstream) throws IOException, sprtqg {
      Iterator iterator = new sprlsg(sprmxg.spr_u250D__u232B_/* $VF was: spr┍⌫ */(inputstream), new sprmwg()).spr_u258D__u2326_/* $VF was: spr▍⌦ */();

      while (iterator.hasNext()) {
         Iterator iterator1 = ((sprbrg)iterator.next()).spr_u2154__u2326_/* $VF was: spr⅔⌦ */();

         while (iterator1.hasNext()) {
            spriyg spriyg;
            if ((spriyg = (spriyg)iterator1.next()).spr_u2018__u232C_/* $VF was: spr‘⌬ */()) {
               return spriyg;
            }
         }
      }

      throw new IllegalArgumentException(sprkqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("I'da~fl/d\"*5c!d/d!*-o?*/dfa#sfx/d!$"));
   }

   public static sprmah spr_u2328__u232B_/* $VF was: spr⌨⌫ */(sprlsg sprlsg, long i, char[] achar) throws sprtqg, NoSuchProviderException {
      spriyg spriyg;
      return (spriyg = sprlsg.spr_u250B__u232B_/* $VF was: spr┋⌫ */(i)) == null
         ? null
         : spriyg.spr_u2013__u232C_/* $VF was: spr–⌬ */(new sprqrg().spr_u253B__u2042_/* $VF was: spr┻⁂ */("BC").spr_u2513_/* $VF was: spr┓ */(achar));
   }

   public static byte[] spr_u25A9__u2326_/* $VF was: spr▩⌦ */(String s, int i) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      sprnwg sprnwg = new sprnwg(i);
      sprmxg.spr_u2122__u232B_/* $VF was: spr™⌫ */(sprnwg.spr_u252D__u21A0_/* $VF was: spr┭↠ */(bytearrayoutputstream), 'b', new File(s));
      sprnwg.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      return bytearrayoutputstream.toByteArray();
   }

   public static spriyg spr_u252F__u232B_/* $VF was: spr┯⌫ */(String s) throws IOException, sprtqg {
      BufferedInputStream bufferedinputstream = new BufferedInputStream(new FileInputStream(s));
      spriyg spriyg = spr_u250A__u2326_/* $VF was: spr┊⌦ */(bufferedinputstream);
      bufferedinputstream.close();
      return spriyg;
   }
}
