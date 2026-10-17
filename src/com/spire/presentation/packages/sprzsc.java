package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Hashtable;
import java.util.Vector;

public class sprzsc {
   public static final Integer spr_u2020_ = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(13);
   public static final byte[] spr_u2026_;
   public static final byte[] spr_u203C_;
   public static final byte[] spr_u201D_;
   public static final byte[][] spr_u2031_ = spr_u3004__u2023_/* $VF was: spr〄‣ */();

   public static void spr_u2243__uFE34_/* $VF was: spr≃︴ */(byte[] abyte, OutputStream outputstream) throws IOException {
      spr_u2018__uFE34_/* $VF was: spr‘︴ */(abyte.length);
      spr_u21C6__u2023_/* $VF was: spr⇆‣ */(abyte.length, outputstream);
      outputstream.write(abyte);
   }

   public static byte[] spr_uFE34__uFE34_(byte[] abyte, byte[] abyte1) {
      sprlc sprlcxx = spr_u2506__u2023_/* $VF was: spr┆‣ */((short)1);
      sprlc sprlcx;
      sprlc sprlcxx__local28_13 = sprlcx = spr_u2506__u2023_/* $VF was: spr┆‣ */((short)2);
      int i = sprlcxx__local28_13.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      byte[] abyte5 = new byte[sprlcxx__local28_13.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte2 = abyte5;
      byte[] abyte6 = new byte[i * 3];
      flag = true;
      byte[] abyte3 = abyte6;
      int j = 0;

      int k;
      for (int l = k = 0; l < 3; l = k) {
         byte[] abyte4 = spr_u2031_[k];
         sprlcx.spr_u2449_/* $VF was: spr⑉ */(abyte4, 0, abyte4.length);
         sprlcx.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
         sprlcx.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
         sprlcx.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
         sprlcxx__local28_13.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
         sprlcxx__local28_13.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         sprlcxx__local28_13.spr_u257E_/* $VF was: spr╾ */(abyte3, j);
         k++;
         j += i;
      }

      return abyte3;
   }

   public static Vector spr_u2121__u2022_/* $VF was: spr℡• */(Hashtable hashtable) throws IOException {
      byte[] abyte;
      return (abyte = spr_u2120__u2022_/* $VF was: spr℠• */(hashtable, spr_u2020_)) == null ? null : spr_u253B__u2023_/* $VF was: spr┻‣ */(abyte);
   }

   public static long spr_u254B__u2023_/* $VF was: spr╋‣ */(InputStream inputstream) throws IOException {
      int i = spr_u21C6__uFE34_/* $VF was: spr⇆︴ */(inputstream);
      int j = spr_u21C6__uFE34_/* $VF was: spr⇆︴ */(inputstream);
      return (i & 4294967295L) << 24 | j & 4294967295L;
   }

   public static void spr_u2590__u2023_/* $VF was: spr▐‣ */(Vector vector, boolean i, OutputStream outputstream) throws IOException {
      if (vector != null && vector.size() >= 1 && vector.size() < 32768) {
         int j;
         spr_u253C__u2023_/* $VF was: spr┼‣ */(j = 2 * vector.size());
         spr_u232E__u2023_/* $VF was: spr⌮‣ */(j, outputstream);

         int k;
         for (int l = k = 0; l < vector.size(); l = k) {
            sprzuc sprzuc = (sprzuc)vector.elementAt(k);
            if (!i && sprzuc.spr_u2046_/* $VF was: spr⁆ */() == 0) {
               throw new IllegalArgumentException(
                  sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0018>,9*#>%.\u0016'0$%\"##:e6%8%.&8>$k\u001a\u001e\u0004\u001fw\u0005\u0018\u001fw*';2*%k>%w??.w8>,9*#>%.\b*;,89>??&$k23#.98>$9"
                  )
               );
            }

            k++;
            sprzuc.spr_u251C__u2023_/* $VF was: spr├‣ */(outputstream);
         }
      } else {
         throw new IllegalArgumentException(
            sprqcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("lY>Z;E9^.N\u0018C,D*^>X.k'M$X\"^#G8\rkG>Y?\n#K=OkF.D,^#\n-X$Gk\u001bk^$\nc\u0018\u0015\u001b~\nf\nz\u0003")
         );
      }
   }

   public static sprlc spr_u203C__u2023_/* $VF was: spr‼‣ */(int i) {
      switch (i) {
         case 0:
            return new sprfzc();
         default:
            return spr_u2506__u2023_/* $VF was: spr┆‣ */(spr_u215A__u2022_/* $VF was: spr⅚• */(i));
      }
   }

   public static void spr_u252D__u2023_/* $VF was: spr┭‣ */(Hashtable hashtable, Vector vector) throws IOException {
      hashtable.put(spr_u2020_, spr_u257E__u2023_/* $VF was: spr╾‣ */(vector));
   }

   public static int spr_u232C__u2023_/* $VF was: spr⌬‣ */(byte[] abyte, int i) {
      return (abyte[i] & 0xFF) << 16 | (abyte[++i] & 0xFF) << 8 | abyte[++i] & 0xFF;
   }

   public static void spr_u258B__u2023_/* $VF was: spr▋‣ */(int i, byte[] abyte, int j) {
      abyte[j] = (byte)(i >>> 16);
      abyte[j + 1] = (byte)(i >>> 8);
      abyte[j + 2] = (byte)i;
   }

   public static boolean spr_u2026__uFE34_/* $VF was: spr…︴ */(Hashtable hashtable, Integer integer, short i) throws IOException {
      byte[] abyte;
      if ((abyte = spr_u2120__u2022_/* $VF was: spr℠• */(hashtable, integer)) == null) {
         return false;
      } else if (abyte.length != 0) {
         throw new spryad((short)i);
      } else {
         return true;
      }
   }

   public static boolean spr_u251A__u2023_/* $VF was: spr┚‣ */(long i) {
      return (i & 4294967295L) == i;
   }

   public static sprpxc spr_u2030__uFE34_/* $VF was: spr‰︴ */(InputStream inputstream) throws IOException {
      int i = inputstream.read();
      int j;
      if ((j = inputstream.read()) < 0) {
         throw new EOFException();
      } else {
         return sprpxc.spr_u21AE__u2013_/* $VF was: spr↮– */(i, j);
      }
   }

   public static Vector spr_u215F__u2022_/* $VF was: spr⅟• */(boolean i, InputStream inputstream) throws IOException {
      int j;
      if ((j = spr_u2339__uFE34_/* $VF was: spr⌹︴ */(inputstream)) >= 2 && (j & 1) == 0) {
         int k = j / 2;
         Vector vector = new Vector(k);

         int l;
         for (int i1 = l = 0; i1 < k; i1 = l) {
            sprzuc sprzuc = com.spire.presentation.packages.sprzuc.spr_u2592__uFE34_/* $VF was: spr▒︴ */(inputstream);
            if (!i && sprzuc.spr_u2046_/* $VF was: spr⁆ */() == 0) {
               throw new spryad((short)47);
            }

            l++;
            vector.addElement(sprzuc);
         }

         return vector;
      } else {
         throw new spryad((short)50);
      }
   }

