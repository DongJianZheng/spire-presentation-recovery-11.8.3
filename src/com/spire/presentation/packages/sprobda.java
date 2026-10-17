package com.spire.presentation.packages;

import java.security.SecureRandom;

public final class sprobda {
   private static final sprmy spr_u201D_ = sprkeda.spr_u2587__u2159_();
   private static final sprmy spr_u2031_ = sprkeda.spr_u2587__u2159_();

   public static sprnld spr_u25D1__u215A_/* $VF was: spr_u25D1__u215A_*/(sprtzd arg0, byte[] arg1, int arg2, int arg3) {
      return spr_u2046__u215B_(arg0.spr_u2539__u2018_(), arg1, arg2, arg3);
   }

   public static sprt spr_u215D__u2159_/* $VF was: spr_u215D__u2159_*/(String arg0, sprt arg1, sprvva arg2) {
      if (arg0 == null) {
         throw new sprkyja("algorithm");
      } else {
         String var3;
         if ((var3 = spr_u21A0__u215A_(arg0)) == null) {
            String[] var7 = new String[3];
            boolean var8 = true;
            var7[0] = sprinq.spr_u2156__u201C_("]\"{!n'h&qn");
            var7[1] = arg0;
            var7[2] = sprmis.spr_u2156__u201C_("H2\u0007(H.\r?\u0007;\u00065\u001b9\fr");
            throw new sprheda(sprraia.spr_u2553__u222B__uFEFF__u2014_(var7));
         } else {
            byte[] var4 = null;

            try {
               if (spr_u254B__u215A_(var3) != -1
                  || sprinq.spr_u2156__u201C_("N\u0007V\u0000X\u000fY\u0002").equals(var3)
                  || sprmis.spr_u2156__u201C_(";\u0017!\f\"\u001d+\u0017").equals(var3)
                  || sprinq.spr_u2156__u201C_("\u001aK\u0001Z\u0007O\u0006").equals(var3)) {
                  var4 = ((sprxue)arg2).spr_u222D__u21C6_();
               } else if (sprmis.spr_u2156__u201C_("\u001f)\u000f<i").equals(var3)) {
                  var4 = sprtfe.spr_u2531__u201C_(arg2).spr_u252A_();
               } else if ("RC2".equals(var3)) {
                  var4 = sprfhe.spr_u2531__u201C_(arg2).spr_u252A_();
               }
            } catch (RuntimeException var6) {
               throw new sprquha(sprinq.spr_u2156__u201C_("_!i\"xnr!hnl<s-y=on]\u001dR`-nl/n/q+h+n="), var6);
            }

            if (var4 != null) {
               return new sprnjd(arg1, var4);
            } else {
               String[] var10002 = new String[3];
               boolean var10004 = true;
               var10002[0] = sprmis.spr_u2156__u201C_(")0\u000f3\u001a5\u001c4\u0005|");
               var10002[1] = arg0;
               var10002[2] = sprinq.spr_u2156__u201C_("< s:<<y-s)r'o+x`");
               throw new sprheda(sprraia.spr_u2553__u222B__uFEFF__u2014_(var10002));
            }
         }
      }
   }

   public static sprt spr_u00AE__u215A_/* $VF was: spr_u00AE__u215A_*/(sprtzd arg0, sprt arg1, sprvva arg2) {
      return spr_u215D__u2159_(arg0.spr_u2539__u2018_(), arg1, arg2);
   }

   public static sprnld spr_u224C__u215B_/* $VF was: spr_u224C__u215B_*/(String arg0, byte[] arg1) {
      return spr_u2046__u215B_(arg0, arg1, 0, arg1.length);
   }

   public static spra spr_u21C7__u215B_/* $VF was: spr_u21C7__u215B_*/(sprtzd arg0, SecureRandom arg1) {
      return spr_u2509__u215A_(arg0.spr_u2539__u2018_(), arg1);
   }

   private static void spr_u2031__u215A_(int value, String... names) {
      for (String name : names) {
         spr_u2031_.spr_u2545__u00AC_(name, spresca.spr_u2243__u2158_(Integer.valueOf(value)));
      }
   }

   private static void spr_u2553__u215A_(String canonicalName, Object... aliases) {
      spr_u201D_.spr_u257A__u00AC_(canonicalName, canonicalName);
      for (Object alias : aliases) {
         spr_u201D_.spr_u257A__u00AC_(alias.toString(), canonicalName);
      }
   }

   private static byte[] spr_u25A6__u215A_(SecureRandom random, int length) {
      byte[] bytes = new byte[length];
      random.nextBytes(bytes);
      return bytes;
   }

