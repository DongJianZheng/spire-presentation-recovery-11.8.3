package com.spire.presentation.packages;


import com.spire.presentation.packages.sprklk;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprpf;
import com.spire.presentation.packages.sprrica;
import com.spire.presentation.packages.sprxm;
import com.spire.presentation.packages.sprzcm;
import java.io.IOException;
import java.io.OutputStream;

public class sprjah extends OutputStream implements sprxm, sprpf {
   private static final int spr_u00A9_ = 16;
   public OutputStream spr_u2019_;
   private boolean spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private byte[] spr_u2031_;

   public sprjah(OutputStream outputstream, boolean i) {
      this.spr_u2019_ = outputstream;
      this.spr_u00B6_ = !i;
   }

   public static sprjah spr_u252B__u232C_/* $VF was: spr┫⌬ */(OutputStream outputstream) {
      return outputstream instanceof sprjah ? (sprjah)outputstream : new sprjah(outputstream);
   }

   @Override
   public void flush() throws IOException {
      this.spr_u2019_.flush();
   }

   public sprjah(OutputStream outputstream, int i) throws IOException {
      this.spr_u2019_ = outputstream;
      this.spr_u2543__u232B_/* $VF was: spr╃⌫ */(i, true, true, 0L);
   }

   public void spr_u2154__u232B_/* $VF was: spr⅔⌫ */(sprklk sprklk) throws IOException {
      sprklk.spr_u2504__u2013_/* $VF was: spr┄– */(this);
   }

   public sprjah(OutputStream outputstream) {
      this(outputstream, false);
   }

   public sprjah(OutputStream outputstream, int i, long j, boolean k) throws IOException {
      this.spr_u2019_ = outputstream;
      if (j > 4294967295L) {
         this.spr_u2543__u232B_/* $VF was: spr╃⌫ */(i, false, true, 0L);
         this.spr_u2018_ = 65536;
         byte[] abyte = new byte[this.spr_u2018_];
         boolean flag = true;
         this.spr_u2031_ = abyte;
         this.spr_u201C_ = 16;
         this.spr_u2020_ = 0;
      } else {
         this.spr_u2543__u232B_/* $VF was: spr╃⌫ */(i, (boolean)k, false, j);
      }
   }

   public sprjah(OutputStream outputstream, int i, long j) throws IOException {
      this.spr_u2019_ = outputstream;
      this.spr_u2543__u232B_/* $VF was: spr╃⌫ */(i, false, false, j);
   }

