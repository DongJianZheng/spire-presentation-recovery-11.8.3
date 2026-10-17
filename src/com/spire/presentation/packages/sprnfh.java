package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.math.BigInteger;
import java.util.List;

public class sprnfh extends FilterInputStream {
   private static final int[] spr_u2020_ = new int[]{1, 2, 4, 8, 16, 32, 64, 128};
   public PrintWriter spr_u2026_;
   public PrintWriter spr_u203C_ = null;
   private int spr_u201D_ = 1048576;
   private static final int[] spr_u2031_;

   public BigInteger spr_u2525__u2339_/* $VF was: spr┥⌹ */() throws Exception {
      return this.spr_u2326__u2339_/* $VF was: spr⌦⌹ */(false, 1);
   }

   static {
      int[] aint = new int[8];
      boolean flag = true;
      aint[0] = 128;
      aint[1] = 64;
      aint[2] = 32;
      aint[3] = 16;
      aint[4] = 8;
      aint[5] = 4;
      aint[6] = 2;
      aint[7] = 1;
      spr_u2031_ = aint;
   }

   public sprco spr_u2154__u232E_/* $VF was: spr⅔⌮ */(sprvlh sprvlh) throws IOException {
      byte[] abyte = this.spr_u2508__u2339_/* $VF was: spr┈⌹ */(sprafh.spr_u2533__u2339_/* $VF was: spr┳⌹ */(this.spr_u2526__u222B_/* $VF was: spr┦∫ */()));
      if (sprkqe.spr_u222F__u201D_/* $VF was: spr∯” */(this.in, abyte) != abyte.length) {
         throw new IOException(
            sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0013gZm\u0015wZe\u000fo\u0016zZq\u001fb\u001e#\u0015s\u001fmZw\u0003s\u001f#\u001bpZq\u001btZa\u0003w\u001fp")
         );
      }

      sprnfh sprnfh = null;

      try {
         ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(abyte);
         return (sprnfh = new sprnfh(bytearrayinputstream)).spr_u2120__u232E_/* $VF was: spr℠⌮ */(sprvlh);
      } finally {
         if (sprnfh != null) {
            sprnfh.close();
         }
      }
   }

   public BigInteger spr_u25CF__u232E_/* $VF was: spr●⌮ */() throws Exception {
      return this.spr_u2326__u2339_/* $VF was: spr⌦⌹ */(true, 1);
   }

   public sprfch spr_u257C__u2339_/* $VF was: spr╼⌹ */() throws IOException {
      return new sprfch(this);
   }

   public BigInteger spr_u2513__u2339_/* $VF was: spr┓⌹ */() throws Exception {
      return this.spr_u2326__u2339_/* $VF was: spr⌦⌹ */(false, 8);
   }

   public static sprco spr_u2581__u2339_/* $VF was: spr▁⌹ */(byte[] abyte, sprvlh sprvlh) throws IOException {
      return new sprnfh(new ByteArrayInputStream(abyte)).spr_u2120__u232E_/* $VF was: spr℠⌮ */(sprvlh);
   }

   public sprnfh(InputStream inputstream, int i) {
      super(inputstream);
      this.spr_u2026_ = null;
      this.spr_u201D_ = i;
   }

   public BigInteger spr_u224C__u2339_/* $VF was: spr≌⌹ */() throws Exception {
      return this.spr_u2326__u2339_/* $VF was: spr⌦⌹ */(false, 8);
   }

   public BigInteger spr_u06E9__u2339_/* $VF was: spr۩⌹ */() throws Exception {
      return this.spr_u2326__u2339_/* $VF was: spr⌦⌹ */(true, 2);
   }

