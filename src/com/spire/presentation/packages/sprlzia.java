package com.spire.presentation.packages;

import java.util.UUID;

public final class sprlzia extends sprdyp<sprlzia> implements Comparable<sprlzia>, sprlda {
   private byte spr_u2022_;
   private byte spr_u00AE_;
   private byte spr_u00A9_;
   private byte spr_u2019_;
   private int spr_u00B6_;
   private byte spr_u201C_;
   private short spr_u2018_;
   private byte spr_u2020_;
   public static final sprlzia spr_u2026_ = new sprlzia();
   private byte spr_u203C_;
   private short spr_u201D_;
   private byte spr_u2031_;

   @Override
   public int compareTo(sprlzia value) {
      return this.spr_u2585__u2326__uFEFF__u2014_(value);
   }

   @Override
   public void spr_uFEFF__u2014__u252F_/* $VF was: spr﻿—┯ */(sprlzia value) {
      value.spr_u00B6_ = this.spr_u00B6_;
      value.spr_u201D_ = this.spr_u201D_;
      value.spr_u2018_ = this.spr_u2018_;
      value.spr_u2022_ = this.spr_u2022_;
      value.spr_u201C_ = this.spr_u201C_;
      value.spr_u00A9_ = this.spr_u00A9_;
      value.spr_u203C_ = this.spr_u203C_;
      value.spr_u2020_ = this.spr_u2020_;
      value.spr_u2031_ = this.spr_u2031_;
      value.spr_u2019_ = this.spr_u2019_;
      value.spr_u00AE_ = this.spr_u00AE_;
   }

   private int spr_u257B__u2326__uFEFF__u2014_/* $VF was: spr╻⌦﻿— */(long left, long right) {
      return left < right ? -1 : 1;
   }

   private static int spr_u2243__u2326__uFEFF__u2014_/* $VF was: spr≃⌦﻿— */(char[] output, int index, int high, int low) {
      output[index++] = Character.forDigit(high >> 4 & 15, 16);
      output[index++] = Character.forDigit(high & 15, 16);
      output[index++] = Character.forDigit(low >> 4 & 15, 16);
      output[index++] = Character.forDigit(low & 15, 16);
      return index;
   }

   private static int spr_u2591__u2326__uFEFF__u2014_/* $VF was: spr░⌦﻿— */(String value, int[] offset, int length) {
      int start = offset[0];
      long parsed = sprzeia.spr_u252B__u2242__uFEFF__u2014_/* $VF was: spr┫≂﻿— */(value, 16, 8192, offset);
      if (offset[0] - start != length) throw new IllegalStateException("Invalid UUID component: " + value);
      return (int)parsed;
   }

   @Override
   public int hashCode() {
      return this.spr_u00B6_ ^ ((this.spr_u201D_ & 65535) << 16 | this.spr_u2018_ & 65535) ^ ((this.spr_u00A9_ & 0xFF) << 24 | this.spr_u00AE_ & 0xFF);
   }

      public static boolean spr_u250C__u232B__uFEFF__u2014_(com.spire.presentation.packages.sprlzia arg0, com.spire.presentation.packages.sprlzia arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprlzia.spr_u215C__u2327__uFEFF__u2014_((com.spire.presentation.packages.sprlzia)(arg0), (com.spire.presentation.packages.sprlzia)(arg1));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   @Override
   public String spr_u21A1__u00A7_/* $VF was: spr↡§ */(String s, sprcta sprcta) {
      return this.spr_u21C6__u2030_/* $VF was: spr⇆‰ */(s);
   }

   public sprlzia(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja("b");
      }

      if (abyte.length != 16) {
         throw new sprquha(sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018p6a\u007fd-w>|\u007ff+j-?\u007fg\u007fi:k8q7%,m0p3a\u007fg:%n3q"));
      }

      this.spr_u00B6_ = abyte[3] << 24 | (abyte[2] & 255) << 16 | (abyte[1] & 255) << 8 | abyte[0] & 255;
      this.spr_u201D_ = (short)(abyte[5] << 8 | abyte[4] & 0xFF);
      this.spr_u2018_ = (short)(abyte[7] << 8 | abyte[6] & 0xFF);
      this.spr_u2022_ = abyte[8];
      this.spr_u201C_ = abyte[9];
      this.spr_u00A9_ = abyte[10];
      this.spr_u203C_ = abyte[11];
      this.spr_u2020_ = abyte[12];
      this.spr_u2031_ = abyte[13];
      this.spr_u2019_ = abyte[14];
      this.spr_u00AE_ = abyte[15];
   }

   public sprlzia spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprlzia sprlzia = new sprlzia();
      this.spr_u2339__u232B__uFEFF__u2014_/* $VF was: spr⌹⌫﻿— */(sprlzia);
      return sprlzia;
   }

