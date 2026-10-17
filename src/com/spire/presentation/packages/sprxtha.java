package com.spire.presentation.packages;

public class sprxtha extends sprorha {
   private byte[] spr_u00A9_;
   private int spr_u2019_;
   private byte[] spr_u00B6_;
   private byte[] spr_u201C_;
   private byte[] spr_u2018_;
   private String spr_u2020_;
   private spryhda spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprxtha(String arg0, byte[] arg1) {
      this.spr_u2154__u222D__uFEFF__u2014_(arg0, arg1, "SHA1", 100);
   }

   public sprxtha(String arg0, byte[] arg1, sprzdia arg2) {
      this.spr_u2154__u222D__uFEFF__u2014_(arg0, arg1, "SHA1", 100);
      if (arg2 != null) {
         throw new sprmmia(
            sprzxda.spr_u250D__u215E_(
               sprhdca.spr_u2156__u201C_(
                  "7O\u0004l\u0015N\u0015Q\u0011H\u0011N\u0007\u001c\u001aS\u0000\u001c\u0007I\u0004L\u001bN\u0000Y\u0010\u001c\u0012S\u0006\u001c$]\u0007O\u0003S\u0006X0Y\u0006U\u0002Y6E\u0000Y\u0007\u0012"
               )
            )
         );
      }
   }

   public void spr_u2444__u215F_/* $VF was: spr_u2444__u215F_*/(String arg0) {
      if (arg0 == null) {
         throw new sprkyja("value");
      } else if (this.spr_u2031_ != 0) {
         throw new sprlcia(
            sprzxda.spr_u250D__u215E_(
               sprrcy.spr_u2156__u201C_("\u0014\u00159S#T4\u001c6\u001a0\u0011w\u0000?\u001d$T'\u00068\u00042\u0006#\rw\u0015#T#\u001c>\u0007w\u0007#\u00150\u0011")
            )
         );
      } else {
         this.spr_u2020_ = arg0;
      }
   }

   @Deprecated
   @Override
   public byte[] spr_u2587__u201D_/* $VF was: spr_u2587__u201D_*/(int arg0) {
      if (arg0 < 1) {
         throw new IndexOutOfBoundsException(sprhdca.spr_u2156__u201C_("\u0017^"));
      } else {
         if (this.spr_u2031_ == 0) {
            this.spr_u2504_();
            this.spr_u2031_ = 1;
         }

         byte[] var10000 = new byte[arg0];
         byte var10002 = 1;
         byte[] var2 = var10000;
         int var3 = 0;
         int var4 = Math.max(1, this.spr_u2019_ - 1);
         if (this.spr_u00B6_ == null) {
            int var13 = 0;
            this.spr_u00B6_ = this.spr_u201C_;

            for (int var5 = 0; var13 < var4 - 1; var13 = var5) {
               var5++;
               this.spr_u00B6_ = this.spr_u2026_.spr_u2518__u215C_(this.spr_u00B6_);
            }
         }

         while (var3 < arg0) {
            Object var8 = null;
            if (this.spr_u203C_ == 0) {
               var10000 = (byte[])(var8 = this.spr_u2026_.spr_u2518__u215C_(this.spr_u00B6_));
            } else {
               if (this.spr_u203C_ >= 1000) {
                  throw new sprlcia(sprzxda.spr_u250D__u215E_(sprrcy.spr_u2156__u201C_("#\u001b8T;\u001b9\u0013")));
               }

               String var6 = sprpkja.spr_u2554__u2444__uFEFF__u2014_(this.spr_u203C_);
               var10000 = new byte[this.spr_u00B6_.length + var6.length()];
               var10002 = 1;
               var8 = var10000;

               int var7;
               for (int var15 = var7 = 0; var15 < var6.length(); var15 = var7) {
                  int var10001 = var7;
                  var10002 = (byte)var6.charAt(var7);
                  var7++;
                  ((Object[])var8)[var10001] = var10002;
               }

               sprkgka.spr_u2594__u2447__uFEFF__u2014_(sprvvja.spr_u2243__u2158_(this.spr_u00B6_), 0, sprvvja.spr_u2243__u2158_(var8), var6.length(), this.spr_u00B6_.length);
               var10000 = (byte[])(var8 = this.spr_u2026_.spr_u2518__u215C_((byte[])var8));
            }

            int var11 = var10000.length - this.spr_u201D_;
            int var12 = Math.min(arg0 - var3, var11);
            sprvvja var20 = sprvvja.spr_u2243__u2158_(var8);
            sprxtha var17 = this;
            sprkgka.spr_u2594__u2447__uFEFF__u2014_(var20, this.spr_u201D_, sprvvja.spr_u2243__u2158_(var2), var3, var12);
            var3 += var12;

            for (this.spr_u201D_ += var12; var17.spr_u201D_ >= ((Object[])var8).length; this.spr_u203C_++) {
               this.spr_u201D_ -= ((Object[])var8).length;
               var17 = this;
            }
         }

         return var2;
      }
   }

