package com.spire.presentation.packages;

import java.security.GeneralSecurityException;

import java.io.IOException;
import java.io.InputStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

public class sprbah extends InputStream {
   private final InputStream spr_u2021_;
   private boolean spr_u2022_;
   private final int spr_u00AE_;
   private int spr_u00A9_;
   private long spr_u2019_;
   private final SecretKey spr_u00B6_;
   private long spr_u201C_ = 0L;
   private final byte[] spr_u2018_;
   private final byte[] spr_u2020_;
   private final Cipher spr_u2026_;
   private byte[] spr_u203C_;
   private final int spr_u201D_;
   private final byte[] spr_u2031_;

   @Override
   public int read(byte[] abyte, int i, int j) throws IOException {
      if (this.spr_u203C_ != null && this.spr_u00A9_ == this.spr_u203C_.length) {
         this.spr_u203C_ = this.spr_u2587__u2326_/* $VF was: spr▇⌦ */();
         this.spr_u00A9_ = 0;
      }

      if (this.spr_u203C_ == null) {
         return -1;
      }

      int k = Math.min(j, this.available());
      System.arraycopy(this.spr_u203C_, this.spr_u00A9_, abyte, i, k);
      this.spr_u00A9_ += k;
      return k;
   }

   @Override
   public int read() throws IOException {
      if (this.spr_u203C_ != null && this.spr_u00A9_ == this.spr_u203C_.length) {
         this.spr_u203C_ = this.spr_u2587__u2326_/* $VF was: spr▇⌦ */();
         this.spr_u00A9_ = 0;
      }

      return this.spr_u203C_ == null ? -1 : this.spr_u203C_[this.spr_u00A9_++] & 0xFF;
   }

   @Override
   public int available() throws IOException {
      if (this.spr_u203C_ != null && this.spr_u00A9_ == this.spr_u203C_.length) {
         this.spr_u203C_ = this.spr_u2587__u2326_/* $VF was: spr▇⌦ */();
         this.spr_u00A9_ = 0;
      }

      return this.spr_u203C_ == null ? -1 : this.spr_u203C_.length - this.spr_u00A9_;
   }

   public sprbah(boolean i, InputStream inputstream, Cipher cipher, SecretKey secretkey, byte[] abyte, int j, int k, int l, byte[] abyte1) throws IOException {
      this.spr_u2019_ = 0L;
      this.spr_u2022_ = (boolean)i;
      this.spr_u2021_ = inputstream;
      this.spr_u2018_ = abyte;
      this.spr_u201D_ = (int)sprvah.spr_u00AE__u232B_/* $VF was: spr®⌫ */(l);
      this.spr_u00AE_ = sprsgm.spr_u258E__u2500_/* $VF was: spr▎─ */(k);
      byte[] abyte2 = new byte[this.spr_u201D_ + this.spr_u00AE_ + this.spr_u00AE_];
      boolean flag = true;
      this.spr_u2020_ = abyte2;
      this.spr_u2026_ = cipher;
      this.spr_u00B6_ = secretkey;
      this.spr_u2031_ = abyte1;
      sprkqe.spr_u2542__u201D_/* $VF was: spr╂” */(inputstream, this.spr_u2020_, 0, this.spr_u00AE_ + this.spr_u00AE_);
      this.spr_u203C_ = this.spr_u2587__u2326_/* $VF was: spr▇⌦ */();
      this.spr_u00A9_ = 0;
   }

   @Override
   public long skip(long i) throws IOException {
      if (i <= 0L) {
         return 0L;
      }

      int j = (int)Math.min(i, this.available());
      this.spr_u00A9_ += j;
      return j;
   }

