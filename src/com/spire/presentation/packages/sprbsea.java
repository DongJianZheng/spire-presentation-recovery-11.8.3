package com.spire.presentation.packages;

public class sprbsea extends sprvsea {
   private boolean spr_u2031_ = true;

   public void spr_u233A__u00A7__uFEFF__u2014_/* $VF was: spr⌺§﻿— */(short[] ashort) {
      byte[] abyte1 = new byte[ashort.length * sprpwea.spr_u258F__u2122__uFEFF__u2014_/* $VF was: spr▏™﻿— */()[8]];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2156__u2122__uFEFF__u2014_/* $VF was: spr⅖™﻿— */(ashort, abyte);
      this.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte1);
   }

   public boolean spr_u252C__u2122__uFEFF__u2014_/* $VF was: spr┬™﻿— */() {
      return this.spr_u2031_;
   }

   public short[] spr_u2578__u2122__uFEFF__u2014_/* $VF was: spr╸™﻿— */(byte[] abyte) {
      short[] ashort1 = new short[abyte.length / 2];
      boolean flag = true;
      short[] ashort = ashort1;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(ashort), 0, abyte.length);
      return ashort;
   }

   public int[] spr_u2018__u2122__uFEFF__u2014_/* $VF was: spr‘™﻿— */(byte[] abyte) {
      int[] aint1 = new int[abyte.length / 2];
      int l = 1;
      int[] aint = aint1;

      int i;
      for (int j = i = 0; j < abyte.length / 2; j = i) {
         int k = i;
         l = sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, i * 2);
         i++;
         aint[k] = l;
      }

      return aint;
   }

   public void spr_u222C__u00A7__uFEFF__u2014_/* $VF was: spr∬§﻿— */(long[] along) {
      byte[] abyte1 = new byte[along.length * sprpwea.spr_u258F__u2122__uFEFF__u2014_/* $VF was: spr▏™﻿— */()[4]];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2545__u2122__uFEFF__u2014_/* $VF was: spr╅™﻿— */(along, abyte);
      this.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte1);
   }

   public void spr_u25A2__u2122__uFEFF__u2014_/* $VF was: spr▢™﻿— */(double[] adouble, byte[] abyte) {
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(adouble), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, adouble.length * 8);
   }

   public sprovea spr_u2581__u2122__uFEFF__u2014_/* $VF was: spr▁™﻿— */() {
      Object object = null;
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u2102__u00AC_/* $VF was: sprℂ¬ */(abyte) == 8) {
         long[] along = this.spr_u2595__u2122__uFEFF__u2014_/* $VF was: spr▕™﻿— */(abyte);
         return new sprovea(along[0], along[1]);
      } else if (this.spr_u2031_) {
         throw new spreica(sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012=5\"18;=?\n,,1? &;!no\u0017.:!;;t=1.0olo66 *'o2=;\"t;<*t< =1.9a"));
      } else {
         return (sprovea)object;
      }
   }

   public sprbsea(spreen spreen) {
      super(spreen);
   }

   public void spr_u250D__u250D_/* $VF was: spr┍┍ */(int i) {
      int[] aint1 = new int[1];
      boolean flag = true;
      int[] aint = aint1;
      aint[0] = i;
      this.spr_u3027__u00AE__uFEFF__u2014_/* $VF was: spr〧®﻿— */(aint);
   }

   public sprbsea(spreen spreen, boolean i) {
      super(spreen, (boolean)i);
   }

   public int spr_u224B__u00A7__uFEFF__u2014_/* $VF was: spr≋§﻿— */() {
      int[] aint = this.spr_u2476__u2122__uFEFF__u2014_/* $VF was: spr⑶™﻿— */(1);
      int i = 0;
      if (aint != null && aint.length == 1) {
         return i = aint[0];
      } else if (this.spr_u2031_) {
         throw new spreica(
            sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\"\u001e\u0005\u0001\u0001\u001b\u000b\u001e\u000f)\u001c\u000f\u0001\u001c\u0010\u0005\u000b\u0002^L'\r\n\u0002\u000b\u0018D\u001e\u0001\r\u0000L1?\f\u0003\u0016\u0018D\u001a\u0005\u0000\u0011\tJ"
            )
         );
      } else {
         return i;
      }
   }

   public void spr_u2518__u2122__uFEFF__u2014_/* $VF was: spr┘™﻿— */(sprovea[] asprovea, byte[] abyte) {
      int i;
      for (int j = i = 0; j < asprovea.length; j = i) {
         byte[] abyte1 = sprtzja.spr_u2243__u2447__uFEFF__u2014_/* $VF was: spr≃⑇﻿— */(asprovea[i].spr_u2326__u00A7__uFEFF__u2014_/* $VF was: spr⌦§﻿— */());
         byte[] abyte2 = sprtzja.spr_u2243__u2447__uFEFF__u2014_/* $VF was: spr≃⑇﻿— */(asprovea[i].spr_u2516__u2122__uFEFF__u2014_/* $VF was: spr┖™﻿— */());
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i * 8, 4);
         sprvvja sprvvjax = sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2);
         sprvvja sprvvjax__local108_18 = sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte);
         int k = i * 8;
         i++;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvjax__local108_18, 0, sprvvjax__local108_18, k + 1, 4);
      }
   }

   public int[] spr_uFE3C__u2122__uFEFF__u2014_/* $VF was: spr︼™﻿— */(int i) {
      if (i < 0) {
         throw new sprawja("count", sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n,?1, *0o5o$ '& &\"*t!!\"6*&a"));
      } else {
         return this.spr_u258C__u2122__uFEFF__u2014_/* $VF was: spr▌™﻿— */(i & 4294967295L);
      }
   }

   public byte[] spr_u2590__u2122__uFEFF__u2014_/* $VF was: spr▐™﻿— */(long i) {
      byte[] abyte = null;
      byte[] abyte1;
      if ((abyte1 = this.spr_u2018__u00A7__uFEFF__u2014_/* $VF was: spr‘§﻿— */(i)) != null) {
         byte[] abyte2 = new byte[(int)(i & 4294967295L)];
         boolean flag = true;
         abyte = abyte2;
         if ((i & 4294967295L) <= 2147483647L) {
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, (int)(i & 4294967295L)
            );
            return abyte;
         }

         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, Integer.MAX_VALUE);
         long j = (i & 4294967295L) - 2147483647L & 4294967295L;
         long k = 2147483647L;

         long l;
         for (long i1 = l = 0L; (i1 & 4294967295L) < (j & 4294967295L); i1 = ++l) {
            abyte[(int)k] = abyte1[(int)k];
            k++;
         }
      }

      return abyte;
   }

   public float[] spr_u21A0__u2122__uFEFF__u2014_/* $VF was: spr↠™﻿— */(long i) {
      byte[] abyte = this.spr_u2018__u00A7__uFEFF__u2014_/* $VF was: spr‘§﻿— */((i & 4294967295L) * 4L & 4294967295L);
      float[] afloat = null;
      if (abyte != null) {
         afloat = this.spr_u257B__u2122__uFEFF__u2014_/* $VF was: spr╻™﻿— */(abyte);
      }

      return afloat;
   }

   public void spr_u2543__u2122__uFEFF__u2014_/* $VF was: spr╃™﻿— */(byte i) {
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)i;
      this.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
   }

   public void spr_uFE3C__u00A7__uFEFF__u2014_/* $VF was: spr︼§﻿— */(byte i) {
      byte[] abyte1 = new byte[1];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)i;
      this.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
   }

   public sprovea[] spr_u222D__u2122__uFEFF__u2014_/* $VF was: spr∭™﻿— */(long i) {
      sprovea[] asprovea = null;
      byte[] abyte1 = new byte[(int)((i & 4294967295L) * 8L & 4294967295L)];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u2102__u00AC_/* $VF was: sprℂ¬ */(abyte) == abyte.length) {
         long[] along = this.spr_u2595__u2122__uFEFF__u2014_/* $VF was: spr▕™﻿— */(abyte);
         sprovea[] asprovea1 = new sprovea[(int)(i & 4294967295L)];
         flag = true;
         asprovea = asprovea1;

         int j;
         for (int k = j = 0; k < (i & 4294967295L); k = j) {
            int l = j;
            sprovea sprovea = new sprovea(along[j * 2], along[j * 2 + 1]);
            j++;
            asprovea[l] = sprovea;
         }
      } else if (this.spr_u2031_) {
         String[] astring = new String[3];
         boolean flag1 = true;
         astring[0] = sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "*\u0016\r\t\t\u0013\u0003\u0016\u0007!\u0014\u0007\t\u0014\u0018\r\u0003\nVD/\u0005\u0002\n\u0003\u0010L\u0016\t\u0005\bD"
         );
         astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(abyte.length);
         astring[2] = sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("o66 *'o2=;\"t;<*t< =1.9a");
         throw new spreica(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      }

      return asprovea;
   }

   public void spr_u2507__u2122__uFEFF__u2014_/* $VF was: spr┇™﻿— */(int[] aint, byte[] abyte) {
      int i;
      for (int j = i = 0; j < aint.length; j = i) {
         byte[] abyte1 = sprtzja.spr_u2542__u2446__uFEFF__u2014_/* $VF was: spr╂⑆﻿— */(aint[i]);
         abyte[i * 2 + 0] = abyte1[0];
         int k = i * 2 + 1;
         byte b0 = abyte1[1];
         i++;
         abyte[k] = b0;
      }
   }

   public byte spr_u253B__u2514_/* $VF was: spr┻└ */() {
      byte[] abyte = this.spr_u2538__u2122__uFEFF__u2014_/* $VF was: spr┸™﻿— */(1);
      byte b0 = 0;
      if (abyte != null && abyte.length == 1) {
         return b0 = abyte[0];
      } else if (this.spr_u2031_) {
         throw new spreica(
            sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*\u0016\r\t\t\u0013\u0003\u0016\u0007!\u0014\u0007\t\u0014\u0018\r\u0003\nVD/\u0005\u0002\n\u0003\u0010L\u0016\t\u0005\bD?&\u0015\u0010\tD\u001a\u0005\u0000\u0011\tJ"
            )
         );
      } else {
         return b0;
      }
   }

   public short[] spr_u2541__u2122__uFEFF__u2014_/* $VF was: spr╁™﻿— */(int i) {
      if (i < 0) {
         throw new sprawja("count", sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n,?1, *0o5o$ '& &\"*t!!\"6*&a"));
      } else {
         return this.spr_u2122__u00A7__uFEFF__u2014_/* $VF was: spr™§﻿— */(i & 4294967295L);
      }
   }

   public float[] spr_u257B__u2122__uFEFF__u2014_/* $VF was: spr╻™﻿— */(byte[] abyte) {
      float[] afloat1 = new float[abyte.length / 4];
      boolean flag = true;
      float[] afloat = afloat1;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(afloat), 0, abyte.length);
      return afloat;
   }

   public long[] spr_u254B__u2122__uFEFF__u2014_/* $VF was: spr╋™﻿— */(long i) {
      long[] along = null;
      byte[] abyte;
      if ((abyte = this.spr_u2018__u00A7__uFEFF__u2014_/* $VF was: spr‘§﻿— */((i & 4294967295L) * 4L & 4294967295L)) != null) {
         along = this.spr_u2595__u2122__uFEFF__u2014_/* $VF was: spr▕™﻿— */(abyte);
      }

      return along;
   }

   public double[] spr_u3028__u2122__uFEFF__u2014_/* $VF was: spr〨™﻿— */(long i) {
      byte[] abyte = this.spr_u2018__u00A7__uFEFF__u2014_/* $VF was: spr‘§﻿— */((i & 4294967295L) * 8L & 4294967295L);
      double[] adouble = null;
      if (abyte != null) {
         adouble = this.spr_u2587__u2122__uFEFF__u2014_/* $VF was: spr▇™﻿— */(abyte);
      }

      return adouble;
   }

   public void spr_u2156__u2122__uFEFF__u2014_/* $VF was: spr⅖™﻿— */(short[] ashort, byte[] abyte) {
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(ashort), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, ashort.length * 2);
   }

   public void spr_u2500__u2122__uFEFF__u2014_/* $VF was: spr─™﻿— */(int i) {
      int[] aint1 = new int[1];
      boolean flag = true;
      int[] aint = aint1;
      aint[0] = i;
      this.spr_u251C__u2122__uFEFF__u2014_/* $VF was: spr├™﻿— */(aint);
   }

   public void spr_u21C7__u00A7__uFEFF__u2014_/* $VF was: spr⇇§﻿— */(float[] afloat, byte[] abyte) {
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(afloat), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, afloat.length * 4);
   }

   public short[] spr_u2122__u00A7__uFEFF__u2014_/* $VF was: spr™§﻿— */(long i) {
      short[] ashort = null;
      byte[] abyte;
      if ((abyte = this.spr_u2018__u00A7__uFEFF__u2014_/* $VF was: spr‘§﻿— */((i & 4294967295L) * 2L & 4294967295L)) != null) {
         ashort = this.spr_u2578__u2122__uFEFF__u2014_/* $VF was: spr╸™﻿— */(abyte);
      }

      return ashort;
   }

   public void spr_u2553__u2122__uFEFF__u2014_/* $VF was: spr╓™﻿— */(long i) {
      long[] along1 = new long[1];
      boolean flag = true;
      long[] along = along1;
      along[0] = i;
      this.spr_u222C__u00A7__uFEFF__u2014_/* $VF was: spr∬§﻿— */(along);
   }

   public sprovea[] spr_u2440__u2122__uFEFF__u2014_/* $VF was: spr⑀™﻿— */(int i) {
      if (i < 0) {
         throw new sprawja(
            "count",
            sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0014\u0014\t\u0007\u0018\u0001\bD\rD\u001c\u000b\u001f\r\u0018\r\u001a\u0001L\n\u0019\t\u000e\u0001\u001eJ")
         );
      } else {
         return this.spr_u222D__u2122__uFEFF__u2014_/* $VF was: spr∭™﻿— */(i & 4294967295L);
      }
   }

   public void spr_u257F__u2122__uFEFF__u2014_/* $VF was: spr╿™﻿— */(int[] aint, byte[] abyte) {
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aint), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, aint.length * 4);
   }

   public byte[] spr_u2538__u2122__uFEFF__u2014_/* $VF was: spr┸™﻿— */(int i) {
      if (i < 0) {
         throw new sprawja("count", sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n,?1, *0o5o$ '& &\"*t!!\"6*&a"));
      } else {
         return this.spr_u2590__u2122__uFEFF__u2014_/* $VF was: spr▐™﻿— */(i & 4294967295L);
      }
   }

   public byte spr_u2042__u2122__uFEFF__u2014_/* $VF was: spr⁂™﻿— */() {
      byte[] abyte = this.spr_u25A4__u2122__uFEFF__u2014_/* $VF was: spr▤™﻿— */(1);
      byte b0 = 0;
      if (abyte != null && abyte.length == 1) {
         return b0 = abyte[0];
      } else if (this.spr_u2031_) {
         throw new spreica(
            sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*\u0016\r\t\t\u0013\u0003\u0016\u0007!\u0014\u0007\t\u0014\u0018\r\u0003\nVD/\u0005\u0002\n\u0003\u0010L\u0016\t\u0005\bD9&\u0015\u0010\tD\u001a\u0005\u0000\u0011\tJ"
            )
         );
      } else {
         return b0;
      }
   }

   public long spr_u250D__u2122__uFEFF__u2014_/* $VF was: spr┍™﻿— */() {
      long[] along = this.spr_u2532__u2122__uFEFF__u2014_/* $VF was: spr┲™﻿— */(1);
      long i = 0L;
      if (along != null && along.length == 1) {
         return i = along[0];
      } else if (this.spr_u2031_) {
         throw new spreica(sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012=5\"18;=?\n,,1? &;!no\u0017.:!;;t=1.0o\u0001\u0003;!3o\".8:1a"));
      } else {
         return i;
      }
   }

   public long[] spr_u2595__u2122__uFEFF__u2014_/* $VF was: spr▕™﻿— */(byte[] abyte) {
      long[] along1 = new long[abyte.length / 4];
      boolean flag = true;
      long[] along = along1;

      int i;
      for (int j = i = 0; j < along.length; j = i) {
         int l = i;
         long k = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, i * 4);
         i++;
         along[l] = k;
      }

      return along;
   }

   public int[] spr_u258C__u2122__uFEFF__u2014_/* $VF was: spr▌™﻿— */(long i) {
      byte[] abyte = this.spr_u2018__u00A7__uFEFF__u2014_/* $VF was: spr‘§﻿— */((i & 4294967295L) * 4L & 4294967295L);
      int[] aint = null;
      if (abyte != null) {
         aint = this.spr_u322D__u20DF__u00AE__uFEFF__u2014_/* $VF was: spr㈭⃟®﻿— */(abyte);
      }

      return aint;
   }

   public void spr_u00AC__u2122__uFEFF__u2014_/* $VF was: spr¬™﻿— */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public spronea[] spr_u250E__u2122__uFEFF__u2014_/* $VF was: spr┎™﻿— */(long i) {
      spronea[] aspronea = null;
      byte[] abyte1 = new byte[(int)((i & 4294967295L) * 8L & 4294967295L)];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u2102__u00AC_/* $VF was: sprℂ¬ */(abyte) == abyte.length) {
         int[] aint = this.spr_u322D__u20DF__u00AE__uFEFF__u2014_/* $VF was: spr㈭⃟®﻿— */(abyte);
         spronea[] aspronea1 = new spronea[(int)(i & 4294967295L)];
         flag = true;
         aspronea = aspronea1;

         int j;
         for (int k = j = 0; k < (i & 4294967295L); k = j) {
            int l = j;
            spronea spronea = new spronea(aint[j * 2], aint[j * 2 + 1]);
            j++;
            aspronea[l] = spronea;
         }
      } else if (this.spr_u2031_) {
         String[] astring = new String[3];
         boolean flag1 = true;
         astring[0] = sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "*\u0016\r\t\t\u0013\u0003\u0016\u0007!\u0014\u0007\t\u0014\u0018\r\u0003\nVD/\u0005\u0002\n\u0003\u0010L\u0016\t\u0005\bD"
         );
         astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(abyte.length);
         astring[2] = sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("o66 *'o2=;\"t;<*t< =1.9a");
         throw new spreica(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
      }

      return aspronea;
   }

   public double[] spr_u2020__u2122__uFEFF__u2014_/* $VF was: spr†™﻿— */(int i) {
      if (i < 0) {
         throw new sprawja(
            "count",
            sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0014\u0014\t\u0007\u0018\u0001\bD\rD\u001c\u000b\u001f\r\u0018\r\u001a\u0001L\n\u0019\t\u000e\u0001\u001eJ")
         );
      } else {
         return this.spr_u3028__u2122__uFEFF__u2014_/* $VF was: spr〨™﻿— */(i & 4294967295L);
      }
   }

   public int[] spr_u2476__u2122__uFEFF__u2014_/* $VF was: spr⑶™﻿— */(int i) {
      if (i < 0) {
         throw new sprawja("count", sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n,?1, *0o5o$ '& &\"*t!!\"6*&a"));
      } else {
         return this.spr_u253E__u2122__uFEFF__u2014_/* $VF was: spr┾™﻿— */(i & 4294967295L);
      }
   }

   public long[] spr_u2532__u2122__uFEFF__u2014_/* $VF was: spr┲™﻿— */(int i) {
      if (i < 0) {
         throw new sprawja(
            "count",
            sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0014\u0014\t\u0007\u0018\u0001\bD\rD\u001c\u000b\u001f\r\u0018\r\u001a\u0001L\n\u0019\t\u000e\u0001\u001eJ")
         );
      } else {
         return this.spr_u254B__u2122__uFEFF__u2014_/* $VF was: spr╋™﻿— */(i & 4294967295L);
      }
   }

   public void spr_uFE34__u00A7__uFEFF__u2014_/* $VF was: spr︴§﻿— */(byte[] abyte) {
      byte[] abyte2 = new byte[abyte.length];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, abyte1.length);
      this.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte1);
   }

   public void spr_u2545__u2122__uFEFF__u2014_/* $VF was: spr╅™﻿— */(long[] along, byte[] abyte) {
      int i;
      for (int j = i = 0; j < along.length; j = i) {
         byte[] abyte1 = sprtzja.spr_u2243__u2447__uFEFF__u2014_/* $VF was: spr≃⑇﻿— */(along[i]);
         abyte[4 * i + 0] = abyte1[0];
         abyte[4 * i + 1] = abyte1[1];
         abyte[4 * i + 2] = abyte1[2];
         int k = 4 * i + 3;
         byte b0 = abyte1[3];
         i++;
         abyte[k] = b0;
      }
   }

   public void spr_u232B__u2122__uFEFF__u2014_/* $VF was: spr⌫™﻿— */(short i) {
      short[] ashort1 = new short[1];
      boolean flag = true;
      short[] ashort = ashort1;
      ashort[0] = (short)i;
      this.spr_u233A__u00A7__uFEFF__u2014_/* $VF was: spr⌺§﻿— */(ashort);
   }

   public spronea[] spr_u2122__u00AE__uFEFF__u2014_/* $VF was: spr™®﻿— */(int i) {
      if (i < 0) {
         throw new sprawja("count", sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n,?1, *0o5o$ '& &\"*t!!\"6*&a"));
      } else {
         return this.spr_u250E__u2122__uFEFF__u2014_/* $VF was: spr┎™﻿— */(i & 4294967295L);
      }
   }

   public void spr_u322C__u20DD__u00AE__uFEFF__u2014_/* $VF was: spr㈬⃝®﻿— */(double d0) {
      double[] adouble1 = new double[1];
      boolean flag = true;
      double[] adouble = adouble1;
      adouble[0] = d0;
      this.spr_u2515__u2122__uFEFF__u2014_/* $VF was: spr┕™﻿— */(adouble);
   }

   public spronea spr_u2021__u00A7__uFEFF__u2014_/* $VF was: spr‡§﻿— */() {
      Object object = null;
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u2102__u00AC_/* $VF was: sprℂ¬ */(abyte) == 8) {
         int[] aint = this.spr_u322D__u20DF__u00AE__uFEFF__u2014_/* $VF was: spr㈭⃟®﻿— */(abyte);
         return new spronea(aint[0], aint[1]);
      } else if (this.spr_u2031_) {
         throw new spreica(
            sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*\u0016\r\t\t\u0013\u0003\u0016\u0007!\u0014\u0007\t\u0014\u0018\r\u0003\nVD/\u0005\u0002\n\u0003\u0010L\u0016\t\u0005\bDTD\u000e\u001d\u0018\u0001\u001fD\n\u0016\u0003\tL\u0010\u0004\u0001L\u0017\u0018\u0016\t\u0005\u0001J"
            )
         );
      } else {
         return (spronea)object;
      }
   }

   public void spr_u2339__u00A7__uFEFF__u2014_/* $VF was: spr⌹§﻿— */(sprovea sprovea) {
      sprovea[] asprovea1 = new sprovea[1];
      boolean flag = true;
      sprovea[] asprovea = asprovea1;
      asprovea[0] = sprovea;
      this.spr_u2525__u2122__uFEFF__u2014_/* $VF was: spr┥™﻿— */(asprovea);
   }

   public double spr_u252D__u2514_/* $VF was: spr┭└ */() {
      double[] adouble = this.spr_u2020__u2122__uFEFF__u2014_/* $VF was: spr†™﻿— */(1);
      double d0 = 0.0;
      if (adouble != null && adouble.length == 1) {
         return d0 = adouble[0];
      } else if (this.spr_u2031_) {
         throw new spreica(sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t&.9*# &$\u001177*$;= :ut\f5!:  o&*5+t+;:6#1o\".8:1a"));
      } else {
         return d0;
      }
   }

   public void spr_u2585__u250D_/* $VF was: spr▅┍ */(float f) {
      float[] afloat1 = new float[1];
      boolean flag = true;
      float[] afloat = afloat1;
      afloat[0] = f;
      this.spr_u2556__u250A_/* $VF was: spr╖┊ */(afloat);
   }

   public float[] spr_u2527__u2122__uFEFF__u2014_/* $VF was: spr┧™﻿— */(int i) {
      if (i < 0) {
         throw new sprawja(
            "count",
            sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u0014\u0014\t\u0007\u0018\u0001\bD\rD\u001c\u000b\u001f\r\u0018\r\u001a\u0001L\n\u0019\t\u000e\u0001\u001eJ")
         );
      } else {
         return this.spr_u21A0__u2122__uFEFF__u2014_/* $VF was: spr↠™﻿— */(i & 4294967295L);
      }
   }

   public void spr_u2525__u2122__uFEFF__u2014_/* $VF was: spr┥™﻿— */(sprovea[] asprovea) {
      int i;
      for (int j = i = 0; j < asprovea.length; j = i) {
         sprovea sprovea = asprovea[i];
         byte[] abyte2 = new byte[4];
         boolean flag2 = true;
         byte[] abyte = abyte2;
         long[] along1 = new long[1];
         boolean flag3 = true;
         along1[0] = sprovea.spr_u2326__u00A7__uFEFF__u2014_/* $VF was: spr⌦§﻿— */();
         this.spr_u2545__u2122__uFEFF__u2014_/* $VF was: spr╅™﻿— */(along1, abyte);
         byte[] abyte3 = new byte[4];
         boolean flag = true;
         byte[] abyte1 = abyte3;
         long[] along = new long[1];
         boolean flag1 = true;
         along[0] = sprovea.spr_u2516__u2122__uFEFF__u2014_/* $VF was: spr┖™﻿— */();
         this.spr_u2545__u2122__uFEFF__u2014_/* $VF was: spr╅™﻿— */(along, abyte1);
         i++;
         this.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
         this.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte1);
      }
   }

   public byte[] spr_u2018__u00A7__uFEFF__u2014_/* $VF was: spr‘§﻿— */(long i) {
      byte[] abyte1 = new byte[(int)(i & 4294967295L)];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u2102__u00AC_/* $VF was: sprℂ¬ */(abyte) != (i & 4294967295L)) {
         if (this.spr_u2031_) {
            String[] astring = new String[3];
            boolean flag1 = true;
            astring[0] = sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012=5\"18;=?\n,,1? &;!no\u0017.:!;;t=1.0o");
            astring[1] = sprhjha.spr_u2583__u2515_/* $VF was: spr▃┕ */(i);
            astring[2] = sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u000e\u001d\u0018\u0001\u001fD\n\u0016\u0003\tL\u0017\u0018\u0016\t\u0005\u0001J");
            throw new IllegalStateException(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
         }

         abyte = null;
      }

      return abyte;
   }

   public int[] spr_u253E__u2122__uFEFF__u2014_/* $VF was: spr┾™﻿— */(long i) {
      int[] aint = null;
      byte[] abyte;
      if ((abyte = this.spr_u2018__u00A7__uFEFF__u2014_/* $VF was: spr‘§﻿— */((i & 4294967295L) * 2L & 4294967295L)) != null) {
         aint = this.spr_u2018__u2122__uFEFF__u2014_/* $VF was: spr‘™﻿— */(abyte);
      }

      return aint;
   }

   public short spr_u250A__u2122__uFEFF__u2014_/* $VF was: spr┊™﻿— */() {
      short[] ashort = this.spr_u2541__u2122__uFEFF__u2014_/* $VF was: spr╁™﻿— */(1);
      short short1 = 0;
      if (ashort != null && ashort.length == 1) {
         return short1 = ashort[0];
      } else if (this.spr_u2031_) {
         throw new spreica(sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t&.9*# &$\u001177*$;= :ut\f5!:  o&*5+t\u001c\u0007';= o\".8:1a"));
      } else {
         return short1;
      }
   }

   public void spr_u06E9__u00A7__uFEFF__u2014_/* $VF was: spr۩§﻿— */(spronea[] aspronea) {
      int i;
      for (int j = i = 0; j < aspronea.length; j = i) {
         spronea spronea = aspronea[i];
         byte[] abyte2 = new byte[4];
         boolean flag2 = true;
         byte[] abyte = abyte2;
         int[] aint1 = new int[1];
         boolean flag3 = true;
         aint1[0] = spronea.spr_u2326__u00A7__uFEFF__u2014_/* $VF was: spr⌦§﻿— */();
         this.spr_u257F__u2122__uFEFF__u2014_/* $VF was: spr╿™﻿— */(aint1, abyte);
         byte[] aint = new byte[4];
         boolean flag = true;
         byte[] abyte1 = (byte[])aint;
         int[] aint__int_array_735_631 = new int[1];
         boolean flag1 = true;
         aint__int_array_735_631[0] = spronea.spr_u2516__u2122__uFEFF__u2014_/* $VF was: spr┖™﻿— */();
         this.spr_u257F__u2122__uFEFF__u2014_/* $VF was: spr╿™﻿— */(aint__int_array_735_631, abyte1);
         i++;
         this.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte);
         this.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte1);
      }
   }

   public void spr_u2556__u250A_/* $VF was: spr╖┊ */(float[] afloat) {
      byte[] abyte1 = new byte[afloat.length * 4];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u21C7__u00A7__uFEFF__u2014_/* $VF was: spr⇇§﻿— */(afloat, abyte);
      this.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte1);
   }

   public void spr_u251C__u2122__uFEFF__u2014_/* $VF was: spr├™﻿— */(int[] aint) {
      byte[] abyte1 = new byte[aint.length * sprpwea.spr_u258F__u2122__uFEFF__u2014_/* $VF was: spr▏™﻿— */()[9]];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u257F__u2122__uFEFF__u2014_/* $VF was: spr╿™﻿— */(aint, abyte);
      this.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte1);
   }

   public int[] spr_u322D__u20DF__u00AE__uFEFF__u2014_/* $VF was: spr㈭⃟®﻿— */(byte[] abyte) {
      int[] aint1 = new int[abyte.length / 4];
      boolean flag = true;
      int[] aint = aint1;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aint), 0, abyte.length);
      return aint;
   }

   public void spr_u21AE__u2122__uFEFF__u2014_/* $VF was: spr↮™﻿— */(spronea spronea) {
      spronea[] aspronea1 = new spronea[1];
      boolean flag = true;
      spronea[] aspronea = aspronea1;
      aspronea[0] = spronea;
      this.spr_u06E9__u00A7__uFEFF__u2014_/* $VF was: spr۩§﻿— */(aspronea);
   }

   public int spr_u2535__u2122__uFEFF__u2014_/* $VF was: spr┵™﻿— */() {
      int[] aint = this.spr_uFE3C__u2122__uFEFF__u2014_/* $VF was: spr︼™﻿— */(1);
      int i = 0;
      if (aint != null && aint.length == 1) {
         return i = aint[0];
      } else if (this.spr_u2031_) {
         throw new spreica(
            sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*\u0016\r\t\t\u0013\u0003\u0016\u0007!\u0014\u0007\t\u0014\u0018\r\u0003\nVD/\u0005\u0002\n\u0003\u0010L\u0016\t\u0005\bD?(\u0003\n\u000bD\u001a\u0005\u0000\u0011\tJ"
            )
         );
      } else {
         return i;
      }
   }

   public void spr_u2515__u2122__uFEFF__u2014_/* $VF was: spr┕™﻿— */(double[] adouble) {
      byte[] abyte1 = new byte[adouble.length * sprpwea.spr_u258F__u2122__uFEFF__u2014_/* $VF was: spr▏™﻿— */()[12]];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u25A2__u2122__uFEFF__u2014_/* $VF was: spr▢™﻿— */(adouble, abyte);
      this.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte1);
   }

   public byte[] spr_u25A4__u2122__uFEFF__u2014_/* $VF was: spr▤™﻿— */(int i) {
      if (i < 0) {
         throw new sprawja("count", sprqqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00117$*7;1+t.t?;<=;=91o7 !! o\".8:1a"));
      } else {
         return this.spr_u2018__u00A7__uFEFF__u2014_/* $VF was: spr‘§﻿— */(i & 4294967295L);
      }
   }

   public void spr_u3027__u00AE__uFEFF__u2014_/* $VF was: spr〧®﻿— */(int[] aint) {
      byte[] abyte1 = new byte[aint.length * sprpwea.spr_u258F__u2122__uFEFF__u2014_/* $VF was: spr▏™﻿— */()[3]];
      boolean flag = true;
      byte[] abyte = abyte1;
      this.spr_u2507__u2122__uFEFF__u2014_/* $VF was: spr┇™﻿— */(aint, abyte);
      this.spr_u25A1__u00A9_/* $VF was: spr□© */(abyte1);
   }

   public float spr_u253A__u2122__uFEFF__u2014_/* $VF was: spr┺™﻿— */() {
      float[] afloat = this.spr_u2527__u2122__uFEFF__u2014_/* $VF was: spr┧™﻿— */(1);
      float f = 0.0F;
      if (afloat != null && afloat.length == 1) {
         return f = afloat[0];
      } else if (this.spr_u2031_) {
         throw new spreica(
            sprnkp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*\u0016\r\t\t\u0013\u0003\u0016\u0007!\u0014\u0007\t\u0014\u0018\r\u0003\nVD/\u0005\u0002\n\u0003\u0010L\u0016\t\u0005\bD\n\b\u0003\u0005\u0018D\u001a\u0005\u0000\u0011\tJ"
            )
         );
      } else {
         return f;
      }
   }

   public double[] spr_u2587__u2122__uFEFF__u2014_/* $VF was: spr▇™﻿— */(byte[] abyte) {
      double[] adouble1 = new double[abyte.length / 8];
      boolean flag = true;
      double[] adouble = adouble1;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(adouble), 0, abyte.length);
      return adouble;
   }
}
