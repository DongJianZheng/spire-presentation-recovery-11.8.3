package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprgle extends FilterInputStream implements sprnh {
   private final int spr_u222E_;
   private final byte[][] spr_u201D_;
   private final boolean spr_u2031_;

   public sprgle(byte[] abyte, boolean i) {
      this(new ByteArrayInputStream(abyte), abyte.length, (boolean)i);
   }

   public static int spr_u2586__u21C6_/* $VF was: spr▆⇆ */(InputStream inputstream, int i) throws IOException {
      int j;
      if ((j = i & 31) == 31) {
         j = 0;
         int k;
         if (((k = inputstream.read()) & 127) == 0) {
            throw new IOException(
               spruuc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0012\u0006\u0003\u001b\u0004\u0019\u0005\f\u0015I\u0002\u001d\u0003\f\u0010\u0004QDQ\u0000\u001f\u001f\u0010\u0005\u0018\rQ\u0001\u0018\u000e\u0019I\u0005\b\u0016I\u001f\u001c\u001c\u000b\u0014\u001bQ\u000f\u001e\u001c\u001f\r"
               )
            );
         }

         for (int i1 = k; i1 >= 0 && (k & 128) != 0; i1 = k = inputstream.read()) {
            int l;
            j = (l = j | k & 127) << 7;
         }

         if (k < 0) {
            throw new EOFException(sprpcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("drg\u001dGRTSE\u001dHSRTEX\u0001I@Z\u0001K@QTX\u000f"));
         }

         j |= k & 127;
      }

      return j;
   }

   public void spr_u21A0__u00A9_/* $VF was: spr↠© */(byte[] abyte) throws IOException {
      if (sprbsa.spr_u222F__u201D_/* $VF was: spr∯” */(this, abyte) != abyte.length) {
         throw new EOFException(
            spruuc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ",>/Q\f\u001f\n\u001e\u001c\u001f\u001d\u0014\u001b\u0014\rQ\u0000\u001fI\u001c\u0000\u0015\r\u001d\fQ\u0006\u0017I\u001e\u000b\u001b\f\u0012\u001d"
            )
         );
      }
   }

   public sprlre spr_u253E__u222B_/* $VF was: spr┾∫ */() throws IOException {
      sprlre sprlre = new sprlre();
      sprgle sprgle = this;

      sprvva sprvva;
      while ((sprvva = sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()) != null) {
         sprgle = this;
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(sprvva);
      }

      return sprlre;
   }

   public int spr_u2526__u222B_/* $VF was: spr┦∫ */() throws IOException {
      return spr_u2585__u222B_/* $VF was: spr▅∫ */(this, this.spr_u222E_);
   }

   public int spr_u2589__u222B_/* $VF was: spr▉∫ */() {
      return this.spr_u222E_;
   }

   public sprgle(InputStream inputstream, boolean i) {
      this(inputstream, sprcme.spr_u2594__u21C6_/* $VF was: spr▔⇆ */(inputstream), (boolean)i);
   }

   public sprgle(InputStream inputstream) {
      this(inputstream, sprcme.spr_u2594__u21C6_/* $VF was: spr▔⇆ */(inputstream));
   }

   public sprgle(byte[] abyte) {
      this(new ByteArrayInputStream(abyte), abyte.length);
   }

   public sprvva spr_u203C__u222B_/* $VF was: spr‼∫ */(int i, int j, int k) throws IOException {
      boolean flag = (i & 32) != 0;
      sprzre sprzre = new sprzre(this, k);
      if ((i & 64) != 0) {
         return new sprgwe(flag, j, sprzre.spr_u21C7_/* $VF was: spr⇇ */());
      }

      if ((i & 128) != 0) {
         return new sprkwe(sprzre).spr_u2154__u222B_/* $VF was: spr⅔∫ */(flag, j);
      }

      if (!flag) {
         return spr_u250F__u222B_/* $VF was: spr┏∫ */(j, sprzre, this.spr_u201D_);
      }

      switch (j) {
         case 4:

            sprlre sprlre;
            sprxue[] asprxue1 = new sprxue[(sprlre = this.spr_uFE34__u222B_/* $VF was: spr︴∫ */(sprzre)).spr_u2339_/* $VF was: spr⌹ */()];
            boolean flag1 = true;
            sprxue[] asprxue = asprxue1;

            int l;
            for (int i1 = l = 0; i1 != asprxue.length; i1 = l) {
               int j1 = l;
               sprxue sprxue = (sprxue)sprlre.spr_u2534_/* $VF was: spr┴ */(l);
               l++;
               asprxue[j1] = sprxue;
            }

            return new sprnle(asprxue);
         case 8:
            return new sprhwe(this.spr_uFE34__u222B_/* $VF was: spr︴∫ */(sprzre));
         case 16:
            if (this.spr_u2031_) {
               return new sprhte(sprzre.spr_u21C7_/* $VF was: spr⇇ */());
            }

            return sprzve.spr_u25A9__u21C6_/* $VF was: spr▩⇆ */(this.spr_uFE34__u222B_/* $VF was: spr︴∫ */(sprzre));
         case 17:
            return sprzve.spr_u25A8__u21C6_/* $VF was: spr▨⇆ */(this.spr_uFE34__u222B_/* $VF was: spr︴∫ */(sprzre));
         default:
            throw new IOException(
               new StringBuilder()
                  .insert(0, sprpcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("HOVORVS\u0001I@Z\u0001"))
                  .append(j)
                  .append(spruuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\f\u001f\n\u001e\u001c\u001f\u001d\u0014\u001b\u0014\r"))
                  .toString()
            );
      }
   }

   public static sprvva spr_u250F__u222B_/* $VF was: spr┏∫ */(int i, sprzre sprzre, byte[][] abyte) throws IOException {
      switch (i) {
         case 1:

            return sprnpe.spr_u224B__u201D_/* $VF was: spr≋” */(spr_u2021__u222B_/* $VF was: spr‡∫ */(sprzre, abyte));
         case 2:
            return new sprooe(sprzre.spr_u21C7_/* $VF was: spr⇇ */(), false);
         case 3:
            return sprmra.spr_u257C__u201D_/* $VF was: spr╼” */(sprzre.spr_u257A__u21C6_/* $VF was: spr╺⇆ */(), sprzre);
         case 4:
            return new sprlqe(sprzre.spr_u21C7_/* $VF was: spr⇇ */());
         case 5:
            return sprume.spr_u201D_;
         case 6:
            return sprtzd.spr_u224B__u201D_/* $VF was: spr≋” */(spr_u2021__u222B_/* $VF was: spr‡∫ */(sprzre, abyte));
         case 7:
         case 8:
         case 9:
         case 11:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 21:
         case 25:
         case 29:
         default:
            throw new IOException(
               new StringBuilder()
                  .insert(0, sprpcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("HOVORVS\u0001I@Z\u0001"))
                  .append(i)
                  .append(spruuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q\f\u001f\n\u001e\u001c\u001f\u001d\u0014\u001b\u0014\r"))
                  .toString()
            );
         case 10:
            return sprune.spr_u224B__u201D_/* $VF was: spr≋” */(spr_u2021__u222B_/* $VF was: spr‡∫ */(sprzre, abyte));
         case 12:
            return new sprxte(sprzre.spr_u21C7_/* $VF was: spr⇇ */());
         case 18:
            return new sprlwe(sprzre.spr_u21C7_/* $VF was: spr⇇ */());
         case 19:
            return new spraoe(sprzre.spr_u21C7_/* $VF was: spr⇇ */());
         case 20:
            return new sprgme(sprzre.spr_u21C7_/* $VF was: spr⇇ */());
         case 22:
            return new sprcae(sprzre.spr_u21C7_/* $VF was: spr⇇ */());
         case 23:
            return new sprgpe(sprzre.spr_u21C7_/* $VF was: spr⇇ */());
         case 24:
            return new sprrpe(sprzre.spr_u21C7_/* $VF was: spr⇇ */());
         case 26:
            return new sprrue(sprzre.spr_u21C7_/* $VF was: spr⇇ */());
         case 27:
            return new sprwpe(sprzre.spr_u21C7_/* $VF was: spr⇇ */());
         case 28:
            return new sprbqe(sprzre.spr_u21C7_/* $VF was: spr⇇ */());
         case 30:
            return new sprmne(spr_uFE3B__u222B_/* $VF was: spr︻∫ */(sprzre));
      }
   }

   public sprvva spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */() throws IOException {
      int i;
      if ((i = this.read()) <= 0) {
         if (i == 0) {
            throw new IOException(sprpcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("TSDEQXBIDY\u0001XOY\fRG\u0010BROIDSUN\u0001P@OJXS"));
         } else {
            return null;
         }
      } else {
         int j = spr_u2586__u21C6_/* $VF was: spr▆⇆ */(this, i);
         boolean flag = (i & 32) != 0;
         int k;
         if ((k = this.spr_u2526__u222B_/* $VF was: spr┦∫ */()) < 0) {
            if (!flag) {
               throw new IOException(
                  spruuc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0018\u0007\u0015\f\u0017\u0000\u001f\u0000\u0005\fQ\u0005\u0014\u0007\u0016\u001d\u0019I\u0001\u001b\u0018\u0004\u0018\u001d\u0018\u001f\u0014I\u0014\u0007\u0012\u0006\u0015\u0000\u001f\u000eQ\f\u001f\n\u001e\u001c\u001f\u001d\u0014\u001b\u0014\r"
                  )
               );
            }

            sprxre sprxre = new sprxre(this, this.spr_u222E_);
            sprkwe sprkwe = new sprkwe(sprxre, this.spr_u222E_);
            if ((i & 64) != 0) {
               return new sprbse(j, sprkwe).spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
            }

            if ((i & 128) != 0) {
               return new sprppe(true, j, sprkwe).spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
            }

            switch (j) {
               case 4:
                  return new sprfue(sprkwe).spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
               case 8:
                  return new sprxqe(sprkwe).spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
               case 16:
                  return new sprsle(sprkwe).spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
               case 17:
                  return new sprone(sprkwe).spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
               default:
                  throw new IOException(sprpcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("HOVORVS\u0001\u007fdo\u0001RCWD^U\u001dDSBRTSUXSXE"));
            }
         } else {
            try {
               return this.spr_u203C__u222B_/* $VF was: spr‼∫ */(i, j, k);
            } catch (IllegalArgumentException illegalargumentexception) {
               throw new sprwue(
                  spruuc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\n\u001e\u001b\u0003\u001c\u0001\u001d\u0014\rQ\u001a\u0005\u001b\u0014\b\u001cI\u0015\f\u0005\f\u0012\u001d\u0014\r"
                  ),
                  illegalargumentexception
               );
            }
         }
      }
   }

   public sprlre spr_uFE34__u222B_/* $VF was: spr︴∫ */(sprzre sprzre) throws IOException {
      return new sprgle(sprzre).spr_u253E__u222B_/* $VF was: spr┾∫ */();
   }

   public sprgle(InputStream inputstream, int i, boolean j) {
      super(inputstream);
      this.spr_u222E_ = i;
      this.spr_u2031_ = (boolean)j;
      byte[][] abyte = new byte[11][];
      boolean flag = true;
      this.spr_u201D_ = abyte;
   }

   public sprgle(InputStream inputstream, int i) {
      this(inputstream, i, false);
   }

   public static int spr_u2585__u222B_/* $VF was: spr▅∫ */(InputStream inputstream, int i) throws IOException {
      int j;
      if ((j = inputstream.read()) < 0) {
         throw new EOFException(sprpcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("xn{\u0001[NHOY\u0001JIXO\u001dMXOZUU\u0001XYMD^UXE"));
      }

      if (j == 128) {
         return -1;
      }

      if (j > 127) {
         int k;
         if ((k = j & 127) > 4) {
            throw new IOException(
               new StringBuilder()
                  .insert(
                     0,
                     spruuc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "5,#I\u001d\f\u001f\u000e\u0005\u0001Q\u0004\u001e\u001b\u0014I\u0005\u0001\u0010\u0007Q]Q\u000b\b\u001d\u0014\u001aKI"
                     )
                  )
                  .append(k)
                  .toString()
            );
         }

         j = 0;

         int l;
         for (int j1 = l = 0; j1 < k; j1 = l) {
            int i1;
            if ((i1 = inputstream.read()) < 0) {
               throw new EOFException(sprpcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("xn{\u0001[NHOY\u0001OD\\ETOZ\u0001QDSFII"));
            }

            j1 = j << 8;
            l++;
            j = j1 + i1;
         }

         if (j < 0) {
            throw new IOException(
               spruuc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0012\u0006\u0003\u001b\u0004\u0019\u0005\f\u0015I\u0002\u001d\u0003\f\u0010\u0004QDQ\u0007\u0014\u000e\u0010\u001d\u0018\u001f\u0014I\u001d\f\u001f\u000e\u0005\u0001Q\u000f\u001e\u001c\u001f\r"
               )
            );
         }

         if (j >= i) {
            throw new IOException(sprpcka.spr_u2156__u201C_/* $VF was: spr⅖“ */("BRSOTMUXE\u001dRISX@P\u0001\u0010\u0001RTI\u0001RG\u001dCRTSEN\u0001QDSFII\u001dGRTSE"));
         }
      }

      return j;
   }

   private static byte[] spr_u2021__u222B_(sprzre arg0, byte[][] arg1) throws IOException {
      int var2 = arg0.spr_u257A__u21C6_();
      if (arg0.spr_u257A__u21C6_() < arg1.length) {
         byte[] var3;
         if ((var3 = arg1[var2]) == null) {
            byte[] var10002 = new byte[var2];
            boolean var10004 = true;
            var3 = arg1[var2] = var10002;
         }

         sprbsa.spr_u222F__u201D_(arg0, var3);
         return var3;
      } else {
         return arg0.spr_u21C7_();
      }
   }


    private static  char[] spr_uFE3B__u222B_(sprzre arg0) throws IOException {
        int n;
        int n2 = arg0.spr_u257A__u21C6_() / 2;
        char[] cArray = new char[n2];
        int n3 = n = 0;
        while (n3 < n2) {
            int n4 = arg0.read();
            if (n4 < 0) {
                return cArray;
            }
            int n5 = arg0.read();
            if (n5 < 0) {
                return cArray;
            }
            cArray[n++] = (char)(n4 << 8 | n5 & 0xFF);
            n3 = n;
        }
        return cArray;
    }
}