   public static sprlzia spr_u2505__u2326__uFEFF__u2014_/* $VF was: spr┅⌦﻿— */(UUID uuid) {
      if (uuid == null) {
         return new sprlzia();
      }

      long i = uuid.getMostSignificantBits();
      long j = uuid.getLeastSignificantBits();
      return new sprlzia(i, j);
   }

   public sprlzia(int i, int j, int k, int l, int i1, int j1, int k1, int l1, int i2, int j2, int k2) {
      this.spr_u00B6_ = i;
      this.spr_u201D_ = (short)j;
      this.spr_u2018_ = (short)k;
      this.spr_u2022_ = (byte)l;
      this.spr_u201C_ = (byte)i1;
      this.spr_u00A9_ = (byte)j1;
      this.spr_u203C_ = (byte)k1;
      this.spr_u2020_ = (byte)l1;
      this.spr_u2031_ = (byte)i2;
      this.spr_u2019_ = (byte)j2;
      this.spr_u00AE_ = (byte)k2;
   }

   public sprlzia(long i, long j) {
      this.spr_u00B6_ = (int)(i >> 32);
      this.spr_u201D_ = (short)(i >> 16);
      this.spr_u2018_ = (short)i;
      this.spr_u2022_ = (byte)(j >> 56);
      this.spr_u201C_ = (byte)(j >> 48);
      this.spr_u00A9_ = (byte)(j >> 40);
      this.spr_u203C_ = (byte)(j >> 32);
      this.spr_u2020_ = (byte)(j >> 24);
      this.spr_u2031_ = (byte)(j >> 16);
      this.spr_u2019_ = (byte)(j >> 8);
      this.spr_u00AE_ = (byte)j;
   }

   @Override
   public boolean equals(Object object) {
      return object instanceof sprlzia && spr_u215C__u2327__uFEFF__u2014_/* $VF was: spr⅜⌧﻿— */(this, (sprlzia)object);
   }

   public static UUID spr_u252E__u2326__uFEFF__u2014_/* $VF was: spr┮⌦﻿— */(sprlzia sprlzia) {
      if (sprlzia == null) {
         return null;
      }

      long i = (long)sprlzia.spr_u00B6_ << 32 | (sprlzia.spr_u201D_ & 65535L) << 16 | sprlzia.spr_u2018_ & 65535L;
      long j = (sprlzia.spr_u2022_ & 255L) << 56
         | (sprlzia.spr_u201C_ & 255L) << 48
         | (sprlzia.spr_u00A9_ & 255L) << 40
         | (sprlzia.spr_u203C_ & 255L) << 32
         | (sprlzia.spr_u2020_ & 255L) << 24
         | (sprlzia.spr_u2031_ & 255L) << 16
         | (sprlzia.spr_u2019_ & 255L) << 8
         | sprlzia.spr_u00AE_ & 255L;
      return new UUID(i, j);
   }