   public static void spr_u222B__u2023_/* $VF was: spr∫‣ */(int i) throws IOException {
      if (!spr_u21AE__uFE34_/* $VF was: spr↮︴ */(i)) {
         throw new spryad((short)80);
      }
   }

   public static byte[] spr_u2243__u2023_/* $VF was: spr≃‣ */(sprsc sprsc, String s, byte[] abyte) {
      if (spr_u25A9__u2023_/* $VF was: spr▩‣ */(sprsc)) {
         return abyte;
      }

      sprgbd sprgbd = sprsc.spr_u21C7__uFEFF__u2014_/* $VF was: spr⇇﻿— */();
      byte[] abyte1 = sprgbd.spr_u215E__uFE34_/* $VF was: spr⅞︴ */();
      int i = sprgbd.spr_u2581__uFE34_/* $VF was: spr▁︴ */();
      return spr_u2528__u2023_/* $VF was: spr┨‣ */(sprsc, abyte1, s, abyte, i);
   }

   public static byte[] spr_u233B__u2023_/* $VF was: spr⌻‣ */(int i, InputStream inputstream) throws IOException {
      if (i < 1) {
         return spr_u2026_;
      } else {
         byte[] abyte1 = new byte[i];
         boolean flag = true;
         byte[] abyte = abyte1;
         int j;
         if ((j = sprbsa.spr_u222F__u201D_/* $VF was: spr∯” */(inputstream, abyte)) == 0) {
            return null;
         } else if (j != i) {
            throw new EOFException();
         } else {
            return abyte;
         }
      }
   }

   public static void spr_u253F__u2023_/* $VF was: spr┿‣ */(long i, byte[] abyte, int j) {
      abyte[j] = (byte)(i >>> 40);
      abyte[j + 1] = (byte)(i >>> 32);
      abyte[j + 2] = (byte)(i >>> 24);
      abyte[j + 3] = (byte)(i >>> 16);
      abyte[j + 4] = (byte)(i >>> 8);
      abyte[j + 5] = (byte)i;
   }

   public static sprlc spr_u2543__u2023_/* $VF was: spr╃‣ */(int i, sprlc sprlc) {
      switch (i) {
         case 0:
            return new sprfzc((sprfzc)sprlc);
         default:
            return spr_u2539__u2023_/* $VF was: spr┹‣ */(spr_u215A__u2022_/* $VF was: spr⅚• */(i), sprlc);
      }
   }

   public static Vector spr_u253B__u2023_/* $VF was: spr┻‣ */(byte[] abyte) throws IOException {
      if (abyte == null) {
         throw new IllegalArgumentException(sprqcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("lO3^.D8C$D\u000fK?Kl\n(K%D$^kH.\n%_'F"));
      }

      ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
      Vector vector = spr_u215F__u2022_/* $VF was: spr⅟• */(false, bytearrayinputstream);
      sprkxc.spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(bytearrayinputstream);
      return vector;
   }

   public static void spr_uFE3C__uFE34_/* $VF was: spr︼︴ */(short[] ashort, OutputStream outputstream) throws IOException {
      int i;
      for (int j = i = 0; j < ashort.length; j = i) {
         spr_u2159__u2023_/* $VF was: spr⅙‣ */(ashort[i++], outputstream);
      }
   }

   public static void spr_u253C__u2023_/* $VF was: spr┼‣ */(int i) throws IOException {
      if (!spr_u244A__u2023_/* $VF was: spr⑊‣ */(i)) {
         throw new spryad((short)80);
      }
   }

   public static void spr_u233E__u2023_/* $VF was: spr⌾‣ */(int[] aint, byte[] abyte, int i) throws IOException {
      int j;
      spr_u253C__u2023_/* $VF was: spr┼‣ */(j = 2 * aint.length);
      spr_u2545__u2023_/* $VF was: spr╅‣ */(j, abyte, i);
      spr_u222D__u2023_/* $VF was: spr∭‣ */(aint, abyte, i + 2);
   }

   public static boolean spr_u2579__u2023_/* $VF was: spr╹‣ */(int i) {
      return (i & 0xFF) == i;
   }

   public static void spr_u2533__u2023_/* $VF was: spr┳‣ */(byte[] abyte, InputStream inputstream) throws IOException {
      int i;
      if ((i = abyte.length) > 0 && i != sprbsa.spr_u222F__u201D_/* $VF was: spr∯” */(inputstream, abyte)) {
         throw new EOFException();
      }
   }