   public sprxtha(byte[] arg0, byte[] arg1, String arg2, int arg3) {
      this.spr_u2542__u222D__uFEFF__u2014_(arg0, arg1, arg2, arg3);
   }

   public byte[] spr_u21AE__u222E__uFEFF__u2014_/* $VF was: spr_u21AE__u222E__uFEFF__u2014_*/(String arg0, String arg1, int arg2, byte[] arg3) {
      if (arg2 > 128) {
         throw new sprlcia(
            sprzxda.spr_u250D__u215E_(
               sprhdca.spr_u2156__u201C_(
                  "w\u0011ETo\u001dF\u0011\u001c\u0017]\u001a\u001b\u0000\u001c\u0016YT[\u0006Y\u0015H\u0011NTH\u001c]\u001a\u001cE\u000eL\u001c\u0016U\u0000O"
               )
            )
         );
      } else {
         throw new sprmmia(
            sprzxda.spr_u250D__u215E_(
               sprrcy.spr_u2156__u201C_(
                  "\u0014\u0007'$6\u00066\u00192\u00002\u0006$T9\u001b#T$\u0001'\u00048\u0006#\u00113T1\u001b%T\u0007\u0015$\u0007 \u001b%\u0010\u0013\u0011%\u001d!\u0011\u0015\r#\u0011$Z"
               )
            )
         );
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr_u2504_*/() {
      this.spr_u201D_ = this.spr_u2031_ = 0;
      this.spr_u203C_ = 0;
      this.spr_u2026_ = spryhda.spr_u252D__u215B_(this.spr_u2020_);
      if (this.spr_u2018_ != null) {
         this.spr_u2026_.spr_u2555__u2019_(this.spr_u00A9_, 0, this.spr_u00A9_.length, this.spr_u00A9_, 0);
         this.spr_u2026_.spr_u222D__u2019_(this.spr_u2018_, 0, this.spr_u2018_.length);
         this.spr_u201C_ = this.spr_u2026_.spr_u322B__u20E1__uFE34_();
      } else {
         this.spr_u201C_ = this.spr_u2026_.spr_u2518__u215C_(this.spr_u00A9_);
      }
   }

   public sprxtha(byte[] arg0, byte[] arg1, String arg2, int arg3, sprzdia arg4) {
      this.spr_u2542__u222D__uFEFF__u2014_(arg0, arg1, arg2, arg3);
      if (arg4 != null) {
         throw new sprmmia(
            sprzxda.spr_u250D__u215E_(
               sprhdca.spr_u2156__u201C_(
                  "7O\u0004l\u0015N\u0015Q\u0011H\u0011N\u0007\u001c\u001aS\u0000\u001c\u0007I\u0004L\u001bN\u0000Y\u0010\u001c\u0012S\u0006\u001c$]\u0007O\u0003S\u0006X0Y\u0006U\u0002Y6E\u0000Y\u0007\u0012"
               )
            )
         );
      }
   }

   public sprxtha(byte[] arg0, byte[] arg1) {
      this.spr_u2542__u222D__uFEFF__u2014_(arg0, arg1, "SHA1", 100);
   }

   public sprxtha(String arg0, byte[] arg1, String arg2, int arg3, sprzdia arg4) {
      this.spr_u2154__u222D__uFEFF__u2014_(arg0, arg1, arg2, arg3);
      if (arg4 != null) {
         throw new sprmmia(
            sprzxda.spr_u250D__u215E_(
               sprrcy.spr_u2156__u201C_(
                  "\u0014\u0007'$6\u00066\u00192\u00002\u0006$T9\u001b#T$\u0001'\u00048\u0006#\u00113T1\u001b%T\u0007\u0015$\u0007 \u001b%\u0010\u0013\u0011%\u001d!\u0011\u0015\r#\u0011$Z"
               )
            )
         );
      }
   }

   public sprxtha(byte[] arg0, byte[] arg1, sprzdia arg2) {
      this.spr_u2542__u222D__uFEFF__u2014_(arg0, arg1, "SHA1", 100);
      if (arg2 != null) {
         throw new sprmmia(
            sprzxda.spr_u250D__u215E_(
               sprhdca.spr_u2156__u201C_(
                  "7O\u0004l\u0015N\u0015Q\u0011H\u0011N\u0007\u001c\u001aS\u0000\u001c\u0007I\u0004L\u001bN\u0000Y\u0010\u001c\u0012S\u0006\u001c$]\u0007O\u0003S\u0006X0Y\u0006U\u0002Y6E\u0000Y\u0007\u0012"
               )
            )
         );
      }
   }

   public String spr_u258A__u215C_/* $VF was: spr_u258A__u215C_*/() {
      return this.spr_u2020_;
   }

   public byte[] spr_u2501__u2031_/* $VF was: spr_u2501__u2031_*/() {
      return this.spr_u2018_ == null ? null : (byte[])this.spr_u2018_.clone();
   }

   public int spr_u25A7__u2030_/* $VF was: spr_u25A7__u2030_*/() {
      return this.spr_u2019_;
   }

   public void spr_u25A0__u2328_/* $VF was: spr_u25A0__u2328_*/(byte[] arg0) {
      if (this.spr_u2031_ != 0) {
         throw new sprlcia(
            sprzxda.spr_u250D__u215E_(
               sprhdca.spr_u2156__u201C_(
                  "7]\u001a\u001b\u0000\u001c\u0017T\u0015R\u0013YTH\u001cU\u0007\u001c\u0004N\u001bL\u0011N\u0000ET]\u0000\u001c\u0000T\u001dOTO\u0000]\u0013Y"
               )
            )
         );
      } else if (arg0 != null) {
         this.spr_u2018_ = (byte[])arg0.clone();
      } else {
         this.spr_u2018_ = null;
      }
   }

   public void spr_u2517__u2042_/* $VF was: spr_u2517__u2042_*/(int arg0) {
      if (arg0 < 1) {
         throw new sprawja(sprrcy.spr_u2156__u201C_("JwD"), sprhdca.spr_u2156__u201C_("=H\u0011N\u0015H\u001dS\u001a\u007f\u001bI\u001aH"));
      } else if (this.spr_u2031_ != 0) {
         throw new sprlcia(
            sprzxda.spr_u250D__u215E_(
               sprrcy.spr_u2156__u201C_("\u0014\u00159S#T4\u001c6\u001a0\u0011w\u0000?\u001d$T'\u00068\u00042\u0006#\rw\u0015#T#\u001c>\u0007w\u0007#\u00150\u0011")
            )
         );
      } else {
         this.spr_u2019_ = arg0;
      }
   }

   public sprxtha(String arg0, byte[] arg1, String arg2, int arg3) {
      this.spr_u2154__u222D__uFEFF__u2014_(arg0, arg1, arg2, arg3);
   }

   private void spr_u2542__u222D__uFEFF__u2014_(byte[] arg0, byte[] arg1, java.lang.String arg2, int arg3) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue2 = new com.spire.presentation.packages.sprkyja((java.lang.String)(("password")));
         throw recoveredValue2;
      }
      java.lang.Object recoveredValue3 = ((byte[])(arg0)).clone();
      byte[] recoveredValue4 = (byte[])((java.lang.Object)(recoveredValue3));
      byte[] recoveredValue5 = (byte[])((java.lang.Object)(recoveredValue4));
      ((com.spire.presentation.packages.sprxtha)(this)).spr_u00A9_ = recoveredValue5;
      ((com.spire.presentation.packages.sprxtha)(this)).spr_u25A0__u2328_((byte[])(arg1));
      ((com.spire.presentation.packages.sprxtha)(this)).spr_u2444__u215F_((java.lang.String)(arg2));
      ((com.spire.presentation.packages.sprxtha)(this)).spr_u2517__u2042_((int)(arg3));
      ((com.spire.presentation.packages.sprxtha)(this)).spr_u2031_ = 0;
      return;
   }

   private void spr_u2154__u222D__uFEFF__u2014_(java.lang.String arg0, byte[] arg1, java.lang.String arg2, int arg3) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprrcy.spr_u2156__u201C_((java.lang.String)(("\u0007#\u0006\u0007\u0015$\u0007 \u001b%\u0010"))))));
         throw recoveredValue3;
      }
      com.spire.presentation.packages.sprszca recoveredValue4 = com.spire.presentation.packages.sprszca.spr_u2517__u2536_();
      byte[] recoveredValue5 = ((com.spire.presentation.packages.sprszca)(recoveredValue4)).spr_u2557__u2513_((java.lang.String)(arg0));
      byte[] recoveredValue6 = recoveredValue5;
      this.spr_u2542__u222D__uFEFF__u2014_((byte[])(recoveredValue6), (byte[])(arg1), (java.lang.String)(arg2), (int)(arg3));
      int recoveredValue7 = recoveredValue6.length;
      com.spire.presentation.packages.sprjgga.spr_u252E__u2242_((byte[])(recoveredValue6), (int)(0), (int)(recoveredValue7));
      return;
   }
}
