package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Vector;

public class sprotk implements sprwn {
   private boolean spr_u2018_;
   private boolean spr_u2020_;
   private static BigInteger spr_u2026_ = BigInteger.valueOf(1L);
   private static BigInteger spr_u203C_ = BigInteger.valueOf(0L);
   private Vector[] spr_u201D_ = null;
   private sprnhk spr_u2031_;

   public byte[] spr_u2046__uFE3C_/* $VF was: spr⁆︼ */(byte[] abyte, byte[] abyte1) throws sprull {
      if (this.spr_u2018_) {
         if (abyte.length > this.spr_u2502_/* $VF was: spr│ */() || abyte1.length > this.spr_u2502_/* $VF was: spr│ */()) {
            throw new sprull(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("uGXH\\gREP__\u000bCDX\u000b[JELR\u000bQDE\u000bDBZ[[N\u0017JSO^_^DY\u0005="));
         }
      } else if (abyte.length > this.spr_u2507_/* $VF was: spr┇ */() || abyte1.length > this.spr_u2507_/* $VF was: spr┇ */()) {
         throw new sprull(
            spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "!u\fz\bU\u0006w\u0004m\u000b9\u0017v\f9\u000fx\u0011~\u00069\u0005v\u00119\u0010p\u000ei\u000f|Cx\u0007}\nm\nv\r7i"
            )
         );
      }