   public void spr_u2547__uFE34_/* $VF was: spr╇︴ */() throws IOException {
      if (this.spr_u2031_ != null) {
         this.spr_u258E__u232C_/* $VF was: spr▎⌬ */(true);
         sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2031_, (byte)0);
         this.spr_u2031_ = null;
      }
   }

   public void spr_u253B__u232C_/* $VF was: spr┻⌬ */(int i, byte[] abyte, boolean j) throws IOException {
      this.spr_u2543__u232B_/* $VF was: spr╃⌫ */(i, (boolean)j, false, abyte.length);
      this.write(abyte);
   }

   public void spr_u2515__u232C_/* $VF was: spr┕⌬ */(int i, byte[] abyte) throws IOException {
      this.spr_u2543__u232B_/* $VF was: spr╃⌫ */(i, this.spr_u00B6_, false, abyte.length);
      this.write(abyte);
   }

   @Override
   public void close() throws IOException {
      this.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      this.spr_u2019_.flush();
      this.spr_u2019_.close();
   }

   @Override
   public void write(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
      byte[] recoveredValue0 = this.spr_u2031_;
      if (recoveredValue0 == null) {
         java.io.OutputStream recoveredValue1 = this.spr_u2019_;
         ((java.io.OutputStream)(recoveredValue1)).write((byte[])(arg0), (int)(arg1), (int)(arg2));
         return;
      } else {
         this.spr_u2551__u232B_((byte[])(arg0), (int)(arg1), (int)(arg2));
         return;
      }
   }

   @Override
   public void write(int i) throws IOException {
      if (this.spr_u2031_ != null) {
         this.spr_u2550__u232C_/* $VF was: spr═⌬ */((byte)i);
      } else {
         this.spr_u2019_.write(i);
      }
   }

   public sprjah(OutputStream outputstream, int i, byte[] abyte) throws IOException {
      this.spr_u2019_ = outputstream;
      this.spr_u2543__u232B_/* $VF was: spr╃⌫ */(i, false, true, 0L);
      this.spr_u2031_ = abyte;
      int j;
      int k = j = this.spr_u2031_.length;

      for (this.spr_u201C_ = 0; k != 1; this.spr_u201C_++) {
         k = j >>>= 1;
      }

      if (this.spr_u201C_ > 30) {
         throw new IOException(sprrica.spr_u2156__u201C_/* $VF was: spr⅖“ */("`(D;G/\u0002>C3L2V}@8\u0002:P8C)G/\u0002)J<L}\u0010\u0003\u0011m\u00024L}N8L:V5\f"));
      }

      this.spr_u2018_ = 1 << this.spr_u201C_;
      this.spr_u2020_ = 0;
   }

   public void spr_u2595__u232B_/* $VF was: spr▕⌫ */(sprzcm sprzcm) throws IOException {
      sprzcm.spr_u2504__u2013_/* $VF was: spr┄– */(this);
   }

   private void spr_u2543__u232B_(int arg0, boolean arg1, boolean arg2, long arg3) throws IOException {
      int var6 = 128;
      if (this.spr_u2031_ != null) {
         this.spr_u258E__u232C_(true);
         this.spr_u2031_ = null;
      }

      if (arg0 <= 15 && arg1) {
         var6 |= arg0 << 2;
         if (arg2) {
            this.write(var6 | 3);
         } else if (arg3 <= 255L) {
            this.write(var6);
            this.write((byte)((int)arg3));
         } else if (arg3 <= 65535L) {
            this.write(var6 | 1);
            this.write((byte)((int)(arg3 >> 8)));
            this.write((byte)((int)arg3));
         } else {
            this.write(var6 | 2);
            this.write((byte)((int)(arg3 >> 24)));
            this.write((byte)((int)(arg3 >> 16)));
            this.write((byte)((int)(arg3 >> 8)));
            this.write((byte)((int)arg3));
         }
      } else {
         var6 |= 64 | arg0;
         this.write(var6);
         if (arg2) {
            this.spr_u2020_ = 0;
         } else {
            this.spr_u2506__u232C_(arg3);
         }
      }
   }

   private void spr_u258E__u232C_(boolean arg0) throws IOException {
      sprjah var10000;
      if (arg0) {
         var10000 = this;
         this.spr_u2506__u232C_((long)this.spr_u2020_);
         this.spr_u2019_.write(this.spr_u2031_, 0, this.spr_u2020_);
      } else {
         var10000 = this;
         this.spr_u2019_.write(224 | this.spr_u201C_);
         this.spr_u2019_.write(this.spr_u2031_, 0, this.spr_u2018_);
      }

      var10000.spr_u2020_ = 0;
   }

   private /* synthetic */ void spr_u2506__u232C_(long arg0) throws IOException {
        if (arg0 < 192L) {
            this.spr_u2019_.write((byte)arg0);
            return;
        }
        if (arg0 <= 8383L) {
            sprjah sprjah2 = this;
            sprjah2.spr_u2019_.write((byte)(((arg0 -= 192L) >> 8 & 0xFFL) + 192L));
            sprjah2.spr_u2019_.write((byte)arg0);
            return;
        }
        sprjah sprjah3 = this;
        sprjah3.spr_u2019_.write(255);
        sprjah3.spr_u2019_.write((byte)(arg0 >> 24));
        sprjah3.spr_u2019_.write((byte)(arg0 >> 16));
        sprjah3.spr_u2019_.write((byte)(arg0 >> 8));
        sprjah3.spr_u2019_.write((byte)arg0);
    }

   private void spr_u2550__u232C_(byte arg0) throws java.io.IOException {
      int recoveredValue0 = this.spr_u2020_;
      int recoveredValue1 = this.spr_u2018_;
      if (recoveredValue0 != recoveredValue1) {
         byte[] recoveredValue2 = this.spr_u2031_;
         int recoveredValue3 = this.spr_u2020_;
         int recoveredValue4 = (recoveredValue3 + 1);
         this.spr_u2020_ = recoveredValue4;
         recoveredValue2[recoveredValue3] = arg0;
         return;
      } else {
         this.spr_u258E__u232C_((boolean)(((0 & 1) != 0)));
         byte[] recoveredValue5 = this.spr_u2031_;
         int recoveredValue6 = this.spr_u2020_;
         int recoveredValue7 = (recoveredValue6 + 1);
         this.spr_u2020_ = recoveredValue7;
         recoveredValue5[recoveredValue6] = arg0;
         return;
      }
   }

   private void spr_u2551__u232B_(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
      int recoveredValue0 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
      if (recoveredValue0 != recoveredValue1) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
         int recoveredValue4 = (recoveredValue2 - recoveredValue3);
         if (arg2 > recoveredValue4) {
            byte[] recoveredValue5 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2031_;
            int recoveredValue6 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
            int recoveredValue7 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
            int recoveredValue8 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
            int recoveredValue9 = (recoveredValue7 - recoveredValue8);
            java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue5), (int)(recoveredValue6), (int)(recoveredValue9));
            int recoveredValue10 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
            int recoveredValue11 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
            int recoveredValue12 = (recoveredValue10 - recoveredValue11);
            int recoveredValue13 = (arg1 + recoveredValue12);
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
            int recoveredValue16 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
            int recoveredValue17 = (recoveredValue15 - recoveredValue16);
            int recoveredValue18 = (arg2 - recoveredValue17);
            int recoveredValue19 = recoveredValue18;
            this.spr_u258E__u232C_((boolean)(((0 & 1) != 0)));
            int recoveredValue20 = (int)(recoveredValue14);
            int recoveredValue21 = (int)(recoveredValue19);
            int recoveredValue22 = (int)(recoveredValue18);
            looprecoveredValue23: while (true) {
               int recoveredValue24 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
               if (recoveredValue22 <= recoveredValue24) {
                  byte[] recoveredValue25 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2031_;
                  java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue20), (java.lang.Object)(recoveredValue25), (int)(0), (int)(recoveredValue21));
                  int recoveredValue26 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
                  int recoveredValue27 = (recoveredValue26 + recoveredValue21);
                  ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_ = recoveredValue27;
                  return;
               } else {
                  byte[] recoveredValue28 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2031_;
                  int recoveredValue29 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
                  java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue20), (java.lang.Object)(recoveredValue28), (int)(0), (int)(recoveredValue29));
                  int recoveredValue30 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
                  int recoveredValue31 = (recoveredValue20 + recoveredValue30);
                  int recoveredValue32 = recoveredValue31;
                  int recoveredValue33 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
                  int recoveredValue34 = (recoveredValue21 - recoveredValue33);
                  int recoveredValue35 = recoveredValue34;
                  this.spr_u258E__u232C_((boolean)(((0 & 1) != 0)));
                  int recoveredValue36 = (int)(recoveredValue32);
                  int recoveredValue37 = (int)(recoveredValue35);
                  int recoveredValue38 = (int)(recoveredValue35);
                  recoveredValue20 = recoveredValue36;
                  recoveredValue21 = recoveredValue37;
                  recoveredValue22 = recoveredValue38;
                  continue looprecoveredValue23;
               }
            }
         } else {
            byte[] recoveredValue39 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2031_;
            int recoveredValue40 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
            java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue39), (int)(recoveredValue40), (int)(arg2));
            int recoveredValue41 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
            int recoveredValue42 = (recoveredValue41 + arg2);
            ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_ = recoveredValue42;
            return;
         }
      } else {
         this.spr_u258E__u232C_((boolean)(((0 & 1) != 0)));
         int recoveredValue43 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
         int recoveredValue44 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
         int recoveredValue45 = (recoveredValue43 - recoveredValue44);
         if (arg2 > recoveredValue45) {
            byte[] recoveredValue46 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2031_;
            int recoveredValue47 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
            int recoveredValue48 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
            int recoveredValue49 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
            int recoveredValue50 = (recoveredValue48 - recoveredValue49);
            java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue46), (int)(recoveredValue47), (int)(recoveredValue50));
            int recoveredValue51 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
            int recoveredValue52 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
            int recoveredValue53 = (recoveredValue51 - recoveredValue52);
            int recoveredValue54 = (arg1 + recoveredValue53);
            int recoveredValue55 = recoveredValue54;
            int recoveredValue56 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
            int recoveredValue57 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
            int recoveredValue58 = (recoveredValue56 - recoveredValue57);
            int recoveredValue59 = (arg2 - recoveredValue58);
            int recoveredValue60 = recoveredValue59;
            this.spr_u258E__u232C_((boolean)(((0 & 1) != 0)));
            int recoveredValue61 = (int)(recoveredValue55);
            int recoveredValue62 = (int)(recoveredValue60);
            int recoveredValue63 = (int)(recoveredValue59);
            looprecoveredValue64: while (true) {
               int recoveredValue65 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
               if (recoveredValue63 <= recoveredValue65) {
                  byte[] recoveredValue66 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2031_;
                  java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue61), (java.lang.Object)(recoveredValue66), (int)(0), (int)(recoveredValue62));
                  int recoveredValue67 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
                  int recoveredValue68 = (recoveredValue67 + recoveredValue62);
                  ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_ = recoveredValue68;
                  return;
               } else {
                  byte[] recoveredValue69 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2031_;
                  int recoveredValue70 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
                  java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue61), (java.lang.Object)(recoveredValue69), (int)(0), (int)(recoveredValue70));
                  int recoveredValue71 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
                  int recoveredValue72 = (recoveredValue61 + recoveredValue71);
                  int recoveredValue73 = recoveredValue72;
                  int recoveredValue74 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2018_;
                  int recoveredValue75 = (recoveredValue62 - recoveredValue74);
                  int recoveredValue76 = recoveredValue75;
                  this.spr_u258E__u232C_((boolean)(((0 & 1) != 0)));
                  int recoveredValue77 = (int)(recoveredValue73);
                  int recoveredValue78 = (int)(recoveredValue76);
                  int recoveredValue79 = (int)(recoveredValue76);
                  recoveredValue61 = recoveredValue77;
                  recoveredValue62 = recoveredValue78;
                  recoveredValue63 = recoveredValue79;
                  continue looprecoveredValue64;
               }
            }
         } else {
            byte[] recoveredValue80 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2031_;
            int recoveredValue81 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
            java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue80), (int)(recoveredValue81), (int)(arg2));
            int recoveredValue82 = ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_;
            int recoveredValue83 = (recoveredValue82 + arg2);
            ((com.spire.presentation.packages.sprjah)(this)).spr_u2020_ = recoveredValue83;
            return;
         }
      }
   }
}