   private static int spr_u254B__u215A_(String name) {
      if (!spr_u2031_.spr_u2444__u00A9_(name)) {
         return -1;
      }
      return (Integer)spresca.spr_u2517__u2158_(spr_u2031_.spr_u2447__u00A9_(name), Integer.TYPE);
   }

   private static sprxue spr_u2534__u215A_(SecureRandom random, int length) {
      return new sprlqe(spr_u25A6__u215A_(random, length));
   }

   private static byte[] spr_u257D__u215A_(byte[] source, int offset, int length) {
      byte[] bytes = new byte[length];
      System.arraycopy(source, offset, bytes, 0, length);
      return bytes;
   }

   static {
      String var10000 = sprmis.spr_u2156__u201C_("\u001d-\u000f");
      Object[] var10001 = new Object[1];
      boolean var10003 = true;
      var10001[0] = sprinq.spr_u2156__u201C_("\u000fY\u001dK\u001c]\u001e");
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprmis.spr_u2156__u201C_(")\u0019;mZd");
      var10001 = new Object[6];
      var10003 = true;
      var10001[0] = "2.16.840.1.101.3.4.2";
      var10001[1] = sprdg.spr_u224C_;
      var10001[2] = sprdg.spr_u203C_;
      var10001[3] = sprdg.spr_u2020_;
      var10001[4] = sprdg.spr_u203B_;
      var10001[5] = sprdg.spr_u224B_;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprinq.spr_u2156__u201C_("]\u000bO\u007f%|");
      var10001 = new Object[6];
      var10003 = true;
      var10001[0] = "2.16.840.1.101.3.4.22";
      var10001[1] = sprdg.spr_u2019_;
      var10001[2] = sprdg.spr_u232D_;
      var10001[3] = sprdg.spr_u2046_;
      var10001[4] = sprdg.spr_u21A0_;
      var10001[5] = sprdg.spr_u201D_;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprmis.spr_u2156__u201C_(")\u0019;n]j");
      var10001 = new Object[6];
      var10003 = true;
      var10001[0] = "2.16.840.1.101.3.4.42";
      var10001[1] = sprdg.spr_u2022_;
      var10001[2] = sprdg.spr_u00A7_;
      var10001[3] = sprdg.spr_uFE3C_;
      var10001[4] = sprdg.spr_u00AE_;
      var10001[5] = sprdg.spr_u2018_;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprinq.spr_u2156__u201C_("^\u0002S\u0019Z\u0007O\u0006");
      var10001 = new Object[1];
      var10003 = true;
      var10001[0] = sprmis.spr_u2156__u201C_("Yr[r^rYr\\rYr[lZeFmFn");
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprinq.spr_u2156__u201C_("_\u000fQ\u000bP\u0002U\u000f");
      var10001 = new Object[1];
      var10003 = true;
      var10001[0] = sprmis.spr_u2156__u201C_("+\u001d%\u0019$\u0010!\u001d?\u000e)\f");
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprinq.spr_u2156__u201C_("\r]\u0003Y\u0002P\u0007]\u007f.v");
      var10001 = new Object[2];
      var10003 = true;
      var10001[0] = sprae.spr_u201D_;
      var10001[1] = sprae.spr_u2031_;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprmis.spr_u2156__u201C_("\u001f)\u0011-\u0010$\u0015)mQn");
      var10001 = new Object[2];
      var10003 = true;
      var10001[0] = sprae.spr_u2026_;
      var10001[1] = sprae.spr_u2020_;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprinq.spr_u2156__u201C_("\r]\u0003Y\u0002P\u0007]|)x");
      var10001 = new Object[2];
      var10003 = true;
      var10001[0] = sprae.spr_u203C_;
      var10001[1] = sprae.spr_u2018_;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprmis.spr_u2156__u201C_("\u001f)\u000f<i");
      var10001 = new Object[1];
      var10003 = true;
      var10001[0] = "1.2.840.113533.7.66.10";
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprinq.spr_u2156__u201C_("\r]\u001dHx");
      var10001 = new Object[0];
      var10003 = true;
      spr_u2553__u215A_(var10000, var10001);
      var10001 = new Object[4];
      var10003 = true;
      var10001[0] = sprdh.spr_u2022_;
      var10001[1] = sprdh.spr_u203C_;
      var10001[2] = sprdh.spr_u201C_;
      var10001[3] = sprdh.spr_u2020_;
      spr_u2553__u215A_("DES", var10001);
      var10000 = sprmis.spr_u2156__u201C_(",\u0019;\u0019,\u0019");
      var10001 = new Object[3];
      var10003 = true;
      var10001[0] = sprinq.spr_u2156__u201C_("X\u000bO\u000bX\u000bK\u001c]\u001e");
      var10001[1] = sprdh.spr_u00AE_;
      var10001[2] = sprm.spr_u2444_;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprmis.spr_u2156__u201C_("\u0018-\u000f-\u0018-o");
      var10001 = new Object[1];
      var10003 = true;
      var10001[0] = sprm.spr_u246B_;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprinq.spr_u2156__u201C_("\tS\u001dH|$\u007f(y");
      var10001 = new Object[3];
      var10003 = true;
      var10001[0] = sprmis.spr_u2156__u201C_("/\u0013;\b");
      var10001[1] = sprinq.spr_u2156__u201C_("[\u0001O\u001a1|$\u007f(y");
      var10001[2] = sprji.spr_u00B6_;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprmis.spr_u2156__u201C_("\u0014+mZd");
      var10001 = new Object[0];
      var10003 = true;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprinq.spr_u2156__u201C_("\u0006_|)x");
      var10001 = new Object[0];
      var10003 = true;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprmis.spr_u2156__u201C_("\u0012'\u0019#\u0019'\u0012");
      var10001 = new Object[0];
      var10003 = true;
      spr_u2553__u215A_(var10000, var10001);
      var10001 = new Object[2];
      var10003 = true;
      var10001[0] = sprm.spr_u2519_;
      var10001[1] = sprm.spr_u2515_;
      spr_u2553__u215A_("RC2", var10001);
      var10000 = sprinq.spr_u2156__u201C_("\u001c_z");
      var10001 = new Object[2];
      var10003 = true;
      var10001[0] = sprmis.spr_u2156__u201C_(")\u000e+h");
      var10001[1] = sprinq.spr_u2156__u201C_("-`.`$z,`-\u007f/{(w2}2z");
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprmis.spr_u2156__u201C_("\u000e+i");
      var10001 = new Object[1];
      var10003 = true;
      var10001[0] = sprinq.spr_u2156__u201C_("N\r)c/|");
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprmis.spr_u2156__u201C_(":\u001f]q^h");
      var10001 = new Object[0];
      var10003 = true;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprinq.spr_u2156__u201C_("\u001c_x");
      var10001 = new Object[0];
      var10003 = true;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprmis.spr_u2156__u201C_(":\u0015\"\u0012,\u001d-\u0010");
      var10001 = new Object[0];
      var10003 = true;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprinq.spr_u2156__u201C_("\u001d]\u0002O\u000f.~");
      var10001 = new Object[0];
      var10003 = true;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprmis.spr_u2156__u201C_(";\u0019-\u0018");
      var10001 = new Object[2];
      var10003 = true;
      var10001[0] = sprdn.spr_u2026_;
      var10001[1] = sprdn.spr_u2020_;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprinq.spr_u2156__u201C_("\u001dY\u001cL\u000bR\u001a");
      var10001 = new Object[0];
      var10003 = true;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprmis.spr_u2156__u201C_(";\u0017!\f\"\u001d+\u0017");
      var10001 = new Object[0];
      var10003 = true;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprinq.spr_u2156__u201C_("\u001aY\u000f");
      var10001 = new Object[0];
      var10003 = true;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprmis.spr_u2156__u201C_("\b?\u0013.\u0015;\u0014");
      var10001 = new Object[0];
      var10003 = true;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprinq.spr_u2156__u201C_("J\u0003L\r");
      var10001 = new Object[0];
      var10003 = true;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprmis.spr_u2156__u201C_("\n%\f+q#\u000f)o");
      var10001 = new Object[0];
      var10003 = true;
      spr_u2553__u215A_(var10000, var10001);
      var10000 = sprinq.spr_u2156__u201C_("D\u001aY\u000f");
      var10001 = new Object[0];
      var10003 = true;
      spr_u2553__u215A_(var10000, var10001);
      String[] var62 = new String[4];
      var10003 = true;
      var62[0] = sprmis.spr_u2156__u201C_("*\u0010'\u000b.\u0015;\u0014");
      var62[1] = "DES";
      var62[2] = sprinq.spr_u2156__u201C_("X\u000bO\u000bX\u000b");
      var62[3] = sprmis.spr_u2156__u201C_("\u0018-\u000f-\u0018-o");
      spr_u2031__u215A_(8, var62);
      String[] var63 = new String[10];
      var10003 = true;
      var63[0] = sprinq.spr_u2156__u201C_("\u000fY\u001d");
      var63[1] = sprmis.spr_u2156__u201C_(")\u0019;mZd");
      var63[2] = sprinq.spr_u2156__u201C_("]\u000bO\u007f%|");
      var63[3] = sprmis.spr_u2156__u201C_(")\u0019;n]j");
      var63[4] = sprinq.spr_u2156__u201C_("_\u000fQ\u000bP\u0002U\u000f");
      var63[5] = sprmis.spr_u2156__u201C_("\u001f)\u0011-\u0010$\u0015)mZd");
      var63[6] = sprinq.spr_u2156__u201C_("\r]\u0003Y\u0002P\u0007]\u007f%|");
      var63[7] = sprmis.spr_u2156__u201C_("\u001f)\u0011-\u0010$\u0015)n]j");
      var63[8] = sprinq.spr_u2156__u201C_("\u0000S\u000bW\u000bS\u0000");
      var63[9] = sprmis.spr_u2156__u201C_(";\u0019-\u0018");
      spr_u2031__u215A_(16, var63);
   }