   public static byte[] spr_u2528__u2023_/* $VF was: spr┨‣ */(sprsc sprsc, byte[] abyte, String s, byte[] abyte1, int i) {
      if (sprsc.spr_u252D_/* $VF was: spr┭ */().spr_u2154__uFE34_/* $VF was: spr⅔︴ */()) {
         throw new IllegalStateException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00058k\u0007\u0019\u0011k6=6\";*5'2k1$%k\u0004\u0018\u001b=dk$.$8>$9"));
      }

      byte[] abyte2;
      byte[] abyte3 = spr_u232E__uFE34_/* $VF was: spr⌮︴ */(abyte2 = sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(s), abyte1);
      int j;
      if ((j = sprsc.spr_u21C7__uFEFF__u2014_/* $VF was: spr⇇﻿— */().spr_uFEFF__u2014__uFE3B_/* $VF was: spr﻿—︻ */()) == 0) {
         return spr_u3180__u2022_/* $VF was: sprㆀ• */(abyte, abyte2, abyte3, i);
      }

      sprlc sprlc = spr_u203C__u2023_/* $VF was: spr‼‣ */(j);
      byte[] abyte5 = new byte[i];
      boolean flag = true;
      byte[] abyte4 = abyte5;
      spr_u2580__u2023_/* $VF was: spr▀‣ */(sprlc, abyte, abyte3, abyte4);
      return abyte5;
   }

   public static void spr_u2013__uFE34_/* $VF was: spr–︴ */(sprgg sprgg, Vector vector) {
      int i;
      if (vector != null) {
         for (int j = i = 0; j < vector.size(); j = i) {
            short short1 = ((sprzuc)vector.elementAt(i)).spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */();
            i++;
            sprgg.spr_u25A6__uFEFF__u2014_/* $VF was: spr▦﻿— */(short1);
         }
      }
   }

   public static void spr_u2514__u2023_/* $VF was: spr└‣ */(short[] ashort, byte[] abyte, int i) throws IOException {
      int j;
      int k = j = 0;

      while (k < ashort.length) {
         spr_u2102__u2023_/* $VF was: sprℂ‣ */(ashort[j], abyte, i);
         k = ++j;
         i++;
      }
   }

   public static byte[] spr_u215D__u2023_/* $VF was: spr⅝‣ */(int[] aint) throws IOException {
      int i = 2 * aint.length;
      byte[] abyte1 = new byte[2 + i];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u233E__u2023_/* $VF was: spr⌾‣ */(aint, abyte, 0);
      return abyte;
   }

   public static void spr_u2109__u2023_/* $VF was: spr℉‣ */(int[] aint, OutputStream outputstream) throws IOException {
      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         spr_u232E__u2023_/* $VF was: spr⌮‣ */(aint[i++], outputstream);
      }
   }

   public static void spr_u2102__u2023_/* $VF was: sprℂ‣ */(short i, byte[] abyte, int j) {
      abyte[j] = (byte)i;
   }

   static {
      byte[] abyte = new byte[0];
      boolean flag = true;
      spr_u2026_ = abyte;
      abyte = new byte[4];
      flag = true;
      abyte[0] = 67;
      abyte[1] = 76;
      abyte[2] = 78;
      abyte[3] = 84;
      spr_u203C_ = abyte;
      abyte = new byte[4];
      flag = true;
      abyte[0] = 83;
      abyte[1] = 82;
      abyte[2] = 86;
      abyte[3] = 82;
      spr_u201D_ = abyte;
   }

   public static sprvva spr_u232B__u2023_/* $VF was: spr⌫‣ */(byte[] abyte) throws IOException {
      sprgle sprgle;
      sprvva sprvva = (sprgle = new sprgle(abyte)).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      if (null == sprvva) {
         throw new spryad((short)50);
      } else if (null != sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) {
         throw new spryad((short)50);
      } else {
         return sprvva;
      }
   }

   public static void spr_u06E9__uFE34_/* $VF was: spr۩︴ */(long i) throws IOException {
      if (!spr_u2542__u2023_/* $VF was: spr╂‣ */(i)) {
         throw new spryad((short)80);
      }
   }

   public static byte[] spr_u2154__u2023_/* $VF was: spr⅔‣ */(InputStream inputstream) throws IOException {
      return spr_u2511__u2023_/* $VF was: spr┑‣ */(spr_u21C6__uFE34_/* $VF was: spr⇆︴ */(inputstream), inputstream);
   }

   public static int spr_u21A0__uFE34_/* $VF was: spr↠︴ */(InputStream inputstream) throws IOException {
      int i = inputstream.read();
      int j;
      if ((j = inputstream.read()) < 0) {
         throw new EOFException();
      } else {
         return i << 8 | j;
      }
   }

   public static void spr_uFEFF__u2014__u2023_/* $VF was: spr﻿—‣ */(sprpxc sprpxc, byte[] abyte, int i) {
      abyte[i] = (byte)sprpxc.spr_u2476__uFE34_/* $VF was: spr⑶︴ */();
      abyte[i + 1] = (byte)sprpxc.spr_u25A2__uFE34_/* $VF was: spr▢︴ */();
   }

   public static int spr_u2154__u2022_/* $VF was: spr⅔• */(byte[] abyte, int i) {
      return (abyte[i] & 0xFF) << 8 | abyte[++i] & 0xFF;
   }

   public static void spr_u2440__u2023_/* $VF was: spr⑀‣ */(byte[] abyte, OutputStream outputstream) throws IOException {
      spr_u253C__u2023_/* $VF was: spr┼‣ */(abyte.length);
      spr_u232E__u2023_/* $VF was: spr⌮‣ */(abyte.length, outputstream);
      outputstream.write(abyte);
   }

   public static void spr_u222D__u2023_/* $VF was: spr∭‣ */(int[] aint, byte[] abyte, int i) throws IOException {
      int j;
      int k = j = 0;

      while (k < aint.length) {
         spr_u2545__u2023_/* $VF was: spr╅‣ */(aint[j], abyte, i);
         k = ++j;
         i += 2;
      }
   }

   public static void spr_u222B__uFE34_/* $VF was: spr∫︴ */(short[] ashort, OutputStream outputstream) throws IOException {
      spr_u2018__uFE34_/* $VF was: spr‘︴ */(ashort.length);
      spr_u21C6__u2023_/* $VF was: spr⇆‣ */(ashort.length, outputstream);
      spr_uFE3C__uFE34_/* $VF was: spr︼︴ */(ashort, outputstream);
   }

   public static void spr_u3028__u2023_/* $VF was: spr〨‣ */(long i, OutputStream outputstream) throws IOException {
      outputstream.write((byte)(i >>> 40));
      outputstream.write((byte)(i >>> 32));
      outputstream.write((byte)(i >>> 24));
      outputstream.write((byte)(i >>> 16));
      outputstream.write((byte)(i >>> 8));
      outputstream.write((byte)i);
   }

   public static void spr_u3027__u2022_/* $VF was: spr〧• */(long i, byte[] abyte, int j) {
      abyte[j] = (byte)(i >>> 56);
      abyte[j + 1] = (byte)(i >>> 48);
      abyte[j + 2] = (byte)(i >>> 40);
      abyte[j + 3] = (byte)(i >>> 32);
      abyte[j + 4] = (byte)(i >>> 24);
      abyte[j + 5] = (byte)(i >>> 16);
      abyte[j + 6] = (byte)(i >>> 8);
      abyte[j + 7] = (byte)i;
   }

   public static boolean spr_u25A7__u2023_/* $VF was: spr▧‣ */(int i) throws IOException {
      return 2 == spr_u21C7__uFE34_/* $VF was: spr⇇︴ */(i);
   }

   public static short[] spr_u224B__u2023_/* $VF was: spr≋‣ */(int i, InputStream inputstream) throws IOException {
      short[] ashort1 = new short[i];
      short short1 = 1;
      short[] ashort = ashort1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         short1 = spr_u2327__u2023_/* $VF was: spr⌧‣ */(inputstream);
         j++;
         ashort[l] = short1;
      }

      return ashort;
   }

   public static void spr_u2500__u2023_/* $VF was: spr─‣ */(byte[] abyte, OutputStream outputstream) throws IOException {
      spr_u222B__u2023_/* $VF was: spr∫‣ */(abyte.length);
      spr_u322E__u20DE__u2023_/* $VF was: spr㈮⃞‣ */(abyte.length, outputstream);
      outputstream.write(abyte);
   }

   public static int spr_u2339__uFE34_/* $VF was: spr⌹︴ */(InputStream inputstream) throws IOException {
      int i = inputstream.read();
      int j;
      if ((j = inputstream.read()) < 0) {
         throw new EOFException();
      } else {
         return i << 8 | j;
      }
   }

   public static boolean spr_u25A6__u2022_/* $VF was: spr▦• */(short i) {
      switch (i) {
         case 1:
         case 2:
         case 64:

            return true;
         default:
            return false;
      }
   }

   public static byte[] spr_u222F__uFE34_/* $VF was: spr∯︴ */(short[] ashort) throws IOException {
      byte[] abyte1 = new byte[1 + ashort.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      spr_u2103__u2023_/* $VF was: spr℃‣ */(ashort, abyte, 0);
      return abyte;
   }

   public static Vector spr_u2578__u2023_/* $VF was: spr╸‣ */() {
      return spr_u00AE__uFE34_/* $VF was: spr®︴ */(new sprzuc((short)2, (short)3));
   }

   public static short spr_u2121__u2023_/* $VF was: spr℡‣ */(sprbbd sprbbd, sprbbd sprbbd2) throws IOException {
      if (sprbbd.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         return -1;
      }

      sprcge sprcge;
      sprdce sprdce = (sprcge = sprbbd.spr_u250A__uFE3B_/* $VF was: spr┊︻ */(0)).spr_u2503__u203B_/* $VF was: spr┃※ */();

      try {
         sprhgb sprhgb;
         if ((sprhgb = sprhcd.spr_u322B__u20E1__u2023_/* $VF was: spr㈫⃡‣ */(sprdce)).spr_uFEFF__u2014__u2046_/* $VF was: spr﻿—⁆ */()) {
            throw new spryad((short)80);
         }

         if (sprhgb instanceof sprmtc) {
            spr_u258C__u2023_/* $VF was: spr▌‣ */(sprcge, 128);
            return 1;
         }

         if (sprhgb instanceof spruld) {
            spr_u258C__u2023_/* $VF was: spr▌‣ */(sprcge, 128);
            return 2;
         }

         if (sprhgb instanceof sprwmd) {
            spr_u258C__u2023_/* $VF was: spr▌‣ */(sprcge, 128);
            return 64;
         }
      } catch (Exception exception) {
      }

      throw new spryad((short)43);
   }

   public static boolean spr_u244A__u2023_/* $VF was: spr⑊‣ */(int i) {
      return (i & 65535) == i;
   }

   public static sprtzd spr_u233A__u2023_/* $VF was: spr⌺‣ */(short i) {
      switch (i) {
         case 1:

            return sprm.spr_u2022_;
         case 2:
            return sprs.spr_u222D_;
         case 3:
            return sprdg.spr_uFE34_;
         case 4:
            return sprdg.spr_u201C_;
         case 5:
            return sprdg.spr_u00B6_;
         case 6:
            return sprdg.spr_u2122_;
         default:
            throw new IllegalArgumentException(sprqcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("_%A%E<Dkb*Y#k'M$X\"^#G"));
      }
   }

   public static void spr_u2103__u2023_/* $VF was: spr℃‣ */(short[] ashort, byte[] abyte, int i) throws IOException {
      spr_u2018__uFE34_/* $VF was: spr‘︴ */(ashort.length);
      spr_u2509__u2023_/* $VF was: spr┉‣ */(ashort.length, abyte, i);
      spr_u2514__u2023_/* $VF was: spr└‣ */(ashort, abyte, i + 1);
   }

   public static sprzc spr_u2556__u2023_/* $VF was: spr╖‣ */(byte[] abyte, spruuc spruuc) {
      return new sprirc(abyte, spruuc);
   }

   public static byte[] spr_u257E__u2023_/* $VF was: spr╾‣ */(Vector vector) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      spr_u2590__u2023_/* $VF was: spr▐‣ */(vector, false, bytearrayoutputstream);
      return bytearrayoutputstream.toByteArray();
   }

   public static byte[] spr_u222F__u2023_/* $VF was: spr∯‣ */(sprsc sprsc, byte[] abyte) {
      sprgbd sprgbd;
      byte[] abyte1 = spr_u232E__uFE34_/* $VF was: spr⌮︴ */((sprgbd = sprsc.spr_u21C7__uFEFF__u2014_/* $VF was: spr⇇﻿— */()).spr_u257A__uFE34_/* $VF was: spr╺︴ */(), sprgbd.spr_u2544__uFE34_/* $VF was: spr╄︴ */());
      return spr_u25A9__u2023_/* $VF was: spr▩‣ */(sprsc) ? spr_uFE34__uFE34_(abyte, abyte1) : spr_u2528__u2023_/* $VF was: spr┨‣ */(sprsc, abyte, "master secret", abyte1, 48);
   }

   public static boolean spr_u322D__u20DF__u2022_/* $VF was: spr㈭⃟• */(long i) {
      return true;
   }

   public static boolean spr_u250E__u2023_/* $VF was: spr┎‣ */(int i) throws IOException {
      return 0 == spr_u21C7__uFE34_/* $VF was: spr⇇︴ */(i);
   }

   public static byte[] spr_u2122__u2023_/* $VF was: spr™‣ */(InputStream inputstream) throws IOException {
      return spr_u2511__u2023_/* $VF was: spr┑‣ */(spr_u2339__uFE34_/* $VF was: spr⌹︴ */(inputstream), inputstream);
   }

   public static byte[] spr_u2120__u2022_/* $VF was: spr℠• */(Hashtable hashtable, Integer integer) {
      return hashtable == null ? null : (byte[])hashtable.get(integer);
   }

   public static void spr_u2328__uFE34_/* $VF was: spr⌨︴ */(long i) throws IOException {
      if (!spr_u322D__u20DF__u2022_/* $VF was: spr㈭⃟• */(i)) {
         throw new spryad((short)80);
      }
   }

   public static long spr_u253E__u2023_/* $VF was: spr┾‣ */(InputStream inputstream) throws IOException {
      int i = inputstream.read();
      int j = inputstream.read();
      int k = inputstream.read();
      int l;
      if ((l = inputstream.read()) < 0) {
         throw new EOFException();
      } else {
         return (i << 2 | j << 16 | k << 8 | l) & 4294967295L;
      }
   }

   public static boolean spr_u21AE__uFE34_/* $VF was: spr↮︴ */(int i) {
      return (i & 16777215) == i;
   }

   public static byte[] spr_u3180__u2022_/* $VF was: sprㆀ• */(byte[] abyte, byte[] abyte1, byte[] abyte2, int i) {
      int j;
      byte[] abyte7 = new byte[j = (abyte.length + 1) / 2];
      byte b0 = 1;
      byte[] abyte3 = abyte7;
      abyte7 = new byte[j];
      byte[] abyte4 = abyte7;
      System.arraycopy(abyte, 0, abyte3, 0, j);
      System.arraycopy(abyte, abyte.length - j, abyte4, 0, j);
      abyte7 = new byte[i];
      byte[] abyte5 = abyte7;
      abyte7 = new byte[i];
      byte[] abyte6 = abyte7;
      spr_u2580__u2023_/* $VF was: spr▀‣ */(spr_u2506__u2023_/* $VF was: spr┆‣ */((short)1), abyte3, abyte2, abyte5);
      spr_u2580__u2023_/* $VF was: spr▀‣ */(spr_u2506__u2023_/* $VF was: spr┆‣ */((short)2), abyte4, abyte2, abyte6);

      int k;
      for (int l = k = 0; l < i; l = k) {
         int i1 = k;
         b0 = (byte)(abyte5[k] ^ abyte6[k]);
         k++;
         abyte5[i1] = b0;
      }

      return abyte5;
   }

   public static boolean spr_u2540__u2023_/* $VF was: spr╀‣ */(int i) throws IOException {
      return 1 == spr_u21C7__uFE34_/* $VF was: spr⇇︴ */(i);
   }

   public static boolean spr_u00AC__u2023_/* $VF was: spr¬‣ */(long i) {
      return (i & 16777215L) == i;
   }

   public static boolean spr_u25A9__u2023_/* $VF was: spr▩‣ */(sprsc sprsc) {
      return sprsc.spr_u252D_/* $VF was: spr┭ */().spr_u2154__uFE34_/* $VF was: spr⅔︴ */();
   }

   public static int spr_u2535__u2023_/* $VF was: spr┵‣ */(byte[] abyte, int i) throws IOException {
      return abyte[i] << 8 | abyte[i + 1];
   }

   public static byte[] spr_u2511__u2023_/* $VF was: spr┑‣ */(int i, InputStream inputstream) throws IOException {
      if (i < 1) {
         return spr_u2026_;
      } else {
         byte[] abyte1 = new byte[i];
         boolean flag = true;
         byte[] abyte = abyte1;
         if (i != sprbsa.spr_u222F__u201D_/* $VF was: spr∯” */(inputstream, abyte)) {
            throw new EOFException();
         } else {
            return abyte;
         }
      }
   }

   public static void spr_u2505__u2023_/* $VF was: spr┅‣ */(long i, OutputStream outputstream) throws IOException {
      outputstream.write((byte)(i >>> 24));
      outputstream.write((byte)(i >>> 16));
      outputstream.write((byte)(i >>> 8));
      outputstream.write((byte)i);
   }

   public static void spr_u3028__u2022_/* $VF was: spr〨• */(byte[] abyte, int i) {
      int j = (int)(System.currentTimeMillis() / 1000L);
      abyte[i] = (byte)(j >>> 24);
      abyte[i + 1] = (byte)(j >>> 16);
      abyte[i + 2] = (byte)(j >>> 8);
      abyte[i + 3] = (byte)j;
   }

   public static Vector spr_u2534__u2023_/* $VF was: spr┴‣ */() {
      return spr_u00AE__uFE34_/* $VF was: spr®︴ */(new sprzuc((short)2, (short)2));
   }

   public static void spr_u2030__u2023_/* $VF was: spr‰‣ */(long i) throws IOException {
      if (!spr_u251A__u2023_/* $VF was: spr┚‣ */(i)) {
         throw new spryad((short)80);
      }
   }

   public static sprlc spr_u2506__u2023_/* $VF was: spr┆‣ */(short i) {
      switch (i) {
         case 1:
            return new sprfmd();
         case 2:
            return new sprlid();
         case 3:
            return new sprued();
         case 4:
            return new sprtfd();
         case 5:
            return new sproed();
         case 6:
            return new sprvhd();
         default:
            throw new IllegalArgumentException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"%<%8<9k\u001f*$#\u0016'0$%\"##:"));
      }
   }

   public static boolean spr_u2109__u2022_/* $VF was: spr℉• */(long i) {
      return (i & 255L) == i;
   }

   public static void spr_u2159__u2023_/* $VF was: spr⅙‣ */(short i, OutputStream outputstream) throws IOException {
      outputstream.write(i);
   }

   public static boolean spr_u201D__u2023_/* $VF was: spr”‣ */(long i) {
      return (i & 65535L) == i;
   }

   public static byte[] spr_u257F__u2023_/* $VF was: spr╿‣ */(byte[] abyte) throws IOException {
      spr_u2018__uFE34_/* $VF was: spr‘︴ */(abyte.length);
      return sprzra.spr_u233E__u201D_/* $VF was: spr⌾” */(abyte, (byte)abyte.length);
   }

   public static void spr_u2580__u2023_/* $VF was: spr▀‣ */(sprlc sprlc, byte[] abyte, byte[] abyte1, byte[] abyte2) {
      sprced sprced = new sprced(sprlc);
      sprced.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(new sprnld(abyte));
      byte[] abyte3 = abyte1;
      int i = sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      int j = (abyte2.length + i - 1) / i;
      byte[] abyte7 = new byte[sprced.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      int i1 = 1;
      byte[] abyte4 = abyte7;
      byte[] abyte6 = new byte[sprced.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      byte[] abyte5 = abyte6;

      int k;
      for (int l = k = 0; l < j; l = k) {
         sprced.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
         sprced.spr_u257E_/* $VF was: spr╾ */(abyte4, 0);
         abyte3 = abyte4;
         sprced.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
         sprced.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
         sprced.spr_u257E_/* $VF was: spr╾ */(abyte5, 0);
         i1 = i * k;
         int j1 = abyte2.length;
         int k1 = i * k;
         k++;
         System.arraycopy(abyte5, 0, abyte2, i1, Math.min(i, j1 - k1));
      }
   }

   public static void spr_u322E__u20DE__u2023_/* $VF was: spr㈮⃞‣ */(int i, OutputStream outputstream) throws IOException {
      outputstream.write((byte)(i >>> 16));
      outputstream.write((byte)(i >>> 8));
      outputstream.write((byte)i);
   }

   public static boolean spr_u2553__u2023_/* $VF was: spr╓‣ */(sprsc sprsc) {
      return sprpxc.spr_u201C_.spr_u2514__uFE3B_/* $VF was: spr└︻ */(sprsc.spr_u252D_/* $VF was: spr┭ */().spr_u2588__uFE34_/* $VF was: spr█︴ */());
   }

   public static byte[] spr_u250B__u2023_/* $VF was: spr┋‣ */(byte[] abyte, byte[] abyte1, int i) {
      sprlc sprlcxx = spr_u2506__u2023_/* $VF was: spr┆‣ */((short)1);
      sprlc sprlcx;
      sprlc sprlcxx__local767_13 = sprlcx = spr_u2506__u2023_/* $VF was: spr┆‣ */((short)2);
      int j = sprlcxx__local767_13.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */();
      byte[] abyte6 = new byte[sprlcxx__local767_13.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte2 = abyte6;
      byte[] abyte7 = new byte[i + j];
      flag = true;
      byte[] abyte3 = abyte7;
      int k = 0;

      int l;
      for (int i1 = l = 0; i1 < i; i1 = l) {
         byte[] abyte4 = spr_u2031_[k];
         sprlcx.spr_u2449_/* $VF was: spr⑉ */(abyte4, 0, abyte4.length);
         sprlcx.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
         sprlcx.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
         sprlcx.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
         sprlcxx__local767_13.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
         sprlcxx__local767_13.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         sprlcxx__local767_13.spr_u257E_/* $VF was: spr╾ */(abyte3, l);
         k++;
         l += j;
      }

      byte[] abyte8 = new byte[i];
      flag = true;
      byte[] abyte5 = abyte8;
      System.arraycopy(abyte3, 0, abyte5, 0, i);
      return abyte5;
   }

   public static void spr_u2242__uFE34_/* $VF was: spr≂︴ */(long i) throws IOException {
      if (!spr_u201D__u2023_/* $VF was: spr”‣ */(i)) {
         throw new spryad((short)80);
      }
   }

   public static int spr_u21C7__uFE34_/* $VF was: spr⇇︴ */(int i) throws IOException {
      switch (spr_u2516__u2023_/* $VF was: spr┖‣ */(i)) {
         case 1:
         case 2:
         case 100:
         case 101:

            return 0;
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 12:
         case 13:
         case 14:
            return 1;
         case 10:
         case 11:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 102:
            return 2;
         case 21:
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
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 67:
         case 68:
         case 69:
         case 70:
         case 71:
         case 72:
         case 73:
         case 74:
         case 75:
         case 76:
         case 77:
         case 78:
         case 79:
         case 80:
         case 81:
         case 82:
         case 83:
         case 84:
         case 85:
         case 86:
         case 87:
         case 88:
         case 89:
         case 90:
         case 91:
         case 92:
         case 93:
         case 94:
         case 95:
         case 96:
         case 97:
         case 98:
         case 99:
         default:
            throw new spryad((short)80);
      }
   }

   public static void spr_u2584__u2023_/* $VF was: spr▄‣ */(long i, byte[] abyte, int j) {
      abyte[j] = (byte)(i >>> 24);
      abyte[j + 1] = (byte)(i >>> 16);
      abyte[j + 2] = (byte)(i >>> 8);
      abyte[j + 3] = (byte)i;
   }

   public static void spr_u21C6__u2023_/* $VF was: spr⇆‣ */(int i, OutputStream outputstream) throws IOException {
      outputstream.write(i);
   }

   public static void spr_u21AE__u2023_/* $VF was: spr↮‣ */(long i) throws IOException {
      if (!spr_u2109__u2022_/* $VF was: spr℉• */(i)) {
         throw new spryad((short)80);
      }
   }

   public static void spr_u322C__u20DD__u2022_/* $VF was: spr㈬⃝• */(sprpxc sprpxc, OutputStream outputstream) throws IOException {
      outputstream.write(sprpxc.spr_u2476__uFE34_/* $VF was: spr⑶︴ */());
      outputstream.write(sprpxc.spr_u25A2__uFE34_/* $VF was: spr▢︴ */());
   }

   public static boolean spr_u25A2__u2023_/* $VF was: spr▢‣ */(int i, sprpxc sprpxc) {
      return spr_u215B__u2022_/* $VF was: spr⅛• */(i).spr_u2514__uFE3B_/* $VF was: spr└︻ */(sprpxc.spr_u2588__uFE34_/* $VF was: spr█︴ */());
   }

   public static void spr_uFE34__u2023_/* $VF was: spr︴‣ */(int[] aint, OutputStream outputstream) throws IOException {
      int i;
      spr_u253C__u2023_/* $VF was: spr┼‣ */(i = 2 * aint.length);
      spr_u232E__u2023_/* $VF was: spr⌮‣ */(i, outputstream);
      spr_u2109__u2023_/* $VF was: spr℉‣ */(aint, outputstream);
   }

   public static short spr_u2327__u2023_/* $VF was: spr⌧‣ */(InputStream inputstream) throws IOException {
      int i;
      if ((i = inputstream.read()) < 0) {
         throw new EOFException();
      } else {
         return (short)i;
      }
   }

   public static sprpxc spr_u215B__u2022_/* $VF was: spr⅛• */(int i) {
      switch (i) {
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 103:
         case 104:
         case 105:
         case 106:
         case 107:
         case 156:
         case 157:
         case 158:
         case 159:
         case 160:
         case 161:
         case 162:
         case 163:
         case 164:
         case 165:
         case 168:
         case 169:
         case 170:
         case 171:
         case 172:
         case 173:
         case 186:
         case 187:
         case 188:
         case 189:
         case 190:
         case 191:
         case 192:
         case 193:
         case 194:
         case 195:
         case 196:
         case 197:
         case 49187:
         case 49188:
         case 49189:
         case 49190:
         case 49191:
         case 49192:
         case 49193:
         case 49194:
         case 49195:
         case 49196:
         case 49197:
         case 49198:
         case 49199:
         case 49200:
         case 49201:
         case 49202:
         case 49266:
         case 49267:
         case 49268:
         case 49269:
         case 49270:
         case 49271:
         case 49272:
         case 49273:
         case 49274:
         case 49275:
         case 49276:
         case 49277:
         case 49278:
         case 49279:
         case 49280:
         case 49281:
         case 49282:
         case 49283:
         case 49284:
         case 49285:
         case 49286:
         case 49287:
         case 49288:
         case 49289:
         case 49290:
         case 49291:
         case 49292:
         case 49293:
         case 49294:
         case 49295:
         case 49296:
         case 49297:
         case 49298:
         case 49299:
         case 49308:
         case 49309:
         case 49310:
         case 49311:
         case 49312:
         case 49313:
         case 49314:
         case 49315:
         case 49316:
         case 49317:
         case 49318:
         case 49319:
         case 49320:
         case 49321:
         case 49322:
         case 49323:
         case 52243:
         case 52244:
         case 52245:

            return sprpxc.spr_u201C_;
         default:
            return sprpxc.spr_u2020_;
      }
   }

   public static void spr_u2545__u2023_/* $VF was: spr╅‣ */(int i, byte[] abyte, int j) {
      abyte[j] = (byte)(i >>> 8);
      abyte[j + 1] = (byte)i;
   }

   public static byte[] spr_u257A__u2023_/* $VF was: spr╺‣ */(sprsc sprsc, int i) {
      sprgbd sprgbdx;
      sprgbd sprgbdx__local1083_14 = sprgbdx = sprsc.spr_u21C7__uFEFF__u2014_/* $VF was: spr⇇﻿— */();
      byte[] abyte = sprgbdx__local1083_14.spr_u215E__uFE34_/* $VF was: spr⅞︴ */();
      byte[] abyte1 = spr_u232E__uFE34_/* $VF was: spr⌮︴ */(sprgbdx__local1083_14.spr_u2544__uFE34_/* $VF was: spr╄︴ */(), sprgbdx__local1083_14.spr_u257A__uFE34_/* $VF was: spr╺︴ */());
      return spr_u25A9__u2023_/* $VF was: spr▩‣ */(sprsc)
         ? spr_u250B__u2023_/* $VF was: spr┋‣ */(abyte, abyte1, i)
         : spr_u2528__u2023_/* $VF was: spr┨‣ */(sprsc, abyte, "key expansion", abyte1, i);
   }

   public static int[] spr_u2524__u2023_/* $VF was: spr┤‣ */(int i, InputStream inputstream) throws IOException {
      int[] aint1 = new int[i];
      int i1 = 1;
      int[] aint = aint1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         i1 = spr_u2339__uFE34_/* $VF was: spr⌹︴ */(inputstream);
         j++;
         aint[l] = i1;
      }

      return aint;
   }

   public static void spr_u2018__uFE34_/* $VF was: spr‘︴ */(int i) throws IOException {
      if (!spr_u2579__u2023_/* $VF was: spr╹‣ */(i)) {
         throw new spryad((short)80);
      }
   }

   public static boolean spr_u252E__u2023_/* $VF was: spr┮‣ */(sprsc sprsc) {
      return sprpxc.spr_u2026_.spr_u2514__uFE3B_/* $VF was: spr└︻ */(sprsc.spr_u252D_/* $VF was: spr┭ */().spr_u2588__uFE34_/* $VF was: spr█︴ */());
   }

   public static void spr_u232E__u2023_/* $VF was: spr⌮‣ */(int i, OutputStream outputstream) throws IOException {
      outputstream.write(i >>> 8);
      outputstream.write(i);
   }

   public static int spr_u21C6__uFE34_/* $VF was: spr⇆︴ */(InputStream inputstream) throws IOException {
      int i = inputstream.read();
      int j = inputstream.read();
      int k;
      if ((k = inputstream.read()) < 0) {
         throw new EOFException();
      } else {
         return i << 16 | j << 8 | k;
      }
   }

   public static boolean spr_u2444__u2023_/* $VF was: spr⑄‣ */(sprpxc sprpxc) {
      return sprpxc.spr_u201C_.spr_u2514__uFE3B_/* $VF was: spr└︻ */(sprpxc.spr_u2588__uFE34_/* $VF was: spr█︴ */());
   }

   public static void spr_u258C__u2023_/* $VF was: spr▌‣ */(sprcge sprcge, int i) throws IOException {
      sprszd sprszd;
      sprzfe sprzfe;
      if ((sprszd = sprcge.spr_u232D__u21AE_/* $VF was: spr⌭↮ */().spr_u25A1__u201D_/* $VF was: spr□” */()) != null
         && (sprzfe = com.spire.presentation.packages.sprzfe.spr_u2521__u201C_/* $VF was: spr┡“ */(sprszd)) != null
         && (sprzfe.spr_u00A7__u00AC_/* $VF was: spr§¬ */()[0] & 255 & i) != i) {
         throw new spryad((short)46);
      }
   }

   public static void spr_u2509__u2023_/* $VF was: spr┉‣ */(int i, byte[] abyte, int j) {
      abyte[j] = (byte)i;
   }

   public static void spr_u2581__u2023_/* $VF was: spr▁‣ */(short i) throws IOException {
      if (!spr_u2026__u2023_/* $VF was: spr…‣ */((short)i)) {
         throw new spryad((short)80);
      }
   }

   public static byte[] spr_u232E__uFE34_/* $VF was: spr⌮︴ */(byte[] abyte, byte[] abyte1) {
      byte[] abyte3 = new byte[abyte.length + abyte1.length];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      System.arraycopy(abyte, 0, abyte2, 0, abyte.length);
      System.arraycopy(abyte1, 0, abyte2, abyte.length, abyte1.length);
      return abyte2;
   }

   public static int spr_u2516__u2023_/* $VF was: spr┖‣ */(int i) throws IOException {
      switch (i) {
         case 1:

            return 0;
         case 2:
         case 44:
         case 45:
         case 46:
         case 49153:
         case 49158:
         case 49163:
         case 49168:
         case 49209:
            return 0;
         case 4:
         case 24:
            return 2;
         case 5:
         case 138:
         case 142:
         case 146:
         case 49154:
         case 49159:
         case 49164:
         case 49169:
         case 49174:
         case 49203:
            return 2;
         case 10:
         case 13:
         case 16:
         case 19:
         case 22:
         case 139:
         case 143:
         case 147:
         case 49155:
         case 49160:
         case 49165:
         case 49170:
         case 49178:
         case 49179:
         case 49180:
         case 49204:
            return 7;
         case 47:
         case 48:
         case 49:
         case 50:
         case 51:
         case 140:
         case 144:
         case 148:
         case 49156:
         case 49161:
         case 49166:
         case 49171:
         case 49181:
         case 49182:
         case 49183:
         case 49205:
            return 8;
         case 53:
         case 54:
         case 55:
         case 56:
         case 57:
         case 141:
         case 145:
         case 149:
         case 49157:
         case 49162:
         case 49167:
         case 49172:
         case 49184:
         case 49185:
         case 49186:
         case 49206:
            return 9;
         case 59:
         case 176:
         case 180:
         case 184:
         case 49210:
            return 0;
         case 60:
         case 62:
         case 63:
         case 64:
         case 103:
         case 174:
         case 178:
         case 182:
         case 49187:
         case 49189:
         case 49191:
         case 49193:
         case 49207:
            return 8;
         case 61:
         case 104:
         case 105:
         case 106:
         case 107:
            return 9;
         case 65:
         case 66:
         case 67:
         case 68:
         case 69:
            return 12;
         case 132:
         case 133:
         case 134:
         case 135:
         case 136:
            return 13;
         case 150:
         case 151:
         case 152:
         case 153:
         case 154:
            return 14;
         case 156:
         case 158:
         case 160:
         case 162:
         case 164:
         case 168:
         case 170:
         case 172:
         case 49195:
         case 49197:
         case 49199:
         case 49201:
            return 10;
         case 157:
         case 159:
         case 161:
         case 163:
         case 165:
         case 169:
         case 171:
         case 173:
         case 49196:
         case 49198:
         case 49200:
         case 49202:
            return 11;
         case 175:
         case 179:
         case 183:
         case 49188:
         case 49190:
         case 49192:
         case 49194:
         case 49208:
            return 9;
         case 177:
         case 181:
         case 185:
         case 49211:
            return 0;
         case 186:
         case 187:
         case 188:
         case 189:
         case 190:
         case 49266:
         case 49268:
         case 49270:
         case 49272:
         case 49300:
         case 49302:
         case 49304:
         case 49306:
            return 12;
         case 192:
         case 193:
         case 194:
         case 195:
         case 196:
            return 13;
         case 49267:
         case 49269:
         case 49271:
         case 49273:
         case 49301:
         case 49303:
         case 49305:
         case 49307:
            return 13;
         case 49274:
         case 49276:
         case 49278:
         case 49280:
         case 49282:
         case 49286:
         case 49288:
         case 49290:
         case 49292:
         case 49294:
         case 49296:
         case 49298:
            return 19;
         case 49275:
         case 49277:
         case 49279:
         case 49281:
         case 49283:
         case 49287:
         case 49289:
         case 49291:
         case 49293:
         case 49295:
         case 49297:
         case 49299:
            return 20;
         case 49308:
         case 49310:
         case 49316:
         case 49318:
            return 15;
         case 49309:
         case 49311:
         case 49317:
         case 49319:
            return 17;
         case 49312:
         case 49314:
         case 49320:
         case 49322:
            return 16;
         case 49313:
         case 49315:
         case 49321:
         case 49323:
            return 18;
         case 52243:
         case 52244:
         case 52245:
            return 102;
         case 58384:
         case 58386:
         case 58388:
         case 58390:
         case 58392:
         case 58394:
         case 58396:
         case 58398:
            return 100;
         case 58385:
         case 58387:
         case 58389:
         case 58391:
         case 58393:
         case 58395:
         case 58397:
         case 58399:
            return 101;
         default:
            throw new spryad((short)80);
      }
   }

   public static byte[] spr_u2122__u2023_/* $VF was: spr™‣ */(byte[] abyte, String s, byte[] abyte1, int i) {
      byte[] abyte2;
      byte[] abyte3 = spr_u232E__uFE34_/* $VF was: spr⌮︴ */(abyte2 = sprywa.spr_u215D__u201D_/* $VF was: spr⅝” */(s), abyte1);
      return spr_u3180__u2022_/* $VF was: sprㆀ• */(abyte, abyte2, abyte3, i);
   }

   public static void spr_u3180__u2023_/* $VF was: sprㆀ‣ */(long i, OutputStream outputstream) throws IOException {
      outputstream.write((byte)(i >>> 56));
      outputstream.write((byte)(i >>> 48));
      outputstream.write((byte)(i >>> 40));
      outputstream.write((byte)(i >>> 32));
      outputstream.write((byte)(i >>> 24));
      outputstream.write((byte)(i >>> 16));
      outputstream.write((byte)(i >>> 8));
      outputstream.write((byte)i);
   }

   public static long spr_u2523__u2023_/* $VF was: spr┣‣ */(byte[] abyte, int i) {
      return ((abyte[i] & 255) << 24 | (abyte[++i] & 255) << 16 | (abyte[++i] & 255) << 8 | abyte[++i] & 0xFF) & 4294967295L;
   }

   public static short spr_u224C__u2023_/* $VF was: spr≌‣ */(byte[] abyte, int i) {
      return abyte[i];
   }

   public static byte[] spr_u25A5__u2022_/* $VF was: spr▥• */(InputStream inputstream) throws IOException {
      return spr_u2511__u2023_/* $VF was: spr┑‣ */(spr_u2327__u2023_/* $VF was: spr⌧‣ */(inputstream), inputstream);
   }

   public static sprlc spr_u2539__u2023_/* $VF was: spr┹‣ */(short i, sprlc sprlc) {
      switch (i) {
         case 1:
            return new sprfmd((sprfmd)sprlc);
         case 2:
            return new sprlid((sprlid)sprlc);
         case 3:
            return new sprued((sprued)sprlc);
         case 4:
            return new sprtfd((sprtfd)sprlc);
         case 5:
            return new sproed((sproed)sprlc);
         case 6:
            return new sprvhd((sprvhd)sprlc);
         default:
            throw new IllegalArgumentException(sprqcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("_%A%E<Dkb*Y#k'M$X\"^#G"));
      }
   }

   public static long spr_u2593__u2023_/* $VF was: spr▓‣ */(byte[] abyte, int i) {
      int j = spr_u232C__u2023_/* $VF was: spr⌬‣ */(abyte, i);
      int k = spr_u232C__u2023_/* $VF was: spr⌬‣ */(abyte, i + 3);
      return (j & 4294967295L) << 24 | k & 4294967295L;
   }

   public static sprkc spr_u2042__uFE34_/* $VF was: spr⁂︴ */(short i) {
      switch (i) {
         case 1:
            return new sprayc();
         case 2:
            return new sprlxc();
         case 64:
            return new sprixc();
         default:
            throw new IllegalArgumentException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("p(;\"2%#\b29#\"1\"4*#.\u00032'.pk>8w%8?w*w?.;2k \"##w8>,9\"9,w(6;6)>'>?."));
      }
   }

   public static Vector spr_u258A__u2023_/* $VF was: spr▊‣ */() {
      return spr_u00AE__uFE34_/* $VF was: spr®︴ */(new sprzuc((short)2, (short)1));
   }

   public static boolean spr_u2542__u2023_/* $VF was: spr╂‣ */(long i) {
      return (i & 281474976710655L) == i;
   }

   public static sprpxc spr_u2120__u2023_/* $VF was: spr℠‣ */(byte[] abyte, int i) throws IOException {
      return sprpxc.spr_u21AE__u2013_/* $VF was: spr↮– */(abyte[i] & 255, abyte[i + 1] & 255);
   }

   public static sprvva spr_u224B__uFE34_/* $VF was: spr≋︴ */(byte[] abyte) throws IOException {
      sprvva sprvva;
      if (!sprzra.spr_u2520__u201D_/* $VF was: spr┠” */((sprvva = spr_u232B__u2023_/* $VF was: spr⌫‣ */(abyte)).spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"), abyte)) {
         throw new spryad((short)50);
      } else {
         return sprvva;
      }
   }

   public static boolean spr_u2026__u2023_/* $VF was: spr…‣ */(short i) {
      return (i & 0xFF) == i;
   }

   public static short spr_u215A__u2022_/* $VF was: spr⅚• */(int i) {
      switch (i) {
         case 0:
            throw new IllegalArgumentException(sprqcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("'O,K(Skz\u0019lkD$^kKk\\*F\"NkK'M$X\"^#G"));
         case 1:

            return 4;
         case 2:
            return 5;
         default:
            throw new IllegalArgumentException(sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */(">9 9$ %w\u001b\u0005\r\u0016'0$%\"##:"));
      }
   }

   public static void spr_u322F__u20E0__u2023_/* $VF was: spr㈯⃠‣ */(long i) throws IOException {
      if (!spr_u00AC__u2023_/* $VF was: spr¬‣ */(i)) {
         throw new spryad((short)80);
      }
   }

   private static Vector spr_u00AE__uFE34_(Object arg0) {
      Vector var10000 = new Vector(1);
      var10000.addElement(arg0);
      return var10000;
   }

   private static byte[][] spr_u3004__u2023_() {
      int recoveredValue0 = 10;
      byte[][] recoveredValue1 = new byte[10][];
      byte[][] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= recoveredValue0) {
            return (byte[][])(recoveredValue2);
         } else {
            int recoveredValue7 = (recoveredValue4 + 1);
            byte[] recoveredValue8 = new byte[recoveredValue7];
            byte[] recoveredValue9 = recoveredValue8;
            int recoveredValue10 = (65 + recoveredValue4);
            byte recoveredValue11 = (byte)(recoveredValue10);
            com.spire.presentation.packages.sprzra.spr_u21C7__u2021_((byte[])(recoveredValue9), (byte)(recoveredValue11));
            int recoveredValue12 = recoveredValue4 + (1);
            ((java.lang.Object[])(recoveredValue2))[recoveredValue4] = recoveredValue9;
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = (int)(recoveredValue12);
            recoveredValue4 = recoveredValue13;
            recoveredValue5 = recoveredValue14;
            continue looprecoveredValue6;
         }
      }
   }
}
