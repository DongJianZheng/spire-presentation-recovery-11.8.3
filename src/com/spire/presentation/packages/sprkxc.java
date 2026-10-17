package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.SecureRandom;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;

public abstract class sprkxc {
   private volatile boolean spr_u21A1_;
   public static final short spr_u2328_ = 16;
   public static final short spr_u232E_ = 12;
   public SecureRandom spr_u222B_;
   public short spr_u21C6_;
   private static final String spr_u06E9_ = "Internal TLS error, this could be an attack";
   public int[] spr_u233A_;
   private volatile boolean spr_u222C_;
   private sprxbd spr_u2326_;
   public static final short spr_u2243_ = 5;
   public static final short spr_u2327_ = 6;
   private sprfwc spr_u232B_;
   public static final Integer spr_u2339_ = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(35);
   private volatile boolean spr_u21A0_;
   public static final short spr_u233B_ = 15;
   public static final short spr_u224C_ = 9;
   public boolean spr_u232D_;
   private byte[] spr_u222E_;
   public sprgcd spr_u232C_;
   public static final short spr_u224B_ = 2;
   public static final short spr_uFE34_ = 3;
   public spruuc spr_u2042_;
   public sprgbd spr_u2030_;
   public boolean spr_uFE3C_;
   public static final short spr_u2023_ = 8;
   public boolean spr_u2013_;
   private volatile boolean spr_uFEFF__u2014_;
   public static final short spr_u00AC_ = 14;
   public Hashtable spr_uFE3B_;
   public static final short spr_u203B_ = 1;
   public static final short spr_u00A7_ = 11;
   public static final short spr_u2046_ = 10;
   public sprzc spr_u2122_;
   public static final short spr_u2021_ = 0;
   public boolean spr_u2022_;
   public static final short spr_u00AE_ = 13;
   public static final Integer spr_u00A9_ = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(65281);
   public sprbbd spr_u2019_;
   private sprmuc spr_u00B6_;
   private sprmuc spr_u201C_;
   public boolean spr_u2018_;
   public static final short spr_u2020_ = 4;
   private sprmuc spr_u2026_ = new sprmuc();
   public static final short spr_u203C_ = 7;
   public short[] spr_u201D_;
   public Hashtable spr_u2031_;

   public void spr_u21C7__u2023_/* $VF was: spr⇇‣ */(short i, byte[] abyte, int j, int k) throws IOException {
      try {
         this.spr_u232C_.spr_u2514__uFE34_/* $VF was: spr└︴ */((short)i, abyte, j, k);
      } catch (spryad spryad) {
         if (!this.spr_u21A1_) {
            this.spr_u25A4__u2022_/* $VF was: spr▤• */(
               (short)2,
               spryad.spr_u253D__u2023_/* $VF was: spr┽‣ */(),
               sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("4M\u001b@\u0017HRX\u001d\f\u0005^\u001bX\u0017\f\u0000I\u0011C\u0000H"),
               spryad
            );
         }

         throw spryad;
      } catch (IOException ioexception) {
         if (!this.spr_u21A1_) {
            this.spr_u25A4__u2022_/* $VF was: spr▤• */(
               (short)2, (short)80, sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\u0007R\n^\u0002\u001b\u0012TFL\u0014R\u0012^FI\u0003X\tI\u0002"), ioexception
            );
         }

         throw ioexception;
      } catch (RuntimeException runtimeexception) {
         if (!this.spr_u21A1_) {
            this.spr_u25A4__u2022_/* $VF was: spr▤• */(
               (short)2, (short)80, sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("4M\u001b@\u0017HRX\u001d\f\u0005^\u001bX\u0017\f\u0000I\u0011C\u0000H"), runtimeexception
            );
         }

         throw runtimeexception;
      }
   }

   public static Vector spr_u2526__u2023_/* $VF was: spr┦‣ */(ByteArrayInputStream bytearrayinputstream) throws IOException {
      byte[] abyte = sprzsc.spr_u2154__u2023_/* $VF was: spr⅔‣ */(bytearrayinputstream);
      spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(bytearrayinputstream);
      ByteArrayInputStream bytearrayinputstream1 = new ByteArrayInputStream(abyte);
      Vector vector = new Vector();
      ByteArrayInputStream bytearrayinputstream2 = bytearrayinputstream1;

      while (bytearrayinputstream2.available() > 0) {
         bytearrayinputstream2 = bytearrayinputstream1;
         int i = sprzsc.spr_u2339__uFE34_/* $VF was: spr⌹︴ */(bytearrayinputstream1);
         byte[] abyte1 = sprzsc.spr_u2122__u2023_/* $VF was: spr™‣ */(bytearrayinputstream1);
         vector.addElement(new sprlbd(i, abyte1));
      }

      return vector;
   }

   public int spr_u222C__u2023_/* $VF was: spr∬‣ */(byte[] abyte, int i, int j) throws IOException {
      if (j < 1) {
         return 0;
      }

      sprkxc sprkxc = this;

      while (sprkxc.spr_u2026_.spr_u2339_/* $VF was: spr⌹ */() == 0) {
         if (this.spr_u21A1_) {
            if (this.spr_u222C_) {
               throw new IOException("Internal TLS error, this could be an attack");
            }

            return -1;
         }

         sprkxc = this;
         this.spr_u2512__u2023_/* $VF was: spr┒‣ */();
      }

      int k;
      int l = k = Math.min(j, this.spr_u2026_.spr_u2339_/* $VF was: spr⌹ */());
      this.spr_u2026_.spr_u00B6__uFE3B_/* $VF was: spr¶︻ */(abyte, i, k, 0);
      return l;
   }