      BigInteger biginteger = new BigInteger(1, abyte);
      BigInteger biginteger1 = new BigInteger(1, abyte1);
      BigInteger biginteger2 = biginteger.multiply(biginteger1).mod(this.spr_u2031_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */());
      if (this.spr_u2020_) {
         System.out
            .println(
               new StringBuilder()
                  .insert(0, sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("H\u001fF\u0006\u0002\u0017JD\u000buBPbY_RLRY\r\u0005\u0019\u0005\u0019\u0005\u0019\u0005\u0017"))
                  .append(biginteger)
                  .toString()
            );
         System.out
            .println(
               new StringBuilder()
                  .insert(0, spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("zKtQ0Cx\u00109!p\u0004P\rm\u0006~\u0006kY7M7M7M7C"))
                  .append(biginteger1)
                  .toString()
            );
         System.out
            .println(
               new StringBuilder()
                  .insert(
                     0,
                     sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "H\u001fF\u0006\u0002\u001dH\u001fF\u0005\u0002\u0012E\u0017\u0016\u0017H\u001fF\u0006\u0000Z\u0019\u001e\u000eY\u0011\u0017"
                     )
                  )
                  .append(biginteger2)
                  .toString()
            );
      }

      byte[] abyte2 = this.spr_u2031_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().toByteArray();
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte2, (byte)0);
      System.arraycopy(biginteger2.toByteArray(), 0, abyte2, abyte2.length - biginteger2.toByteArray().length, biginteger2.toByteArray().length);
      return abyte2;
   }

   public sprotk() {
      this.spr_u2020_ = false;
   }

   @Override
   public byte[] spr_u250A_/* $VF was: spr┊ */(byte[] abyte, int i, int j) throws sprull {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(
            spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\u0002z\u0000x\u0000q\u0006J\u0017|\u0011wC|\r~\nw\u00069\rv\u00179\nw\nm\nx\u000fp\u0010|\u0007")
         );
      }

      if (j > this.spr_u2507_/* $VF was: spr┇ */() + 1) {
         throw new sprddl(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("^EG^C\u000bCDX\u000b[JELR\u000bQDE\u000byJTHVH_N\u001axCNEE\u0017H^[_NE\u0005="));
      }

      if (!this.spr_u2018_ && j < this.spr_u2507_/* $VF was: spr┇ */()) {
         throw new sprull(
            spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "[\u000fv\u0000r/|\r~\u0017qC}\f|\u00109\rv\u00179\u000ex\u0017z\u000b9\u000ev\u0007l\u000fl\u00109\u0005v\u00119-x\u0000z\u0002z\u000b|NJ\u0017|\u0011wCz\ni\u000b|\u00117i"
            )
         );
      }

      byte[] abyte1;
      if (i == 0 && j == abyte.length) {
         abyte1 = abyte;
      } else {
         byte[] abyte2 = new byte[j];
         boolean flag = true;
         abyte1 = abyte2;
         System.arraycopy(abyte, i, abyte1, 0, j);
      }

      BigInteger biginteger = new BigInteger(1, abyte1);
      if (this.spr_u2020_) {
         System.out
            .println(new StringBuilder().insert(0, sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("^EG^C\u000bVX\u0017i^L~ECNPNE\u0011\u0017")).append(biginteger).toString());
      }

      if (this.spr_u2018_) {
         return this.spr_u251B__uFE3C_/* $VF was: spr┛︼ */(biginteger);
      }

      Vector vector = new Vector();
      sprqlk sprqlk;
      Vector vector1 = (sprqlk = (sprqlk)this.spr_u2031_).spr_u25A7__uFE34_/* $VF was: spr▧︴ */();

      int k;
      for (int j1 = k = 0; j1 < vector1.size(); j1 = k) {
         BigInteger biginteger1 = biginteger.modPow(
            sprqlk.spr_u2518__uFE34_/* $VF was: spr┘︴ */().divide((BigInteger)vector1.elementAt(k)), sprqlk.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()
         );
         Vector vector2 = this.spr_u201D_[k];
         if (this.spr_u201D_[k].size() != ((BigInteger)vector1.elementAt(k)).intValue()) {
            if (this.spr_u2020_) {
               System.out
                  .println(
                     new StringBuilder()
                        .insert(0, spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("3k\nt\u00069\njC"))
                        .append(vector1.elementAt(k))
                        .append(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u0017GXD\\^G\u000bCJUGR\u000b_JD\u000bDBMN\u0017"))
                        .append(vector2.size())
                        .toString()
                  );
            }

            throw new sprull(
               new StringBuilder()
                  .insert(0, spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\\u0011k\fkCp\r9\u000fv\fr\u0016iCX\u0011k\u0002`C\u007f\fkC"))
                  .append(((BigInteger)vector1.elementAt(k)).intValue())
                  .append(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u0017x^QR\u000bZBDFV_TC\u0019\u000brSGNT_RO\u0017jEYVR{BD_\u0017\\^__\u000b[NYLCC\u0017"))
                  .append(((BigInteger)vector1.elementAt(k)).intValue())
                  .append(spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("C{\u0016mC\u007f\fl\r}CX\u0011k\u0002`/p\u0010mCv\u00059\u000f|\r~\u0017qC"))
                  .append(this.spr_u201D_[k].size())
                  .toString()
            );
         }

         int l;
         if ((l = vector2.indexOf(biginteger1)) == -1) {
            if (this.spr_u2020_) {
               System.out
                  .println(
                     new StringBuilder().insert(0, sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("jT_BJ[\u000bGY^FR\u000b^X\u0017")).append(vector1.elementAt(k)).toString()
                  );
               System.out
                  .println(
                     new StringBuilder()
                        .insert(0, spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("'|\u0000k\u001ai\u0017|\u00079\u0015x\u000fl\u00069\njC"))
                        .append(biginteger1)
                        .toString()
                  );
               System.out
                  .println(
                     new StringBuilder()
                        .insert(0, sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("{DX@B[{BD_\u0017MXY\u0017"))
                        .append(vector1.elementAt(k))
                        .append(spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Cn\nm\u000b9\u0010p\u0019|C"))
                        .append(this.spr_u201D_[k].size())
                        .append(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017BD\u0011\u0017"))
                        .toString()
                  );

               int i1;
               for (int k1 = i1 = 0; k1 < this.spr_u201D_[k].size(); k1 = i1) {
                  System.out.println(this.spr_u201D_[k].elementAt(i1++));
               }
            }

            throw new sprull(spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("/v\fr\u0016iC\u007f\u0002p\u000f|\u0007"));
         }

         k++;
         vector.addElement(BigInteger.valueOf(l));
      }

      return spr_u2547__uFE3C_/* $VF was: spr╇︼ */(vector, vector1).toByteArray();
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      return this.spr_u2018_ ? this.spr_u2031_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().toByteArray().length : (this.spr_u2031_.spr_u2326__uFE3B_/* $VF was: spr⌦︻ */() + 7) / 8 - 1;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      this.spr_u2018_ = (boolean)i;
      if (sprbj instanceof sprbgk) {
         sprbj = ((sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
      }

      this.spr_u2031_ = (sprnhk)sprbj;
      if (!this.spr_u2018_) {
         if (this.spr_u2020_) {
            System.out.println(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("tDYXCYBHCBYL\u0017GXD\\^G\u000bvYEJN"));
         }

         sprqlk sprqlk;
         Vector vector = (sprqlk = (sprqlk)this.spr_u2031_).spr_u25A7__uFE34_/* $VF was: spr▧︴ */();
         Vector[] avector = new Vector[vector.size()];
         boolean flag = true;
         this.spr_u201D_ = avector;

         int j;
         for (int j1 = j = 0; j1 < vector.size(); j1 = ++j) {
            BigInteger biginteger;
            int k = (biginteger = (BigInteger)vector.elementAt(j)).intValue();
            this.spr_u201D_[j] = new Vector();
            this.spr_u201D_[j].addElement(spr_u2026_);
            if (this.spr_u2020_) {
               System.out
                  .println(
                     new StringBuilder()
                        .insert(0, spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\fw\u0010m\u0011l\u0000m\nw\u00049\u000fv\fr\u0016iCX\u0011k\u0002`/p\u0010mC\u007f\fkC"))
                        .append(k)
                        .toString()
                  );
            }

            BigInteger biginteger1 = spr_u203C_;

            int l;
            for (int i1 = l = 1; i1 < k; i1 = l) {
               BigInteger biginteger2 = (biginteger1 = biginteger1.add(sprqlk.spr_u2518__uFE34_/* $VF was: spr┘︴ */())).divide(biginteger);
               Vector vector1 = this.spr_u201D_[j];
               BigInteger biginteger3 = sprqlk.spr_u2584__u2020_/* $VF was: spr▄† */();
               l++;
               vector1.addElement(biginteger3.modPow(biginteger2, sprqlk.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()));
            }
         }
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(
         new sprfdl(
            sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("yJTHVH_Nd_RYY"),
            sprrkl.spr_u2446__u246B_/* $VF was: spr⑆⑫ */(this.spr_u2031_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()),
            sprbj,
            sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)
         )
      );
   }

   public byte[] spr_u251B__uFE3C_/* $VF was: spr┛︼ */(BigInteger biginteger) {
      byte[] abyte;
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte = this.spr_u2031_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().toByteArray(), (byte)0);
      byte[] abyte1;
      System.arraycopy(
         abyte1 = this.spr_u2031_.spr_u2584__u2020_/* $VF was: spr▄† */().modPow(biginteger, this.spr_u2031_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()).toByteArray(),
         0,
         abyte,
         abyte.length - abyte1.length,
         abyte1.length
      );
      if (this.spr_u2020_) {
         System.out
            .println(
               new StringBuilder()
                  .insert(0, spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("&w\u0000k\u001ai\u0017|\u00079\u0015x\u000fl\u00069\njY9C"))
                  .append(new BigInteger(abyte))
                  .toString()
            );
      }

      return abyte;
   }

   public byte[] spr_u258F__uFE3C_/* $VF was: spr▏︼ */(byte[] abyte) throws sprull {
      if (this.spr_u2020_) {
         System.out.println();
      }

      if (abyte.length > this.spr_u2507_/* $VF was: spr┇ */()) {
         int i = this.spr_u2507_/* $VF was: spr┇ */();
         int j = this.spr_u2502_/* $VF was: spr│ */();
         if (this.spr_u2020_) {
            System.out
               .println(
                  new StringBuilder()
                     .insert(0, sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("~EG^C\u000bUGXH\\X^QR\u000b^X\r\u000b\u0017"))
                     .append(i)
                     .append(spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0001`\u0017|\u0010"))
                     .toString()
               );
            System.out
               .println(
                  new StringBuilder()
                     .insert(0, sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("x^C[B_\u0017I[DT@DBMN\u0017BD\u0011\u0017"))
                     .append(j)
                     .append(spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0001`\u0017|\u0010"))
                     .toString()
               );
            System.out
               .println(
                  new StringBuilder()
                     .insert(0, sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("sJCJ\u0017CVX\u0017GREP__\u0011\u0019\u0005\u0019\u0005\u0017"))
                     .append(abyte.length)
                     .append(spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0001`\u0017|\u0010"))
                     .toString()
               );
         }

         int k = 0;
         int l = 0;
         byte[] abyte4 = new byte[(abyte.length / i + 1) * j];
         boolean flag = true;
         byte[] abyte1 = abyte4;

         while (k < abyte.length) {
            byte[] abyte2;
            sprotk sprotk;
            if (k + i < abyte.length) {
               sprotk = this;
               abyte2 = this.spr_u250A_/* $VF was: spr┊ */(abyte, k, i);
               k += i;
            } else {
               abyte2 = this.spr_u250A_/* $VF was: spr┊ */(abyte, k, abyte.length - k);
               k += abyte.length - k;
               sprotk = this;
            }

            if (sprotk.spr_u2020_) {
               System.out.println(new StringBuilder().insert(0, sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("YN@\u000bSJCJGDD\u000b^X\u0017")).append(k).toString());
            }

            if (abyte2 == null) {
               if (this.spr_u2020_) {
                  System.out.println(spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\ni\u000b|\u00119\u0011|\u0017l\u0011w\u0006}Cw\u0016u\u000f"));
               }

               throw new sprull(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("H^[_NE\u000bENC^EERO\u0017EBG["));
            }

            System.arraycopy(abyte2, 0, abyte1, l, abyte2.length);
            l += abyte2.length;
         }

         abyte4 = new byte[l];
         flag = true;
         byte[] abyte3 = abyte4;
         System.arraycopy(abyte1, 0, abyte3, 0, l);
         if (this.spr_u2020_) {
            System.out
               .println(
                  new StringBuilder()
                     .insert(0, spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0006m\u0016k\rp\r~C"))
                     .append(abyte3.length)
                     .append(sprpgm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bURCND"))
                     .toString()
               );
         }

         return abyte3;
      } else {
         if (this.spr_u2020_) {
            System.out
               .println(
                  spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "}\u0002m\u00029\u0010p\u0019|Cp\u00109\u000f|\u0010jCm\u000b|\r9\nw\u0013l\u00179\u0001u\fz\b9\u0010p\u0019|O9\u0013k\fz\u0006j\u0010p\r~C}\nk\u0006z\u0017u\u001a"
                  )
               );
         }

         return this.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length);
      }
   }

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      return this.spr_u2018_ ? (this.spr_u2031_.spr_u2326__uFE3B_/* $VF was: spr⌦︻ */() + 7) / 8 - 1 : this.spr_u2031_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().toByteArray().length;
   }

   public void spr_u2031__uFE3C_/* $VF was: spr‱︼ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   private static java.math.BigInteger spr_u2547__uFE3C_(java.util.Vector arg0, java.util.Vector arg1) {
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprotk.spr_u203C_;
      java.math.BigInteger recoveredValue1 = recoveredValue0;
      java.math.BigInteger recoveredValue2 = com.spire.presentation.packages.sprotk.spr_u2026_;
      java.math.BigInteger recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      java.math.BigInteger recoveredValue5 = (java.math.BigInteger)(recoveredValue3);
      int recoveredValue6 = (int)(recoveredValue4);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = ((java.util.Vector)(arg1)).size();
         if (recoveredValue7 >= recoveredValue9) {
            int recoveredValue10 = 0;
            java.math.BigInteger recoveredValue11 = (java.math.BigInteger)(recoveredValue1);
            int recoveredValue12 = (int)(recoveredValue10);
            int recoveredValue13 = (int)(0);
            looprecoveredValue14: while (true) {
               int recoveredValue15 = ((java.util.Vector)(arg1)).size();
               if (recoveredValue13 >= recoveredValue15) {
                  java.math.BigInteger recoveredValue16 = ((java.math.BigInteger)(recoveredValue11)).mod((java.math.BigInteger)(recoveredValue5));
                  return (java.math.BigInteger)(recoveredValue16);
               } else {
                  java.lang.Object recoveredValue17 = ((java.util.Vector)(arg1)).elementAt((int)(recoveredValue12));
                  java.math.BigInteger recoveredValue18 = (java.math.BigInteger)(recoveredValue17);
                  java.math.BigInteger recoveredValue19 = recoveredValue18;
                  java.math.BigInteger recoveredValue20 = ((java.math.BigInteger)(recoveredValue5)).divide((java.math.BigInteger)(recoveredValue19));
                  java.math.BigInteger recoveredValue21 = ((java.math.BigInteger)(recoveredValue20)).modInverse((java.math.BigInteger)(recoveredValue19));
                  java.math.BigInteger recoveredValue22 = ((java.math.BigInteger)(recoveredValue20)).multiply((java.math.BigInteger)(recoveredValue21));
                  java.math.BigInteger recoveredValue23 = recoveredValue22;
                  java.lang.Object recoveredValue24 = ((java.util.Vector)(arg0)).elementAt((int)(recoveredValue12));
                  java.math.BigInteger recoveredValue25 = (java.math.BigInteger)(recoveredValue24);
                  java.math.BigInteger recoveredValue26 = ((java.math.BigInteger)(recoveredValue22)).multiply((java.math.BigInteger)(recoveredValue25));
                  java.math.BigInteger recoveredValue27 = recoveredValue26;
                  int recoveredValue28 = recoveredValue12 + (1);
                  java.math.BigInteger recoveredValue29 = ((java.math.BigInteger)(recoveredValue11)).add((java.math.BigInteger)(recoveredValue27));
                  java.math.BigInteger recoveredValue30 = recoveredValue29;
                  java.math.BigInteger recoveredValue31 = (java.math.BigInteger)(recoveredValue30);
                  int recoveredValue32 = (int)(recoveredValue28);
                  int recoveredValue33 = (int)(recoveredValue28);
                  recoveredValue11 = recoveredValue31;
                  recoveredValue12 = recoveredValue32;
                  recoveredValue13 = recoveredValue33;
                  continue looprecoveredValue14;
               }
            }
         } else {
            java.lang.Object recoveredValue34 = ((java.util.Vector)(arg1)).elementAt((int)(recoveredValue6));
            int recoveredValue35 = recoveredValue6 + (1);
            java.math.BigInteger recoveredValue36 = (java.math.BigInteger)(recoveredValue34);
            java.math.BigInteger recoveredValue37 = ((java.math.BigInteger)(recoveredValue5)).multiply((java.math.BigInteger)(recoveredValue36));
            java.math.BigInteger recoveredValue38 = recoveredValue37;
            java.math.BigInteger recoveredValue39 = (java.math.BigInteger)(recoveredValue38);
            int recoveredValue40 = (int)(recoveredValue35);
            int recoveredValue41 = (int)(recoveredValue35);
            recoveredValue5 = recoveredValue39;
            recoveredValue6 = recoveredValue40;
            recoveredValue7 = recoveredValue41;
            continue looprecoveredValue8;
         }
      }
   }
}
