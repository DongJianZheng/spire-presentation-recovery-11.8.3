package com.spire.presentation.packages;


import com.spire.presentation.packages.sprghm;
import com.spire.presentation.packages.spriam;
import com.spire.presentation.packages.sprje;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmam;
import com.spire.presentation.packages.sprmug;
import com.spire.presentation.packages.sprnhm;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprqnaa;
import com.spire.presentation.packages.sprqve;
import com.spire.presentation.packages.sprrbh;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprtue;
import com.spire.presentation.packages.sprwxca;
import com.spire.presentation.packages.sprwzg;
import com.spire.presentation.packages.sprytg;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.Date;
import java.util.Map;

public class sprmxg implements sprje {
   private static String spr_uFE3C_ = "BC";
   private static Map<String, Integer> spr_u2023_ = new sprytg();
   private static Map<sprlem, String> spr_u2013_ = new sprwzg();
   private static final int spr_uFEFF__u2014_ = 60;

   public static String spr_u250C__u232C_/* $VF was: spr┌⌬ */(int i, int j) throws sprtqg {
      String s;
      switch (i) {
         case 1:
         case 3:

            s = "RSA";
            break;
         case 16:
         case 20:
            s = sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015)\u0017$=$<");
            break;
         case 17:
            s = "DSA";
            break;
         default:
            throw new sprtqg(
               new StringBuilder()
                  .insert(
                     0,
                     sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0001:\u001f:\u001b#\u001at\u00158\u0013;\u0006=\u0000<\u0019t\u00005\u0013t\u001d:T'\u001d3\u001a5\u0000!\u00061N"
                     )
                  )
                  .append(i)
                  .toString()
            );
      }

      return new StringBuilder().insert(0, spr_u2535__u2326_/* $VF was: spr┵⌦ */(j)).append(sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("2918")).append(s).toString();
   }

   /** @deprecated */
   public static String spr_u258D__u232B_/* $VF was: spr▍⌫ */() {
      return spr_uFE3C_;
   }

   public static boolean spr_u2030__u232C_/* $VF was: spr‰⌬ */(byte[] abyte) throws IOException {
      if (abyte.length < 12) {
         return false;
      }

      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);

      int i;
      for (int j = i = 0; j != 8; j = i) {
         i++;
         bytearrayinputstream.read();
      }

      return bytearrayinputstream.read() == 75 && bytearrayinputstream.read() == 66 && bytearrayinputstream.read() == 88 && bytearrayinputstream.read() == 102;
   }

   public static String spr_u250A__u232B_/* $VF was: spr┊⌫ */(int i) {
      switch (i) {
         case 0:

            return null;
         case 1:
            return sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\u0014\u0000\u0011");
         case 2:
            return sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00101\u00071\u00101");
         case 3:
            return sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0015'\u0000A");
         case 4:
            return sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007<*'#968");
         case 5:
            return sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u00152\u0011&");
         case 6:
            return "DES";
         case 7:
            return sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0000\u0003");
         case 8:
            return sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0011'");
         case 9:
            return sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0000\u0003");
         case 10:
            return sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00042?#968");
         case 11:
            return sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u00159\u00118\u0018=\u0015");
         case 12:
            return sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00061(5)<,1");
         case 13:
            return sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u00159\u00118\u0018=\u0015");
         default:
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001:\u001f:\u001b#\u001at\u0007-\u00199\u0011 \u0006=\u0017t\u00158\u0013;\u0006=\u0000<\u0019nT")
                  )
                  .append(i)
                  .toString()
            );
      }
   }

   public static byte[] spr_u2500__u232B_/* $VF was: spr─⌫ */(int i, SecureRandom securerandom) throws sprtqg {
      short short1 = 0;
      short short2;
      switch (i) {
         case 1:
            short2 = 128;


            short1 = 128;
            break;
         case 2:
            short2 = short1 = 192;
            break;
         case 3:
            short2 = short1 = 128;
            break;
         case 4:
            short2 = short1 = 128;
            break;
         case 5:
            short2 = short1 = 128;
            break;
         case 6:
            byte b0;
            short2 = b0 = 64;
            break;
         case 7:
            short2 = short1 = 128;
            break;
         case 8:
            short2 = short1 = 192;
            break;
         case 9:
            short2 = short1 = 256;
            break;
         case 10:
            short2 = short1 = 256;
            break;
         case 11:
            short2 = short1 = 128;
            break;
         case 12:
            short2 = short1 = 192;
            break;
         case 13:
            short2 = short1 = 256;
            break;
         default:
            throw new sprtqg(new StringBuilder().insert(0, sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("%+;+?2>e#<=(51\",3e1)7*\",$-=\u007fp")).append(i).toString());
      }

      byte[] abyte1 = new byte[(short2 + 7) / 8];
      boolean flag = true;
      byte[] abyte = abyte1;
      securerandom.nextBytes(abyte);
      return abyte;
   }

   public static boolean spr_u2536__u232B_/* $VF was: spr┶⌫ */(byte[] abyte) throws IOException {
      int i;
      return (i = new sprmam(new ByteArrayInputStream(abyte)).spr_u2121__u246B_/* $VF was: spr℡⑫ */()) == 6 || i == 14 || i == 5 || i == 7;
   }

   public static void spr_u2122__u232B_/* $VF was: spr™⌫ */(OutputStream outputstream, char i, File file1) throws IOException {
      OutputStream outputstream1 = new sprrbh().spr_u2547__u232B_/* $VF was: spr╇⌫ */(outputstream, (char)i, file1);
      spr_u253B__u2326_/* $VF was: spr┻⌦ */(file1, outputstream1, 32768);
   }

   public static String spr_u250E__u232B_/* $VF was: spr┎⌫ */(sprlem sprlem) {
      String s;
      return (s = spr_u2013_.get(sprlem)) != null ? s : sprnhm.spr_u251E__u233C_/* $VF was: spr┞⌼ */(sprlem);
   }

   public static String spr_u2535__u2326_/* $VF was: spr┵⌦ */(int i) throws sprtqg {
      switch (i) {
         case 1:

            return "MD5";
         case 2:
            return "SHA1";
         case 3:
            return "RIPEMD160";
         case 5:
            return sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0010F");
         case 6:
            return sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\f\u0017\u0000\u0002");
         case 8:
            return "SHA256";
         case 9:
            return "SHA384";
         case 10:
            return "SHA512";
         case 11:
            return sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u0018\u0004bwd");
         case 12:
         case 313:
            return "SHA256";
         case 14:
         case 315:
            return "SHA512";
         case 312:
            return sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007<\u0015Ff@");
         case 314:
            return "SHA384";
         default:
            throw new sprtqg(
               new StringBuilder()
                  .insert(
                     0,
                     sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0001:\u001f:\u001b#\u001at\u001c5\u0007<T5\u00183\u001b&\u001d \u001c9T \u00153T=\u001at\u00131\u0000\u0010\u001d3\u0011'\u0000\u001a\u00159\u0011nT"
                     )
                  )
                  .append(i)
                  .toString()
            );
      }
   }

   public static InputStream spr_u250D__u232B_/* $VF was: spr┍⌫ */(InputStream inputstream) throws IOException {
      if (!inputstream.markSupported()) {
         inputstream = new sprmug(inputstream);
      }

      inputstream.mark(60);
      int i;
      if (((i = inputstream.read()) & 128) != 0) {
         inputstream.reset();
         return inputstream;
      }

      if (!spr_u215A__u2326_/* $VF was: spr⅚⌦ */(i)) {
         inputstream.reset();
         return new spriam(inputstream);
      }

      byte[] abyte2 = new byte[60];
      byte b0 = 1;
      byte[] abyte = abyte2;
      int j = 1;
      int k = 1;
      int l = j;

      for (abyte[0] = (byte)i; l != 60 && (i = inputstream.read()) >= 0; l = ++j) {
         if (!spr_u215A__u2326_/* $VF was: spr⅚⌦ */(i)) {
            inputstream.reset();
            return new spriam(inputstream);
         }

         if (i != 10 && i != 13) {
            int i1 = k;
            b0 = (byte)i;
            k++;
            abyte[i1] = b0;
         }
      }

      inputstream.reset();
      if (j < 4) {
         return new spriam(inputstream);
      }

      abyte2 = new byte[8];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 0, abyte1, 0, abyte1.length);

      try {
         return (sprtue.spr_u25A9__uFEFF__u2014_/* $VF was: spr▩﻿— */(abyte1)[0] & 128) != 0 ? new spriam(inputstream, false) : new spriam(inputstream);
      } catch (sprqve sprqve) {
         throw new IOException(sprqve.getMessage());
      }
   }

   public static void spr_u251A__u232B_/* $VF was: spr┚⌫ */(OutputStream outputstream, char i, File file1, byte[] abyte) throws IOException {
      OutputStream outputstream1 = new sprrbh().spr_u25D1__u232B_/* $VF was: spr◑⌫ */(outputstream, (char)i, file1.getName(), new Date(file1.lastModified()), abyte);
      spr_u253B__u2326_/* $VF was: spr┻⌦ */(file1, outputstream1, abyte.length);
   }

   /** @deprecated */
   public static void spr_u2579__u2326_/* $VF was: spr╹⌦ */(String s) {
      spr_uFE3C_ = s;
   }

   public static int spr_u2020__u232B_/* $VF was: spr†⌫ */(String s) {
      s = sprkoe.spr_u2578__u201D_/* $VF was: spr╸” */(s);
      if (spr_u2023_.containsKey(s)) {
         return spr_u2023_.get(s);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("0>$2)5e$*p(15p"))
               .append(s)
               .append(sprwxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("T \u001bt\u0015t\u001c5\u0007<T=\u0010"))
               .toString()
         );
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u253B__u2326_/* $VF was: spr┻⌦ */(File file1, OutputStream outputstream, int i) throws IOException {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      FileInputStream fileinputstream = new FileInputStream(file1);

      try {
         FileInputStream fileinputstream1 = fileinputstream;

         int j;
         while ((j = fileinputstream1.read(abyte)) > 0) {
            fileinputstream1 = fileinputstream;
            outputstream.write(abyte, 0, j);
         }

         outputstream.close();
      } catch (Throwable throwable) {
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte, (byte)0);

         try {
            fileinputstream.close();
         } catch (IOException ioexception1) {
            throw throwable;
         }

         throw throwable;
      }

      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte, (byte)0);

      try {
         fileinputstream.close();
      } catch (IOException ioexception) {
      }
   }

   public static sprghm[] spr_u257F__u2326_/* $VF was: spr╿⌦ */(byte[] abyte) throws sprtqg {
      sprktm sprktmx;
      sprktm sprktmx__local355_14;
      try {
         sprszm sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte);
         sprktmx__local355_14 = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
         sprktmx__local355_14 = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
      } catch (RuntimeException runtimeexception) {
         throw new sprtqg(sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" (&55$,?+p!5&?!9+7e#,7+11%75"), runtimeexception);
      }

      sprghm[] asprghm = new sprghm[2];
      boolean flag = true;
      boolean flag1 = false;
      asprghm[0] = new sprghm(sprktmx__local355_14.spr_u2540_/* $VF was: spr╀ */());
      asprghm[1] = new sprghm(sprktmx__local355_14.spr_u2540_/* $VF was: spr╀ */());
      return asprghm;
   }

   private static /* synthetic */ boolean spr_u215A__u2326_(int arg0) {
        return arg0 >= 65 && arg0 <= 90 || arg0 >= 97 && arg0 <= 122 || arg0 >= 48 && arg0 <= 57 || arg0 == 43 || arg0 == 47 || arg0 == 13 || arg0 == 10;
    }
}