   public static sprnld spr_u2535__u215A_/* $VF was: spr_u2535__u215A_*/(sprtzd arg0, byte[] arg1) {
      return spr_u2046__u215B_(arg0.spr_u2539__u2018_(), arg1, 0, arg1.length);
   }

   public static String spr_u21A0__u215A_/* $VF was: spr_u21A0__u215A_*/(String arg0) {
      return (String)spr_u201D_.spr_u2447__u00A9_(sprraia.spr_u2019__u222B__uFEFF__u2014_(arg0, sprvfja.spr_u2042__u2243__uFEFF__u2014_()));
   }

   public static sprnld spr_u2046__u215B_/* $VF was: spr_u2046__u215B_*/(String arg0, byte[] arg1, int arg2, int arg3) {
      if (arg0 == null) {
         throw new sprkyja("algorithm");
      } else {
         String var4;
         if ((var4 = spr_u21A0__u215A_(arg0)) == null) {
            String[] var10002 = new String[3];
            boolean var10004 = true;
            var10002[0] = sprinq.spr_u2156__u201C_("]\"{!n'h&qn");
            var10002[1] = arg0;
            var10002[2] = sprmis.spr_u2156__u201C_("H2\u0007(H.\r?\u0007;\u00065\u001b9\fr");
            throw new sprheda(sprraia.spr_u2553__u222B__uFEFF__u2014_(var10002));
         } else if ("DES".equals(var4)) {
            return new sprtdd(spr_u257D__u215A_(arg1, arg2, arg3));
         } else {
            return (sprnld)(!sprinq.spr_u2156__u201C_("X\u000bO\u000bX\u000b").equals(var4) && !sprmis.spr_u2156__u201C_("\u0018-\u000f-\u0018-o").equals(var4)
               ? new sprnld(arg1, arg2, arg3)
               : new sprlhd(spr_u257D__u215A_(arg1, arg2, arg3)));
         }
      }
   }