   private byte[] spr_u2587__u2326_() throws java.io.IOException {
      java.io.InputStream recoveredValue0 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2021_;
      byte[] recoveredValue1 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
      int recoveredValue4 = (recoveredValue2 + recoveredValue3);
      int recoveredValue5 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201D_;
      int recoveredValue6 = com.spire.presentation.packages.sprkqe.spr_u2542__u201D_((java.io.InputStream)(recoveredValue0), (byte[])(recoveredValue1), (int)(recoveredValue4), (int)(recoveredValue5));
      int recoveredValue7 = recoveredValue6;
      if (!(recoveredValue6 != 0)) {
         return (byte[])(null);
      }
      boolean recoveredValue8 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2022_;
      if ((recoveredValue8 ? 1 : 0) == 0) {
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
         int recoveredValue10 = recoveredValue9.length;
         byte[] recoveredValue11 = new byte[recoveredValue10];
         byte[] recoveredValue12 = recoveredValue11;
         byte[] recoveredValue13 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
         byte[] recoveredValue14 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
         int recoveredValue15 = recoveredValue14.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue13), (int)(0), (java.lang.Object)(recoveredValue12), (int)(0), (int)(recoveredValue15));
         boolean recoveredValue16 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2022_;
         joinrecoveredValue17: {
   if ((recoveredValue16 ? 1 : 0) == 0) {
            
            break joinrecoveredValue17;
         } else {
            long recoveredValue19 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
            com.spire.presentation.packages.sprvah.spr_u2515__u232B_((byte[])(recoveredValue12), (long)(recoveredValue19));
            
            break joinrecoveredValue17;
         }
         }
         byte[] recoveredValue49;
         tryExitrecoveredValue21: {
   try {
            javax.crypto.Cipher recoveredValue22 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
            javax.crypto.SecretKey recoveredValue23 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00B6_;
            byte[] recoveredValue24 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2018_;
            long recoveredValue25 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
            byte[] recoveredValue26 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue24), (long)(recoveredValue25));
            com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue22), (javax.crypto.SecretKey)(recoveredValue23), (int)(2), (byte[])(recoveredValue26), (int)(128), (byte[])(recoveredValue12));
            javax.crypto.Cipher recoveredValue27 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
            byte[] recoveredValue28 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
            int recoveredValue29 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
            int recoveredValue30 = (recoveredValue7 + recoveredValue29);
            byte[] recoveredValue31 = ((javax.crypto.Cipher)(recoveredValue27)).doFinal((byte[])(recoveredValue28), (int)(0), (int)(recoveredValue30));
            byte[] recoveredValue32 = recoveredValue31;
            recoveredValue49 = (byte[])(recoveredValue32);
            break tryExitrecoveredValue21;
         } catch (java.security.GeneralSecurityException recoveredValue34) {
            java.io.IOException recoveredValue48 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprazo.spr_u2156__u201C_((java.lang.String)(("ElCqP`I{N4PfOwEgS}Ns\u0000wHaN\u007f\u0000"))))))))).append((long)((((com.spire.presentation.packages.sprbah)(this)).spr_u201C_)))))).append((java.lang.String)((": ")))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue34)).getMessage())))))).toString())));
            throw recoveredValue48;
         }
         }
         long recoveredValue50 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2019_;
         int recoveredValue51 = recoveredValue49.length;
         long recoveredValue52 = (long)(recoveredValue51);
         long recoveredValue53 = (recoveredValue50 + recoveredValue52);
         ((com.spire.presentation.packages.sprbah)(this)).spr_u2019_ = recoveredValue53;
         long recoveredValue54 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
         long recoveredValue55 = (recoveredValue54 + 1L);
         ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_ = recoveredValue55;
         byte[] recoveredValue56 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
         int recoveredValue57 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
         int recoveredValue58 = (recoveredValue7 + recoveredValue57);
         byte[] recoveredValue59 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
         int recoveredValue60 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue56), (int)(recoveredValue58), (java.lang.Object)(recoveredValue59), (int)(0), (int)(recoveredValue60));
         int recoveredValue61 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201D_;
         if (!(recoveredValue7 == recoveredValue61)) {
            boolean recoveredValue62 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2022_;
            if ((recoveredValue62 ? 1 : 0) == 0) {
               byte[] recoveredValue63 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
               int recoveredValue64 = recoveredValue63.length;
               int recoveredValue65 = (recoveredValue64 + 8);
               byte[] recoveredValue66 = new byte[recoveredValue65];
               byte[] recoveredValue67 = recoveredValue66;
               byte[] recoveredValue68 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
               byte[] recoveredValue69 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
               int recoveredValue70 = recoveredValue69.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue68), (int)(0), (java.lang.Object)(recoveredValue67), (int)(0), (int)(recoveredValue70));
               long recoveredValue71 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2019_;
               byte[] recoveredValue72 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue71));
               byte[] recoveredValue73 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
               int recoveredValue74 = recoveredValue73.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue72), (int)(0), (java.lang.Object)(recoveredValue67), (int)(recoveredValue74), (int)(8));
               try {
                  boolean recoveredValue75 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2022_;
                  if ((recoveredValue75 ? 1 : 0) == 0) {
                     javax.crypto.Cipher recoveredValue76 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     javax.crypto.SecretKey recoveredValue77 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00B6_;
                     byte[] recoveredValue78 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2018_;
                     long recoveredValue79 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
                     byte[] recoveredValue80 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue78), (long)(recoveredValue79));
                     com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue76), (javax.crypto.SecretKey)(recoveredValue77), (int)(2), (byte[])(recoveredValue80), (int)(128), (byte[])(recoveredValue67));
                     javax.crypto.Cipher recoveredValue81 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     byte[] recoveredValue82 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
                     int recoveredValue83 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
                     byte[] recoveredValue84 = ((javax.crypto.Cipher)(recoveredValue81)).doFinal((byte[])(recoveredValue82), (int)(0), (int)(recoveredValue83));
                     return (byte[])(recoveredValue49);
                  } else {
                     javax.crypto.Cipher recoveredValue85 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     javax.crypto.SecretKey recoveredValue86 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00B6_;
                     byte[] recoveredValue87 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2018_;
                     long recoveredValue88 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
                     byte[] recoveredValue89 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue87), (long)(recoveredValue88));
                     long recoveredValue90 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2019_;
                     byte[] recoveredValue91 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue90));
                     byte[] recoveredValue92 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue67), (byte[])(recoveredValue91));
                     com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue85), (javax.crypto.SecretKey)(recoveredValue86), (int)(2), (byte[])(recoveredValue89), (int)(128), (byte[])(recoveredValue92));
                     javax.crypto.Cipher recoveredValue93 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     byte[] recoveredValue94 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
                     int recoveredValue95 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
                     byte[] recoveredValue96 = ((javax.crypto.Cipher)(recoveredValue93)).doFinal((byte[])(recoveredValue94), (int)(0), (int)(recoveredValue95));
                     return (byte[])(recoveredValue49);
                  }
               } catch (java.security.GeneralSecurityException recoveredValue97) {
                  java.io.IOException recoveredValue107 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbkn.spr_u2156__u201C_((java.lang.String)(("O\u001bI\u0006Z\u0017C\fDCZ\u0011E\u0000O\u0010Y\nD\u0004\n\u0005C\rK\u000f\n\u0017K\u0004\u0010C"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue97)).getMessage())))))).toString())));
                  throw recoveredValue107;
               }
            } else {
               byte[] recoveredValue108 = new byte[13];
               byte[] recoveredValue109 = recoveredValue108;
               byte[] recoveredValue110 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
               byte[] recoveredValue111 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
               int recoveredValue112 = recoveredValue111.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue110), (int)(0), (java.lang.Object)(recoveredValue109), (int)(0), (int)(recoveredValue112));
               long recoveredValue113 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
               com.spire.presentation.packages.sprvah.spr_u2515__u232B_((byte[])(recoveredValue109), (long)(recoveredValue113));
               try {
                  boolean recoveredValue114 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2022_;
                  if ((recoveredValue114 ? 1 : 0) == 0) {
                     javax.crypto.Cipher recoveredValue115 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     javax.crypto.SecretKey recoveredValue116 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00B6_;
                     byte[] recoveredValue117 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2018_;
                     long recoveredValue118 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
                     byte[] recoveredValue119 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue117), (long)(recoveredValue118));
                     com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue115), (javax.crypto.SecretKey)(recoveredValue116), (int)(2), (byte[])(recoveredValue119), (int)(128), (byte[])(recoveredValue109));
                     javax.crypto.Cipher recoveredValue120 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     byte[] recoveredValue121 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
                     int recoveredValue122 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
                     byte[] recoveredValue123 = ((javax.crypto.Cipher)(recoveredValue120)).doFinal((byte[])(recoveredValue121), (int)(0), (int)(recoveredValue122));
                     return (byte[])(recoveredValue49);
                  } else {
                     javax.crypto.Cipher recoveredValue124 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     javax.crypto.SecretKey recoveredValue125 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00B6_;
                     byte[] recoveredValue126 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2018_;
                     long recoveredValue127 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
                     byte[] recoveredValue128 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue126), (long)(recoveredValue127));
                     long recoveredValue129 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2019_;
                     byte[] recoveredValue130 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue129));
                     byte[] recoveredValue131 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue109), (byte[])(recoveredValue130));
                     com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue124), (javax.crypto.SecretKey)(recoveredValue125), (int)(2), (byte[])(recoveredValue128), (int)(128), (byte[])(recoveredValue131));
                     javax.crypto.Cipher recoveredValue132 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     byte[] recoveredValue133 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
                     int recoveredValue134 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
                     byte[] recoveredValue135 = ((javax.crypto.Cipher)(recoveredValue132)).doFinal((byte[])(recoveredValue133), (int)(0), (int)(recoveredValue134));
                     return (byte[])(recoveredValue49);
                  }
               } catch (java.security.GeneralSecurityException recoveredValue136) {
                  java.io.IOException recoveredValue146 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbkn.spr_u2156__u201C_((java.lang.String)(("O\u001bI\u0006Z\u0017C\fDCZ\u0011E\u0000O\u0010Y\nD\u0004\n\u0005C\rK\u000f\n\u0017K\u0004\u0010C"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue136)).getMessage())))))).toString())));
                  throw recoveredValue146;
               }
            }
         }
         java.io.InputStream recoveredValue147 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2021_;
         byte[] recoveredValue148 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
         int recoveredValue149 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
         int recoveredValue150 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
         int recoveredValue151 = com.spire.presentation.packages.sprkqe.spr_u2542__u201D_((java.io.InputStream)(recoveredValue147), (byte[])(recoveredValue148), (int)(recoveredValue149), (int)(recoveredValue150));
         return (byte[])(recoveredValue49);
      } else {
         byte[] recoveredValue152 = new byte[13];
         byte[] recoveredValue153 = recoveredValue152;
         byte[] recoveredValue154 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
         byte[] recoveredValue155 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
         int recoveredValue156 = recoveredValue155.length;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue154), (int)(0), (java.lang.Object)(recoveredValue153), (int)(0), (int)(recoveredValue156));
         boolean recoveredValue157 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2022_;
         joinrecoveredValue158: {
   if ((recoveredValue157 ? 1 : 0) == 0) {
            
            break joinrecoveredValue158;
         } else {
            long recoveredValue160 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
            com.spire.presentation.packages.sprvah.spr_u2515__u232B_((byte[])(recoveredValue153), (long)(recoveredValue160));
            
            break joinrecoveredValue158;
         }
         }
         byte[] recoveredValue190;
         tryExitrecoveredValue162: {
   try {
            javax.crypto.Cipher recoveredValue163 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
            javax.crypto.SecretKey recoveredValue164 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00B6_;
            byte[] recoveredValue165 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2018_;
            long recoveredValue166 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
            byte[] recoveredValue167 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue165), (long)(recoveredValue166));
            com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue163), (javax.crypto.SecretKey)(recoveredValue164), (int)(2), (byte[])(recoveredValue167), (int)(128), (byte[])(recoveredValue153));
            javax.crypto.Cipher recoveredValue168 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
            byte[] recoveredValue169 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
            int recoveredValue170 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
            int recoveredValue171 = (recoveredValue7 + recoveredValue170);
            byte[] recoveredValue172 = ((javax.crypto.Cipher)(recoveredValue168)).doFinal((byte[])(recoveredValue169), (int)(0), (int)(recoveredValue171));
            byte[] recoveredValue173 = recoveredValue172;
            recoveredValue190 = (byte[])(recoveredValue173);
            break tryExitrecoveredValue162;
         } catch (java.security.GeneralSecurityException recoveredValue175) {
            java.io.IOException recoveredValue189 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprazo.spr_u2156__u201C_((java.lang.String)(("ElCqP`I{N4PfOwEgS}Ns\u0000wHaN\u007f\u0000"))))))))).append((long)((((com.spire.presentation.packages.sprbah)(this)).spr_u201C_)))))).append((java.lang.String)((": ")))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue175)).getMessage())))))).toString())));
            throw recoveredValue189;
         }
         }
         long recoveredValue191 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2019_;
         int recoveredValue192 = recoveredValue190.length;
         long recoveredValue193 = (long)(recoveredValue192);
         long recoveredValue194 = (recoveredValue191 + recoveredValue193);
         ((com.spire.presentation.packages.sprbah)(this)).spr_u2019_ = recoveredValue194;
         long recoveredValue195 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
         long recoveredValue196 = (recoveredValue195 + 1L);
         ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_ = recoveredValue196;
         byte[] recoveredValue197 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
         int recoveredValue198 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
         int recoveredValue199 = (recoveredValue7 + recoveredValue198);
         byte[] recoveredValue200 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
         int recoveredValue201 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue197), (int)(recoveredValue199), (java.lang.Object)(recoveredValue200), (int)(0), (int)(recoveredValue201));
         int recoveredValue202 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201D_;
         if (!(recoveredValue7 == recoveredValue202)) {
            boolean recoveredValue203 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2022_;
            if ((recoveredValue203 ? 1 : 0) == 0) {
               byte[] recoveredValue204 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
               int recoveredValue205 = recoveredValue204.length;
               int recoveredValue206 = (recoveredValue205 + 8);
               byte[] recoveredValue207 = new byte[recoveredValue206];
               byte[] recoveredValue208 = recoveredValue207;
               byte[] recoveredValue209 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
               byte[] recoveredValue210 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
               int recoveredValue211 = recoveredValue210.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue209), (int)(0), (java.lang.Object)(recoveredValue208), (int)(0), (int)(recoveredValue211));
               long recoveredValue212 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2019_;
               byte[] recoveredValue213 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue212));
               byte[] recoveredValue214 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
               int recoveredValue215 = recoveredValue214.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue213), (int)(0), (java.lang.Object)(recoveredValue208), (int)(recoveredValue215), (int)(8));
               try {
                  boolean recoveredValue216 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2022_;
                  if ((recoveredValue216 ? 1 : 0) == 0) {
                     javax.crypto.Cipher recoveredValue217 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     javax.crypto.SecretKey recoveredValue218 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00B6_;
                     byte[] recoveredValue219 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2018_;
                     long recoveredValue220 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
                     byte[] recoveredValue221 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue219), (long)(recoveredValue220));
                     com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue217), (javax.crypto.SecretKey)(recoveredValue218), (int)(2), (byte[])(recoveredValue221), (int)(128), (byte[])(recoveredValue208));
                     javax.crypto.Cipher recoveredValue222 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     byte[] recoveredValue223 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
                     int recoveredValue224 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
                     byte[] recoveredValue225 = ((javax.crypto.Cipher)(recoveredValue222)).doFinal((byte[])(recoveredValue223), (int)(0), (int)(recoveredValue224));
                     return (byte[])(recoveredValue190);
                  } else {
                     javax.crypto.Cipher recoveredValue226 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     javax.crypto.SecretKey recoveredValue227 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00B6_;
                     byte[] recoveredValue228 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2018_;
                     long recoveredValue229 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
                     byte[] recoveredValue230 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue228), (long)(recoveredValue229));
                     long recoveredValue231 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2019_;
                     byte[] recoveredValue232 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue231));
                     byte[] recoveredValue233 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue208), (byte[])(recoveredValue232));
                     com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue226), (javax.crypto.SecretKey)(recoveredValue227), (int)(2), (byte[])(recoveredValue230), (int)(128), (byte[])(recoveredValue233));
                     javax.crypto.Cipher recoveredValue234 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     byte[] recoveredValue235 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
                     int recoveredValue236 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
                     byte[] recoveredValue237 = ((javax.crypto.Cipher)(recoveredValue234)).doFinal((byte[])(recoveredValue235), (int)(0), (int)(recoveredValue236));
                     return (byte[])(recoveredValue190);
                  }
               } catch (java.security.GeneralSecurityException recoveredValue238) {
                  java.io.IOException recoveredValue248 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbkn.spr_u2156__u201C_((java.lang.String)(("O\u001bI\u0006Z\u0017C\fDCZ\u0011E\u0000O\u0010Y\nD\u0004\n\u0005C\rK\u000f\n\u0017K\u0004\u0010C"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue238)).getMessage())))))).toString())));
                  throw recoveredValue248;
               }
            } else {
               byte[] recoveredValue249 = new byte[13];
               byte[] recoveredValue250 = recoveredValue249;
               byte[] recoveredValue251 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
               byte[] recoveredValue252 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2031_;
               int recoveredValue253 = recoveredValue252.length;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue251), (int)(0), (java.lang.Object)(recoveredValue250), (int)(0), (int)(recoveredValue253));
               long recoveredValue254 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
               com.spire.presentation.packages.sprvah.spr_u2515__u232B_((byte[])(recoveredValue250), (long)(recoveredValue254));
               try {
                  boolean recoveredValue255 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2022_;
                  if ((recoveredValue255 ? 1 : 0) == 0) {
                     javax.crypto.Cipher recoveredValue256 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     javax.crypto.SecretKey recoveredValue257 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00B6_;
                     byte[] recoveredValue258 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2018_;
                     long recoveredValue259 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
                     byte[] recoveredValue260 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue258), (long)(recoveredValue259));
                     com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue256), (javax.crypto.SecretKey)(recoveredValue257), (int)(2), (byte[])(recoveredValue260), (int)(128), (byte[])(recoveredValue250));
                     javax.crypto.Cipher recoveredValue261 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     byte[] recoveredValue262 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
                     int recoveredValue263 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
                     byte[] recoveredValue264 = ((javax.crypto.Cipher)(recoveredValue261)).doFinal((byte[])(recoveredValue262), (int)(0), (int)(recoveredValue263));
                     return (byte[])(recoveredValue190);
                  } else {
                     javax.crypto.Cipher recoveredValue265 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     javax.crypto.SecretKey recoveredValue266 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00B6_;
                     byte[] recoveredValue267 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2018_;
                     long recoveredValue268 = ((com.spire.presentation.packages.sprbah)(this)).spr_u201C_;
                     byte[] recoveredValue269 = com.spire.presentation.packages.sprvah.spr_uFE34__u232B_((byte[])(recoveredValue267), (long)(recoveredValue268));
                     long recoveredValue270 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2019_;
                     byte[] recoveredValue271 = com.spire.presentation.packages.sprpxe.spr_u201C__u2021_((long)(recoveredValue270));
                     byte[] recoveredValue272 = com.spire.presentation.packages.sproze.spr_u2339__u2021_((byte[])(recoveredValue250), (byte[])(recoveredValue271));
                     com.spire.presentation.packages.sprjug.spr_u2042__u232B_((javax.crypto.Cipher)(recoveredValue265), (javax.crypto.SecretKey)(recoveredValue266), (int)(2), (byte[])(recoveredValue269), (int)(128), (byte[])(recoveredValue272));
                     javax.crypto.Cipher recoveredValue273 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2026_;
                     byte[] recoveredValue274 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
                     int recoveredValue275 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
                     byte[] recoveredValue276 = ((javax.crypto.Cipher)(recoveredValue273)).doFinal((byte[])(recoveredValue274), (int)(0), (int)(recoveredValue275));
                     return (byte[])(recoveredValue190);
                  }
               } catch (java.security.GeneralSecurityException recoveredValue277) {
                  java.io.IOException recoveredValue287 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbkn.spr_u2156__u201C_((java.lang.String)(("O\u001bI\u0006Z\u0017C\fDCZ\u0011E\u0000O\u0010Y\nD\u0004\n\u0005C\rK\u000f\n\u0017K\u0004\u0010C"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue277)).getMessage())))))).toString())));
                  throw recoveredValue287;
               }
            }
         }
         java.io.InputStream recoveredValue288 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2021_;
         byte[] recoveredValue289 = ((com.spire.presentation.packages.sprbah)(this)).spr_u2020_;
         int recoveredValue290 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
         int recoveredValue291 = ((com.spire.presentation.packages.sprbah)(this)).spr_u00AE_;
         int recoveredValue292 = com.spire.presentation.packages.sprkqe.spr_u2542__u201D_((java.io.InputStream)(recoveredValue288), (byte[])(recoveredValue289), (int)(recoveredValue290), (int)(recoveredValue291));
         return (byte[])(recoveredValue190);
      }
   }
}