   public int spr_u2585__u2326__uFEFF__u2014_/* $VF was: spr▅⌦﻿— */(sprlzia sprlzia) {
      if (sprlzia == null) {
         return 1;
      } else if (sprlzia.spr_u00B6_ != this.spr_u00B6_) {
         return this.spr_u257B__u2326__uFEFF__u2014_/* $VF was: spr╻⌦﻿— */(this.spr_u00B6_, sprlzia.spr_u00B6_);
      } else if (sprlzia.spr_u201D_ != this.spr_u201D_) {
         return this.spr_u257B__u2326__uFEFF__u2014_/* $VF was: spr╻⌦﻿— */(this.spr_u201D_, sprlzia.spr_u201D_);
      } else if (sprlzia.spr_u2018_ != this.spr_u2018_) {
         return this.spr_u257B__u2326__uFEFF__u2014_/* $VF was: spr╻⌦﻿— */(this.spr_u2018_, sprlzia.spr_u2018_);
      } else if (sprlzia.spr_u2022_ != this.spr_u2022_) {
         return this.spr_u257B__u2326__uFEFF__u2014_/* $VF was: spr╻⌦﻿— */(this.spr_u2022_, sprlzia.spr_u2022_);
      } else if (sprlzia.spr_u201C_ != this.spr_u201C_) {
         return this.spr_u257B__u2326__uFEFF__u2014_/* $VF was: spr╻⌦﻿— */(this.spr_u201C_, sprlzia.spr_u201C_);
      } else if (sprlzia.spr_u00A9_ != this.spr_u00A9_) {
         return this.spr_u257B__u2326__uFEFF__u2014_/* $VF was: spr╻⌦﻿— */(this.spr_u00A9_, sprlzia.spr_u00A9_);
      } else if (sprlzia.spr_u203C_ != this.spr_u203C_) {
         return this.spr_u257B__u2326__uFEFF__u2014_/* $VF was: spr╻⌦﻿— */(this.spr_u203C_, sprlzia.spr_u203C_);
      } else if (sprlzia.spr_u2020_ != this.spr_u2020_) {
         return this.spr_u257B__u2326__uFEFF__u2014_/* $VF was: spr╻⌦﻿— */(this.spr_u2020_, sprlzia.spr_u2020_);
      } else if (sprlzia.spr_u2031_ != this.spr_u2031_) {
         return this.spr_u257B__u2326__uFEFF__u2014_/* $VF was: spr╻⌦﻿— */(this.spr_u2031_, sprlzia.spr_u2031_);
      } else if (sprlzia.spr_u2019_ != this.spr_u2019_) {
         return this.spr_u257B__u2326__uFEFF__u2014_/* $VF was: spr╻⌦﻿— */(this.spr_u2019_, sprlzia.spr_u2019_);
      } else {
         return sprlzia.spr_u00AE_ != this.spr_u00AE_ ? this.spr_u257B__u2326__uFEFF__u2014_/* $VF was: spr╻⌦﻿— */(this.spr_u00AE_, sprlzia.spr_u00AE_) : 0;
      }
   }

   @Override
   public String toString() {
      return this.spr_u21C6__u2030_/* $VF was: spr⇆‰ */(sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b"));
   }

   public void spr_u2339__u232B__uFEFF__u2014_/* $VF was: spr⌹⌫﻿— */(sprlzia sprlzia) {
      sprlzia.spr_u00B6_ = this.spr_u00B6_;
      sprlzia.spr_u201D_ = this.spr_u201D_;
      sprlzia.spr_u2018_ = this.spr_u2018_;
      sprlzia.spr_u2022_ = this.spr_u2022_;
      sprlzia.spr_u201C_ = this.spr_u201C_;
      sprlzia.spr_u00A9_ = this.spr_u00A9_;
      sprlzia.spr_u203C_ = this.spr_u203C_;
      sprlzia.spr_u2020_ = this.spr_u2020_;
      sprlzia.spr_u2031_ = this.spr_u2031_;
      sprlzia.spr_u2019_ = this.spr_u2019_;
      sprlzia.spr_u00AE_ = this.spr_u00AE_;
   }

   public String spr_u21C6__u2030_/* $VF was: spr⇆‰ */(String s) {
      if (s == null || s.length() == 0) {
         s = sprnoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004");
      }

      int i = 0;
      byte b0 = 38;
      boolean flag = true;
      if (s.length() != 1) {
         throw new IllegalStateException(sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019j-h>q\u0000L1s>i6a\u0018p6a\u0019j-h>q\fu:f6c6f>q6j1"));
      }

      char[] achar;
      char c0;
      char[] achar1;
      if ((c0 = s.charAt(0)) == 'D' || c0 == 'd') {
         achar1 = new char[36];
         boolean flag3 = true;
         achar = achar1;
         b0 = 36;
         achar1 = achar;
      } else if (c0 == 'N' || c0 == 'n') {
         achar1 = new char[32];
         boolean flag2 = true;
         achar = achar1;
         b0 = 32;
         flag = false;
         achar1 = achar;
      } else if (c0 != 'B' && c0 != 'b') {
         if (c0 != 'P' && c0 != 'p') {
            throw new IllegalStateException(sprnoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006J2H!Q\u001fl.S!I)A\u0007P)A\u0006J2H!Q\u0013U%F)C)F!Q)J."));
         }