   public static spra spr_u2509__u215A_/* $VF was: spr_u2509__u215A_*/(String arg0, SecureRandom arg1) {
      if (arg0 == null) {
         throw new sprkyja("algorithm");
      } else {
         String var2;
         if ((var2 = spr_u21A0__u215A_(arg0)) == null) {
            String[] var4 = new String[3];
            boolean var5 = true;
            var4[0] = sprinq.spr_u2156__u201C_("]\"{!n'h&qn");
            var4[1] = arg0;
            var4[2] = sprmis.spr_u2156__u201C_("H2\u0007(H.\r?\u0007;\u00065\u001b9\fr");
            throw new sprheda(sprraia.spr_u2553__u222B__uFEFF__u2014_(var4));
         } else {
            int var3;
            if ((var3 = spr_u254B__u215A_(var2)) != -1) {
               return spr_u2534__u215A_(arg1, var3);
            } else if (sprinq.spr_u2156__u201C_("\r]\u001dH{").equals(var2)) {
               return new sprtfe(spr_u25A6__u215A_(arg1, 8), 128);
            } else if ("RC2".equals(var2)) {
               return new sprfhe(spr_u25A6__u215A_(arg1, 8));
            } else {
               String[] var10002 = new String[3];
               boolean var10004 = true;
               var10002[0] = sprmis.spr_u2156__u201C_(")0\u000f3\u001a5\u001c4\u0005|");
               var10002[1] = arg0;
               var10002[2] = sprinq.spr_u2156__u201C_("< s:<<y-s)r'o+x`");
               throw new sprheda(sprraia.spr_u2553__u222B__uFEFF__u2014_(var10002));
            }
         }
      }
   }
}