   public BigInteger spr_u2326__u2339_/* $VF was: spr⌦⌹ */(boolean i, int j) throws Exception {
      byte[] abyte1 = new byte[j];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (sprkqe.spr_u222F__u201D_/* $VF was: spr∯” */(this, abyte) != abyte.length) {
         throw new IllegalStateException(sprfjn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018(\u0005#\u0016#\u0003f\u001f)\u0005f\u00173\u001d*\bf\u0003#\u0010\""));
      } else {
         return i ? new BigInteger(1, abyte) : new BigInteger(abyte);
      }
   }

   public BigInteger spr_u2520__u2339_/* $VF was: spr┠⌹ */() throws Exception {
      return this.spr_u2326__u2339_/* $VF was: spr⌦⌹ */(true, 4);
   }

   public void spr_u2554__u232E_/* $VF was: spr╔⌮ */(String s) {
      if (this.spr_u203C_ != null) {
         StackTraceElement[] astacktraceelement = Thread.currentThread().getStackTrace();
         int i = -1;

         int j;
         for (int l = j = 0; l != astacktraceelement.length; l = ++j) {
            StackTraceElement stacktraceelement;
            if ((stacktraceelement = astacktraceelement[j]).getMethodName().equals(sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001ef\u0018v\u001dS\bj\u0014w"))) {
               i = 0;
            } else if (stacktraceelement.getClassName().contains(sprfjn.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u0003#\u000f\u001f6\u00042"))) {
               i++;
            }
         }

         for (int k = i; k > 0; k = i) {
            i--;
            this.spr_u203C_.append("    ");
         }

         this.spr_u203C_.append(s).append("\n");
         this.spr_u203C_.flush();
      }
   }

   public BigInteger spr_u2550__u232E_/* $VF was: spr═⌮ */() throws IOException {
      int i;
      if ((i = this.read()) == -1) {
         throw new EOFException(sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0002s\u001f`\u000ej\u0014dZs\bf\u001cj\u0002#\u0015eZf\u0014v\u0017f\bb\u000ej\u0015m"));
      }

      if ((i & 128) == 128) {
         int j;
         if ((j = i & 127) == 0) {
            return BigInteger.ZERO;
         } else {
            byte[] abyte1 = new byte[j];
            boolean flag = true;
            byte[] abyte = abyte1;
            if (sprkqe.spr_u222F__u201D_/* $VF was: spr∯” */(this, abyte) != abyte.length) {
               throw new EOFException(
                  sprfjn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "3\u001f'\u0013*\u0014f\u0005)Q \u0004*\u001d?Q4\u0014'\u0015f\u0018(\u0005#\u0016#\u0003f\u0012)\u001c6\u001e(\u0014(\u0005f\u001e Q#\u001f3\u001c#\u0003'\u0005/\u001e("
                  )
               );
            } else {
               return new BigInteger(1, abyte);
            }
         }
      } else {
         return BigInteger.valueOf(i);
      }
   }

   public BigInteger spr_u257D__u232E_/* $VF was: spr╽⌮ */() throws Exception {
      return this.spr_u2326__u2339_/* $VF was: spr⌦⌹ */(false, 4);
   }

   public sprafh spr_u2526__u222B_/* $VF was: spr┦∫ */() throws IOException {
      boolean flag = false;
      int i;
      if ((i = this.read()) == -1) {
         throw new EOFException(sprfjn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014>\u0001#\u00122\u0018(\u0016f\u001d#\u001f!\u0005."));
      }

      if ((i & 128) == 0) {
         this.spr_u2554__u232E_/* $VF was: spr╔⌮ */(sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("6f\u0014#RP\u0012l\bwZe\u0015q\u0017*@#") + (i & 127));
         return new sprafh(BigInteger.valueOf(i & 127), true);
      }

      byte[] abyte1 = new byte[i & 127];
      boolean flag1 = true;
      byte[] abyte = abyte1;
      if (sprkqe.spr_u222F__u201D_/* $VF was: spr∯” */(this, abyte) != abyte.length) {
         throw new EOFException(
            sprfjn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\"\u0018\"Q(\u001e2Q4\u0014'\u0015f\u0010*\u001df\u0013?\u0005#\u0002f\u001e Q*\u0014(\u00162\u0019f\u0015#\u0017/\u001f/\u0005/\u001e("
            )
         );
      }

      this.spr_u2554__u232E_/* $VF was: spr╔⌮ */(
         new StringBuilder()
            .insert(0, sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u001fmZ+6l\u0014dZE\u0015q\u0017*@#"))
            .append(i & 127)
            .append(sprfjn.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u0010%\u00053\u0010*Q*\u0014(Kf"))
            .append(sprfqe.spr_u252A__u201D_/* $VF was: spr┪” */(abyte))
            .toString()
      );
      return new sprafh(sprhdf.spr_u2518__u2021_/* $VF was: spr┘‡ */(abyte), false);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public com.spire.presentation.packages.sprqqe spr_u2120__u232E_(com.spire.presentation.packages.sprvlh arg0) throws java.io.IOException {
      int[] recoveredValue0 = com.spire.presentation.packages.sprphh.spr_u2031_;
      com.spire.presentation.packages.sprvhh recoveredValue1 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u2583__u232E_();
      int recoveredValue2 = ((com.spire.presentation.packages.sprvhh)(recoveredValue1)).ordinal();
      int recoveredValue3 = recoveredValue0[recoveredValue2];
      switch ((int)(recoveredValue3)) {
         case 1: {
         com.spire.presentation.packages.sprvlh recoveredValue4 = (com.spire.presentation.packages.sprvlh)(arg0);
         looprecoveredValue5: while (true) {
            if (!(0 != 0)) {
               com.spire.presentation.packages.sprzl recoveredValue6 = ((com.spire.presentation.packages.sprvlh)(recoveredValue4)).spr_u2556__u2339_();
               com.spire.presentation.packages.sprzl recoveredValue7 = recoveredValue6;
               com.spire.presentation.packages.sprvlh recoveredValue10 = new com.spire.presentation.packages.sprvlh((com.spire.presentation.packages.sprvlh)((((com.spire.presentation.packages.sprzl)(recoveredValue7)).spr_u2535__u2013_())), (com.spire.presentation.packages.sprvlh)(arg0));
               com.spire.presentation.packages.sprqqe recoveredValue11 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2120__u232E_((com.spire.presentation.packages.sprvlh)(recoveredValue10));
               return (com.spire.presentation.packages.sprqqe)(recoveredValue11);
            }
            com.spire.presentation.packages.sprvlh recoveredValue12 = (com.spire.presentation.packages.sprvlh)(recoveredValue4);
            recoveredValue4 = recoveredValue12;
            continue looprecoveredValue5;
         }
         }
         case 2: {
         java.lang.IllegalStateException recoveredValue16 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)((";#\tt\u0013w\u0019kZf\u0016f\u0017f\u0014wZp\u0012l\u000fo\u001e#\u0015m\u0016zZa\u001f#\u001cl\u000fm\u001e#\rj\u000ek\u0013mZbZp\u001fr\u000ff\u0014`\u001f-"))))));
         throw recoveredValue16;
         }
         case 3: {
         com.spire.presentation.packages.sprvlh recoveredValue20 = new com.spire.presentation.packages.sprvlh((com.spire.presentation.packages.sprvlh)((((com.spire.presentation.packages.sprzl)((((com.spire.presentation.packages.sprvlh)(arg0)).spr_u253B__u233A_()))).spr_u2535__u2013_())), (com.spire.presentation.packages.sprvlh)(arg0));
         com.spire.presentation.packages.sprqqe recoveredValue21 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2120__u232E_((com.spire.presentation.packages.sprvlh)(recoveredValue20));
         return (com.spire.presentation.packages.sprqqe)(recoveredValue21);
         }
         case 4: {
         com.spire.presentation.packages.sprafh recoveredValue22 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2526__u222B_();
         int recoveredValue23 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue22));
         int recoveredValue24 = recoveredValue23;
         byte[] recoveredValue25 = this.spr_u2508__u2339_((int)(recoveredValue23));
         byte[] recoveredValue26 = recoveredValue25;
         int recoveredValue27 = com.spire.presentation.packages.sprkqe.spr_u222F__u201D_((java.io.InputStream)(this), (byte[])(recoveredValue25));
         int recoveredValue28 = recoveredValue26.length;
         if (!(recoveredValue27 == recoveredValue28)) {
            java.io.IOException recoveredValue32 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(("\u0012)\u0004*\u0015f\u001f)\u0005f\u0003#\u0010\"Q'\u001d*Q)\u0017f\u0012)\u0004(\u0005f\u001e Q5\u00147\\)\u0017f\u0007'\u001d3\u00145"))))));
            throw recoveredValue32;
         }
         java.math.BigInteger recoveredValue33 = com.spire.presentation.packages.sprhdf.spr_u2518__u2021_((byte[])(recoveredValue26));
         int recoveredValue34 = ((java.math.BigInteger)(recoveredValue33)).intValue();
         int recoveredValue35 = recoveredValue34;
         java.lang.StringBuilder recoveredValue37 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue38 = ((java.lang.StringBuilder)(recoveredValue37)).append((java.lang.Object)(arg0));
         java.lang.String recoveredValue39 = "+\u0016f\u0014#G#";
         java.lang.String recoveredValue40 = com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(recoveredValue39));
         java.lang.StringBuilder recoveredValue41 = ((java.lang.StringBuilder)(recoveredValue38)).append((java.lang.String)(recoveredValue40));
         java.lang.StringBuilder recoveredValue42 = ((java.lang.StringBuilder)(recoveredValue41)).append((int)(recoveredValue35));
         java.lang.String recoveredValue43 = ")";
         java.lang.StringBuilder recoveredValue44 = ((java.lang.StringBuilder)(recoveredValue42)).append((java.lang.String)(recoveredValue43));
         java.lang.String recoveredValue45 = ((java.lang.StringBuilder)(recoveredValue44)).toString();
         ((com.spire.presentation.packages.sprnfh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue45));
         com.spire.presentation.packages.sprrvm recoveredValue47 = new com.spire.presentation.packages.sprrvm();
         com.spire.presentation.packages.sprrvm recoveredValue48 = recoveredValue47;
         java.util.List recoveredValue49 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u21C7__u2018_();
         java.lang.Object recoveredValue50 = ((java.util.List)(recoveredValue49)).get((int)(0));
         com.spire.presentation.packages.sprvlh recoveredValue51 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue50));
         com.spire.presentation.packages.spraj recoveredValue52 = ((com.spire.presentation.packages.sprvlh)(recoveredValue51)).spr_u2159__u2339_();
         if (!(recoveredValue52 == null)) {
            java.lang.IllegalStateException recoveredValue56 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(("#\u001d#\u001c#\u001f2Q\"\u0014 Q \u001e4Q/\u0005#\u001cf\u0018(Q\u00154\u0017Q\t7f\u0019'\u0002f\u0010f\u00021\u00182\u0012.]f\u00021\u00182\u0012.\u00145Q)\u001f*\bf\u00023\u00016\u001e4\u0005#\u0015f\u0018(Q5\u00147\u0004#\u001f%\u00145"))))));
            throw recoveredValue56;
         }
         int recoveredValue57 = 0;
         int recoveredValue58 = (int)(recoveredValue57);
         int recoveredValue59 = (int)(0);
         looprecoveredValue60: while (true) {
            if (recoveredValue59 >= recoveredValue35) {
               com.spire.presentation.packages.sprcen recoveredValue62 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue48));
               return (com.spire.presentation.packages.sprqqe)(recoveredValue62);
            } else {
               java.util.List recoveredValue63 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u21C7__u2018_();
               java.lang.Object recoveredValue64 = ((java.util.List)(recoveredValue63)).get((int)(0));
               com.spire.presentation.packages.sprvlh recoveredValue65 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue64));
               com.spire.presentation.packages.sprvlh recoveredValue66 = com.spire.presentation.packages.sprvlh.spr_u322D__u20DF__u233A_((com.spire.presentation.packages.sprvlh)(recoveredValue65), (com.spire.presentation.packages.sprvlh)(arg0));
               com.spire.presentation.packages.sprvlh recoveredValue67 = recoveredValue66;
               int recoveredValue68 = recoveredValue58 + (1);
               com.spire.presentation.packages.sprqqe recoveredValue69 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2120__u232E_((com.spire.presentation.packages.sprvlh)(recoveredValue67));
               ((com.spire.presentation.packages.sprrvm)(recoveredValue48)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue69));
               int recoveredValue70 = (int)(recoveredValue68);
               int recoveredValue71 = (int)(recoveredValue68);
               recoveredValue58 = recoveredValue70;
               recoveredValue59 = recoveredValue71;
               continue looprecoveredValue60;
            }
         }
         }
         case 5: {
         com.spire.presentation.packages.sprifh recoveredValue74 = new com.spire.presentation.packages.sprifh((java.io.InputStream)((super.in)), (com.spire.presentation.packages.sprvlh)(arg0));
         com.spire.presentation.packages.sprifh recoveredValue75 = recoveredValue74;
         java.lang.StringBuilder recoveredValue77 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue78 = ((java.lang.StringBuilder)(recoveredValue77)).append((java.lang.Object)(arg0));
         java.lang.String recoveredValue79 = ((com.spire.presentation.packages.sprifh)(recoveredValue75)).toString();
         java.lang.StringBuilder recoveredValue80 = ((java.lang.StringBuilder)(recoveredValue78)).append((java.lang.String)(recoveredValue79));
         java.lang.String recoveredValue81 = ((java.lang.StringBuilder)(recoveredValue80)).toString();
         ((com.spire.presentation.packages.sprnfh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue81));
         com.spire.presentation.packages.sprrvm recoveredValue83 = new com.spire.presentation.packages.sprrvm();
         com.spire.presentation.packages.sprrvm recoveredValue84 = recoveredValue83;
         java.util.List recoveredValue85 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u21C7__u2018_();
         java.util.List recoveredValue86 = recoveredValue85;
         int recoveredValue87 = 0;
         int recoveredValue88 = 0;
         int recoveredValue89 = 0;
         int recoveredValue90 = (int)(recoveredValue89);
         int recoveredValue91 = (int)(0);
         looprecoveredValue92: while (true) {
            int recoveredValue93 = ((java.util.List)(recoveredValue86)).size();
            if (recoveredValue91 >= recoveredValue93) {
               boolean recoveredValue94 = com.spire.presentation.packages.sprifh.spr_u00AE__u2339_((com.spire.presentation.packages.sprifh)(recoveredValue75));
               if ((recoveredValue94 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprcen recoveredValue96 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue84));
                  return (com.spire.presentation.packages.sprqqe)(recoveredValue96);
               } else {
                  com.spire.presentation.packages.sprafh recoveredValue97 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2526__u222B_();
                  int recoveredValue98 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue97));
                  int recoveredValue99 = recoveredValue98;
                  byte[] recoveredValue100 = this.spr_u2508__u2339_((int)(recoveredValue98));
                  byte[] recoveredValue101 = recoveredValue100;
                  java.io.InputStream recoveredValue102 = super.in;
                  int recoveredValue103 = com.spire.presentation.packages.sprkqe.spr_u222F__u201D_((java.io.InputStream)(recoveredValue102), (byte[])(recoveredValue101));
                  int recoveredValue104 = recoveredValue101.length;
                  if (!(recoveredValue103 == recoveredValue104)) {
                     java.io.IOException recoveredValue108 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(("g\u0013gZm\u0015wZe\u000fo\u0016zZq\u001fb\u001e#\nq\u001fp\u001fm\u0019fZo\u0013p\u000e-"))))));
                     throw recoveredValue108;
                  }
                  int recoveredValue109 = 8;
                  int recoveredValue110 = recoveredValue101.length;
                  int recoveredValue111 = (recoveredValue110 * 8);
                  byte recoveredValue112 = recoveredValue101[0];
                  int recoveredValue113 = (recoveredValue111 - recoveredValue112);
                  int recoveredValue114 = recoveredValue113;
                  int recoveredValue115 = (int)(recoveredValue90);
                  int recoveredValue116 = (int)(recoveredValue109);
                  int recoveredValue117 = (int)(recoveredValue90);
                  looprecoveredValue118: while (true) {
                     int recoveredValue119 = ((java.util.List)(recoveredValue86)).size();
                     if (recoveredValue117 < recoveredValue119) {
                        int recoveredValue120 = ((java.util.List)(recoveredValue86)).size();
                        com.spire.presentation.packages.sprvlh recoveredValue126;
                        joinrecoveredValue121: {
                  if (recoveredValue115 >= recoveredValue120) {
                           recoveredValue126 = (com.spire.presentation.packages.sprvlh)(null);
                           break joinrecoveredValue121;
                        } else {
                           java.lang.Object recoveredValue123 = ((java.util.List)(recoveredValue86)).get((int)(recoveredValue115));
                           com.spire.presentation.packages.sprvlh recoveredValue124 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue123));
                           recoveredValue126 = (com.spire.presentation.packages.sprvlh)(recoveredValue124);
                           break joinrecoveredValue121;
                        }
                        }
                        com.spire.presentation.packages.sprvlh recoveredValue127 = recoveredValue126;
                        if (recoveredValue127 != null) {
                           if (recoveredValue116 >= recoveredValue114) {
                              boolean recoveredValue128 = ((com.spire.presentation.packages.sprvlh)(recoveredValue127)).spr_u2546__u222B_();
                              if (!((recoveredValue128 ? 1 : 0) == 0)) {
                                 java.io.IOException recoveredValue132 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(("#\t2\u0014(\u0002/\u001e(Q/\u0002f\u001c'\u0003-\u0014\"Q'\u0002f\u0014>\u0001*\u0018%\u00182Q$\u00042Q/\u0002f\u001f)\u0005f\u0015#\u0017/\u001f#\u0015f\u0018(Q6\u0003#\u0002#\u001f%\u0014f\u001d/\u00022"))))));
                                 throw recoveredValue132;
                              }
                              com.spire.presentation.packages.sprenh recoveredValue133 = com.spire.presentation.packages.sprenh.spr_u201D_;
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue133));
                              int recoveredValue134 = recoveredValue116 + (1);
                              int recoveredValue135 = recoveredValue115 + (1);
                              int recoveredValue136 = (int)(recoveredValue135);
                              int recoveredValue137 = (int)(recoveredValue134);
                              int recoveredValue138 = (int)(recoveredValue135);
                              recoveredValue115 = recoveredValue136;
                              recoveredValue116 = recoveredValue137;
                              recoveredValue117 = recoveredValue138;
                              continue looprecoveredValue118;
                           } else {
                              int recoveredValue139 = (recoveredValue116 / 8);
                              byte recoveredValue140 = recoveredValue101[recoveredValue139];
                              int[] recoveredValue141 = com.spire.presentation.packages.sprnfh.spr_u2031_;
                              int recoveredValue142 = (recoveredValue116 % 8);
                              int recoveredValue143 = recoveredValue141[recoveredValue142];
                              int recoveredValue144 = (recoveredValue140 & recoveredValue143);
                              if (recoveredValue144 == 0) {
                                 boolean recoveredValue145 = ((com.spire.presentation.packages.sprvlh)(recoveredValue127)).spr_u2546__u222B_();
                                 if (!((recoveredValue145 ? 1 : 0) == 0)) {
                                    java.io.IOException recoveredValue149 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(("#\t2\u0014(\u0002/\u001e(Q/\u0002f\u001c'\u0003-\u0014\"Q'\u0002f\u0014>\u0001*\u0018%\u00182Q$\u00042Q/\u0002f\u001f)\u0005f\u0015#\u0017/\u001f#\u0015f\u0018(Q6\u0003#\u0002#\u001f%\u0014f\u001d/\u00022"))))));
                                    throw recoveredValue149;
                                 }
                                 com.spire.presentation.packages.sprenh recoveredValue150 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                 ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue150));
                                 int recoveredValue151 = recoveredValue116 + (1);
                                 int recoveredValue152 = recoveredValue115 + (1);
                                 int recoveredValue153 = (int)(recoveredValue152);
                                 int recoveredValue154 = (int)(recoveredValue151);
                                 int recoveredValue155 = (int)(recoveredValue152);
                                 recoveredValue115 = recoveredValue153;
                                 recoveredValue116 = recoveredValue154;
                                 recoveredValue117 = recoveredValue155;
                                 continue looprecoveredValue118;
                              } else {
                                 com.spire.presentation.packages.sprco recoveredValue156 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2154__u232E_((com.spire.presentation.packages.sprvlh)(recoveredValue127));
                                 ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue156));
                                 int recoveredValue157 = recoveredValue116 + (1);
                                 int recoveredValue158 = recoveredValue115 + (1);
                                 int recoveredValue159 = (int)(recoveredValue158);
                                 int recoveredValue160 = (int)(recoveredValue157);
                                 int recoveredValue161 = (int)(recoveredValue158);
                                 recoveredValue115 = recoveredValue159;
                                 recoveredValue116 = recoveredValue160;
                                 recoveredValue117 = recoveredValue161;
                                 continue looprecoveredValue118;
                              }
                           }
                        } else {
                           int recoveredValue162 = (recoveredValue116 / 8);
                           byte recoveredValue163 = recoveredValue101[recoveredValue162];
                           int[] recoveredValue164 = com.spire.presentation.packages.sprnfh.spr_u2031_;
                           int recoveredValue165 = (recoveredValue116 % 8);
                           int recoveredValue166 = recoveredValue164[recoveredValue165];
                           int recoveredValue167 = (recoveredValue163 & recoveredValue166);
                           if (recoveredValue167 == 0) {
                              int recoveredValue168 = recoveredValue116 + (1);
                              int recoveredValue169 = recoveredValue115 + (1);
                              int recoveredValue170 = (int)(recoveredValue169);
                              int recoveredValue171 = (int)(recoveredValue168);
                              int recoveredValue172 = (int)(recoveredValue169);
                              recoveredValue115 = recoveredValue170;
                              recoveredValue116 = recoveredValue171;
                              recoveredValue117 = recoveredValue172;
                              continue looprecoveredValue118;
                           } else {
                              com.spire.presentation.packages.sprafh recoveredValue173 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2526__u222B_();
                              int recoveredValue174 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue173));
                              int recoveredValue175 = recoveredValue174;
                              int recoveredValue176 = (int)(recoveredValue175);
                              looprecoveredValue177: while (true) {
                                 int recoveredValue178 = recoveredValue176 + (-1);
                                 if (recoveredValue178 < 0) {
                                    int recoveredValue179 = recoveredValue116 + (1);
                                    int recoveredValue180 = recoveredValue115 + (1);
                                    int recoveredValue181 = (int)(recoveredValue180);
                                    int recoveredValue182 = (int)(recoveredValue179);
                                    int recoveredValue183 = (int)(recoveredValue180);
                                    recoveredValue115 = recoveredValue181;
                                    recoveredValue116 = recoveredValue182;
                                    recoveredValue117 = recoveredValue183;
                                    continue looprecoveredValue118;
                                 } else {
                                    java.io.InputStream recoveredValue184 = super.in;
                                    int recoveredValue185 = ((java.io.InputStream)(recoveredValue184)).read();
                                    int recoveredValue186 = (int)(recoveredValue178);
                                    recoveredValue176 = recoveredValue186;
                                    continue looprecoveredValue177;
                                 }
                              }
                           }
                        }
                     } else {
                        if (recoveredValue116 >= recoveredValue114) {
                           com.spire.presentation.packages.sprcen recoveredValue188 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue84));
                           return (com.spire.presentation.packages.sprqqe)(recoveredValue188);
                        } else {
                           int recoveredValue189 = ((java.util.List)(recoveredValue86)).size();
                           com.spire.presentation.packages.sprvlh recoveredValue195;
                           joinrecoveredValue190: {
                     if (recoveredValue115 >= recoveredValue189) {
                              recoveredValue195 = (com.spire.presentation.packages.sprvlh)(null);
                              break joinrecoveredValue190;
                           } else {
                              java.lang.Object recoveredValue192 = ((java.util.List)(recoveredValue86)).get((int)(recoveredValue115));
                              com.spire.presentation.packages.sprvlh recoveredValue193 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue192));
                              recoveredValue195 = (com.spire.presentation.packages.sprvlh)(recoveredValue193);
                              break joinrecoveredValue190;
                           }
                           }
                           com.spire.presentation.packages.sprvlh recoveredValue196 = recoveredValue195;
                           if (recoveredValue196 != null) {
                              if (recoveredValue116 >= recoveredValue114) {
                                 boolean recoveredValue197 = ((com.spire.presentation.packages.sprvlh)(recoveredValue196)).spr_u2546__u222B_();
                                 if (!((recoveredValue197 ? 1 : 0) == 0)) {
                                    java.io.IOException recoveredValue201 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(("#\t2\u0014(\u0002/\u001e(Q/\u0002f\u001c'\u0003-\u0014\"Q'\u0002f\u0014>\u0001*\u0018%\u00182Q$\u00042Q/\u0002f\u001f)\u0005f\u0015#\u0017/\u001f#\u0015f\u0018(Q6\u0003#\u0002#\u001f%\u0014f\u001d/\u00022"))))));
                                    throw recoveredValue201;
                                 }
                                 com.spire.presentation.packages.sprenh recoveredValue202 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                 ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue202));
                                 int recoveredValue203 = recoveredValue116 + (1);
                                 int recoveredValue204 = recoveredValue115 + (1);
                                 int recoveredValue205 = (int)(recoveredValue204);
                                 int recoveredValue206 = (int)(recoveredValue203);
                                 int recoveredValue207 = (int)(recoveredValue204);
                                 recoveredValue115 = recoveredValue205;
                                 recoveredValue116 = recoveredValue206;
                                 recoveredValue117 = recoveredValue207;
                                 continue looprecoveredValue118;
                              } else {
                                 int recoveredValue208 = (recoveredValue116 / 8);
                                 byte recoveredValue209 = recoveredValue101[recoveredValue208];
                                 int[] recoveredValue210 = com.spire.presentation.packages.sprnfh.spr_u2031_;
                                 int recoveredValue211 = (recoveredValue116 % 8);
                                 int recoveredValue212 = recoveredValue210[recoveredValue211];
                                 int recoveredValue213 = (recoveredValue209 & recoveredValue212);
                                 if (recoveredValue213 == 0) {
                                    boolean recoveredValue214 = ((com.spire.presentation.packages.sprvlh)(recoveredValue196)).spr_u2546__u222B_();
                                    if (!((recoveredValue214 ? 1 : 0) == 0)) {
                                       java.io.IOException recoveredValue218 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(("#\t2\u0014(\u0002/\u001e(Q/\u0002f\u001c'\u0003-\u0014\"Q'\u0002f\u0014>\u0001*\u0018%\u00182Q$\u00042Q/\u0002f\u001f)\u0005f\u0015#\u0017/\u001f#\u0015f\u0018(Q6\u0003#\u0002#\u001f%\u0014f\u001d/\u00022"))))));
                                       throw recoveredValue218;
                                    }
                                    com.spire.presentation.packages.sprenh recoveredValue219 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                    ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue219));
                                    int recoveredValue220 = recoveredValue116 + (1);
                                    int recoveredValue221 = recoveredValue115 + (1);
                                    int recoveredValue222 = (int)(recoveredValue221);
                                    int recoveredValue223 = (int)(recoveredValue220);
                                    int recoveredValue224 = (int)(recoveredValue221);
                                    recoveredValue115 = recoveredValue222;
                                    recoveredValue116 = recoveredValue223;
                                    recoveredValue117 = recoveredValue224;
                                    continue looprecoveredValue118;
                                 } else {
                                    com.spire.presentation.packages.sprco recoveredValue225 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2154__u232E_((com.spire.presentation.packages.sprvlh)(recoveredValue196));
                                    ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue225));
                                    int recoveredValue226 = recoveredValue116 + (1);
                                    int recoveredValue227 = recoveredValue115 + (1);
                                    int recoveredValue228 = (int)(recoveredValue227);
                                    int recoveredValue229 = (int)(recoveredValue226);
                                    int recoveredValue230 = (int)(recoveredValue227);
                                    recoveredValue115 = recoveredValue228;
                                    recoveredValue116 = recoveredValue229;
                                    recoveredValue117 = recoveredValue230;
                                    continue looprecoveredValue118;
                                 }
                              }
                           } else {
                              int recoveredValue231 = (recoveredValue116 / 8);
                              byte recoveredValue232 = recoveredValue101[recoveredValue231];
                              int[] recoveredValue233 = com.spire.presentation.packages.sprnfh.spr_u2031_;
                              int recoveredValue234 = (recoveredValue116 % 8);
                              int recoveredValue235 = recoveredValue233[recoveredValue234];
                              int recoveredValue236 = (recoveredValue232 & recoveredValue235);
                              if (recoveredValue236 == 0) {
                                 int recoveredValue237 = recoveredValue116 + (1);
                                 int recoveredValue238 = recoveredValue115 + (1);
                                 int recoveredValue239 = (int)(recoveredValue238);
                                 int recoveredValue240 = (int)(recoveredValue237);
                                 int recoveredValue241 = (int)(recoveredValue238);
                                 recoveredValue115 = recoveredValue239;
                                 recoveredValue116 = recoveredValue240;
                                 recoveredValue117 = recoveredValue241;
                                 continue looprecoveredValue118;
                              } else {
                                 com.spire.presentation.packages.sprafh recoveredValue242 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2526__u222B_();
                                 int recoveredValue243 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue242));
                                 int recoveredValue244 = recoveredValue243;
                                 int recoveredValue245 = (int)(recoveredValue244);
                                 looprecoveredValue246: while (true) {
                                    int recoveredValue247 = recoveredValue245 + (-1);
                                    if (recoveredValue247 < 0) {
                                       int recoveredValue248 = recoveredValue116 + (1);
                                       int recoveredValue249 = recoveredValue115 + (1);
                                       int recoveredValue250 = (int)(recoveredValue249);
                                       int recoveredValue251 = (int)(recoveredValue248);
                                       int recoveredValue252 = (int)(recoveredValue249);
                                       recoveredValue115 = recoveredValue250;
                                       recoveredValue116 = recoveredValue251;
                                       recoveredValue117 = recoveredValue252;
                                       continue looprecoveredValue118;
                                    } else {
                                       java.io.InputStream recoveredValue253 = super.in;
                                       int recoveredValue254 = ((java.io.InputStream)(recoveredValue253)).read();
                                       int recoveredValue255 = (int)(recoveredValue247);
                                       recoveredValue245 = recoveredValue255;
                                       continue looprecoveredValue246;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue256 = ((java.util.List)(recoveredValue86)).get((int)(recoveredValue90));
               com.spire.presentation.packages.sprvlh recoveredValue257 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue256));
               com.spire.presentation.packages.sprvlh recoveredValue258 = recoveredValue257;
               com.spire.presentation.packages.sprvhh recoveredValue259 = ((com.spire.presentation.packages.sprvlh)(recoveredValue257)).spr_u2583__u232E_();
               com.spire.presentation.packages.sprvhh recoveredValue260 = com.spire.presentation.packages.sprvhh.spr_u2026_;
               if (((java.lang.Object)(recoveredValue259)) != ((java.lang.Object)(recoveredValue260))) {
                  int recoveredValue261 = ((com.spire.presentation.packages.sprvlh)(recoveredValue258)).spr_u253A__u2339_();
                  if (recoveredValue261 <= 0) {
                     com.spire.presentation.packages.sprvlh recoveredValue262 = com.spire.presentation.packages.sprvlh.spr_u322D__u20DF__u233A_((com.spire.presentation.packages.sprvlh)(recoveredValue258), (com.spire.presentation.packages.sprvlh)(arg0));
                     com.spire.presentation.packages.sprvlh recoveredValue263 = recoveredValue262;
                     com.spire.presentation.packages.spraj recoveredValue264 = ((com.spire.presentation.packages.sprvlh)(recoveredValue262)).spr_u2159__u2339_();
                     com.spire.presentation.packages.sprvlh recoveredValue279;
                     joinrecoveredValue265: {
               if (recoveredValue264 == null) {
                        com.spire.presentation.packages.sprvlh recoveredValue266 = recoveredValue263;
                        recoveredValue279 = (com.spire.presentation.packages.sprvlh)(recoveredValue266);
                        break joinrecoveredValue265;
                     } else {
                        com.spire.presentation.packages.spraj recoveredValue268 = ((com.spire.presentation.packages.sprvlh)(recoveredValue263)).spr_u2159__u2339_();
                        com.spire.presentation.packages.sprvgh recoveredValue270 = new com.spire.presentation.packages.sprvgh((com.spire.presentation.packages.sprrvm)(recoveredValue84));
                        com.spire.presentation.packages.sprvlh recoveredValue271 = ((com.spire.presentation.packages.spraj)(recoveredValue268)).spr_u253B__u2013_((com.spire.presentation.packages.spreih)(recoveredValue270));
                        com.spire.presentation.packages.sprvlh recoveredValue272 = recoveredValue271;
                        com.spire.presentation.packages.sprvlh recoveredValue273 = ((com.spire.presentation.packages.sprvlh)(recoveredValue271)).spr_u222F__u2026_();
                        if (((java.lang.Object)(recoveredValue273)) == ((java.lang.Object)(arg0))) {
                           recoveredValue279 = (com.spire.presentation.packages.sprvlh)(recoveredValue272);
                           break joinrecoveredValue265;
                        } else {
                           com.spire.presentation.packages.sprvlh recoveredValue276 = new com.spire.presentation.packages.sprvlh((com.spire.presentation.packages.sprvlh)(recoveredValue272), (com.spire.presentation.packages.sprvlh)(arg0));
                           com.spire.presentation.packages.sprvlh recoveredValue277 = recoveredValue276;
                           recoveredValue279 = (com.spire.presentation.packages.sprvlh)(recoveredValue277);
                           break joinrecoveredValue265;
                        }
                     }
                     }
                     boolean[] recoveredValue280 = com.spire.presentation.packages.sprifh.spr_u2593__u232E_((com.spire.presentation.packages.sprifh)(recoveredValue75));
                     joinrecoveredValue281: {
               if (recoveredValue280 != null) {
                        boolean[] recoveredValue282 = com.spire.presentation.packages.sprifh.spr_u2593__u232E_((com.spire.presentation.packages.sprifh)(recoveredValue75));
                        boolean recoveredValue283 = recoveredValue282[recoveredValue90];
                        if ((recoveredValue283 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprco recoveredValue284 = ((com.spire.presentation.packages.sprvlh)(recoveredValue279)).spr_u258F__u232E_();
                           if (recoveredValue284 == null) {
                              com.spire.presentation.packages.sprco recoveredValue285 = this.spr_u252C__u2339_((com.spire.presentation.packages.sprvlh)(recoveredValue263));
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue285));
                              
                              break joinrecoveredValue281;
                           } else {
                              com.spire.presentation.packages.sprco recoveredValue287 = ((com.spire.presentation.packages.sprvlh)(recoveredValue263)).spr_u258F__u232E_();
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue287));
                              
                              break joinrecoveredValue281;
                           }
                        } else {
                           boolean recoveredValue289 = ((com.spire.presentation.packages.sprvlh)(recoveredValue279)).spr_u2546__u222B_();
                           if ((recoveredValue289 ? 1 : 0) == 0) {
                              com.spire.presentation.packages.sprqqe recoveredValue290 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2120__u232E_((com.spire.presentation.packages.sprvlh)(recoveredValue279));
                              com.spire.presentation.packages.sprenh recoveredValue291 = com.spire.presentation.packages.sprenh.spr_u2531__u201C_((java.lang.Object)(recoveredValue290));
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue291));
                              
                              break joinrecoveredValue281;
                           } else {
                              com.spire.presentation.packages.sprqqe recoveredValue293 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2120__u232E_((com.spire.presentation.packages.sprvlh)(recoveredValue279));
                              ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue293));
                              
                              break joinrecoveredValue281;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprqqe recoveredValue295 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2120__u232E_((com.spire.presentation.packages.sprvlh)(recoveredValue279));
                        ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue295));
                        
                        break joinrecoveredValue281;
                     }
                     }
                     int recoveredValue297 = recoveredValue90 + (1);
                     int recoveredValue298 = (int)(recoveredValue297);
                     int recoveredValue299 = (int)(recoveredValue297);
                     recoveredValue90 = recoveredValue298;
                     recoveredValue91 = recoveredValue299;
                     continue looprecoveredValue92;
                  } else {
                     boolean recoveredValue300 = com.spire.presentation.packages.sprifh.spr_u00AE__u2339_((com.spire.presentation.packages.sprifh)(recoveredValue75));
                     if ((recoveredValue300 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprcen recoveredValue302 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue84));
                        return (com.spire.presentation.packages.sprqqe)(recoveredValue302);
                     } else {
                        com.spire.presentation.packages.sprafh recoveredValue303 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2526__u222B_();
                        int recoveredValue304 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue303));
                        int recoveredValue305 = recoveredValue304;
                        byte[] recoveredValue306 = this.spr_u2508__u2339_((int)(recoveredValue304));
                        byte[] recoveredValue307 = recoveredValue306;
                        java.io.InputStream recoveredValue308 = super.in;
                        int recoveredValue309 = com.spire.presentation.packages.sprkqe.spr_u222F__u201D_((java.io.InputStream)(recoveredValue308), (byte[])(recoveredValue307));
                        int recoveredValue310 = recoveredValue307.length;
                        if (!(recoveredValue309 == recoveredValue310)) {
                           java.io.IOException recoveredValue314 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(("g\u0013gZm\u0015wZe\u000fo\u0016zZq\u001fb\u001e#\nq\u001fp\u001fm\u0019fZo\u0013p\u000e-"))))));
                           throw recoveredValue314;
                        }
                        int recoveredValue315 = 8;
                        int recoveredValue316 = recoveredValue307.length;
                        int recoveredValue317 = (recoveredValue316 * 8);
                        byte recoveredValue318 = recoveredValue307[0];
                        int recoveredValue319 = (recoveredValue317 - recoveredValue318);
                        int recoveredValue320 = recoveredValue319;
                        int recoveredValue321 = (int)(recoveredValue90);
                        int recoveredValue322 = (int)(recoveredValue315);
                        int recoveredValue323 = (int)(recoveredValue90);
                        looprecoveredValue324: while (true) {
                           int recoveredValue325 = ((java.util.List)(recoveredValue86)).size();
                           if (recoveredValue323 < recoveredValue325) {
                              int recoveredValue326 = ((java.util.List)(recoveredValue86)).size();
                              com.spire.presentation.packages.sprvlh recoveredValue332;
                              joinrecoveredValue327: {
                        if (recoveredValue321 >= recoveredValue326) {
                                 recoveredValue332 = (com.spire.presentation.packages.sprvlh)(null);
                                 break joinrecoveredValue327;
                              } else {
                                 java.lang.Object recoveredValue329 = ((java.util.List)(recoveredValue86)).get((int)(recoveredValue321));
                                 com.spire.presentation.packages.sprvlh recoveredValue330 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue329));
                                 recoveredValue332 = (com.spire.presentation.packages.sprvlh)(recoveredValue330);
                                 break joinrecoveredValue327;
                              }
                              }
                              com.spire.presentation.packages.sprvlh recoveredValue333 = recoveredValue332;
                              if (recoveredValue333 != null) {
                                 if (recoveredValue322 >= recoveredValue320) {
                                    boolean recoveredValue334 = ((com.spire.presentation.packages.sprvlh)(recoveredValue333)).spr_u2546__u222B_();
                                    if (!((recoveredValue334 ? 1 : 0) == 0)) {
                                       java.io.IOException recoveredValue338 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(("#\t2\u0014(\u0002/\u001e(Q/\u0002f\u001c'\u0003-\u0014\"Q'\u0002f\u0014>\u0001*\u0018%\u00182Q$\u00042Q/\u0002f\u001f)\u0005f\u0015#\u0017/\u001f#\u0015f\u0018(Q6\u0003#\u0002#\u001f%\u0014f\u001d/\u00022"))))));
                                       throw recoveredValue338;
                                    }
                                    com.spire.presentation.packages.sprenh recoveredValue339 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                    ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue339));
                                    int recoveredValue340 = recoveredValue322 + (1);
                                    int recoveredValue341 = recoveredValue321 + (1);
                                    int recoveredValue342 = (int)(recoveredValue341);
                                    int recoveredValue343 = (int)(recoveredValue340);
                                    int recoveredValue344 = (int)(recoveredValue341);
                                    recoveredValue321 = recoveredValue342;
                                    recoveredValue322 = recoveredValue343;
                                    recoveredValue323 = recoveredValue344;
                                    continue looprecoveredValue324;
                                 } else {
                                    int recoveredValue345 = (recoveredValue322 / 8);
                                    byte recoveredValue346 = recoveredValue307[recoveredValue345];
                                    int[] recoveredValue347 = com.spire.presentation.packages.sprnfh.spr_u2031_;
                                    int recoveredValue348 = (recoveredValue322 % 8);
                                    int recoveredValue349 = recoveredValue347[recoveredValue348];
                                    int recoveredValue350 = (recoveredValue346 & recoveredValue349);
                                    if (recoveredValue350 == 0) {
                                       boolean recoveredValue351 = ((com.spire.presentation.packages.sprvlh)(recoveredValue333)).spr_u2546__u222B_();
                                       if (!((recoveredValue351 ? 1 : 0) == 0)) {
                                          java.io.IOException recoveredValue355 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(("#\t2\u0014(\u0002/\u001e(Q/\u0002f\u001c'\u0003-\u0014\"Q'\u0002f\u0014>\u0001*\u0018%\u00182Q$\u00042Q/\u0002f\u001f)\u0005f\u0015#\u0017/\u001f#\u0015f\u0018(Q6\u0003#\u0002#\u001f%\u0014f\u001d/\u00022"))))));
                                          throw recoveredValue355;
                                       }
                                       com.spire.presentation.packages.sprenh recoveredValue356 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                       ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue356));
                                       int recoveredValue357 = recoveredValue322 + (1);
                                       int recoveredValue358 = recoveredValue321 + (1);
                                       int recoveredValue359 = (int)(recoveredValue358);
                                       int recoveredValue360 = (int)(recoveredValue357);
                                       int recoveredValue361 = (int)(recoveredValue358);
                                       recoveredValue321 = recoveredValue359;
                                       recoveredValue322 = recoveredValue360;
                                       recoveredValue323 = recoveredValue361;
                                       continue looprecoveredValue324;
                                    } else {
                                       com.spire.presentation.packages.sprco recoveredValue362 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2154__u232E_((com.spire.presentation.packages.sprvlh)(recoveredValue333));
                                       ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue362));
                                       int recoveredValue363 = recoveredValue322 + (1);
                                       int recoveredValue364 = recoveredValue321 + (1);
                                       int recoveredValue365 = (int)(recoveredValue364);
                                       int recoveredValue366 = (int)(recoveredValue363);
                                       int recoveredValue367 = (int)(recoveredValue364);
                                       recoveredValue321 = recoveredValue365;
                                       recoveredValue322 = recoveredValue366;
                                       recoveredValue323 = recoveredValue367;
                                       continue looprecoveredValue324;
                                    }
                                 }
                              } else {
                                 int recoveredValue368 = (recoveredValue322 / 8);
                                 byte recoveredValue369 = recoveredValue307[recoveredValue368];
                                 int[] recoveredValue370 = com.spire.presentation.packages.sprnfh.spr_u2031_;
                                 int recoveredValue371 = (recoveredValue322 % 8);
                                 int recoveredValue372 = recoveredValue370[recoveredValue371];
                                 int recoveredValue373 = (recoveredValue369 & recoveredValue372);
                                 if (recoveredValue373 == 0) {
                                    int recoveredValue374 = recoveredValue322 + (1);
                                    int recoveredValue375 = recoveredValue321 + (1);
                                    int recoveredValue376 = (int)(recoveredValue375);
                                    int recoveredValue377 = (int)(recoveredValue374);
                                    int recoveredValue378 = (int)(recoveredValue375);
                                    recoveredValue321 = recoveredValue376;
                                    recoveredValue322 = recoveredValue377;
                                    recoveredValue323 = recoveredValue378;
                                    continue looprecoveredValue324;
                                 } else {
                                    com.spire.presentation.packages.sprafh recoveredValue379 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2526__u222B_();
                                    int recoveredValue380 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue379));
                                    int recoveredValue381 = recoveredValue380;
                                    int recoveredValue382 = (int)(recoveredValue381);
                                    looprecoveredValue383: while (true) {
                                       int recoveredValue384 = recoveredValue382 + (-1);
                                       if (recoveredValue384 < 0) {
                                          int recoveredValue385 = recoveredValue322 + (1);
                                          int recoveredValue386 = recoveredValue321 + (1);
                                          int recoveredValue387 = (int)(recoveredValue386);
                                          int recoveredValue388 = (int)(recoveredValue385);
                                          int recoveredValue389 = (int)(recoveredValue386);
                                          recoveredValue321 = recoveredValue387;
                                          recoveredValue322 = recoveredValue388;
                                          recoveredValue323 = recoveredValue389;
                                          continue looprecoveredValue324;
                                       } else {
                                          java.io.InputStream recoveredValue390 = super.in;
                                          int recoveredValue391 = ((java.io.InputStream)(recoveredValue390)).read();
                                          int recoveredValue392 = (int)(recoveredValue384);
                                          recoveredValue382 = recoveredValue392;
                                          continue looprecoveredValue383;
                                       }
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue322 >= recoveredValue320) {
                                 com.spire.presentation.packages.sprcen recoveredValue394 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue84));
                                 return (com.spire.presentation.packages.sprqqe)(recoveredValue394);
                              } else {
                                 int recoveredValue395 = ((java.util.List)(recoveredValue86)).size();
                                 com.spire.presentation.packages.sprvlh recoveredValue401;
                                 joinrecoveredValue396: {
                           if (recoveredValue321 >= recoveredValue395) {
                                    recoveredValue401 = (com.spire.presentation.packages.sprvlh)(null);
                                    break joinrecoveredValue396;
                                 } else {
                                    java.lang.Object recoveredValue398 = ((java.util.List)(recoveredValue86)).get((int)(recoveredValue321));
                                    com.spire.presentation.packages.sprvlh recoveredValue399 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue398));
                                    recoveredValue401 = (com.spire.presentation.packages.sprvlh)(recoveredValue399);
                                    break joinrecoveredValue396;
                                 }
                                 }
                                 com.spire.presentation.packages.sprvlh recoveredValue402 = recoveredValue401;
                                 if (recoveredValue402 != null) {
                                    if (recoveredValue322 >= recoveredValue320) {
                                       boolean recoveredValue403 = ((com.spire.presentation.packages.sprvlh)(recoveredValue402)).spr_u2546__u222B_();
                                       if (!((recoveredValue403 ? 1 : 0) == 0)) {
                                          java.io.IOException recoveredValue407 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(("#\t2\u0014(\u0002/\u001e(Q/\u0002f\u001c'\u0003-\u0014\"Q'\u0002f\u0014>\u0001*\u0018%\u00182Q$\u00042Q/\u0002f\u001f)\u0005f\u0015#\u0017/\u001f#\u0015f\u0018(Q6\u0003#\u0002#\u001f%\u0014f\u001d/\u00022"))))));
                                          throw recoveredValue407;
                                       }
                                       com.spire.presentation.packages.sprenh recoveredValue408 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                       ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue408));
                                       int recoveredValue409 = recoveredValue322 + (1);
                                       int recoveredValue410 = recoveredValue321 + (1);
                                       int recoveredValue411 = (int)(recoveredValue410);
                                       int recoveredValue412 = (int)(recoveredValue409);
                                       int recoveredValue413 = (int)(recoveredValue410);
                                       recoveredValue321 = recoveredValue411;
                                       recoveredValue322 = recoveredValue412;
                                       recoveredValue323 = recoveredValue413;
                                       continue looprecoveredValue324;
                                    } else {
                                       int recoveredValue414 = (recoveredValue322 / 8);
                                       byte recoveredValue415 = recoveredValue307[recoveredValue414];
                                       int[] recoveredValue416 = com.spire.presentation.packages.sprnfh.spr_u2031_;
                                       int recoveredValue417 = (recoveredValue322 % 8);
                                       int recoveredValue418 = recoveredValue416[recoveredValue417];
                                       int recoveredValue419 = (recoveredValue415 & recoveredValue418);
                                       if (recoveredValue419 == 0) {
                                          boolean recoveredValue420 = ((com.spire.presentation.packages.sprvlh)(recoveredValue402)).spr_u2546__u222B_();
                                          if (!((recoveredValue420 ? 1 : 0) == 0)) {
                                             java.io.IOException recoveredValue424 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(("#\t2\u0014(\u0002/\u001e(Q/\u0002f\u001c'\u0003-\u0014\"Q'\u0002f\u0014>\u0001*\u0018%\u00182Q$\u00042Q/\u0002f\u001f)\u0005f\u0015#\u0017/\u001f#\u0015f\u0018(Q6\u0003#\u0002#\u001f%\u0014f\u001d/\u00022"))))));
                                             throw recoveredValue424;
                                          }
                                          com.spire.presentation.packages.sprenh recoveredValue425 = com.spire.presentation.packages.sprenh.spr_u201D_;
                                          ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue425));
                                          int recoveredValue426 = recoveredValue322 + (1);
                                          int recoveredValue427 = recoveredValue321 + (1);
                                          int recoveredValue428 = (int)(recoveredValue427);
                                          int recoveredValue429 = (int)(recoveredValue426);
                                          int recoveredValue430 = (int)(recoveredValue427);
                                          recoveredValue321 = recoveredValue428;
                                          recoveredValue322 = recoveredValue429;
                                          recoveredValue323 = recoveredValue430;
                                          continue looprecoveredValue324;
                                       } else {
                                          com.spire.presentation.packages.sprco recoveredValue431 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2154__u232E_((com.spire.presentation.packages.sprvlh)(recoveredValue402));
                                          ((com.spire.presentation.packages.sprrvm)(recoveredValue84)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue431));
                                          int recoveredValue432 = recoveredValue322 + (1);
                                          int recoveredValue433 = recoveredValue321 + (1);
                                          int recoveredValue434 = (int)(recoveredValue433);
                                          int recoveredValue435 = (int)(recoveredValue432);
                                          int recoveredValue436 = (int)(recoveredValue433);
                                          recoveredValue321 = recoveredValue434;
                                          recoveredValue322 = recoveredValue435;
                                          recoveredValue323 = recoveredValue436;
                                          continue looprecoveredValue324;
                                       }
                                    }
                                 } else {
                                    int recoveredValue437 = (recoveredValue322 / 8);
                                    byte recoveredValue438 = recoveredValue307[recoveredValue437];
                                    int[] recoveredValue439 = com.spire.presentation.packages.sprnfh.spr_u2031_;
                                    int recoveredValue440 = (recoveredValue322 % 8);
                                    int recoveredValue441 = recoveredValue439[recoveredValue440];
                                    int recoveredValue442 = (recoveredValue438 & recoveredValue441);
                                    if (recoveredValue442 == 0) {
                                       int recoveredValue443 = recoveredValue322 + (1);
                                       int recoveredValue444 = recoveredValue321 + (1);
                                       int recoveredValue445 = (int)(recoveredValue444);
                                       int recoveredValue446 = (int)(recoveredValue443);
                                       int recoveredValue447 = (int)(recoveredValue444);
                                       recoveredValue321 = recoveredValue445;
                                       recoveredValue322 = recoveredValue446;
                                       recoveredValue323 = recoveredValue447;
                                       continue looprecoveredValue324;
                                    } else {
                                       com.spire.presentation.packages.sprafh recoveredValue448 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2526__u222B_();
                                       int recoveredValue449 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue448));
                                       int recoveredValue450 = recoveredValue449;
                                       int recoveredValue451 = (int)(recoveredValue450);
                                       looprecoveredValue452: while (true) {
                                          int recoveredValue453 = recoveredValue451 + (-1);
                                          if (recoveredValue453 < 0) {
                                             int recoveredValue454 = recoveredValue322 + (1);
                                             int recoveredValue455 = recoveredValue321 + (1);
                                             int recoveredValue456 = (int)(recoveredValue455);
                                             int recoveredValue457 = (int)(recoveredValue454);
                                             int recoveredValue458 = (int)(recoveredValue455);
                                             recoveredValue321 = recoveredValue456;
                                             recoveredValue322 = recoveredValue457;
                                             recoveredValue323 = recoveredValue458;
                                             continue looprecoveredValue324;
                                          } else {
                                             java.io.InputStream recoveredValue459 = super.in;
                                             int recoveredValue460 = ((java.io.InputStream)(recoveredValue459)).read();
                                             int recoveredValue461 = (int)(recoveredValue453);
                                             recoveredValue451 = recoveredValue461;
                                             continue looprecoveredValue452;
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue462 = recoveredValue90 + (1);
                  int recoveredValue463 = (int)(recoveredValue462);
                  int recoveredValue464 = (int)(recoveredValue462);
                  recoveredValue90 = recoveredValue463;
                  recoveredValue91 = recoveredValue464;
                  continue looprecoveredValue92;
               }
            }
         }
         }
         case 6: {
         com.spire.presentation.packages.sprfch recoveredValue465 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u257C__u2339_();
         com.spire.presentation.packages.sprfch recoveredValue466 = recoveredValue465;
         java.lang.StringBuilder recoveredValue468 = new java.lang.StringBuilder();
         java.lang.String recoveredValue469 = ((com.spire.presentation.packages.sprfch)(recoveredValue466)).toString();
         java.lang.StringBuilder recoveredValue470 = ((java.lang.StringBuilder)(recoveredValue468)).insert((int)(0), (java.lang.String)(recoveredValue469));
         java.lang.String recoveredValue471 = " ";
         java.lang.StringBuilder recoveredValue472 = ((java.lang.StringBuilder)(recoveredValue470)).append((java.lang.String)(recoveredValue471));
         int recoveredValue473 = ((com.spire.presentation.packages.sprfch)(recoveredValue466)).spr_u2031_;
         java.lang.StringBuilder recoveredValue474 = ((java.lang.StringBuilder)(recoveredValue472)).append((int)(recoveredValue473));
         java.lang.String recoveredValue475 = ((java.lang.StringBuilder)(recoveredValue474)).toString();
         ((com.spire.presentation.packages.sprnfh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue475));
         boolean recoveredValue476 = ((com.spire.presentation.packages.sprfch)(recoveredValue466)).spr_u2155__u232E_();
         if (!((recoveredValue476 ? 1 : 0) == 0)) {
            java.util.List recoveredValue477 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u21C7__u2018_();
            int recoveredValue478 = ((com.spire.presentation.packages.sprfch)(recoveredValue466)).spr_u232E__u00AC_();
            java.lang.Object recoveredValue479 = ((java.util.List)(recoveredValue477)).get((int)(recoveredValue478));
            com.spire.presentation.packages.sprvlh recoveredValue480 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue479));
            com.spire.presentation.packages.sprvlh recoveredValue481 = com.spire.presentation.packages.sprvlh.spr_u322D__u20DF__u233A_((com.spire.presentation.packages.sprvlh)(recoveredValue480), (com.spire.presentation.packages.sprvlh)(arg0));
            com.spire.presentation.packages.sprvlh recoveredValue482 = recoveredValue481;
            int recoveredValue483 = ((com.spire.presentation.packages.sprvlh)(recoveredValue481)).spr_u253A__u2339_();
            if (!(recoveredValue483 <= 0)) {
               java.lang.StringBuilder recoveredValue485 = new java.lang.StringBuilder();
               java.lang.String recoveredValue486 = "9k\u0015p\u001fmZ+?{\u000e*@#";
               java.lang.String recoveredValue487 = com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(recoveredValue486));
               java.lang.StringBuilder recoveredValue488 = ((java.lang.StringBuilder)(recoveredValue485)).insert((int)(0), (java.lang.String)(recoveredValue487));
               java.lang.StringBuilder recoveredValue489 = ((java.lang.StringBuilder)(recoveredValue488)).append((java.lang.Object)(recoveredValue482));
               java.lang.String recoveredValue490 = ((java.lang.StringBuilder)(recoveredValue489)).toString();
               ((com.spire.presentation.packages.sprnfh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue490));
               com.spire.presentation.packages.sprycn recoveredValue494 = new com.spire.presentation.packages.sprycn((int)((((com.spire.presentation.packages.sprfch)(recoveredValue466)).spr_u2031_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprnfh)(this)).spr_u2154__u232E_((com.spire.presentation.packages.sprvlh)(recoveredValue482)))));
               return (com.spire.presentation.packages.sprqqe)(recoveredValue494);
            }
            java.lang.StringBuilder recoveredValue496 = new java.lang.StringBuilder();
            java.lang.String recoveredValue497 = "2.\u001e5\u0014(Kf";
            java.lang.String recoveredValue498 = com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(recoveredValue497));
            java.lang.StringBuilder recoveredValue499 = ((java.lang.StringBuilder)(recoveredValue496)).insert((int)(0), (java.lang.String)(recoveredValue498));
            java.lang.StringBuilder recoveredValue500 = ((java.lang.StringBuilder)(recoveredValue499)).append((java.lang.Object)(recoveredValue482));
            java.lang.String recoveredValue501 = ((java.lang.StringBuilder)(recoveredValue500)).toString();
            ((com.spire.presentation.packages.sprnfh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue501));
            com.spire.presentation.packages.sprycn recoveredValue505 = new com.spire.presentation.packages.sprycn((int)((((com.spire.presentation.packages.sprfch)(recoveredValue466)).spr_u2031_)), (com.spire.presentation.packages.sprco)((((com.spire.presentation.packages.sprnfh)(this)).spr_u2120__u232E_((com.spire.presentation.packages.sprvlh)(recoveredValue482)))));
            return (com.spire.presentation.packages.sprqqe)(recoveredValue505);
         }
         boolean recoveredValue506 = ((com.spire.presentation.packages.sprfch)(recoveredValue466)).spr_u253C__u2339_();
         if (!((recoveredValue506 ? 1 : 0) == 0)) {
            java.lang.IllegalStateException recoveredValue510 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(("/m\u0013n\no\u001fn\u001fm\u000ef\u001e#\u000eb\u001d#\u000ez\nf"))))));
            throw recoveredValue510;
         }
         boolean recoveredValue511 = ((com.spire.presentation.packages.sprfch)(recoveredValue466)).spr_u253D__u2339_();
         if (!((recoveredValue511 ? 1 : 0) == 0)) {
            java.lang.IllegalStateException recoveredValue515 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(("$(\u0018+\u0001*\u0014+\u0014(\u0005#\u0015f\u0005'\u0016f\u0005?\u0001#"))))));
            throw recoveredValue515;
         }
         boolean recoveredValue516 = ((com.spire.presentation.packages.sprfch)(recoveredValue466)).spr_u252E__u232E_();
         if (!((recoveredValue516 ? 1 : 0) == 0)) {
            java.lang.IllegalStateException recoveredValue520 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(("/m\u0013n\no\u001fn\u001fm\u000ef\u001e#\u000eb\u001d#\u000ez\nf"))))));
            throw recoveredValue520;
         }
         java.lang.IllegalStateException recoveredValue524 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(("$(\u0018+\u0001*\u0014+\u0014(\u0005#\u0015f\u0005'\u0016f\u0005?\u0001#"))))));
         throw recoveredValue524;
         }
         case 7: {
         java.math.BigInteger recoveredValue525 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2550__u232E_();
         java.math.BigInteger recoveredValue526 = recoveredValue525;
         java.lang.StringBuilder recoveredValue528 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue529 = ((java.lang.StringBuilder)(recoveredValue528)).append((java.lang.Object)(arg0));
         java.lang.String recoveredValue530 = "F4V7+";
         java.lang.String recoveredValue531 = com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(recoveredValue530));
         java.lang.StringBuilder recoveredValue532 = ((java.lang.StringBuilder)(recoveredValue529)).append((java.lang.String)(recoveredValue531));
         java.lang.StringBuilder recoveredValue533 = ((java.lang.StringBuilder)(recoveredValue532)).append((java.lang.Object)(recoveredValue526));
         java.lang.String recoveredValue534 = "XfLf";
         java.lang.String recoveredValue535 = com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(recoveredValue534));
         java.lang.StringBuilder recoveredValue536 = ((java.lang.StringBuilder)(recoveredValue533)).append((java.lang.String)(recoveredValue535));
         java.util.List recoveredValue537 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u21C7__u2018_();
         int recoveredValue538 = ((java.math.BigInteger)(recoveredValue526)).intValue();
         java.lang.Object recoveredValue539 = ((java.util.List)(recoveredValue537)).get((int)(recoveredValue538));
         com.spire.presentation.packages.sprvlh recoveredValue540 = (com.spire.presentation.packages.sprvlh)((java.lang.Object)(recoveredValue539));
         java.lang.String recoveredValue541 = ((com.spire.presentation.packages.sprvlh)(recoveredValue540)).spr_u2327__u2018_();
         java.lang.StringBuilder recoveredValue542 = ((java.lang.StringBuilder)(recoveredValue536)).append((java.lang.String)(recoveredValue541));
         java.lang.String recoveredValue543 = ((java.lang.StringBuilder)(recoveredValue542)).toString();
         ((com.spire.presentation.packages.sprnfh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue543));
         com.spire.presentation.packages.sprqvg recoveredValue545 = new com.spire.presentation.packages.sprqvg((java.math.BigInteger)(recoveredValue526));
         return (com.spire.presentation.packages.sprqqe)(recoveredValue545);
         }
         case 8: {
         int recoveredValue546 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u2551__u232E_();
         int recoveredValue547 = recoveredValue546;
         byte[] recoveredValue592;
         java.math.BigInteger recoveredValue593;
         joinrecoveredValue548: {
   if (recoveredValue546 == 0) {
            boolean recoveredValue549 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u2523__u2339_();
            if ((recoveredValue549 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprafh recoveredValue550 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2526__u222B_();
               com.spire.presentation.packages.sprafh recoveredValue551 = recoveredValue550;
               int recoveredValue552 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue550));
               byte[] recoveredValue553 = this.spr_u2508__u2339_((int)(recoveredValue552));
               byte[] recoveredValue554 = recoveredValue553;
               int recoveredValue555 = com.spire.presentation.packages.sprkqe.spr_u222F__u201D_((java.io.InputStream)(this), (byte[])(recoveredValue553));
               int recoveredValue556 = recoveredValue554.length;
               if (recoveredValue556 != 0) {
                  java.math.BigInteger recoveredValue558 = new java.math.BigInteger((byte[])(recoveredValue554));
                  java.math.BigInteger recoveredValue559 = recoveredValue558;
                  recoveredValue592 = (byte[])(recoveredValue554);
   recoveredValue593 = (java.math.BigInteger)(recoveredValue559);
                  break joinrecoveredValue548;
               } else {
                  java.math.BigInteger recoveredValue561 = java.math.BigInteger.ZERO;
                  java.math.BigInteger recoveredValue562 = recoveredValue561;
                  recoveredValue592 = (byte[])(recoveredValue554);
   recoveredValue593 = (java.math.BigInteger)(recoveredValue562);
                  break joinrecoveredValue548;
               }
            } else {
               com.spire.presentation.packages.sprafh recoveredValue564 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2526__u222B_();
               com.spire.presentation.packages.sprafh recoveredValue565 = recoveredValue564;
               int recoveredValue566 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue564));
               byte[] recoveredValue567 = this.spr_u2508__u2339_((int)(recoveredValue566));
               byte[] recoveredValue568 = recoveredValue567;
               int recoveredValue569 = com.spire.presentation.packages.sprkqe.spr_u222F__u201D_((java.io.InputStream)(this), (byte[])(recoveredValue567));
               int recoveredValue570 = recoveredValue568.length;
               java.math.BigInteger recoveredValue579;
               joinrecoveredValue571: {
         if (recoveredValue570 != 0) {
                  java.math.BigInteger recoveredValue573 = new java.math.BigInteger((int)(1), (byte[])(recoveredValue568));
                  java.math.BigInteger recoveredValue574 = recoveredValue573;
                  recoveredValue579 = (java.math.BigInteger)(recoveredValue574);
                  break joinrecoveredValue571;
               } else {
                  java.math.BigInteger recoveredValue576 = java.math.BigInteger.ZERO;
                  java.math.BigInteger recoveredValue577 = recoveredValue576;
                  recoveredValue579 = (java.math.BigInteger)(recoveredValue577);
                  break joinrecoveredValue571;
               }
               }
               recoveredValue592 = (byte[])(recoveredValue568);
   recoveredValue593 = (java.math.BigInteger)(recoveredValue579);
               break joinrecoveredValue548;
            }
         } else {
            int recoveredValue581 = java.lang.Math.abs((int)(recoveredValue547));
            byte[] recoveredValue582 = this.spr_u2508__u2339_((int)(recoveredValue581));
            byte[] recoveredValue583 = recoveredValue582;
            int recoveredValue584 = com.spire.presentation.packages.sprkqe.spr_u222F__u201D_((java.io.InputStream)(this), (byte[])(recoveredValue582));
            if (recoveredValue547 >= 0) {
               java.math.BigInteger recoveredValue585 = com.spire.presentation.packages.sprhdf.spr_u2518__u2021_((byte[])(recoveredValue583));
               java.math.BigInteger recoveredValue586 = recoveredValue585;
               recoveredValue592 = (byte[])(recoveredValue583);
   recoveredValue593 = (java.math.BigInteger)(recoveredValue586);
               break joinrecoveredValue548;
            } else {
               java.math.BigInteger recoveredValue589 = new java.math.BigInteger((byte[])(recoveredValue583));
               java.math.BigInteger recoveredValue590 = recoveredValue589;
               recoveredValue592 = (byte[])(recoveredValue583);
   recoveredValue593 = (java.math.BigInteger)(recoveredValue590);
               break joinrecoveredValue548;
            }
         }
         }
         java.io.PrintWriter recoveredValue594 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u203C_;
         joinrecoveredValue595: {
   if (recoveredValue594 == null) {
            
            break joinrecoveredValue595;
         } else {
            java.lang.StringBuilder recoveredValue598 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue599 = ((java.lang.StringBuilder)(recoveredValue598)).append((java.lang.Object)(arg0));
            java.lang.String recoveredValue600 = "J4W?D?QZa\u0003w\u001fO\u001fmG#";
            java.lang.String recoveredValue601 = com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(recoveredValue600));
            java.lang.StringBuilder recoveredValue602 = ((java.lang.StringBuilder)(recoveredValue599)).append((java.lang.String)(recoveredValue601));
            int recoveredValue603 = recoveredValue592.length;
            java.lang.StringBuilder recoveredValue604 = ((java.lang.StringBuilder)(recoveredValue602)).append((int)(recoveredValue603));
            java.lang.String recoveredValue605 = "Q.\u0014>Lf";
            java.lang.String recoveredValue606 = com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(recoveredValue605));
            java.lang.StringBuilder recoveredValue607 = ((java.lang.StringBuilder)(recoveredValue604)).append((java.lang.String)(recoveredValue606));
            java.lang.String recoveredValue608 = ((java.math.BigInteger)(recoveredValue593)).toString((int)(16));
            java.lang.StringBuilder recoveredValue609 = ((java.lang.StringBuilder)(recoveredValue607)).append((java.lang.String)(recoveredValue608));
            java.lang.String recoveredValue610 = ")";
            java.lang.StringBuilder recoveredValue611 = ((java.lang.StringBuilder)(recoveredValue609)).append((java.lang.String)(recoveredValue610));
            java.lang.String recoveredValue612 = ((java.lang.StringBuilder)(recoveredValue611)).toString();
            ((com.spire.presentation.packages.sprnfh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue612));
            
            break joinrecoveredValue595;
         }
         }
         com.spire.presentation.packages.sprktm recoveredValue615 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)(recoveredValue593));
         return (com.spire.presentation.packages.sprqqe)(recoveredValue615);
         }
         case 9: {
         int recoveredValue616 = 0;
         java.math.BigInteger recoveredValue617 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u2503__u2339_();
         int recoveredValue634;
         joinrecoveredValue618: {
   if (recoveredValue617 == null) {
            com.spire.presentation.packages.sprafh recoveredValue619 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2526__u222B_();
            int recoveredValue620 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue619));
            int recoveredValue621 = recoveredValue620;
            recoveredValue634 = (int)(recoveredValue621);
            break joinrecoveredValue618;
         } else {
            java.math.BigInteger recoveredValue623 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u2503__u2339_();
            java.math.BigInteger recoveredValue624 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u224B__u2339_();
            boolean recoveredValue625 = ((java.math.BigInteger)(recoveredValue623)).equals((java.lang.Object)(recoveredValue624));
            if ((recoveredValue625 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprafh recoveredValue626 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2526__u222B_();
               int recoveredValue627 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue626));
               int recoveredValue628 = recoveredValue627;
               recoveredValue634 = (int)(recoveredValue628);
               break joinrecoveredValue618;
            } else {
               java.math.BigInteger recoveredValue630 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u2503__u2339_();
               int recoveredValue631 = ((java.math.BigInteger)(recoveredValue630)).intValue();
               int recoveredValue632 = recoveredValue631;
               recoveredValue634 = (int)(recoveredValue632);
               break joinrecoveredValue618;
            }
         }
         }
         byte[] recoveredValue635 = this.spr_u2508__u2339_((int)(recoveredValue634));
         byte[] recoveredValue636 = recoveredValue635;
         int recoveredValue637 = com.spire.presentation.packages.sprkqe.spr_u222F__u201D_((java.io.InputStream)(this), (byte[])(recoveredValue636));
         if (!(recoveredValue637 == recoveredValue634)) {
            java.io.IOException recoveredValue647 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(("\u001ej\u001e#\u0014l\u000e#\bf\u001bgZb\u0016oZl\u001c#"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprvlh)(arg0)).spr_u2327__u2018_())))))).toString())));
            throw recoveredValue647;
         }
         java.io.PrintWriter recoveredValue648 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u203C_;
         joinrecoveredValue649: {
   if (recoveredValue648 == null) {
            
            break joinrecoveredValue649;
         } else {
            int recoveredValue651 = recoveredValue636.length;
            int recoveredValue652 = java.lang.Math.min((int)(recoveredValue651), (int)(32));
            int recoveredValue653 = recoveredValue652;
            java.lang.StringBuilder recoveredValue655 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue656 = ((java.lang.StringBuilder)(recoveredValue655)).append((java.lang.Object)(arg0));
            java.lang.String recoveredValue657 = ">\u0005%\u0003%f\"\u0012#\u000f?\u0001Qn";
            java.lang.String recoveredValue658 = com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(recoveredValue657));
            java.lang.StringBuilder recoveredValue659 = ((java.lang.StringBuilder)(recoveredValue656)).append((java.lang.String)(recoveredValue658));
            int recoveredValue660 = recoveredValue636.length;
            java.lang.StringBuilder recoveredValue661 = ((java.lang.StringBuilder)(recoveredValue659)).append((int)(recoveredValue660));
            java.lang.String recoveredValue662 = "S#G#";
            java.lang.String recoveredValue663 = com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(recoveredValue662));
            java.lang.StringBuilder recoveredValue664 = ((java.lang.StringBuilder)(recoveredValue661)).append((java.lang.String)(recoveredValue663));
            java.lang.String recoveredValue665 = com.spire.presentation.packages.sprfqe.spr_u2510__u201D_((byte[])(recoveredValue636), (int)(0), (int)(recoveredValue653));
            java.lang.StringBuilder recoveredValue666 = ((java.lang.StringBuilder)(recoveredValue664)).append((java.lang.String)(recoveredValue665));
            java.lang.String recoveredValue667 = " ";
            java.lang.StringBuilder recoveredValue668 = ((java.lang.StringBuilder)(recoveredValue666)).append((java.lang.String)(recoveredValue667));
            int recoveredValue669 = recoveredValue636.length;
            java.lang.String recoveredValue676;
            joinrecoveredValue670: {
      if (recoveredValue669 <= 32) {
               java.lang.String recoveredValue671 = "";
               recoveredValue676 = (java.lang.String)(recoveredValue671);
               break joinrecoveredValue670;
            } else {
               java.lang.String recoveredValue673 = "h_h";
               java.lang.String recoveredValue674 = com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(recoveredValue673));
               recoveredValue676 = (java.lang.String)(recoveredValue674);
               break joinrecoveredValue670;
            }
            }
            java.lang.StringBuilder recoveredValue677 = ((java.lang.StringBuilder)(recoveredValue668)).append((java.lang.String)(recoveredValue676));
            java.lang.String recoveredValue678 = ((java.lang.StringBuilder)(recoveredValue677)).toString();
            ((com.spire.presentation.packages.sprnfh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue678));
            
            break joinrecoveredValue649;
         }
         }
         com.spire.presentation.packages.sprfvg recoveredValue681 = new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue636));
         return (com.spire.presentation.packages.sprqqe)(recoveredValue681);
         }
         case 10: {
         boolean recoveredValue682 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_uFE34__u2339_();
         byte[] recoveredValue694;
         joinrecoveredValue683: {
   if ((recoveredValue682 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprafh recoveredValue684 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2526__u222B_();
            int recoveredValue685 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue684));
            byte[] recoveredValue686 = this.spr_u2508__u2339_((int)(recoveredValue685));
            byte[] recoveredValue687 = recoveredValue686;
            recoveredValue694 = (byte[])(recoveredValue687);
            break joinrecoveredValue683;
         } else {
            java.math.BigInteger recoveredValue689 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u2503__u2339_();
            int recoveredValue690 = ((java.math.BigInteger)(recoveredValue689)).intValue();
            byte[] recoveredValue691 = this.spr_u2508__u2339_((int)(recoveredValue690));
            byte[] recoveredValue692 = recoveredValue691;
            recoveredValue694 = (byte[])(recoveredValue692);
            break joinrecoveredValue683;
         }
         }
         int recoveredValue695 = com.spire.presentation.packages.sprkqe.spr_u222F__u201D_((java.io.InputStream)(this), (byte[])(recoveredValue694));
         int recoveredValue696 = recoveredValue694.length;
         if (!(recoveredValue695 == recoveredValue696)) {
            java.io.IOException recoveredValue700 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(("\u0019l\u000fo\u001e#\u0014l\u000e#\bf\u001bgZb\u0016oZl\u001c#3BO#\tw\bj\u0014d"))))));
            throw recoveredValue700;
         }
         java.lang.String recoveredValue701 = com.spire.presentation.packages.sprkoe.spr_u25D1__u2019_((byte[])(recoveredValue694));
         java.lang.String recoveredValue702 = recoveredValue701;
         java.io.PrintWriter recoveredValue703 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u203C_;
         joinrecoveredValue704: {
   if (recoveredValue703 == null) {
            
            break joinrecoveredValue704;
         } else {
            java.lang.StringBuilder recoveredValue707 = new java.lang.StringBuilder();
            java.lang.String recoveredValue708 = "8\u0007Df\"2\u0003/\u001f!Qn";
            java.lang.String recoveredValue709 = com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(recoveredValue708));
            java.lang.StringBuilder recoveredValue710 = ((java.lang.StringBuilder)(recoveredValue707)).insert((int)(0), (java.lang.String)(recoveredValue709));
            int recoveredValue711 = recoveredValue694.length;
            java.lang.StringBuilder recoveredValue712 = ((java.lang.StringBuilder)(recoveredValue710)).append((int)(recoveredValue711));
            java.lang.String recoveredValue713 = "S#G#";
            java.lang.String recoveredValue714 = com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(recoveredValue713));
            java.lang.StringBuilder recoveredValue715 = ((java.lang.StringBuilder)(recoveredValue712)).append((java.lang.String)(recoveredValue714));
            java.lang.StringBuilder recoveredValue716 = ((java.lang.StringBuilder)(recoveredValue715)).append((java.lang.String)(recoveredValue702));
            java.lang.String recoveredValue717 = ((java.lang.StringBuilder)(recoveredValue716)).toString();
            java.lang.String recoveredValue718 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u257B__u232E_((java.lang.String)(recoveredValue717));
            ((com.spire.presentation.packages.sprnfh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue718));
            
            break joinrecoveredValue704;
         }
         }
         com.spire.presentation.packages.sprnrm recoveredValue721 = new com.spire.presentation.packages.sprnrm((java.lang.String)(recoveredValue702));
         return (com.spire.presentation.packages.sprqqe)(recoveredValue721);
         }
         case 11: {
         com.spire.presentation.packages.sprafh recoveredValue722 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2526__u222B_();
         int recoveredValue723 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue722));
         byte[] recoveredValue724 = this.spr_u2508__u2339_((int)(recoveredValue723));
         byte[] recoveredValue725 = recoveredValue724;
         int recoveredValue726 = com.spire.presentation.packages.sprkqe.spr_u222F__u201D_((java.io.InputStream)(this), (byte[])(recoveredValue724));
         int recoveredValue727 = recoveredValue725.length;
         if (!(recoveredValue726 == recoveredValue727)) {
            java.io.IOException recoveredValue731 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(("\u0012)\u0004*\u0015f\u001f)\u0005f\u0003#\u0010\"Q'\u001d*Q)\u0017f\u00042\u0017fIf\u00022\u0003/\u001f!"))))));
            throw recoveredValue731;
         }
         java.lang.String recoveredValue732 = com.spire.presentation.packages.sprkoe.spr_u2102__u201D_((byte[])(recoveredValue725));
         java.lang.String recoveredValue733 = recoveredValue732;
         java.io.PrintWriter recoveredValue734 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u203C_;
         joinrecoveredValue735: {
   if (recoveredValue734 == null) {
            
            break joinrecoveredValue735;
         } else {
            java.lang.StringBuilder recoveredValue738 = new java.lang.StringBuilder();
            java.lang.StringBuilder recoveredValue739 = ((java.lang.StringBuilder)(recoveredValue738)).append((java.lang.Object)(arg0));
            java.lang.String recoveredValue740 = "V.EB#)w\bj\u0014dZ+";
            java.lang.String recoveredValue741 = com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(recoveredValue740));
            java.lang.StringBuilder recoveredValue742 = ((java.lang.StringBuilder)(recoveredValue739)).append((java.lang.String)(recoveredValue741));
            int recoveredValue743 = recoveredValue725.length;
            java.lang.StringBuilder recoveredValue744 = ((java.lang.StringBuilder)(recoveredValue742)).append((int)(recoveredValue743));
            java.lang.String recoveredValue745 = "XfLf";
            java.lang.String recoveredValue746 = com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(recoveredValue745));
            java.lang.StringBuilder recoveredValue747 = ((java.lang.StringBuilder)(recoveredValue744)).append((java.lang.String)(recoveredValue746));
            java.lang.StringBuilder recoveredValue748 = ((java.lang.StringBuilder)(recoveredValue747)).append((java.lang.String)(recoveredValue733));
            java.lang.String recoveredValue749 = ((java.lang.StringBuilder)(recoveredValue748)).toString();
            ((com.spire.presentation.packages.sprnfh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue749));
            
            break joinrecoveredValue735;
         }
         }
         com.spire.presentation.packages.spraen recoveredValue752 = new com.spire.presentation.packages.spraen((java.lang.String)(recoveredValue733));
         return (com.spire.presentation.packages.sprqqe)(recoveredValue752);
         }
         case 12: {
         boolean recoveredValue753 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_uFE34__u2339_();
         byte[] recoveredValue776;
         joinrecoveredValue754: {
   if ((recoveredValue753 ? 1 : 0) == 0) {
            java.math.BigInteger recoveredValue755 = java.math.BigInteger.ZERO;
            java.math.BigInteger recoveredValue756 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u2503__u2339_();
            int recoveredValue757 = ((java.math.BigInteger)(recoveredValue755)).compareTo((java.math.BigInteger)(recoveredValue756));
            if (recoveredValue757 <= 0) {
               com.spire.presentation.packages.sprafh recoveredValue758 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2526__u222B_();
               int recoveredValue759 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue758));
               int recoveredValue760 = (recoveredValue759 / 8);
               byte[] recoveredValue761 = this.spr_u2508__u2339_((int)(recoveredValue760));
               byte[] recoveredValue762 = recoveredValue761;
               recoveredValue776 = (byte[])(recoveredValue762);
               break joinrecoveredValue754;
            } else {
               java.math.BigInteger recoveredValue764 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u2503__u2339_();
               int recoveredValue765 = ((java.math.BigInteger)(recoveredValue764)).intValue();
               int recoveredValue766 = (recoveredValue765 / 8);
               byte[] recoveredValue767 = this.spr_u2508__u2339_((int)(recoveredValue766));
               byte[] recoveredValue768 = recoveredValue767;
               recoveredValue776 = (byte[])(recoveredValue768);
               break joinrecoveredValue754;
            }
         } else {
            java.math.BigInteger recoveredValue770 = ((com.spire.presentation.packages.sprvlh)(arg0)).spr_u224B__u2339_();
            int recoveredValue771 = ((java.math.BigInteger)(recoveredValue770)).intValue();
            int recoveredValue772 = (recoveredValue771 / 8);
            byte[] recoveredValue773 = new byte[recoveredValue772];
            byte[] recoveredValue774 = recoveredValue773;
            recoveredValue776 = (byte[])(recoveredValue774);
            break joinrecoveredValue754;
         }
         }
         int recoveredValue777 = com.spire.presentation.packages.sprkqe.spr_u222F__u201D_((java.io.InputStream)(this), (byte[])(recoveredValue776));
         java.io.PrintWriter recoveredValue778 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u203C_;
         if (recoveredValue778 == null) {
            com.spire.presentation.packages.sprdye recoveredValue780 = new com.spire.presentation.packages.sprdye((byte[])(recoveredValue776));
            return (com.spire.presentation.packages.sprqqe)(recoveredValue780);
         } else {
            java.lang.StringBuffer recoveredValue782 = new java.lang.StringBuffer();
            java.lang.StringBuffer recoveredValue783 = recoveredValue782;
            java.lang.StringBuilder recoveredValue785 = new java.lang.StringBuilder();
            java.lang.String recoveredValue786 = "A3WZP.Q3M=+";
            java.lang.String recoveredValue787 = com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(recoveredValue786));
            java.lang.StringBuilder recoveredValue788 = ((java.lang.StringBuilder)(recoveredValue785)).insert((int)(0), (java.lang.String)(recoveredValue787));
            int recoveredValue789 = recoveredValue776.length;
            int recoveredValue790 = (recoveredValue789 * 8);
            java.lang.StringBuilder recoveredValue791 = ((java.lang.StringBuilder)(recoveredValue788)).append((int)(recoveredValue790));
            java.lang.String recoveredValue792 = "XfLf";
            java.lang.String recoveredValue793 = com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(recoveredValue792));
            java.lang.StringBuilder recoveredValue794 = ((java.lang.StringBuilder)(recoveredValue791)).append((java.lang.String)(recoveredValue793));
            java.lang.String recoveredValue795 = ((java.lang.StringBuilder)(recoveredValue794)).toString();
            java.lang.StringBuffer recoveredValue796 = ((java.lang.StringBuffer)(recoveredValue782)).append((java.lang.String)(recoveredValue795));
            int recoveredValue797 = 0;
            int recoveredValue798 = (int)(recoveredValue797);
            int recoveredValue799 = (int)(recoveredValue797);
            looprecoveredValue800: while (true) {
               int recoveredValue801 = recoveredValue776.length;
               if (recoveredValue799 == recoveredValue801) {
                  java.lang.StringBuilder recoveredValue803 = new java.lang.StringBuilder();
                  java.lang.StringBuilder recoveredValue804 = ((java.lang.StringBuilder)(recoveredValue803)).append((java.lang.Object)(arg0));
                  java.lang.String recoveredValue805 = ((java.lang.StringBuffer)(recoveredValue783)).toString();
                  java.lang.StringBuilder recoveredValue806 = ((java.lang.StringBuilder)(recoveredValue804)).append((java.lang.String)(recoveredValue805));
                  java.lang.String recoveredValue807 = ((java.lang.StringBuilder)(recoveredValue806)).toString();
                  ((com.spire.presentation.packages.sprnfh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue807));
                  com.spire.presentation.packages.sprdye recoveredValue809 = new com.spire.presentation.packages.sprdye((byte[])(recoveredValue776));
                  return (com.spire.presentation.packages.sprqqe)(recoveredValue809);
               } else {
                  byte recoveredValue810 = recoveredValue776[recoveredValue798];
                  byte recoveredValue811 = recoveredValue810;
                  int recoveredValue812 = 0;
                  int recoveredValue813 = (int)(recoveredValue811);
                  int recoveredValue814 = (int)(recoveredValue812);
                  int recoveredValue815 = (int)(0);
                  looprecoveredValue816: while (true) {
                     if (recoveredValue815 >= 8) {
                        int recoveredValue817 = recoveredValue798 + (1);
                        int recoveredValue818 = (int)(recoveredValue817);
                        int recoveredValue819 = (int)(recoveredValue817);
                        recoveredValue798 = recoveredValue818;
                        recoveredValue799 = recoveredValue819;
                        continue looprecoveredValue800;
                     } else {
                        int recoveredValue820 = (recoveredValue813 & 128);
                        java.lang.String recoveredValue826;
                        joinrecoveredValue821: {
                  if (recoveredValue820 <= 0) {
                           java.lang.String recoveredValue822 = "0";
                           recoveredValue826 = (java.lang.String)(recoveredValue822);
                           break joinrecoveredValue821;
                        } else {
                           java.lang.String recoveredValue824 = "1";
                           recoveredValue826 = (java.lang.String)(recoveredValue824);
                           break joinrecoveredValue821;
                        }
                        }
                        java.lang.StringBuffer recoveredValue827 = ((java.lang.StringBuffer)(recoveredValue783)).append((java.lang.String)(recoveredValue826));
                        int recoveredValue828 = recoveredValue814 + (1);
                        int recoveredValue829 = (recoveredValue813 << 1);
                        byte recoveredValue830 = (byte)(recoveredValue829);
                        byte recoveredValue831 = recoveredValue830;
                        int recoveredValue832 = (int)(recoveredValue831);
                        int recoveredValue833 = (int)(recoveredValue828);
                        int recoveredValue834 = (int)(recoveredValue828);
                        recoveredValue813 = recoveredValue832;
                        recoveredValue814 = recoveredValue833;
                        recoveredValue815 = recoveredValue834;
                        continue looprecoveredValue816;
                     }
                  }
               }
            }
         }
         }
         case 13: {
         java.lang.StringBuilder recoveredValue836 = new java.lang.StringBuilder();
         java.lang.StringBuilder recoveredValue837 = ((java.lang.StringBuilder)(recoveredValue836)).append((java.lang.Object)(arg0));
         java.lang.String recoveredValue838 = "4V6O";
         java.lang.String recoveredValue839 = com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(recoveredValue838));
         java.lang.StringBuilder recoveredValue840 = ((java.lang.StringBuilder)(recoveredValue837)).append((java.lang.String)(recoveredValue839));
         java.lang.String recoveredValue841 = ((java.lang.StringBuilder)(recoveredValue840)).toString();
         ((com.spire.presentation.packages.sprnfh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue841));
         com.spire.presentation.packages.sprpen recoveredValue842 = com.spire.presentation.packages.sprpen.spr_u2031_;
         return (com.spire.presentation.packages.sprqqe)(recoveredValue842);
         }
         case 14: {
         com.spire.presentation.packages.sprafh recoveredValue843 = ((com.spire.presentation.packages.sprnfh)(this)).spr_u2526__u222B_();
         com.spire.presentation.packages.sprafh recoveredValue844 = recoveredValue843;
         int recoveredValue845 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue843));
         byte[] recoveredValue846 = new byte[recoveredValue845];
         byte[] recoveredValue847 = recoveredValue846;
         int recoveredValue848 = com.spire.presentation.packages.sprkqe.spr_u222F__u201D_((java.io.InputStream)(this), (byte[])(recoveredValue846));
         int recoveredValue849 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue844));
         if (!(recoveredValue848 == recoveredValue849)) {
            java.io.IOException recoveredValue853 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(("\u0012)\u0004*\u0015f\u001f)\u0005f\u0003#\u0010\"Q'\u001d*Q)\u0017f\u0012)\u0004(\u0005f\u001e Q)\u0001#\u001ff\u0007'\u001d3\u0014f\u0018(Q%\u0019)\u0018%\u0014fYh_hXf"))))));
            throw recoveredValue853;
         }
         java.lang.StringBuilder recoveredValue855 = new java.lang.StringBuilder();
         java.lang.String recoveredValue856 = "\u001f{\u000e#";
         java.lang.String recoveredValue857 = com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(recoveredValue856));
         java.lang.StringBuilder recoveredValue858 = ((java.lang.StringBuilder)(recoveredValue855)).insert((int)(0), (java.lang.String)(recoveredValue857));
         int recoveredValue859 = com.spire.presentation.packages.sprafh.spr_u2533__u2339_((com.spire.presentation.packages.sprafh)(recoveredValue844));
         java.lang.StringBuilder recoveredValue860 = ((java.lang.StringBuilder)(recoveredValue858)).append((int)(recoveredValue859));
         java.lang.String recoveredValue861 = " ";
         java.lang.StringBuilder recoveredValue862 = ((java.lang.StringBuilder)(recoveredValue860)).append((java.lang.String)(recoveredValue861));
         java.lang.String recoveredValue863 = com.spire.presentation.packages.sprfqe.spr_u252A__u201D_((byte[])(recoveredValue847));
         java.lang.StringBuilder recoveredValue864 = ((java.lang.StringBuilder)(recoveredValue862)).append((java.lang.String)(recoveredValue863));
         java.lang.String recoveredValue865 = ((java.lang.StringBuilder)(recoveredValue864)).toString();
         ((com.spire.presentation.packages.sprnfh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue865));
         com.spire.presentation.packages.sprfvg recoveredValue867 = new com.spire.presentation.packages.sprfvg((byte[])(recoveredValue847));
         return (com.spire.presentation.packages.sprqqe)(recoveredValue867);
         }
         case 15: {
         int recoveredValue868 = ((com.spire.presentation.packages.sprnfh)(this)).read();
         if (!(recoveredValue868 != 0)) {
            com.spire.presentation.packages.sprbxm recoveredValue869 = com.spire.presentation.packages.sprbxm.spr_u2031_;
            return (com.spire.presentation.packages.sprqqe)(recoveredValue869);
         }
         com.spire.presentation.packages.sprbxm recoveredValue870 = com.spire.presentation.packages.sprbxm.spr_u2018_;
         return (com.spire.presentation.packages.sprqqe)(recoveredValue870);
         }
         default: {
         java.lang.IllegalStateException recoveredValue880 = new java.lang.IllegalStateException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprfjn.spr_u2156__u201C_((java.lang.String)(("\u0013\u001f.\u0010(\u0015*\u0014\"Q2\b6\u0014f"))))))))).append((java.lang.Object)((((com.spire.presentation.packages.sprvlh)(arg0)).spr_u2583__u232E_())))))).toString())));
         throw recoveredValue880;
         }
      }
   }

   public sprnfh(InputStream inputstream) {
      super(inputstream);
      this.spr_u2026_ = null;
   }

   public BigInteger spr_u2587__u2339_/* $VF was: spr▇⌹ */() throws Exception {
      return this.spr_u2326__u2339_/* $VF was: spr⌦⌹ */(false, 2);
   }

   private byte[] spr_u2508__u2339_(int arg0) {
      if (arg0 > this.spr_u201D_) {
         throw new IllegalArgumentException((new StringBuilder()).insert(0, sprgtb.spr_u2156__u201C_("q\u001fr\u000fj\bf\u001e#\u0018z\u000efZb\bq\u001bzZp\u0013y\u001f#")).append(arg0).append(sprfjn.spr_u2156__u201C_("Q1\u00105Q!\u0003#\u00102\u00144Q2\u0019'\u001ff")).append(this.spr_u201D_).toString());
      } else {
         byte[] var10000 = new byte[arg0];
         boolean var10002 = true;
         return var10000;
      }
   }

   public static int[] spr_u2519__uFE3C_() {
      int[] recoveredValue0 = com.spire.presentation.packages.sprnfh.spr_u2020_;
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprco spr_u252C__u2339_(com.spire.presentation.packages.sprvlh arg0) {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue2 = ((java.lang.StringBuilder)(recoveredValue1)).append((java.lang.Object)(arg0));
      java.lang.String recoveredValue3 = ";a\tf\u0014w";
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprgtb.spr_u2156__u201C_((java.lang.String)(recoveredValue3));
      java.lang.StringBuilder recoveredValue5 = ((java.lang.StringBuilder)(recoveredValue2)).append((java.lang.String)(recoveredValue4));
      java.lang.String recoveredValue6 = ((java.lang.StringBuilder)(recoveredValue5)).toString();
      ((com.spire.presentation.packages.sprnfh)(this)).spr_u2554__u232E_((java.lang.String)(recoveredValue6));
      com.spire.presentation.packages.sprenh recoveredValue7 = com.spire.presentation.packages.sprenh.spr_u201D_;
      return (com.spire.presentation.packages.sprco)(recoveredValue7);
   }
}