         achar1 = new char[38];
         boolean flag1 = true;
         achar = achar1;
         achar1[i++] = '(';
         achar1[37] = ')';
      } else {
         achar1 = new char[38];
         boolean flag4 = true;
         achar = achar1;
         achar1[i++] = '{';
         achar1[37] = '}';
      }

      i = spr_u2243__u2326__uFEFF__u2014_/* $VF was: spr≃⌦﻿— */(achar1, i, this.spr_u00B6_ >> 24, this.spr_u00B6_ >> 16);
      i = spr_u2243__u2326__uFEFF__u2014_/* $VF was: spr≃⌦﻿— */(achar, i, this.spr_u00B6_ >> 8, this.spr_u00B6_);
      if (flag) {
         achar[i++] = '-';
      }

      i = spr_u2243__u2326__uFEFF__u2014_/* $VF was: spr≃⌦﻿— */(achar, i, this.spr_u201D_ >> 8, this.spr_u201D_);
      if (flag) {
         achar[i++] = '-';
      }

      i = spr_u2243__u2326__uFEFF__u2014_/* $VF was: spr≃⌦﻿— */(achar, i, this.spr_u2018_ >> 8, this.spr_u2018_);
      if (flag) {
         achar[i++] = '-';
      }

      i = spr_u2243__u2326__uFEFF__u2014_/* $VF was: spr≃⌦﻿— */(achar, i, this.spr_u2022_, this.spr_u201C_);
      if (flag) {
         achar[i++] = '-';
      }

      i = spr_u2243__u2326__uFEFF__u2014_/* $VF was: spr≃⌦﻿— */(
         achar, spr_u2243__u2326__uFEFF__u2014_/* $VF was: spr≃⌦﻿— */(achar, spr_u2243__u2326__uFEFF__u2014_/* $VF was: spr≃⌦﻿— */(achar, i, this.spr_u00A9_, this.spr_u203C_), this.spr_u2020_, this.spr_u2031_), this.spr_u2019_, this.spr_u00AE_
      );
      return new String(achar, 0, b0);
   }

   public String spr_u2243__u232B__uFEFF__u2014_/* $VF was: spr≃⌫﻿— */(String s, sprvfja sprvfja) {
      return this.spr_u21C6__u2030_/* $VF was: spr⇆‰ */(s);
   }

   public static sprlzia spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */() {
      return spr_u2505__u2326__uFEFF__u2014_/* $VF was: spr┅⌦﻿— */(UUID.randomUUID());
   }

   public sprlzia(int i, short j, short k, byte[] abyte) {
      if (abyte == null) {
         throw new NullPointerException("d");
      }

      if (abyte.length != 8) {
         throw new sprquha(sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("D-b\u0000B*l;D-w>|\u001cq0wq%;%,m0p3a\u007fm>s:%3`1b+m\u007f=q"));
      }

      this.spr_u00B6_ = i;
      this.spr_u201D_ = (short)j;
      this.spr_u2018_ = (short)k;
      this.spr_u2022_ = abyte[0];
      this.spr_u201C_ = abyte[1];
      this.spr_u00A9_ = abyte[2];
      this.spr_u203C_ = abyte[3];
      this.spr_u2020_ = abyte[4];
      this.spr_u2031_ = abyte[5];
      this.spr_u2019_ = abyte[6];
      this.spr_u00AE_ = abyte[7];
   }

   public sprlzia(int i, short j, short k, byte l, byte i1, byte j1, byte k1, byte l1, byte i2, byte j2, byte k2) {
      this.spr_u00B6_ = i;
      this.spr_u201D_ = (short)j;
      this.spr_u2018_ = (short)k;
      this.spr_u2022_ = (byte)l;
      this.spr_u201C_ = (byte)i1;
      this.spr_u00A9_ = (byte)j1;
      this.spr_u203C_ = (byte)k1;
      this.spr_u2020_ = (byte)l1;
      this.spr_u2031_ = (byte)i2;
      this.spr_u2019_ = (byte)j2;
      this.spr_u00AE_ = (byte)k2;
   }

   public sprlzia(String s) {
      if (s == null) {
         throw new NullPointerException("g");
      }

      int i = 0;
      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = 0;
      int[] aint = aint1;

      try {
         if (s.indexOf(45, 0) < 0 && s.length() == 32) {
            s = sprraia.spr_u2522__u222B__uFEFF__u2014_/* $VF was: spr┢∫﻿— */(
               sprraia.spr_u2522__u222B__uFEFF__u2014_/* $VF was: spr┢∫﻿— */(sprraia.spr_u2522__u222B__uFEFF__u2014_/* $VF was: spr┢∫﻿— */(sprraia.spr_u2522__u222B__uFEFF__u2014_/* $VF was: spr┢∫﻿— */(s, 20, "-"), 16, "-"), 12, "-"),
               8,
               "-"
            );
         }

         if (s.indexOf(45, 0) < 0) {
            throw new IllegalStateException(
               new StringBuilder().insert(0, sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nk,p/u0w+`;%\u0018p6a\u007fC0w2d+?\u007f")).append(s).toString()
            );
         }

         String s1;
         String s2;
         if ((s1 = s.trim()).charAt(0) == '{') {
            if (s1.length() != 38 || s1.charAt(37) != '}') {
               throw new IllegalStateException(
                  new StringBuilder().insert(0, sprnoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("r2J.B`b5L$\u0005&J2H!Q`V4L.B`I%K'Q(\u001f`")).append(s).toString()
               );
            }

            i = 1;
            s2 = s1;
         } else if (s1.charAt(0) == '(') {
            if (s1.length() != 38 || s1.charAt(37) != ')') {
               throw new IllegalStateException(
                  new StringBuilder().insert(0, sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R-j1b\u007fB*l;%9j-h>q\u007fv+l1b\u007fi:k8q7?\u007f")).append(s).toString()
               );
            }

            i = 1;
            s2 = s1;
         } else {
            if (s1.length() != 36) {
               throw new IllegalStateException(
                  new StringBuilder().insert(0, sprnoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("r2J.B`b5L$\u0005&J2H!Q`V4L.B`I%K'Q(\u001f`")).append(s).toString()
               );
            }

            s2 = s1;
         }

         if (s2.charAt(8 + i) == '-' && s1.charAt(13 + i) == '-' && s1.charAt(18 + i) == '-' && s1.charAt(23 + i) == '-') {
            aint[0] = i;
            this.spr_u00B6_ = spr_u2591__u2326__uFEFF__u2014_/* $VF was: spr░⌦﻿— */(s1, aint, 8);
            aint[0]++;
            this.spr_u201D_ = (short)spr_u2591__u2326__uFEFF__u2014_/* $VF was: spr░⌦﻿— */(s1, aint, 4);
            aint[0]++;
            this.spr_u2018_ = (short)spr_u2591__u2326__uFEFF__u2014_/* $VF was: spr░⌦﻿— */(s1, aint, 4);
            aint[0]++;
            int j = spr_u2591__u2326__uFEFF__u2014_/* $VF was: spr░⌦﻿— */(s1, aint, 4);
            aint[0]++;
            i = aint[0];
            long k = sprzeia.spr_u252B__u2242__uFEFF__u2014_/* $VF was: spr┫≂﻿— */(s1, 16, 8192, aint);
            if (aint[0] - i != 12) {
               throw new IllegalStateException(
                  new StringBuilder().insert(0, sprnoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("r2J.B`b5L$\u0005&J2H!Q`V4L.B`I%K'Q(\u001f`")).append(s).toString()
               );
            }

            this.spr_u2022_ = (byte)(j >> 8);
            this.spr_u201C_ = (byte)j;
            this.spr_u00A9_ = (byte)((j = (int)(k >> 32)) >> 8);
            this.spr_u203C_ = (byte)j;
            this.spr_u2020_ = (byte)((j = (int)k) >> 24);
            this.spr_u2031_ = (byte)(j >> 16);
            this.spr_u2019_ = (byte)(j >> 8);
            this.spr_u00AE_ = (byte)j;
         } else {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("R-j1b\u007fc0w2d+?\u007fh6v,`;%0w\u007fh6v/i>f:a\u007fa>v7`,?\u007f"))
                  .append(s)
                  .toString()
            );
         }
      } catch (IndexOutOfBoundsException indexoutofboundsexception) {
         throw new IllegalStateException(sprnoq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006J2H!Q\u001fb5L$p.W%F/B.L:@$"));
      }
   }

   public sprlzia() {
      this.spr_u00B6_ = 0;
      this.spr_u201D_ = 0;
      this.spr_u2018_ = 0;
      this.spr_u2022_ = 0;
      this.spr_u201C_ = 0;
      this.spr_u00A9_ = 0;
      this.spr_u203C_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u2019_ = 0;
      this.spr_u00AE_ = 0;
   }

   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      byte[] abyte1 = new byte[16];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)this.spr_u00B6_;
      abyte[1] = (byte)(this.spr_u00B6_ >> 8);
      abyte[2] = (byte)(this.spr_u00B6_ >> 16);
      abyte[3] = (byte)(this.spr_u00B6_ >> 24);
      abyte[4] = (byte)this.spr_u201D_;
      abyte[5] = (byte)(this.spr_u201D_ >> 8);
      abyte[6] = (byte)this.spr_u2018_;
      abyte[7] = (byte)(this.spr_u2018_ >> 8);
      abyte[8] = this.spr_u2022_;
      abyte[9] = this.spr_u201C_;
      abyte[10] = this.spr_u00A9_;
      abyte[11] = this.spr_u203C_;
      abyte[12] = this.spr_u2020_;
      abyte[13] = this.spr_u2031_;
      abyte[14] = this.spr_u2019_;
      abyte[15] = this.spr_u00AE_;
      return abyte;
   }

      public static boolean spr_u215C__u2327__uFEFF__u2014_(com.spire.presentation.packages.sprlzia arg0, com.spire.presentation.packages.sprlzia arg1) {
      if (!(((java.lang.Object)(arg0)) != ((java.lang.Object)(arg1)))) {
         return ((1 & 1) != 0);
      }
      if (arg0 == null) {
         return ((0 & 1) != 0);
      } else {
         if (!(arg1 != null)) {
            return ((0 & 1) != 0);
         }
         int recoveredValue0 = ((com.spire.presentation.packages.sprlzia)(arg0)).spr_u00B6_;
         int recoveredValue1 = ((com.spire.presentation.packages.sprlzia)(arg1)).spr_u00B6_;
         if (!(recoveredValue0 == recoveredValue1)) {
            return ((0 & 1) != 0);
         }
         short recoveredValue2 = ((com.spire.presentation.packages.sprlzia)(arg0)).spr_u201D_;
         short recoveredValue3 = ((com.spire.presentation.packages.sprlzia)(arg1)).spr_u201D_;
         if (!(recoveredValue2 == recoveredValue3)) {
            return ((0 & 1) != 0);
         }
         short recoveredValue4 = ((com.spire.presentation.packages.sprlzia)(arg0)).spr_u2018_;
         short recoveredValue5 = ((com.spire.presentation.packages.sprlzia)(arg1)).spr_u2018_;
         if (!(recoveredValue4 == recoveredValue5)) {
            return ((0 & 1) != 0);
         }
         byte recoveredValue6 = ((com.spire.presentation.packages.sprlzia)(arg0)).spr_u2022_;
         byte recoveredValue7 = ((com.spire.presentation.packages.sprlzia)(arg1)).spr_u2022_;
         if (!(recoveredValue6 == recoveredValue7)) {
            return ((0 & 1) != 0);
         }
         byte recoveredValue8 = ((com.spire.presentation.packages.sprlzia)(arg0)).spr_u201C_;
         byte recoveredValue9 = ((com.spire.presentation.packages.sprlzia)(arg1)).spr_u201C_;
         if (!(recoveredValue8 == recoveredValue9)) {
            return ((0 & 1) != 0);
         }
         byte recoveredValue10 = ((com.spire.presentation.packages.sprlzia)(arg0)).spr_u00A9_;
         byte recoveredValue11 = ((com.spire.presentation.packages.sprlzia)(arg1)).spr_u00A9_;
         if (!(recoveredValue10 == recoveredValue11)) {
            return ((0 & 1) != 0);
         }
         byte recoveredValue12 = ((com.spire.presentation.packages.sprlzia)(arg0)).spr_u203C_;
         byte recoveredValue13 = ((com.spire.presentation.packages.sprlzia)(arg1)).spr_u203C_;
         if (!(recoveredValue12 == recoveredValue13)) {
            return ((0 & 1) != 0);
         }
         byte recoveredValue14 = ((com.spire.presentation.packages.sprlzia)(arg0)).spr_u2020_;
         byte recoveredValue15 = ((com.spire.presentation.packages.sprlzia)(arg1)).spr_u2020_;
         if (!(recoveredValue14 == recoveredValue15)) {
            return ((0 & 1) != 0);
         }
         byte recoveredValue16 = ((com.spire.presentation.packages.sprlzia)(arg0)).spr_u2031_;
         byte recoveredValue17 = ((com.spire.presentation.packages.sprlzia)(arg1)).spr_u2031_;
         if (!(recoveredValue16 == recoveredValue17)) {
            return ((0 & 1) != 0);
         }
         byte recoveredValue18 = ((com.spire.presentation.packages.sprlzia)(arg0)).spr_u2019_;
         byte recoveredValue19 = ((com.spire.presentation.packages.sprlzia)(arg1)).spr_u2019_;
         if (!(recoveredValue18 == recoveredValue19)) {
            return ((0 & 1) != 0);
         }
         byte recoveredValue20 = ((com.spire.presentation.packages.sprlzia)(arg0)).spr_u00AE_;
         byte recoveredValue21 = ((com.spire.presentation.packages.sprlzia)(arg1)).spr_u00AE_;
         if (!(recoveredValue20 == recoveredValue21)) {
            return ((0 & 1) != 0);
         }
         return ((1 & 1) != 0);
      }
   }


   public sprlzia(long i, int j, int k, short l, short i1, short j1, short k1, short l1, short i2, short j2, short k2) {
      this.spr_u00B6_ = (int)i;
      this.spr_u201D_ = (short)j;
      this.spr_u2018_ = (short)k;
      this.spr_u2022_ = (byte)l;
      this.spr_u201C_ = (byte)i1;
      this.spr_u00A9_ = (byte)j1;
      this.spr_u203C_ = (byte)k1;
      this.spr_u2020_ = (byte)l1;
      this.spr_u2031_ = (byte)i2;
      this.spr_u2019_ = (byte)j2;
      this.spr_u00AE_ = (byte)k2;
   }

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }
}
