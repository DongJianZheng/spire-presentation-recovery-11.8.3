package com.spire.presentation.packages;

import java.util.Date;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.security.Security;

public class sprdtg {
   public static byte[] spr_u2021__u232B_/* $VF was: spr‡⌫ */(byte[] abyte, char[] achar, String s, int i, boolean j) throws IOException, sprtqg, NoSuchProviderException {
      if (s == null) {
         s = "_CONSOLE";
      }

      byte[] abyte1 = spr_u25A0__u2326_/* $VF was: spr■⌦ */(abyte, s, 1);
      ByteArrayOutputStream bytearrayoutputstream;
      OutputStream outputstream = bytearrayoutputstream = new ByteArrayOutputStream();
      if (j) {
         outputstream = new sprczl(outputstream);
      }

      sprlbh sprlbh = new sprlbh(i).spr_u2159__u2042_/* $VF was: spr⅙⁂ */(new SecureRandom()).spr_u253B__u2042_/* $VF was: spr┻⁂ */("BC");
      sprgvg sprgvg = new sprgvg(sprlbh);
      sprgvg.spr_u251B__u232C_/* $VF was: spr┛⌬ */(new sprzzg(achar).spr_u253B__u2042_/* $VF was: spr┻⁂ */("BC"));
      OutputStream outputstream1 = sprgvg.spr_u2554__u232B_/* $VF was: spr╔⌫ */(outputstream, abyte1.length);
      outputstream1.write(abyte1);
      outputstream1.close();
      if (j) {
         outputstream.close();
      }

      return bytearrayoutputstream.toByteArray();
   }

   public static void main(String[] astring) throws Exception {
      Security.addProvider(new sprsci());
      char[] achar = spruqb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rg*eiL,m\"").toCharArray();
      byte[] abyte = sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("IJmCn\u000fv@sCe").getBytes();
      System.out.println(spruqb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001az(|=g'ii^\u000e^iz,}="));
      byte[] abyte1 = spr_u2021__u232B_/* $VF was: spr‡⌫ */(abyte, achar, sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("FvNx"), 3, true);
      System.out
         .println(
            new StringBuilder()
               .insert(0, spruqb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ck'm;w9z,jij(z(.t.n"))
               .append(new String(abyte1))
               .append(sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&"))
               .toString()
         );
      byte[] abyte2 = spr_u2103__u2326_/* $VF was: spr℃⌦ */(abyte1, achar);
      System.out
         .println(
            new StringBuilder()
               .insert(0, spruqb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Cj,m;w9z,jij(z(.t.n"))
               .append(new String(abyte2))
               .append(sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&"))
               .toString()
         );
      abyte1 = spr_u2021__u232B_/* $VF was: spr‡⌫ */(abyte, achar, spruqb.spr_u2156__u201C_/* $VF was: spr⅖“ */("g>o0"), 9, false);
      System.out
         .println(
            new StringBuilder()
               .insert(0, sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bJoLsVq[dK!K`[`\u000f<\u000f&"))
               .append(new String(sprfqe.spr_u251C__u201D_/* $VF was: spr├” */(abyte1)))
               .append(spruqb.spr_u2156__u201C_/* $VF was: spr⅖“ */("n"))
               .toString()
         );
      abyte2 = spr_u2103__u2326_/* $VF was: spr℃⌦ */(abyte1, achar);
      System.out
         .println(
            new StringBuilder()
               .insert(0, sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bKdLsVq[dK!K`[`\u000f<\u000f&"))
               .append(new String(abyte2))
               .append(spruqb.spr_u2156__u201C_/* $VF was: spr⅖“ */("n"))
               .toString()
         );
   }

   public static byte[] spr_u2103__u2326_/* $VF was: spr℃⌦ */(byte[] abyte, char[] achar) throws IOException, sprtqg, NoSuchProviderException {
      InputStream inputstream = sprmxg.spr_u250D__u232B_/* $VF was: spr┍⌫ */(new ByteArrayInputStream(abyte));
      sprwvg sprwvg;
      sprkbh sprkbh;
      Object object;
      sprutg sprutg = (sprutg)((object = (sprwvg = new sprwvg(inputstream)).spr_u203C__u232B_/* $VF was: spr‼⌫ */()) instanceof sprkbh
            ? (sprkbh = (sprkbh)object)
            : (sprkbh)sprwvg.spr_u203C__u232B_/* $VF was: spr‼⌫ */())
         .spr_u2534_/* $VF was: spr┴ */(0);
      InputStream inputstream1 = sprutg.spr_u2519__u232C_/* $VF was: spr┙⌬ */(
         new sprhah(new sprmrg().spr_u253B__u2042_/* $VF was: spr┻⁂ */("BC").spr_u2535__u2013_/* $VF was: spr┵– */()).spr_u253B__u2042_/* $VF was: spr┻⁂ */("BC").spr_u2513_/* $VF was: spr┓ */(achar)
      );
      sprftg sprftg = (sprftg)new sprwvg(inputstream1).spr_u203C__u232B_/* $VF was: spr‼⌫ */();
      return sprkqe.spr_u203C__u201D_/* $VF was: spr‼” */(
         ((sprpzg)new sprwvg(sprftg.spr_u2514__u232C_/* $VF was: spr└⌬ */()).spr_u203C__u232B_/* $VF was: spr‼⌫ */()).spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */()
      );
   }


    private static  byte[] spr_u25A0__u2326_(byte[] arg0, String arg1, int arg2) throws IOException {
        OutputStream outputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        sprnwg sprnwg2 = new sprnwg(arg2);
        OutputStream outputStream2 = sprnwg2.spr_u252D__u21A0_(byteArrayOutputStream);
        OutputStream outputStream3 = outputStream = new sprrbh().spr_u215F__u232C_(outputStream2, 'b', arg1, arg0.length, new Date());
        outputStream3.write(arg0);
        outputStream3.close();
        sprnwg2.spr_u222C__uFEFF__u2014_();
        return byteArrayOutputStream.toByteArray();
    }
}
