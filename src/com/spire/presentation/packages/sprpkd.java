package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Vector;

public class sprpkd implements sprh {
   private static BigInteger spr_u2018_ = BigInteger.valueOf(1L);
   private static BigInteger spr_u2020_ = BigInteger.valueOf(0L);
   private boolean spr_u2026_;
   private boolean spr_u203C_;
   private sprakd spr_u201D_;
   private Vector[] spr_u2031_ = null;

   @Override
   public byte[] spr_u250A_/* $VF was: spr┊ */(byte[] abyte, int i, int j) throws sprpjd {
      if (this.spr_u201D_ == null) {
         throw new IllegalStateException(
            sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\t\u0014$\u0016&\u0016/\u0010\u0014\u0001\"\u0007)U\"\u001b \u001c)\u0010g\u001b(\u0001g\u001c)\u001c3\u001c&\u0019.\u0006\"\u0011"
            )
         );
      }

      if (j > this.spr_u2507_/* $VF was: spr┇ */() + 1) {
         throw new sprjkd(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("aAxZ|\u000f|@g\u000fdNzHm\u000fn@z\u000fFNkLiL`J%||JzA(La_`Jz\u0001\u0002"));
      }

      if (!this.spr_u2026_ && j < this.spr_u2507_/* $VF was: spr┇ */()) {
         throw new sprpjd(
            sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0005\u0019(\u0016,9\"\u001b \u0001/U#\u001a\"\u0006g\u001b(\u0001g\u0018&\u0001$\u001dg\u0018(\u00112\u00192\u0006g\u0013(\u0007g;&\u0016$\u0014$\u001d\"X\u0014\u0001\"\u0007)U$\u001c7\u001d\"\u0007i\u007f"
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
      if (this.spr_u203C_) {
         System.out.println(new StringBuilder().insert(0, spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("aAxZ|\u000fi\\(maHAA|JoJz\u0015(")).append(biginteger).toString());
      }

      if (this.spr_u2026_) {
         return this.spr_u251B__uFE3C_/* $VF was: spr┛︼ */(biginteger);
      }

      Vector vector = new Vector();
      sprpdd sprpdd;
      Vector vector1 = (sprpdd = (sprpdd)this.spr_u201D_).spr_u25A7__uFE34_/* $VF was: spr▧︴ */();

      int k;
      for (int j1 = k = 0; j1 < vector1.size(); j1 = k) {
         BigInteger biginteger1 = biginteger.modPow(
            sprpdd.spr_u2518__uFE34_/* $VF was: spr┘︴ */().divide((BigInteger)vector1.elementAt(k)), sprpdd.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()
         );
         Vector vector2 = this.spr_u2031_[k];
         if (this.spr_u2031_[k].size() != ((BigInteger)vector1.elementAt(k)).intValue()) {
            if (this.spr_u203C_) {
               System.out
                  .println(
                     new StringBuilder()
                        .insert(0, sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("%5\u001c*\u0010g\u001c4U"))
                        .append(vector1.elementAt(k))
                        .append(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003(Cg@cZx\u000f|NjCm\u000f`N{\u000f{FrJ("))
                        .append(vector2.size())
                        .toString()
                  );
            }

            throw new sprpjd(
               new StringBuilder()
                  .insert(0, sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\u00075\u001a5U.\u001bg\u0019(\u001a,\u00007U\u0006\u00075\u0014>U!\u001a5U"))
                  .append(((BigInteger)vector1.elementAt(k)).intValue())
                  .append(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015(|aUm\u000feF{Bi[kG&\u000fMWxJk[mK(nz]iVDF{[(Xa[`\u000fdJfH|G("))
                  .append(((BigInteger)vector1.elementAt(k)).intValue())
                  .append(sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("U%\u00003U!\u001a2\u001b#U\u0006\u00075\u0014>9.\u00063U(\u0013g\u0019\"\u001b \u0001/U"))
                  .append(this.spr_u2031_[k].size())
                  .toString()
            );
         }

         int l;
         if ((l = vector2.indexOf(biginteger1)) == -1) {
            if (this.spr_u203C_) {
               System.out
                  .println(
                     new StringBuilder().insert(0, spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("nk[}Nd\u000fx]aBm\u000fa\\(")).append(vector1.elementAt(k)).toString()
                  );
               System.out
                  .println(
                     new StringBuilder()
                        .insert(0, sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\"\u00165\f7\u0001\"\u0011g\u0003&\u00192\u0010g\u001c4U"))
                        .append(biginteger1)
                        .toString()
                  );
               System.out
                  .println(
                     new StringBuilder()
                        .insert(0, spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("D@gD}_DF{[(Ig]("))
                        .append(vector1.elementAt(k))
                        .append(sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("U0\u001c3\u001dg\u0006.\u000f\"U"))
                        .append(this.spr_u2031_[k].size())
                        .append(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("(F{\u0015("))
                        .toString()
                  );

               int i1;
               for (int k1 = i1 = 0; k1 < this.spr_u2031_[k].size(); k1 = i1) {
                  System.out.println(this.spr_u2031_[k].elementAt(i1++));
               }
            }

            throw new sprpjd(sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("9(\u001a,\u00007U!\u0014.\u0019\"\u0011"));
         }

         k++;
         vector.addElement(BigInteger.valueOf(l));
      }

      return spr_u2547__uFE3C_/* $VF was: spr╇︼ */(vector, vector1).toByteArray();
   }

   public void spr_u2031__uFE3C_/* $VF was: spr‱︼ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public byte[] spr_u251B__uFE3C_/* $VF was: spr┛︼ */(BigInteger biginteger) {
      byte[] abyte;
      sprzra.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte = this.spr_u201D_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().toByteArray(), (byte)0);
      byte[] abyte1;
      System.arraycopy(
         abyte1 = this.spr_u201D_.spr_u2584__u2020_/* $VF was: spr▄† */().modPow(biginteger, this.spr_u201D_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()).toByteArray(),
         0,
         abyte,
         abyte.length - abyte1.length,
         abyte1.length
      );
      if (this.spr_u203C_) {
         System.out
            .println(
               new StringBuilder()
                  .insert(0, spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("MAk]q_|Jl\u000f~NdZm\u000fa\\2\u000f("))
                  .append(new BigInteger(abyte))
                  .toString()
            );
      }

      return abyte;
   }

   public sprpkd() {
      this.spr_u203C_ = false;
   }

   public byte[] spr_u258F__uFE3C_/* $VF was: spr▏︼ */(byte[] abyte) throws sprpjd {
      if (this.spr_u203C_) {
         System.out.println();
      }

      if (abyte.length > this.spr_u2507_/* $VF was: spr┇ */()) {
         int i = this.spr_u2507_/* $VF was: spr┇ */();
         int j = this.spr_u2502_/* $VF was: spr│ */();
         if (this.spr_u203C_) {
            System.out
               .println(
                  new StringBuilder()
                     .insert(0, sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("<)\u00052\u0001g\u0017+\u001a$\u001e4\u001c=\u0010g\u001c4OgU"))
                     .append(i)
                     .append(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fjV|J{"))
                     .toString()
               );
            System.out
               .println(
                  new StringBuilder()
                     .insert(0, sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */(":2\u00017\u00003U%\u0019(\u0016,\u0006.\u000f\"U.\u0006}U"))
                     .append(j)
                     .append(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fjV|J{"))
                     .toString()
               );
            System.out
               .println(
                  new StringBuilder()
                     .insert(0, sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("1&\u0001&U/\u00144U+\u0010)\u00123\u001d}[i[iU"))
                     .append(abyte.length)
                     .append(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fjV|J{"))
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
            sprpkd sprpkd;
            if (k + i < abyte.length) {
               sprpkd = this;
               abyte2 = this.spr_u250A_/* $VF was: spr┊ */(abyte, k, i);
               k += i;
            } else {
               abyte2 = this.spr_u250A_/* $VF was: spr┊ */(abyte, k, abyte.length - k);
               k += abyte.length - k;
               sprpkd = this;
            }

            if (sprpkd.spr_u203C_) {
               System.out
                  .println(
                     new StringBuilder()
                        .insert(0, sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\"\u0002g\u0011&\u0001&\u0005(\u0006g\u001c4U"))
                        .append(k)
                        .toString()
                  );
            }

            if (abyte2 == null) {
               if (this.spr_u203C_) {
                  System.out.println(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("La_`Jz\u000fzJ|ZzAmK(A}Cd"));
               }

               throw new sprpjd(sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u001c7\u001d\"\u0007g\u0007\"\u00012\u0007)\u0010#U)\u0000+\u0019"));
            }

            System.arraycopy(abyte2, 0, abyte1, l, abyte2.length);
            l += abyte2.length;
         }

         abyte4 = new byte[l];
         flag = true;
         byte[] abyte3 = abyte4;
         System.arraycopy(abyte1, 0, abyte3, 0, l);
         if (this.spr_u203C_) {
            System.out
               .println(
                  new StringBuilder()
                     .insert(0, spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("]m[}]fFfH("))
                     .append(abyte3.length)
                     .append(sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0017>\u0001\"\u0006"))
                     .toString()
               );
         }

         return abyte3;
      } else {
         if (this.spr_u203C_) {
            System.out
               .println(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ki[i\u000f{FrJ(F{\u000fdJ{\\([`Jf\u000faAxZ|\u000fjCgLc\u000f{FrJ$\u000fx]gLm\\{FfH(Ka]mL|Cq"));
         }

         return this.spr_u250A_/* $VF was: spr┊ */(abyte, 0, abyte.length);
      }
   }

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      return this.spr_u2026_ ? (this.spr_u201D_.spr_u2326__uFE3B_/* $VF was: spr⌦︻ */() + 7) / 8 - 1 : this.spr_u201D_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().toByteArray().length;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u2026_ = (boolean)i;
      if (sprt instanceof spraed) {
         sprt = ((spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
      }

      this.spr_u201D_ = (sprakd)sprt;
      if (!this.spr_u2026_) {
         if (this.spr_u203C_) {
            System.out.println(sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("6(\u001b4\u00015\u0000$\u0001.\u001b U+\u001a(\u001e2\u0005g45\u0007&\f"));
         }

         sprpdd sprpdd;
         Vector vector = (sprpdd = (sprpdd)this.spr_u201D_).spr_u25A7__uFE34_/* $VF was: spr▧︴ */();
         Vector[] avector = new Vector[vector.size()];
         boolean flag = true;
         this.spr_u2031_ = avector;

         int j;
         for (int j1 = j = 0; j1 < vector.size(); j1 = ++j) {
            BigInteger biginteger;
            int k = (biginteger = (BigInteger)vector.elementAt(j)).intValue();
            this.spr_u2031_[j] = new Vector();
            this.spr_u2031_[j].addElement(spr_u2018_);
            if (this.spr_u203C_) {
               System.out
                  .println(new StringBuilder().insert(0, spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("lgA{[zZk[aAo\u000fd@gD}_(nz]iVDF{[(Ig](")).append(k).toString());
            }

            BigInteger biginteger1 = spr_u2020_;

            int l;
            for (int i1 = l = 1; i1 < k; i1 = l) {
               BigInteger biginteger2 = (biginteger1 = biginteger1.add(sprpdd.spr_u2518__uFE34_/* $VF was: spr┘︴ */())).divide(biginteger);
               Vector vector1 = this.spr_u2031_[j];
               BigInteger biginteger3 = sprpdd.spr_u2584__u2020_/* $VF was: spr▄† */();
               l++;
               vector1.addElement(biginteger3.modPow(biginteger2, sprpdd.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()));
            }
         }
      }
   }

   public byte[] spr_u2046__uFE3C_/* $VF was: spr⁆︼ */(byte[] abyte, byte[] abyte1) throws sprpjd {
      if (this.spr_u2026_) {
         if (abyte.length > this.spr_u2502_/* $VF was: spr│ */() || abyte1.length > this.spr_u2502_/* $VF was: spr│ */()) {
            throw new sprpjd(
               sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "7+\u001a$\u001e\u000b\u0010)\u00123\u001dg\u0001(\u001ag\u0019&\u0007 \u0010g\u0013(\u0007g\u0006.\u00187\u0019\"U&\u0011#\u001c3\u001c(\u001bi\u007f"
               )
            );
         }
      } else if (abyte.length > this.spr_u2507_/* $VF was: spr┇ */() || abyte1.length > this.spr_u2507_/* $VF was: spr┇ */()) {
         throw new sprpjd(spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("JCgLccmAo[`\u000f|@g\u000fdNzHm\u000fn@z\u000f{Fe_dJ(NlKa[a@f\u0001\u0002"));
      }

      BigInteger biginteger = new BigInteger(1, abyte);
      BigInteger biginteger1 = new BigInteger(1, abyte1);
      BigInteger biginteger2 = biginteger.multiply(biginteger1).mod(this.spr_u201D_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */());
      if (this.spr_u203C_) {
         System.out
            .println(
               new StringBuilder()
                  .insert(0, sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("$]*DnU&\u0006g7.\u0012\u000e\u001b3\u0010 \u00105Oi[i[i[iU"))
                  .append(biginteger)
                  .toString()
            );
         System.out
            .println(
               new StringBuilder()
                  .insert(0, spruyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("L B:\u0006(N{\u000fJFoff[mHm]2\u0001&\u0001&\u0001&\u0001("))
                  .append(biginteger1)
                  .toString()
            );
         System.out
            .println(new StringBuilder().insert(0, sprsfy.spr_u2156__u201C_/* $VF was: spr⅖“ */("$]*Dn_$]*GnP)UzU$]*Dl\u0018u\\b\u001b}U")).append(biginteger2).toString());
      }

      byte[] abyte2 = this.spr_u201D_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().toByteArray();
      sprzra.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte2, (byte)0);
      System.arraycopy(biginteger2.toByteArray(), 0, abyte2, abyte2.length - biginteger2.toByteArray().length, biginteger2.toByteArray().length);
      return abyte2;
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      return this.spr_u2026_ ? this.spr_u201D_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().toByteArray().length : (this.spr_u201D_.spr_u2326__uFE3B_/* $VF was: spr⌦︻ */() + 7) / 8 - 1;
   }

   private static java.math.BigInteger spr_u2547__uFE3C_(java.util.Vector arg0, java.util.Vector arg1) {
      java.math.BigInteger recoveredValue0 = com.spire.presentation.packages.sprpkd.spr_u2020_;
      java.math.BigInteger recoveredValue1 = recoveredValue0;
      java.math.BigInteger recoveredValue2 = com.spire.presentation.packages.sprpkd.spr_u2018_;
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
