package com.spire.presentation.packages;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class sprbhja {
   public static void spr_u215E__u2327__uFEFF__u2014_/* $VF was: spr⅞⌧﻿— */(String s, String s1) {
      if (s == null) {
         throw new sprkyja(sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */(".i(t>c\u001bo1c\u0013g0c"));
      }

      if (s1 == null) {
         throw new sprkyja(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("GdPuehOdm`Nd"));
      }

      if (s.length() == 0) {
         throw new sprquha(sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ch}c0v)\u007f}`4j8&3g0c}o.&3i)&+g1o9("), sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("PnVs@dehOdm`Nd"));
      }

      if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() == 0) {
         throw new sprquha(sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("R5c}`4j8&3g0c}o.&3i)&+g1o9("));
      }

      if (s1.length() == 0) {
         throw new sprquha(
            sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("bo\u0003dNqWx\u0003gJmF!M`Nd\u0003hP!MnW!U`OhG/"), sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("9c.r\u001bo1c\u0013g0c")
         );
      }

      if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s1).length() == 0) {
         throw new sprquha(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("UKd\u0003gJmF!M`Nd\u0003hP!MnW!U`OhG/"));
      }

      File file1 = new File(s);
      File file2 = new File(s1);
      if (!file1.exists()) {
         throw new spreeja(new StringBuilder().insert(0, sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("H2&.s>n}u2s/e8&;o1cg&")).append(s).toString(), s);
      }

      if (!file1.isFile()) {
         throw new sprwdda(new StringBuilder().insert(0, sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("``M&W!NnUd\u0003eJsFbWnQx\u0019!")).append(s).toString());
      }

      if (file2.exists()) {
         throw new sprwdda(
            new StringBuilder()
               .insert(0, sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000es>n}b4t8e)i/\u007f}g1t8g9\u007f}c%o.rg&"))
               .append(file2.getAbsolutePath())
               .toString()
         );
      }

      boolean flag = false;
      if (!file1.renameTo(file2)) {
         throw new sprwdda(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("ehOd\u0003vBr\u0003oLu\u0003lLwFe"));
      }
   }

   public static void spr_u251A__u2326__uFEFF__u2014_/* $VF was: spr┚⌦﻿— */(String s, byte[] abyte) {
      sprgfja sprgfja = spr_u252D__u215B_/* $VF was: spr┭⅛ */(s);

      try {
         sprgfja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
      } finally {
         if (sprgfja != null) {
            sprgfja.dispose();
         }
      }
   }

   public static void spr_u2595__u2326__uFEFF__u2014_/* $VF was: spr▕⌦﻿— */(String s, String s1, String s2, boolean i) {
      if (s == null) {
         throw new sprkyja(sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */(".i(t>c\u001bo1c\u0013g0c"));
      }

      if (s1 == null) {
         throw new sprkyja(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("eFrWhM`WhLoehOdm`Nd"));
      }

      if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() == 0) {
         throw new sprquha(sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */(".i(t>c\u001bo1c\u0013g0c"));
      }

      if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s1).length() == 0) {
         throw new sprquha(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("eFrWhM`WhLoehOdm`Nd"));
      }

      File file1 = new File(s);
      File file2 = new File(s1);
      File file3 = new File(s2);
      if (file1.isDirectory()) {
         String s7 = sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&6 &4u}g}b4t8e)i/\u007f");
         Object[] aobject4 = new Object[1];
         boolean flag4 = true;
         aobject4[0] = s;
         throw new sprwdda(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s7, aobject4));
      }

      if (file2.isDirectory()) {
         String s6 = sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("X1^!Jr\u0003`\u0003eJsFbWnQx");
         Object[] aobject3 = new Object[1];
         boolean flag3 = true;
         aobject3[0] = s1;
         throw new sprwdda(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s6, aobject3));
      }

      if (file3.isDirectory()) {
         String s5 = sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&6 &4u}g}b4t8e)i/\u007f");
         Object[] aobject2 = new Object[1];
         boolean flag2 = true;
         aobject2[0] = s2;
         throw new sprwdda(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s5, aobject2));
      }

      if (!file1.exists()) {
         String s4 = sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("X1^!GnFr\u0003oLu\u0003d[hPu");
         Object[] aobject1 = new Object[1];
         boolean flag1 = true;
         aobject1[0] = s;
         throw new spreeja(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s4, aobject1), s);
      }

      if (!file2.exists()) {
         String s3 = sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("&6 &9i8u}h2r}c%o.r");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = s1;
         throw new spreeja(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject), s1);
      }

      if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(file1.getAbsolutePath(), file2.getAbsolutePath())) {
         String s8 = sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("RLtQbF!BoG!GdPuJoBuJnM!BsDtNdMuP!BsF!WiF!P`Nd\u0003gJmF/");
         Object[] aobject5 = new Object[0];
         boolean flag5 = true;
         throw new sprwdda(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s8, aobject5));
      }

      spr_u2509__u2326__uFEFF__u2014_/* $VF was: spr┉⌦﻿— */(s1, s2);
      spr_u2509__u2326__uFEFF__u2014_/* $VF was: spr┉⌦﻿— */(s, s1);
      spr_u222F__u2326__uFEFF__u2014_/* $VF was: spr∯⌦﻿— */(s);
   }

   public static String spr_u2508__u2326__uFEFF__u2014_/* $VF was: spr┈⌦﻿— */(String s, sprszca sprszca) {
      spridja spridja = new spridja(s, sprszca);

      try {
         return spridja.spr_u232C__u2590_/* $VF was: spr⌬▐ */();
      } finally {
         if (spridja != null) {
            spridja.dispose();
         }
      }
   }

   public static void spr_u232B__u2326__uFEFF__u2014_/* $VF was: spr⌫⌦﻿— */(String s, String s1) {
      sprmcja sprmcja = new sprmcja(s, true);

      try {
         sprmcja.spr_u251D__u250B_/* $VF was: spr┝┋ */(s1);
      } finally {
         if (sprmcja != null) {
            sprmcja.dispose();
         }
      }
   }

   public static void spr_u250C__u2326__uFEFF__u2014_/* $VF was: spr┌⌦﻿— */(String s, String[] astring) {
      sprmcja sprmcja = new sprmcja(s);

      try {
         spr_u2476__u2326__uFEFF__u2014_/* $VF was: spr⑶⌦﻿— */(sprmcja, astring);
      } finally {
         if (sprmcja != null) {
            sprmcja.dispose();
         }
      }
   }

   public static sprgfja spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(String s) {
      return new sprgfja(s, 3, 1, 1);
   }

   public static sprmcja spr_u2022__u00A7_/* $VF was: spr•§ */(String s) {
      if (s == null) {
         throw new sprkyja("path");
      } else {
         return new sprmcja(s, true);
      }
   }

   public static String spr_u2021__u232B__uFEFF__u2014_/* $VF was: spr‡⌫﻿— */(String s) {
      spridja spridja = new spridja(s);

      try {
         return spridja.spr_u232C__u2590_/* $VF was: spr⌬▐ */();
      } finally {
         if (spridja != null) {
            spridja.dispose();
         }
      }
   }

   public static void spr_u222F__u2326__uFEFF__u2014_/* $VF was: spr∯⌦﻿— */(String s) {
      if (s == null) {
         throw new sprkyja("path");
      }

      if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() == 0) {
         throw new sprquha("path");
      }

      String s1;
      if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s1 = sprazia.spr_u2026__u2326__uFEFF__u2014_/* $VF was: spr…⌦﻿— */(s)) && !sprsyia.spr_u2547__u2516_/* $VF was: spr╇┖ */(s1)) {
         String s2 = sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ei(j9&3i)&;o3b}g}v<t)&2`}r5c}v<r5&\u007f}m{\u007f(");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = s;
         throw new sprnfja(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject));
      }

      File file1;
      if ((file1 = new File(s)).isFile() && file1.exists() && !file1.delete()) {
         throw new sprwdda(new StringBuilder().insert(0, sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("ehOd\u0003vBr\u0003oLu\u0003eFmFuFe\u0019!")).append(s).toString());
      }
   }

   public static void spr_u25CF__u2326__uFEFF__u2014_/* $VF was: spr●⌦﻿— */(String s, String s1, sprszca sprszca) {
      sprmcja sprmcja = new sprmcja(s, true, sprszca);

      try {
         sprmcja.spr_u251D__u250B_/* $VF was: spr┝┋ */(s1);
      } finally {
         if (sprmcja != null) {
            sprmcja.dispose();
         }
      }
   }

   public static byte[] spr_u2326__u2326__uFEFF__u2014_/* $VF was: spr⌦⌦﻿— */(String s) {
      sprgfja sprgfja = spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(s);

      try {
         long i;
         if ((i = sprgfja.spr_u2031__u2013_/* $VF was: spr‱– */()) > 2147483647L) {
            throw new sprwdda(sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("T8g9o3a}k2t8&)n<h}4\u001aD}q4r5&)n4u}e<j1&4u}h2r}u(v-i/r8b"));
         }

         int j = 0;
         int k = (int)i;
         byte[] abyte1 = new byte[(int)i];
         boolean flag = true;
         byte[] abyte = abyte1;
         int i1 = k;

         while (i1 > 0) {
            int l;
            if ((l = sprgfja.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, j, k)) == 0) {
               throw new sprwdda(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("voFySd@uFe\u0003dMe\u0003nE!PuQdBl"));
            }

            j += l;
            i1 = k -= l;
         }

         return abyte;
      } finally {
         if (sprgfja != null) {
            sprgfja.dispose();
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u2504__u2326__uFEFF__u2014_/* $VF was: spr┄⌦﻿— */(String s, String s1, boolean i) {
      if (s == null) {
         throw new sprkyja(sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */(".i(t>c\u001bo1c\u0013g0c"));
      }

      if (s1 == null) {
         throw new sprkyja(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("GdPuehOdm`Nd"));
      }

      if (s.length() == 0) {
         throw new sprquha(sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ch}c0v)\u007f}`4j8&3g0c}o.&3i)&+g1o9("), sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("PnVs@dehOdm`Nd"));
      }

      if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() == 0) {
         throw new sprquha(sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("R5c}`4j8&3g0c}o.&3i)&+g1o9("));
      }

      if (s1.length() == 0) {
         throw new sprquha(
            sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("bo\u0003dNqWx\u0003gJmF!M`Nd\u0003hP!MnW!U`OhG/"), sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("9c.r\u001bo1c\u0013g0c")
         );
      }

      if (sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s1).length() == 0) {
         throw new sprquha(sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("UKd\u0003gJmF!M`Nd\u0003hP!MnW!U`OhG/"));
      }

      File file1 = new File(s);
      File file2 = new File(s1);
      if (!file1.exists()) {
         throw new spreeja(new StringBuilder().insert(0, sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("@4j8E2v$<}h2&.s>n}u2s/e8&;o1cg&")).append(s).toString(), s);
      }

      if (!file1.isFile()) {
         throw new sprwdda(
            new StringBuilder().insert(0, sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("ehOd`nSx\u0019!@`M&W!@nSx\u0003eJsFbWnQx\u0019!")).append(s).toString()
         );
      }

      if (!file1.canRead()) {
         throw new sprwdda(new StringBuilder().insert(0, sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("@4j8E2v$<}u2s/e8&;o1c}o.&(h/c<b<d1cg&")).append(s).toString());
      }

      if (s.equals(s1)) {
         throw new sprwdda(new StringBuilder().insert(0, sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("``M&W!@nSx\u0003gJmF!Wn\u0003hWrBmE!\u0019!")).append(s).toString());
      }

      if (file2.isDirectory()) {
         file2 = new File(file2, file1.getName());
      }

      if (file2.exists()) {
         if (!i) {
            throw new sprwdda(
               new StringBuilder()
                  .insert(0, sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019c.r4h<r4i3&;o1c}g1t8u9\u007f}c%o.r}<"))
                  .append(file2.getAbsolutePath())
                  .toString()
            );
         }
      } else {
         String s2;
         if ((s2 = file2.getParent()) == null) {
            s2 = System.getProperty("user.dir");
         }

         File file3;
         if (!(file3 = new File(s2)).exists()) {
            throw new sprwdda(
               new StringBuilder()
                  .insert(0, sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("GJmFBLqZ;\u0003eFrWhM`WhLo\u0003eJsFbWnQx\u0003eLdPo\u0004u\u0003d[hPu\u0019!"))
                  .append(s2)
                  .toString()
            );
         }

         if (file3.isFile()) {
            throw new sprwdda(
               new StringBuilder()
                  .insert(0, sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bo1c\u001ei-\u007fg&9c.r4h<r4i3&4u}h2r}g}b4t8e)i/\u007fg&"))
                  .append(s2)
                  .toString()
            );
         }

         if (!file3.canWrite()) {
            throw new sprwdda(
               new StringBuilder()
                  .insert(0, sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("ehOd`nSx\u0019!GdPuJoBuJnM!GhQd@uLsZ!Jr\u0003tMvQhWdBcOd\u0019!"))
                  .append(s2)
                  .toString()
            );
         }
      }

      FileInputStream fileinputstream = null;
      FileOutputStream fileoutputstream = null;

      try {
         try {
            fileinputstream = new FileInputStream(file1);
            fileoutputstream = new FileOutputStream(file2);
            byte[] abyte1 = new byte[4096];
            boolean flag = true;
            byte[] abyte = abyte1;

            int j;
            while ((j = fileinputstream.read(abyte)) != -1) {
               fileoutputstream.write(abyte, 0, j);
            }
         } catch (FileNotFoundException filenotfoundexception) {
            throw new spreeja(filenotfoundexception.getMessage());
         } catch (IOException ioexception4) {
            throw new sprwdda(ioexception4.getMessage());
         }
      } catch (Throwable throwable) {
         FileOutputStream fileoutputstream2;
         label177: {
            label176:
            if (fileinputstream != null) {
               try {
                  fileinputstream.close();
               } catch (IOException ioexception2) {
                  break label176;
               }

               fileoutputstream2 = fileoutputstream;
               break label177;
            }

            fileoutputstream2 = fileoutputstream;
         }

         if (fileoutputstream2 != null) {
            try {
               fileoutputstream.close();
            } catch (IOException ioexception1) {
               throw throwable;
            }

            throw throwable;
         }

         throw throwable;
      }

      FileOutputStream fileoutputstream1;
      label184: {
         label183:
         if (fileinputstream != null) {
            try {
               fileinputstream.close();
            } catch (IOException ioexception3) {
               break label183;
            }

            fileoutputstream1 = fileoutputstream;
            break label184;
         }

         fileoutputstream1 = fileoutputstream;
      }

      if (fileoutputstream1 != null) {
         try {
            fileoutputstream.close();
         } catch (IOException ioexception) {
         }
      }
   }

   public static void spr_u2020__u232B__uFEFF__u2014_/* $VF was: spr†⌫﻿— */(String s, String s1) {
      spr_u25CF__u2326__uFEFF__u2014_/* $VF was: spr●⌦﻿— */(s, s1, sprszca.spr_u2517__u2536_/* $VF was: spr┗┶ */());
   }

   public static boolean spr_u2547__u2516_/* $VF was: spr╇┖ */(String s) {
      boolean flag = false;
      if (s == null) {
         return flag;
      }

      File file1;
      return s.length() == 0 ? flag : (file1 = new File(s)).isFile() && file1.exists();
   }

   public static void spr_u2476__u2326__uFEFF__u2014_/* $VF was: spr⑶⌦﻿— */(sprmcja sprmcja, String[] astring) {
      String[] astring1 = astring;
      int i = astring.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         String s = astring1[j];
         j++;
         sprmcja.spr_u25CD__u250A_/* $VF was: spr◍┊ */(s);
      }
   }

   public static sprmcja spr_u2582__u2326__uFEFF__u2014_/* $VF was: spr▂⌦﻿— */(String s) {
      return new sprmcja(s, false);
   }

   public static sprgfja spr_uFE3B__u232B__uFEFF__u2014_/* $VF was: spr︻⌫﻿— */(String s, int i) {
      return new sprgfja(s, i, i == 6 ? 2 : 3, 0);
   }

   public static sprgfja spr_u3180__u2326__uFEFF__u2014_/* $VF was: sprㆀ⌦﻿— */(String s, int i, int j, int k) {
      return new sprgfja(s, i, j, k);
   }

   public static String[] spr_u21AE__u232B__uFEFF__u2014_/* $VF was: spr↮⌫﻿— */(spridja spridja) {
      sprvrx sprvrx = new sprvrx();
      spridja spridjax = spridja;

      while (!spridjax.spr_u2328__u2326__uFEFF__u2014_/* $VF was: spr⌨⌦﻿— */()) {
         spridjax = spridja;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(spridja.spr_u3004__u233A_/* $VF was: spr〄⌺ */());
      }

      String[] astring = new String[0];
      boolean flag = true;
      return (java.lang.String[])sprvrx.toArray(astring);
   }

   public static void spr_u2509__u2326__uFEFF__u2014_/* $VF was: spr┉⌦﻿— */(String s, String s1) {
      spr_u2504__u2326__uFEFF__u2014_/* $VF was: spr┄⌦﻿— */(s, s1, false);
   }

   public static void spr_u2120__u2327__uFEFF__u2014_/* $VF was: spr℠⌧﻿— */(String s, String[] astring, sprszca sprszca) {
      sprmcja sprmcja = new sprmcja(s, false, sprszca);

      try {
         spr_u2476__u2326__uFEFF__u2014_/* $VF was: spr⑶⌦﻿— */(sprmcja, astring);
      } finally {
         if (sprmcja != null) {
            sprmcja.dispose();
         }
      }
   }

   public static sprgfja spr_u201C__u232B__uFEFF__u2014_/* $VF was: spr“⌫﻿— */(String s) {
      return new sprgfja(s, 4, 2, 0);
   }

   public static String[] spr_u2530__u2326__uFEFF__u2014_/* $VF was: spr┰⌦﻿— */(String s, sprszca sprszca) {
      spridja spridja = new spridja(s, sprszca);

      try {
         return spr_u21AE__u232B__uFEFF__u2014_/* $VF was: spr↮⌫﻿— */(spridja);
      } finally {
         if (spridja != null) {
            spridja.dispose();
         }
      }
   }

   public static sprgfja spr_u2507__u232B__uFEFF__u2014_/* $VF was: spr┇⌫﻿— */(String s, int i, int j) {
      return new sprgfja(s, i, j, 0);
   }

   public static String[] spr_u215E__u2326__uFEFF__u2014_/* $VF was: spr⅞⌦﻿— */(String s) {
      spridja spridja = spr_u2539__u2326__uFEFF__u2014_/* $VF was: spr┹⌦﻿— */(s);

      try {
         return spr_u21AE__u232B__uFEFF__u2014_/* $VF was: spr↮⌫﻿— */(spridja);
      } finally {
         if (spridja != null) {
            spridja.dispose();
         }
      }
   }

   public static void spr_u2155__u2326__uFEFF__u2014_/* $VF was: spr⅕⌦﻿— */(String s, String s1, sprszca sprszca) {
      sprmcja sprmcja = new sprmcja(s, true, sprszca);

      try {
         sprmcja.spr_u251D__u250B_/* $VF was: spr┝┋ */(s1);
      } finally {
         if (sprmcja != null) {
            sprmcja.dispose();
         }
      }
   }

   public static sprgfja spr_u252D__u215B_/* $VF was: spr┭⅛ */(String s) {
      return new sprgfja(s, 2, 3);
   }

   public static spridja spr_u2539__u2326__uFEFF__u2014_/* $VF was: spr┹⌦﻿— */(String s) {
      return new spridja(s);
   }

   public static void spr_u224C__u222B__uFEFF__u2014_/* $VF was: spr≌∫﻿— */(String s, String s1, String s2) {
      spr_u2595__u2326__uFEFF__u2014_/* $VF was: spr▕⌦﻿— */(s, s1, s2, false);
   }
}