   public abstract sprhj spr_u21A1__u2023_/* $VF was: spr↡‣ */();

   public void spr_u2031__u2023_/* $VF was: spr‱‣ */(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u21A1_) {
         if (this.spr_u222C_) {
            throw new IOException("Internal TLS error, this could be an attack");
         } else {
            throw new IOException(
               sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "5T\u0014I\u001f\u0017FX\tU\b^\u0005O\u000fT\b\u001b\u000eZ\u0015\u001b\u0004^\u0003UFX\nT\u0015^\u0002\u0017FB\tNFX\u0007U\bT\u0012\u001b\u0011I\u000fO\u0003\u001b\u000bT\u0014^F_\u0007O\u0007"
               )
            );
         }
      } else {
         label28:
         while (true) {
            int l = j;

            while (l > 0) {
               if (this.spr_u21A0_) {
                  this.spr_u21C7__u2023_/* $VF was: spr⇇‣ */((short)23, abyte, i++, 1);
                  j--;
               }

               if (j <= 0) {
                  continue label28;
               }

               int k = Math.min(j, this.spr_u232C_.spr_u2525__uFE3B_/* $VF was: spr┥︻ */());
               this.spr_u21C7__u2023_/* $VF was: spr⇇‣ */((short)23, abyte, i, k);
               i += k;
               l = j -= k;
            }

            return;
         }
      }
   }

   public static void spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(ByteArrayInputStream bytearrayinputstream) throws IOException {
      if (bytearrayinputstream.available() > 0) {
         throw new spryad((short)50);
      }
   }

   public void spr_u232D__uFE34_/* $VF was: spr⌭︴ */() {
      if (this.spr_u222E_ != null) {
         sprzra.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u222E_, (byte)0);
         this.spr_u222E_ = null;
      }

      this.spr_u2030_.spr_u222D_/* $VF was: spr∭ */();
      this.spr_u2019_ = null;
      this.spr_u233A_ = null;
      this.spr_u201D_ = null;
      this.spr_u2031_ = null;
      this.spr_uFE3B_ = null;
      this.spr_u2022_ = false;
      this.spr_uFE3C_ = false;
      this.spr_u2013_ = false;
      this.spr_u2018_ = false;
      this.spr_u232D_ = false;
   }

   public int spr_u222C__uFE34_/* $VF was: spr∬︴ */() throws IOException {
      return this.spr_u2026_.spr_u2339_/* $VF was: spr⌹ */();
   }

   public void spr_u252C__u2023_/* $VF was: spr┬‣ */(byte[] abyte, int i, int j) throws IOException {
      int l = j;

      while (l > 0) {
         int k = Math.min(j, this.spr_u232C_.spr_u2525__uFE3B_/* $VF was: spr┥︻ */());
         this.spr_u21C7__u2023_/* $VF was: spr⇇‣ */((short)22, abyte, i, k);
         i += k;
         l = j -= k;
      }
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() throws IOException {
      this.spr_u257D__u2023_/* $VF was: spr╽‣ */(true);
   }

   public InputStream spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() {
      return this.spr_u2326_;
   }

   public void spr_u06E9__u2023_/* $VF was: spr۩‣ */() throws IOException {
      byte[] abyte = new byte[]{1};
      this.spr_u21C7__u2023_/* $VF was: spr⇇‣ */((short)20, abyte, 0, abyte.length);
      this.spr_u232C_.spr_u250D__uFE3B_/* $VF was: spr┍︻ */();
   }

   public void spr_u250D__u2023_/* $VF was: spr┍‣ */(short i, byte[] abyte, int j, int k) throws IOException {
      switch (i) {
         case 20:

            this.spr_u25A5__u2023_/* $VF was: spr▥‣ */(abyte, j, k);
            return;
         case 21:
            this.spr_u00B6_.spr_u2444__uFE3B_/* $VF was: spr⑄︻ */(abyte, j, k);
            this.spr_u251B__u2023_/* $VF was: spr┛‣ */();
            return;
         case 22:
            this.spr_u201C_.spr_u2444__uFE3B_/* $VF was: spr⑄︻ */(abyte, j, k);
            this.spr_u251E__u2023_/* $VF was: spr┞‣ */();
            return;
         case 23:
            if (!this.spr_uFEFF__u2014_) {
               throw new spryad((short)10);
            }

            this.spr_u2026_.spr_u2444__uFE3B_/* $VF was: spr⑄︻ */(abyte, j, k);
            this.spr_u2589__u2023_/* $VF was: spr▉‣ */();
            return;
         case 24:
            if (!this.spr_uFEFF__u2014_) {
               throw new spryad((short)10);
            }
      }
   }

   public void spr_u257D__u2023_/* $VF was: spr╽‣ */(boolean i) throws IOException {
      if (!this.spr_u21A1_) {
         if (i && !this.spr_uFEFF__u2014_) {
            this.spr_u252B__u2023_/* $VF was: spr┫‣ */(
               (short)90, sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0001I\u0000\f\u0011M\u001cO\u0017@\u0017HRD\u0013B\u0016_\u001aM\u0019I")
            );
         }

         this.spr_u25A4__u2022_/* $VF was: spr▤• */((short)1, (short)0, sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("%T\bU\u0003X\u0012R\tUFX\nT\u0015^\u0002"), null);
      }
   }

   public static void spr_u322D__u20DF__u2023_/* $VF was: spr㈭⃟‣ */(OutputStream outputstream, Vector vector) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

      int i;
      for (int k = i = 0; k < vector.size(); k = i) {
         sprlbd sprlbd = (sprlbd)vector.elementAt(i);
         int j;
         sprzsc.spr_u253C__u2023_/* $VF was: spr┼‣ */(j = sprlbd.spr_u2504__uFE34_/* $VF was: spr┄︴ */());
         sprzsc.spr_u232E__u2023_/* $VF was: spr⌮‣ */(j, bytearrayoutputstream);
         i++;
         sprzsc.spr_u2440__u2023_/* $VF was: spr⑀‣ */(sprlbd.spr_u2534__u00AE_/* $VF was: spr┴® */(), bytearrayoutputstream);
      }

      sprzsc.spr_u2500__u2023_/* $VF was: spr─‣ */(bytearrayoutputstream.toByteArray(), outputstream);
   }

   public static int spr_u203B__uFE34_/* $VF was: spr※︴ */(sprsc sprsc, int i) throws IOException {
      boolean flag = sprzsc.spr_u2553__u2023_/* $VF was: spr╓‣ */(sprsc);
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
         case 158:
         case 160:
         case 162:
         case 164:
         case 168:
         case 170:
         case 172:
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
         case 49189:
         case 49191:
         case 49193:
         case 49195:
         case 49197:
         case 49199:
         case 49201:
         case 49266:
         case 49268:
         case 49270:
         case 49272:
         case 49274:
         case 49276:
         case 49278:
         case 49280:
         case 49282:
         case 49284:
         case 49286:
         case 49288:
         case 49290:
         case 49292:
         case 49294:
         case 49296:
         case 49298:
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

            if (flag) {
               return 1;
            } else {
               throw new spryad((short)47);
            }
         case 157:
         case 159:
         case 161:
         case 163:
         case 165:
         case 169:
         case 171:
         case 173:
         case 49188:
         case 49190:
         case 49192:
         case 49194:
         case 49196:
         case 49198:
         case 49200:
         case 49202:
         case 49267:
         case 49269:
         case 49271:
         case 49273:
         case 49275:
         case 49277:
         case 49279:
         case 49281:
         case 49283:
         case 49285:
         case 49287:
         case 49289:
         case 49291:
         case 49293:
         case 49295:
         case 49297:
         case 49299:
            if (flag) {
               return 2;
            }

            throw new spryad((short)47);
         case 175:
         case 177:
         case 179:
         case 181:
         case 183:
         case 185:
         case 49208:
         case 49211:
         case 49301:
         case 49303:
         case 49305:
         case 49307:
            if (flag) {
               return 2;
            }

            return 0;
         default:
            return flag ? 1 : 0;
      }
   }

   public void spr_u250A__u2023_/* $VF was: spr┊‣ */() {
      if (this.spr_u2042_ != null) {
         this.spr_u2042_.spr_u222D_/* $VF was: spr∭ */();
         this.spr_u2042_ = null;
      }

      if (this.spr_u2122_ != null) {
         this.spr_u2122_.spr_u215E_/* $VF was: spr⅞ */();
         this.spr_u2122_ = null;
      }
   }

   public void spr_u253A__u2023_/* $VF was: spr┺‣ */(short i) throws IOException {
   }

   public sprkxc(InputStream inputstream, OutputStream outputstream, SecureRandom securerandom) {
      this.spr_u00B6_ = new sprmuc(2);
      this.spr_u201C_ = new sprmuc();
      this.spr_u2326_ = null;
      this.spr_u232B_ = null;
      this.spr_u21A1_ = false;
      this.spr_u222C_ = false;
      this.spr_uFEFF__u2014_ = false;
      this.spr_u21A0_ = true;
      this.spr_u222E_ = null;
      this.spr_u2122_ = null;
      this.spr_u2042_ = null;
      this.spr_u2030_ = null;
      this.spr_u2019_ = null;
      this.spr_u233A_ = null;
      this.spr_u201D_ = null;
      this.spr_u2031_ = null;
      this.spr_uFE3B_ = null;
      this.spr_u21C6_ = 0;
      this.spr_u2022_ = false;
      this.spr_uFE3C_ = false;
      this.spr_u2013_ = false;
      this.spr_u2018_ = false;
      this.spr_u232D_ = false;
      this.spr_u232C_ = new sprgcd(this, inputstream, outputstream);
      this.spr_u222B_ = securerandom;
   }

   public abstract void spr_u250C__u2023_/* $VF was: spr┌‣ */(short short1, byte[] abyte) throws IOException;

   public short spr_u2326__uFE34_/* $VF was: spr⌦︴ */(Hashtable hashtable, Hashtable hashtable1, short i) throws IOException {
      short short1;
      if ((short1 = sprbcd.spr_u2538__u2023_/* $VF was: spr┸‣ */(hashtable1)) >= 0 && !this.spr_u2022_ && short1 != sprbcd.spr_u2538__u2023_/* $VF was: spr┸‣ */(hashtable)) {
         throw new spryad((short)i);
      } else {
         return short1;
      }
   }

   public void spr_u2586__u2023_/* $VF was: spr▆‣ */(short i, short j, String s, Exception exception) throws IOException {
      this.spr_u21A1__u2023_/* $VF was: spr↡‣ */().spr_u2551_/* $VF was: spr║ */((short)i, (short)j, s, exception);
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)i;
      abyte[1] = (byte)j;
      this.spr_u21C7__u2023_/* $VF was: spr⇇‣ */((short)21, abyte, 0, 2);
   }

   public void spr_u2512__u2023_/* $VF was: spr┒‣ */() throws IOException {
      try {
         if (!this.spr_u232C_.spr_u222E__uFE3B_/* $VF was: spr∮︻ */()) {
            throw new EOFException();
         }
      } catch (spryad spryad) {
         if (!this.spr_u21A1_) {
            this.spr_u25A4__u2022_/* $VF was: spr▤• */(
               (short)2,
               spryad.spr_u253D__u2023_/* $VF was: spr┽‣ */(),
               sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0013E\u001eI\u0016\f\u0006CR^\u0017M\u0016\f\u0000I\u0011C\u0000H"),
               spryad
            );
         }

         throw spryad;
      } catch (IOException ioexception) {
         if (!this.spr_u21A1_) {
            this.spr_u25A4__u2022_/* $VF was: spr▤• */(
               (short)2, (short)80, sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" Z\u000fW\u0003_FO\t\u001b\u0014^\u0007_FI\u0003X\tI\u0002"), ioexception
            );
         }

         throw ioexception;
      } catch (RuntimeException runtimeexception) {
         if (!this.spr_u21A1_) {
            this.spr_u25A4__u2022_/* $VF was: spr▤• */(
               (short)2, (short)80, sprubs.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0013E\u001eI\u0016\f\u0006CR^\u0017M\u0016\f\u0000I\u0011C\u0000H"), runtimeexception
            );
         }

         throw runtimeexception;
      }
   }

   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u232B_;
   }

   public void spr_u252B__u2023_/* $VF was: spr┫‣ */(short i, String s) throws IOException {
      this.spr_u2586__u2023_/* $VF was: spr▆‣ */((short)1, (short)i, s, null);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2157__u2022_/* $VF was: spr⅗• */() throws IOException {
      try {
         sprkxc sprkxc = this;

         while (sprkxc.spr_u21C6_ != 16) {
            if (this.spr_u21A1_) {
            }

            sprkxc = this;
            this.spr_u2512__u2023_/* $VF was: spr┒‣ */();
         }

         this.spr_u232C_.spr_u2543__uFE34_/* $VF was: spr╃︴ */();
         this.spr_u21A0_ = !sprzsc.spr_u252E__u2023_/* $VF was: spr┮‣ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */());
         if (!this.spr_uFEFF__u2014_) {
            this.spr_uFEFF__u2014_ = true;
            this.spr_u2326_ = new sprxbd(this);
            this.spr_u232B_ = new sprfwc(this);
         }

         if (this.spr_u2122_ != null) {
            if (this.spr_u2042_ == null) {
               this.spr_u2042_ = new sprsbd()
                  .spr_u250C__uFE34_/* $VF was: spr┌︴ */(this.spr_u2030_.spr_u2031_)
                  .spr_u21C6__uFE3B_/* $VF was: spr⇆︻ */(this.spr_u2030_.spr_u201C_)
                  .spr_u2026__uFE3B_/* $VF was: spr…︻ */(this.spr_u2030_.spr_u2019_)
                  .spr_u2528__uFE34_/* $VF was: spr┨︴ */(this.spr_u2019_)
                  .spr_u2587__uFE34_/* $VF was: spr▇︴ */(this.spr_uFE3B_)
                  .spr_u2535__u2013_/* $VF was: spr┵– */();
               this.spr_u2122_ = new sprirc(this.spr_u2122_.spr_u2585__uFEFF__u2014_/* $VF was: spr▅﻿— */(), this.spr_u2042_);
            }

            this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u2021__u2023_/* $VF was: spr‡‣ */(this.spr_u2122_);
         }

         this.spr_u21A1__u2023_/* $VF was: spr↡‣ */().spr_u257B__uFEFF__u2014_/* $VF was: spr╻﻿— */();
      } catch (Throwable throwable) {
         this.spr_u232D__uFE34_/* $VF was: spr⌭︴ */();
         throw throwable;
      }

      this.spr_u232D__uFE34_/* $VF was: spr⌭︴ */();
   }

   public static byte[] spr_u222E__u2023_/* $VF was: spr∮‣ */(sprsc sprsc, sprgg sprgg, byte[] abyte) {
      sprlc sprlc = sprgg.spr_u258D_/* $VF was: spr▍ */();
      if (abyte != null && sprzsc.spr_u25A9__u2023_/* $VF was: spr▩‣ */(sprsc)) {
         sprlc.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      }

      byte[] abyte2 = new byte[sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprlc.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      return abyte1;
   }

   public void spr_u222D__u00AE_/* $VF was: spr∭® */() throws IOException {
      this.spr_u232C_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   public void spr_u2544__u2023_/* $VF was: spr╄‣ */(ByteArrayInputStream bytearrayinputstream) throws IOException {
      byte[] abyte = sprzsc.spr_u2511__u2023_/* $VF was: spr┑‣ */(this.spr_u222E_.length, bytearrayinputstream);
      spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(bytearrayinputstream);
      if (!sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(this.spr_u222E_, abyte)) {
         throw new spryad((short)51);
      }
   }

   public static void spr_u258D__u2023_/* $VF was: spr▍‣ */(OutputStream outputstream, Hashtable hashtable) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = hashtable.keys();

      while (enumeration1.hasMoreElements()) {
         Integer integer = (Integer)enumeration.nextElement();
         int i = integer;
         byte[] abyte = (byte[])hashtable.get(integer);
         sprzsc.spr_u253C__u2023_/* $VF was: spr┼‣ */(i);
         sprzsc.spr_u232E__u2023_/* $VF was: spr⌮‣ */(i, bytearrayoutputstream);
         enumeration1 = enumeration;
         sprzsc.spr_u2440__u2023_/* $VF was: spr⑀‣ */(abyte, bytearrayoutputstream);
      }

      sprzsc.spr_u2440__u2023_/* $VF was: spr⑀‣ */(bytearrayoutputstream.toByteArray(), outputstream);
   }

   public void spr_u2587__u2023_/* $VF was: spr▇‣ */() throws IOException {
   }

   public static byte[] spr_u2022__uFE34_/* $VF was: spr•︴ */(boolean i, sprtj sprtj) {
      byte[] abyte1 = new byte[32];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprtj.spr_u2120_/* $VF was: spr℠ */(abyte);
      if (i) {
         sprzsc.spr_u3028__u2022_/* $VF was: spr〨• */(abyte, 0);
      }

      return abyte;
   }

   public void spr_u215F__u2023_/* $VF was: spr⅟‣ */() throws IOException {
      byte[] abyte = this.spr_u25A2__u2022_/* $VF was: spr▢• */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u250F__uFEFF__u2014_/* $VF was: spr┏﻿— */());
      sprfcd sprfcd = new sprfcd(this, (short)20, abyte.length);
      sprfcd.write(abyte);
      sprfcd.spr_u232D__u2023_/* $VF was: spr⌭‣ */();
   }

   public byte[] spr_u25A2__u2022_/* $VF was: spr▢• */(boolean i) {
      sprcrc sprcrc = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */();
      return i
         ? sprzsc.spr_u2243__u2023_/* $VF was: spr≃‣ */(
            sprcrc, "server finished", spr_u222E__u2023_/* $VF was: spr∮‣ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */(), this.spr_u232C_.spr_u252F__uFE3B_/* $VF was: spr┯︻ */(), sprzsc.spr_u201D_)
         )
         : sprzsc.spr_u2243__u2023_/* $VF was: spr≃‣ */(
            sprcrc, "client finished", spr_u222E__u2023_/* $VF was: spr∮‣ */(this.spr_u2531__u00AC_/* $VF was: spr┱¬ */(), this.spr_u232C_.spr_u252F__uFE3B_/* $VF was: spr┯︻ */(), sprzsc.spr_u203C_)
         );
   }

   public static byte[] spr_u2554__u2023_/* $VF was: spr╔‣ */(byte[] abyte) throws IOException {
      return sprzsc.spr_u257F__u2023_/* $VF was: spr╿‣ */(abyte);
   }

   public static Hashtable spr_u2031__uFE34_/* $VF was: spr‱︴ */(ByteArrayInputStream bytearrayinputstream) throws IOException {
      if (bytearrayinputstream.available() < 1) {
         return null;
      }

      byte[] abyte = sprzsc.spr_u2122__u2023_/* $VF was: spr™‣ */(bytearrayinputstream);
      spr_uFE3B__uFE34_/* $VF was: spr︻︴ */(bytearrayinputstream);
      ByteArrayInputStream bytearrayinputstream1 = new ByteArrayInputStream(abyte);
      Hashtable hashtable = new Hashtable();

      while (bytearrayinputstream1.available() > 0) {
         Integer integer = spriwa.spr_u2449__u201D_/* $VF was: spr⑉” */(sprzsc.spr_u2339__uFE34_/* $VF was: spr⌹︴ */(bytearrayinputstream1));
         byte[] abyte1 = sprzsc.spr_u2122__u2023_/* $VF was: spr™‣ */(bytearrayinputstream1);
         if (null != hashtable.put(integer, abyte1)) {
            throw new spryad((short)47);
         }
      }

      return hashtable;
   }

   public void spr_u25CD__u2023_/* $VF was: spr◍‣ */(Vector vector) throws IOException {
      sprfcd sprfcd = new sprfcd(this, (short)23);
      spr_u322D__u20DF__u2023_/* $VF was: spr㈭⃟‣ */(sprfcd, vector);
      sprfcd.spr_u232D__u2023_/* $VF was: spr⌭‣ */();
   }

   public static void spr_u25D0__u2023_/* $VF was: spr◐‣ */(sprsc sprsc, sproc sproc) throws IOException {
      byte[] abyte = sproc.spr_u25A0_/* $VF was: spr■ */();

      try {
         sprsc.spr_u21C7__uFEFF__u2014_/* $VF was: spr⇇﻿— */().spr_u2019_ = sprzsc.spr_u222F__u2023_/* $VF was: spr∯‣ */(sprsc, abyte);
      } finally {
         if (abyte != null) {
            sprzra.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte, (byte)0);
         }
      }
   }

   public void spr_u215C__u2022_/* $VF was: spr⅜• */(sprbbd sprbbd) throws IOException {
      if (sprbbd == null) {
         sprbbd = sprbbd.spr_u2031_;
      }

      sprpxc sprpxc;
      if (sprbbd.spr_u2031__u2013_/* $VF was: spr‱– */() == 0
         && !this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u250F__uFEFF__u2014_/* $VF was: spr┏﻿— */()
         && (sprpxc = this.spr_u2531__u00AC_/* $VF was: spr┱¬ */().spr_u252D_/* $VF was: spr┭ */()).spr_u2154__uFE34_/* $VF was: spr⅔︴ */()) {
         String s = new StringBuilder()
            .insert(0, sprpxc.toString())
            .append(
               sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u001b\u0005W\u000f^\bOF_\u000f_\b\u001c\u0012\u001b\u0016I\tM\u000f_\u0003\u001b\u0005I\u0003_\u0003U\u0012R\u0007W\u0015"
               )
            )
            .toString();
         this.spr_u252B__u2023_/* $VF was: spr┫‣ */((short)41, s);
      } else {
         sprfcd sprfcd = new sprfcd(this, (short)11);
         sprbbd.spr_u251C__u2023_/* $VF was: spr├‣ */(sprfcd);
         sprfcd.spr_u232D__u2023_/* $VF was: spr⌭‣ */();
      }
   }

   public void spr_u25A4__u2022_/* $VF was: spr▤• */(short i, short j, String s, Exception exception) throws IOException {
      if (!this.spr_u21A1_) {
         this.spr_u21A1_ = true;
         if (i == 2) {
            this.spr_u250A__u2023_/* $VF was: spr┊‣ */();
            this.spr_u222C_ = true;
         }

         this.spr_u2586__u2023_/* $VF was: spr▆‣ */((short)i, (short)j, s, exception);
         this.spr_u232C_.spr_u250C__uFE3B_/* $VF was: spr┌︻ */();
         if (i != 2) {
            return;
         }
      }

      throw new IOException("Internal TLS error, this could be an attack");
   }

   public abstract sprcrc spr_u2531__u00AC_/* $VF was: spr┱¬ */();

   private void spr_u2589__u2023_() {
      return;
   }

   private void spr_u25A5__u2023_(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg2) {
            return;
         } else {
            int recoveredValue4 = (arg1 + recoveredValue1);
            short recoveredValue5 = com.spire.presentation.packages.sprzsc.spr_u224C__u2023_((byte[])(arg0), (int)(recoveredValue4));
            if (recoveredValue5 == 1) {
               boolean recoveredValue6 = ((com.spire.presentation.packages.sprkxc)(this)).spr_uFE3C_;
               if ((recoveredValue6 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.spryad recoveredValue8 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                  throw recoveredValue8;
               } else {
                  com.spire.presentation.packages.sprmuc recoveredValue9 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u00B6_;
                  int recoveredValue10 = ((com.spire.presentation.packages.sprmuc)(recoveredValue9)).spr_u2339_();
                  if (recoveredValue10 > 0) {
                     com.spire.presentation.packages.spryad recoveredValue12 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                     throw recoveredValue12;
                  } else {
                     com.spire.presentation.packages.sprmuc recoveredValue13 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u201C_;
                     int recoveredValue14 = ((com.spire.presentation.packages.sprmuc)(recoveredValue13)).spr_u2339_();
                     if (recoveredValue14 <= 0) {
                        com.spire.presentation.packages.sprgcd recoveredValue15 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
                        int recoveredValue16 = recoveredValue1 + (1);
                        ((com.spire.presentation.packages.sprgcd)(recoveredValue15)).spr_u258B__uFE34_();
                        ((com.spire.presentation.packages.sprkxc)(this)).spr_uFE3C_ = ((1 & 1) != 0);
                        ((com.spire.presentation.packages.sprkxc)(this)).spr_u2587__u2023_();
                        int recoveredValue17 = (int)(recoveredValue16);
                        int recoveredValue18 = (int)(recoveredValue16);
                        recoveredValue1 = recoveredValue17;
                        recoveredValue2 = recoveredValue18;
                        continue looprecoveredValue3;
                     } else {
                        com.spire.presentation.packages.spryad recoveredValue20 = new com.spire.presentation.packages.spryad((short)((short)(10)));
                        throw recoveredValue20;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.spryad recoveredValue22 = new com.spire.presentation.packages.spryad((short)((short)(50)));
               throw recoveredValue22;
            }
         }
      }
   }

   private void spr_u251B__u2023_() throws java.io.IOException {
      com.spire.presentation.packages.sprkxc recoveredValue0 = (com.spire.presentation.packages.sprkxc)(this);
      looprecoveredValue1: while (true) {
         com.spire.presentation.packages.sprmuc recoveredValue2 = ((com.spire.presentation.packages.sprkxc)(recoveredValue0)).spr_u00B6_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprmuc)(recoveredValue2)).spr_u2339_();
         if (recoveredValue3 < 2) {
            return;
         } else {
            com.spire.presentation.packages.sprmuc recoveredValue4 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u00B6_;
            byte[] recoveredValue5 = ((com.spire.presentation.packages.sprmuc)(recoveredValue4)).spr_u251E__uFE3B_((int)(2), (int)(0));
            byte recoveredValue6 = recoveredValue5[0];
            short recoveredValue7 = (short)(recoveredValue6);
            short recoveredValue8 = recoveredValue7;
            byte recoveredValue9 = recoveredValue5[1];
            short recoveredValue10 = (short)(recoveredValue9);
            short recoveredValue11 = recoveredValue10;
            com.spire.presentation.packages.sprhj recoveredValue12 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u21A1__u2023_();
            ((com.spire.presentation.packages.sprhj)(recoveredValue12)).spr_u25CF_((short)(recoveredValue8), (short)(recoveredValue11));
            if (!(recoveredValue8 != 2)) {
               ((com.spire.presentation.packages.sprkxc)(this)).spr_u250A__u2023_();
               ((com.spire.presentation.packages.sprkxc)(this)).spr_u222C_ = ((1 & 1) != 0);
               ((com.spire.presentation.packages.sprkxc)(this)).spr_u21A1_ = ((1 & 1) != 0);
               com.spire.presentation.packages.sprgcd recoveredValue13 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
               ((com.spire.presentation.packages.sprgcd)(recoveredValue13)).spr_u250C__uFE3B_();
               java.io.IOException recoveredValue16 = new java.io.IOException((java.lang.String)(("Internal TLS error, this could be an attack")));
               throw recoveredValue16;
            }
            if (recoveredValue11 != 0) {
               ((com.spire.presentation.packages.sprkxc)(this)).spr_u253A__u2023_((short)(recoveredValue11));
               com.spire.presentation.packages.sprkxc recoveredValue17 = (com.spire.presentation.packages.sprkxc)(this);
               recoveredValue0 = recoveredValue17;
               continue looprecoveredValue1;
            } else {
               ((com.spire.presentation.packages.sprkxc)(this)).spr_u257D__u2023_((boolean)(((0 & 1) != 0)));
               ((com.spire.presentation.packages.sprkxc)(this)).spr_u253A__u2023_((short)(recoveredValue11));
               com.spire.presentation.packages.sprkxc recoveredValue18 = (com.spire.presentation.packages.sprkxc)(this);
               recoveredValue0 = recoveredValue18;
               continue looprecoveredValue1;
            }
         }
      }
   }

   private void spr_u251E__u2023_() throws java.io.IOException {
      looprecoveredValue0: while (true) {
         int recoveredValue1 = 0;
         com.spire.presentation.packages.sprmuc recoveredValue2 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u201C_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprmuc)(recoveredValue2)).spr_u2339_();
         if (recoveredValue3 < 4) {
            if (recoveredValue1 != 0) {
               continue looprecoveredValue0;
            } else {
               return;
            }
         } else {
            byte[] recoveredValue4 = new byte[4];
            byte[] recoveredValue5 = recoveredValue4;
            com.spire.presentation.packages.sprmuc recoveredValue6 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u201C_;
            ((com.spire.presentation.packages.sprmuc)(recoveredValue6)).spr_u2513__uFE3B_((byte[])(recoveredValue5), (int)(0), (int)(4), (int)(0));
            java.io.ByteArrayInputStream recoveredValue8 = new java.io.ByteArrayInputStream((byte[])(recoveredValue5));
            short recoveredValue9 = com.spire.presentation.packages.sprzsc.spr_u2327__u2023_((java.io.InputStream)(recoveredValue8));
            short recoveredValue10 = recoveredValue9;
            int recoveredValue11 = com.spire.presentation.packages.sprzsc.spr_u21C6__uFE34_((java.io.InputStream)(recoveredValue8));
            int recoveredValue12 = recoveredValue11;
            com.spire.presentation.packages.sprmuc recoveredValue13 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u201C_;
            int recoveredValue14 = ((com.spire.presentation.packages.sprmuc)(recoveredValue13)).spr_u2339_();
            int recoveredValue15 = (recoveredValue12 + 4);
            if (recoveredValue14 < recoveredValue15) {
               if (recoveredValue1 != 0) {
                  continue looprecoveredValue0;
               } else {
                  return;
               }
            } else {
               com.spire.presentation.packages.sprmuc recoveredValue16 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u201C_;
               byte[] recoveredValue17 = ((com.spire.presentation.packages.sprmuc)(recoveredValue16)).spr_u251E__uFE3B_((int)(recoveredValue12), (int)(4));
               byte[] recoveredValue18 = recoveredValue17;
               switch (recoveredValue10) {
                  case 0: {
                  ((com.spire.presentation.packages.sprkxc)(this)).spr_u250C__u2023_((short)(recoveredValue10), (byte[])(recoveredValue18));
                  int recoveredValue19 = 1;
                  if (recoveredValue19 != 0) {
                     continue looprecoveredValue0;
                  } else {
                     return;
                  }
                  }
                  case 20: {
                  com.spire.presentation.packages.sprkxc recoveredValue20 = (com.spire.presentation.packages.sprkxc)(this);
                  looprecoveredValue21: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprkxc recoveredValue22 = (com.spire.presentation.packages.sprkxc)(recoveredValue20);
                        recoveredValue20 = recoveredValue22;
                        continue looprecoveredValue21;
                     } else {
                        byte[] recoveredValue23 = ((com.spire.presentation.packages.sprkxc)(recoveredValue20)).spr_u222E_;
                        if (recoveredValue23 != null) {
                           com.spire.presentation.packages.sprgcd recoveredValue24 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
                           ((com.spire.presentation.packages.sprgcd)(recoveredValue24)).spr_u257B__uFE34_((byte[])(recoveredValue5), (int)(0), (int)(4));
                           com.spire.presentation.packages.sprgcd recoveredValue25 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
                           ((com.spire.presentation.packages.sprgcd)(recoveredValue25)).spr_u257B__uFE34_((byte[])(recoveredValue18), (int)(0), (int)(recoveredValue12));
                           ((com.spire.presentation.packages.sprkxc)(this)).spr_u250C__u2023_((short)(recoveredValue10), (byte[])(recoveredValue18));
                           int recoveredValue26 = 1;
                           if (recoveredValue26 != 0) {
                              continue looprecoveredValue0;
                           } else {
                              return;
                           }
                        } else {
                           com.spire.presentation.packages.sprcrc recoveredValue27 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u2531__u00AC_();
                           boolean recoveredValue28 = ((com.spire.presentation.packages.sprcrc)(recoveredValue27)).spr_u250F__uFEFF__u2014_();
                           if ((recoveredValue28 ? 1 : 0) != 0) {
                              byte[] recoveredValue29 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u25A2__u2022_((boolean)(((0 & 1) != 0)));
                              ((com.spire.presentation.packages.sprkxc)(this)).spr_u222E_ = recoveredValue29;
                              com.spire.presentation.packages.sprgcd recoveredValue30 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
                              ((com.spire.presentation.packages.sprgcd)(recoveredValue30)).spr_u257B__uFE34_((byte[])(recoveredValue5), (int)(0), (int)(4));
                              com.spire.presentation.packages.sprgcd recoveredValue31 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
                              ((com.spire.presentation.packages.sprgcd)(recoveredValue31)).spr_u257B__uFE34_((byte[])(recoveredValue18), (int)(0), (int)(recoveredValue12));
                              ((com.spire.presentation.packages.sprkxc)(this)).spr_u250C__u2023_((short)(recoveredValue10), (byte[])(recoveredValue18));
                              int recoveredValue32 = 1;
                              if (recoveredValue32 != 0) {
                                 continue looprecoveredValue0;
                              } else {
                                 return;
                              }
                           } else {
                              byte[] recoveredValue33 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u25A2__u2022_((boolean)(((1 & 1) != 0)));
                              ((com.spire.presentation.packages.sprkxc)(this)).spr_u222E_ = recoveredValue33;
                              com.spire.presentation.packages.sprgcd recoveredValue34 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
                              ((com.spire.presentation.packages.sprgcd)(recoveredValue34)).spr_u257B__uFE34_((byte[])(recoveredValue5), (int)(0), (int)(4));
                              com.spire.presentation.packages.sprgcd recoveredValue35 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
                              ((com.spire.presentation.packages.sprgcd)(recoveredValue35)).spr_u257B__uFE34_((byte[])(recoveredValue18), (int)(0), (int)(recoveredValue12));
                              ((com.spire.presentation.packages.sprkxc)(this)).spr_u250C__u2023_((short)(recoveredValue10), (byte[])(recoveredValue18));
                              int recoveredValue36 = 1;
                              if (recoveredValue36 != 0) {
                                 continue looprecoveredValue0;
                              } else {
                                 return;
                              }
                           }
                        }
                     }
                  }
                  }
                  default: {
                  com.spire.presentation.packages.sprgcd recoveredValue37 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
                  ((com.spire.presentation.packages.sprgcd)(recoveredValue37)).spr_u257B__uFE34_((byte[])(recoveredValue5), (int)(0), (int)(4));
                  com.spire.presentation.packages.sprgcd recoveredValue38 = ((com.spire.presentation.packages.sprkxc)(this)).spr_u232C_;
                  ((com.spire.presentation.packages.sprgcd)(recoveredValue38)).spr_u257B__uFE34_((byte[])(recoveredValue18), (int)(0), (int)(recoveredValue12));
                  ((com.spire.presentation.packages.sprkxc)(this)).spr_u250C__u2023_((short)(recoveredValue10), (byte[])(recoveredValue18));
                  int recoveredValue39 = 1;
                  if (recoveredValue39 != 0) {
                     continue looprecoveredValue0;
                  } else {
                     return;
                  }
                  }
               }
            }
         }
      }
   }
}
